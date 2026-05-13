package bank_statement.account.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Account {


    // BALANCES


    private BigDecimal accountingBalance = BigDecimal.ZERO;
    private BigDecimal availableBalance = BigDecimal.ZERO;

    // Saldo inicial fixo (não deve mudar)
    private final BigDecimal openingBalance =
            BigDecimal.valueOf(7000000);

    private BigDecimal closingBalance = BigDecimal.ZERO;


    // ACCOUNT INFO


    private String customerName;

    private LocalDate startDate = LocalDate.now();


    // MOVEMENTS


    private BigDecimal debts = BigDecimal.ZERO;
    private BigDecimal credits = BigDecimal.ZERO;


    // GETTERS


    public BigDecimal getAccountingBalance() {
        return accountingBalance;
    }

    public BigDecimal getAvailableBalance() {
        return availableBalance;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public BigDecimal getOpeningBalance() {
        return openingBalance;
    }

    public BigDecimal getClosingBalance() {
        return closingBalance;
    }

    public BigDecimal getDebts() {
        return debts;
    }

    public BigDecimal getCredits() {
        return credits;
    }


    // SETTERS


    public void setAccountingBalance(BigDecimal accountingBalance) {
        this.accountingBalance = accountingBalance;
    }

    public void setAvailableBalance(BigDecimal availableBalance) {
        this.availableBalance = availableBalance;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setClosingBalance(BigDecimal closingBalance) {
        this.closingBalance = closingBalance;
    }

    public void setDebts(BigDecimal debts) {
        this.debts = debts;
    }

    public void setCredits(BigDecimal credits) {
        this.credits = credits;
    }
}
