package com.abhimanyu.banking_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MutualFundService {

    @Autowired
    private MutualFundRepository mutualFundRepository;

    @Autowired
    private UserMutualFundHoldingRepository holdingRepository;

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
     * Gets the full catalog of all mutual funds the bank offers.
     */
    public List<MutualFund> getAllAvailableFunds() {
        return mutualFundRepository.findAll();
    }

    /**
     * Gets the list of funds a specific user owns.
     */
    public List<UserMutualFundHolding> getUserHoldings(int userId) {
        ShareTradingAccount tradingAccount = getTradingAccountByUserId(userId);
        return holdingRepository.findByTradingAccountId(tradingAccount.getTradingAccountId());
    }

    /**
     * Buys a mutual fund for a user.
     */
    @Transactional // This makes the entire method a single, safe transaction
    public UserMutualFundHolding buyFund(int userId, int fundId, BigDecimal amountToInvest) throws Exception {

        MutualFund fund = mutualFundRepository.findById(fundId)
                .orElseThrow(() -> new RuntimeException("Mutual fund not found."));
        BigDecimal nav = fund.getNav();

        ShareTradingAccount tradingAccount = getTradingAccountByUserId(userId); // This now uses the stable method

        if (tradingAccount.getCashBalance().compareTo(amountToInvest) < 0) {
            throw new RuntimeException("Insufficient funds. You have $" + tradingAccount.getCashBalance());
        }

        BigDecimal newCashBalance = tradingAccount.getCashBalance().subtract(amountToInvest);
        tradingAccount.setCashBalance(newCashBalance);
        tradingAccountRepository.saveAndFlush(tradingAccount);

        BigDecimal unitsPurchased = amountToInvest.divide(nav, 4, RoundingMode.HALF_UP);

        Optional<UserMutualFundHolding> existingHoldingOpt = holdingRepository.findByTradingAccountIdAndFundId(
                tradingAccount.getTradingAccountId(), fundId);

        if (existingHoldingOpt.isPresent()) {
            UserMutualFundHolding existingHolding = existingHoldingOpt.get();
            BigDecimal newUnits = existingHolding.getUnitsHeld().add(unitsPurchased);
            existingHolding.setUnitsHeld(newUnits);
            existingHolding.setLastUpdated(LocalDateTime.now());
            return holdingRepository.saveAndFlush(existingHolding);
        } else {
            UserMutualFundHolding newHolding = new UserMutualFundHolding();
            newHolding.setTradingAccountId(tradingAccount.getTradingAccountId());
            newHolding.setFundId(fundId);
            newHolding.setUnitsHeld(unitsPurchased);
            newHolding.setLastUpdated(LocalDateTime.now());
            return holdingRepository.saveAndFlush(newHolding);
        }
    }

    /**
     * Sells a mutual fund for a user.
     */
    @Transactional
    public UserMutualFundHolding sellFund(int userId, int fundId, BigDecimal unitsToSell) throws Exception {

        MutualFund fund = mutualFundRepository.findById(fundId)
                .orElseThrow(() -> new RuntimeException("Mutual fund not found."));
        BigDecimal nav = fund.getNav();

        ShareTradingAccount tradingAccount = getTradingAccountByUserId(userId); // This now uses the stable method

        UserMutualFundHolding holding = holdingRepository.findByTradingAccountIdAndFundId(
                        tradingAccount.getTradingAccountId(), fundId)
                .orElseThrow(() -> new RuntimeException("You do not own this fund."));

        if (holding.getUnitsHeld().compareTo(unitsToSell) < 0) {
            throw new RuntimeException("Insufficient units. You only own " + holding.getUnitsHeld() + " units.");
        }

        BigDecimal cashGained = unitsToSell.multiply(nav).setScale(2, RoundingMode.HALF_UP);

        BigDecimal newUnitsHeld = holding.getUnitsHeld().subtract(unitsToSell);
        holding.setUnitsHeld(newUnitsHeld);
        holding.setLastUpdated(LocalDateTime.now());

        BigDecimal newCashBalance = tradingAccount.getCashBalance().add(cashGained);
        tradingAccount.setCashBalance(newCashBalance);
        tradingAccountRepository.saveAndFlush(tradingAccount);

        if (newUnitsHeld.compareTo(BigDecimal.ZERO) == 0) {
            holdingRepository.delete(holding);
            holdingRepository.flush();
            return holding;
        } else {
            return holdingRepository.saveAndFlush(holding);
        }
    }
}