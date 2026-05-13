package bank_statement.account.service;

import bank_statement.account.model.Account;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class GerarExtracts {

    // Coleção de contas
    private List<Account> accounts = new ArrayList<>();

    // Adicionar conta na coleção
    public void addAccount(Account account) {
        accounts.add(account);
    }

    // DEPÓSITO (extrato)

    public void deposit(Account account, BigDecimal value) {

        account.setAvailableBalance(
                account.getAvailableBalance().add(value)
        );

        account.setAccountingBalance(
                account.getAccountingBalance().add(value)
        );

        account.setCredits(
                account.getCredits().add(value)
        );

        account.setClosingBalance(
                account.getClosingBalance().add(value)
        );

        System.out.println("DEPÓSITO: +" + value +
                " | Saldo atual: " + account.getAvailableBalance());
    }


    // LEVANTAMENTO (extrato)

    public void withdraw(Account account, BigDecimal value) {

        account.setAvailableBalance(
                account.getAvailableBalance().subtract(value)
        );

        account.setAccountingBalance(
                account.getAccountingBalance().subtract(value)
        );

        account.setDebts(
                account.getDebts().add(value)
        );

        account.setClosingBalance(
                account.getClosingBalance().subtract(value)
        );

        System.out.println("LEVANTAMENTO: -" + value +
                " | Saldo atual: " + account.getAvailableBalance());
    }

    // EXTRATO SIMPLES

    public void showExtract(Account account) {

        System.out.println("===== EXTRATO =====");
        System.out.println("Cliente: " + account.getCustomerName());
        System.out.println("Saldo inicial: " + account.getOpeningBalance());
        System.out.println("Créditos: " + account.getCredits());
        System.out.println("Débitos: " + account.getDebts());
        System.out.println("Saldo atual: " + account.getAvailableBalance());
        System.out.println("===================");
    }


    // LISTAR CONTAS

    public void listAccounts() {

        for (Account account : accounts) {
            System.out.println(
                    account.getCustomerName() +
                            " | Saldo: " +
                            account.getAvailableBalance()
            );
        }
    }
}
