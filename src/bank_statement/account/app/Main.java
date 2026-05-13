package bank_statement.account.app;

import bank_statement.account.model.Account;
import bank_statement.account.service.GerarExtracts;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        GerarExtracts service = new GerarExtracts();


        // CRIAR CONTA

        Account account = new Account();

        System.out.print("Nome do cliente: ");
        account.setCustomerName(scanner.nextLine());

        System.out.println("Conta criada com saldo inicial: "
                + account.getOpeningBalance());

        service.addAccount(account);


        // MENU SIMPLES

        int option;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Depositar");
            System.out.println("2 - Levantar");
            System.out.println("3 - Ver Extrato");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            option = scanner.nextInt();

            switch (option) {

                case 1:
                    System.out.print("Valor depósito: ");
                    BigDecimal dep = scanner.nextBigDecimal();
                    service.deposit(account, dep);
                    break;

                case 2:
                    System.out.print("Valor levantamento: ");
                    BigDecimal wd = scanner.nextBigDecimal();
                    service.withdraw(account, wd);
                    break;

                case 3:
                    service.showExtract(account);
                    break;

                case 0:
                    System.out.println("Fim do programa.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (option != 0);

        scanner.close();
    }
}