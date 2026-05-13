package bank_statement.account.model;

import java.math.BigDecimal;

public class CheckingAccount extends Account {
   private BigDecimal wages;


   // DEPOSITAR

   public void deposit(BigDecimal value) {

      setAvailableBalance(
              getAvailableBalance().add(value)
      );

      setAccountingBalance(
              getAccountingBalance().add(value)
      );

      setCredits(
              getCredits().add(value)
      );

      setClosingBalance(
              getClosingBalance().add(value)
      );
   }


   // SACAR (LEVANTAMENTO)

   public void withdraw(BigDecimal value) {

      setAvailableBalance(
              getAvailableBalance().subtract(value)
      );

      setAccountingBalance(
              getAccountingBalance().subtract(value)
      );

      setDebts(
              getDebts().add(value)
      );

      setClosingBalance(
              getClosingBalance().subtract(value)
      );
   }


   // TRANSFERIR

   public void transfer(Account destination, BigDecimal value) {

      // tira da conta atual
      this.withdraw(value);

      // coloca na conta destino
      destination.setAvailableBalance(
              destination.getAvailableBalance().add(value)
      );

      destination.setAccountingBalance(
              destination.getAccountingBalance().add(value)
      );

      destination.setCredits(
              destination.getCredits().add(value)
      );

      destination.setClosingBalance(
              destination.getClosingBalance().add(value)
      );
   }
}
