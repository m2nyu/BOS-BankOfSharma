package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BondService {

    @Autowired
    private BondRepository bondRepository;

    @Autowired
    private UserBondHoldingRepository holdingRepository;

    @Autowired
    private ShareTradingAccountRepository tradingAccountRepository;

    @Autowired
    private AccountRepository accountRepository;

    // --- Helper Method to get the user's trading account ---
    private ShareTradingAccount getTradingAccountByUserId(int userId) {
        // Find the main account first
        Account mainAccount = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Main account not found for user ID: " + userId));

        // --- UPDATED LINE ---
        // Find the trading account using the new stable-order method
        return tradingAccountRepository.findByAccountIdOrderByTradingAccountIdAsc(mainAccount.getAccountId())
                .stream().findFirst()
                .orElseThrow(() -> new RuntimeException("Share trading account not found. Please open one first."));
    }

    // --- Public Service Methods ---

    /**
     * Gets the full catalog of all bonds the bank offers.
     */
    public List<Bond> getAllAvailableBonds() {
        return bondRepository.findAll();
    }

    /**
     * Gets the list of bonds a specific user owns.
     */
    public List<UserBondHolding> getUserHoldings(int userId) {
        ShareTradingAccount tradingAccount = getTradingAccountByUserId(userId);
        return holdingRepository.findByTradingAccountId(tradingAccount.getTradingAccountId());
    }

    /**
     * Buys bonds for a user.
     */
    @Transactional // This makes the entire method a single, safe transaction
    public UserBondHolding buyBond(int userId, int bondId, int unitsToBuy) throws Exception {

        Bond bond = bondRepository.findById(bondId)
                .orElseThrow(() -> new RuntimeException("Bond not found."));
        BigDecimal pricePerUnit = bond.getFaceValue();

        BigDecimal totalCost = pricePerUnit.multiply(new BigDecimal(unitsToBuy));

        ShareTradingAccount tradingAccount = getTradingAccountByUserId(userId); // This now uses the stable method

        if (tradingAccount.getCashBalance().compareTo(totalCost) < 0) {
            throw new RuntimeException("Insufficient funds. You need $" + totalCost + " but only have $" + tradingAccount.getCashBalance());
        }

        BigDecimal newCashBalance = tradingAccount.getCashBalance().subtract(totalCost);
        tradingAccount.setCashBalance(newCashBalance);
        tradingAccountRepository.saveAndFlush(tradingAccount);

        Optional<UserBondHolding> existingHoldingOpt = holdingRepository.findByTradingAccountIdAndBondId(
                tradingAccount.getTradingAccountId(), bondId);

        if (existingHoldingOpt.isPresent()) {
            UserBondHolding existingHolding = existingHoldingOpt.get();
            int newUnits = existingHolding.getUnitsHeld() + unitsToBuy;
            existingHolding.setUnitsHeld(newUnits);
            existingHolding.setPurchaseDate(LocalDateTime.now());
            return holdingRepository.saveAndFlush(existingHolding);
        } else {
            UserBondHolding newHolding = new UserBondHolding();
            newHolding.setTradingAccountId(tradingAccount.getTradingAccountId());
            newHolding.setBondId(bondId);
            newHolding.setUnitsHeld(unitsToBuy);
            newHolding.setPurchaseDate(LocalDateTime.now());
            return holdingRepository.saveAndFlush(newHolding);
        }
    }

    /**
     * Sells bonds for a user.
     */
    @Transactional
    public UserBondHolding sellBond(int userId, int bondId, int unitsToSell) throws Exception {

        Bond bond = bondRepository.findById(bondId)
                .orElseThrow(() -> new RuntimeException("Bond not found."));
        BigDecimal pricePerUnit = bond.getFaceValue();

        ShareTradingAccount tradingAccount = getTradingAccountByUserId(userId); // This now uses the stable method

        UserBondHolding holding = holdingRepository.findByTradingAccountIdAndBondId(
                        tradingAccount.getTradingAccountId(), bondId)
                .orElseThrow(() -> new RuntimeException("You do not own this bond."));

        if (holding.getUnitsHeld() < unitsToSell) {
            throw new RuntimeException("Insufficient units. You only own " + holding.getUnitsHeld() + " units.");
        }

        BigDecimal cashGained = pricePerUnit.multiply(new BigDecimal(unitsToSell));

        int newUnitsHeld = holding.getUnitsHeld() - unitsToSell;
        holding.setUnitsHeld(newUnitsHeld);

        BigDecimal newCashBalance = tradingAccount.getCashBalance().add(cashGained);
        tradingAccount.setCashBalance(newCashBalance);
        tradingAccountRepository.saveAndFlush(tradingAccount);

        if (newUnitsHeld == 0) {
            holdingRepository.delete(holding);
            holdingRepository.flush();
            return holding;
        } else {
            return holdingRepository.saveAndFlush(holding);
        }
    }
}