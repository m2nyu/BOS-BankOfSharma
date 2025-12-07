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
public class FxService {

    @Autowired
    private FxRateRepository fxRateRepository;

    @Autowired
    private UserFxHoldingRepository holdingRepository;

    @Autowired
    private ShareTradingAccountRepository tradingAccountRepository;

    @Autowired
    private AccountRepository accountRepository;

    // --- Helper Method to get the user's trading account (STABLE) ---
    private ShareTradingAccount getTradingAccountByUserId(int userId) {
        Account mainAccount = accountRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Main account not found for user ID: " + userId));

        // This is the stable method we fixed, ensuring we always get the first account
        return tradingAccountRepository.findByAccountIdOrderByTradingAccountIdAsc(mainAccount.getAccountId())
                .stream().findFirst()
                .orElseThrow(() -> new RuntimeException("Share trading account not found. Please open one first."));
    }

    // --- Public Service Methods ---

    /**
     * Gets the full catalog of all currencies the bank offers.
     */
    public List<FxRate> getAllAvailableRates() {
        return fxRateRepository.findAll();
    }

    /**
     * Gets the list of currencies a specific user owns.
     */
    public List<UserFxHolding> getUserHoldings(int userId) {
        ShareTradingAccount tradingAccount = getTradingAccountByUserId(userId);
        return holdingRepository.findByTradingAccountId(tradingAccount.getTradingAccountId());
    }

    /**
     * Buys a foreign currency for a user using their USD.
     * * @param amountToSpendUSD The amount of USD the user wants to spend.
     */
    @Transactional
    public UserFxHolding buyFx(int userId, String currencyCode, BigDecimal amountToSpendUSD) throws Exception {

        // 1. Get Currency Details (and its price)
        FxRate fxRate = fxRateRepository.findByCurrencyCode(currencyCode)
                .orElseThrow(() -> new RuntimeException("Currency code not found: " + currencyCode));
        BigDecimal rateToUsd = fxRate.getRateToUsd(); // Price of 1 unit in USD

        // 2. Get User's Trading Account
        ShareTradingAccount tradingAccount = getTradingAccountByUserId(userId);

        // 3. Check for sufficient USD cash balance
        if (tradingAccount.getCashBalance().compareTo(amountToSpendUSD) < 0) {
            throw new RuntimeException("Insufficient funds. You only have $" + tradingAccount.getCashBalance() + " USD.");
        }

        // 4. Deduct USD cash from trading account
        BigDecimal newCashBalance = tradingAccount.getCashBalance().subtract(amountToSpendUSD);
        tradingAccount.setCashBalance(newCashBalance);
        tradingAccountRepository.saveAndFlush(tradingAccount);

        // 5. Calculate foreign currency units purchased
        // Units = AmountSpentUSD / PricePerUnit
        BigDecimal unitsPurchased = amountToSpendUSD.divide(rateToUsd, 8, RoundingMode.HALF_UP);

        // 6. Add units to user's holdings
        Optional<UserFxHolding> existingHoldingOpt = holdingRepository.findByTradingAccountIdAndCurrencyCode(
                tradingAccount.getTradingAccountId(), currencyCode);

        if (existingHoldingOpt.isPresent()) {
            // Yes: Update existing holding
            UserFxHolding existingHolding = existingHoldingOpt.get();
            BigDecimal newUnits = existingHolding.getUnitsHeld().add(unitsPurchased);
            existingHolding.setUnitsHeld(newUnits);
            existingHolding.setLastUpdated(LocalDateTime.now());
            return holdingRepository.saveAndFlush(existingHolding);
        } else {
            // No: Create new holding record
            UserFxHolding newHolding = new UserFxHolding();
            newHolding.setTradingAccountId(tradingAccount.getTradingAccountId());
            newHolding.setCurrencyCode(currencyCode);
            newHolding.setUnitsHeld(unitsPurchased);
            newHolding.setLastUpdated(LocalDateTime.now());
            return holdingRepository.saveAndFlush(newHolding);
        }
    }

    /**
     * Sells a foreign currency for a user, crediting their USD.
     *
     * @param unitsToSell The amount of foreign currency the user wants to sell.
     */
    @Transactional
    public UserFxHolding sellFx(int userId, String currencyCode, BigDecimal unitsToSell) throws Exception {

        // 1. Get Currency Details (and its price)
        FxRate fxRate = fxRateRepository.findByCurrencyCode(currencyCode)
                .orElseThrow(() -> new RuntimeException("Currency code not found: " + currencyCode));
        BigDecimal rateToUsd = fxRate.getRateToUsd(); // Price of 1 unit in USD

        // 2. Get User's Trading Account
        ShareTradingAccount tradingAccount = getTradingAccountByUserId(userId);

        // 3. Get User's Holding for this currency
        UserFxHolding holding = holdingRepository.findByTradingAccountIdAndCurrencyCode(
                        tradingAccount.getTradingAccountId(), currencyCode)
                .orElseThrow(() -> new RuntimeException("You do not own " + currencyCode));

        // 4. Check for sufficient units
        if (holding.getUnitsHeld().compareTo(unitsToSell) < 0) {
            throw new RuntimeException("Insufficient units. You only own " + holding.getUnitsHeld() + " " + currencyCode);
        }

        // 5. Calculate USD cash value of sale
        // CashGained = UnitsSold * PricePerUnit
        BigDecimal cashGained = unitsToSell.multiply(rateToUsd).setScale(2, RoundingMode.HALF_UP);

        // 6. Deduct units from holding
        BigDecimal newUnitsHeld = holding.getUnitsHeld().subtract(unitsToSell);
        holding.setUnitsHeld(newUnitsHeld);
        holding.setLastUpdated(LocalDateTime.now());

        // 7. Add USD cash to trading account
        BigDecimal newCashBalance = tradingAccount.getCashBalance().add(cashGained);
        tradingAccount.setCashBalance(newCashBalance);
        tradingAccountRepository.saveAndFlush(tradingAccount);

        // 8. Save the updated holding (or delete if units are zero)
        if (newUnitsHeld.compareTo(BigDecimal.ZERO) == 0) {
            holdingRepository.delete(holding);
            holdingRepository.flush(); // Ensure delete is flushed
            return holding;
        } else {
            return holdingRepository.saveAndFlush(holding);
        }
    }
}