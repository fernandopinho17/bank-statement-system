package bank_statement.account.model;

import java.math.BigDecimal;

public class SavingsAccount extends Account {

    private BigDecimal termDeposit;
    private BigDecimal savingsPlans;

    public BigDecimal getTermDeposit() {
        return termDeposit;
    }

    public void setTermDeposit(BigDecimal termDeposit) {
        this.termDeposit = termDeposit;
    }

    public BigDecimal getSavingsPlans() {
        return savingsPlans;
    }

    public void setSavingsPlans(BigDecimal savingsPlans) {
        this.savingsPlans = savingsPlans;
    }
}
