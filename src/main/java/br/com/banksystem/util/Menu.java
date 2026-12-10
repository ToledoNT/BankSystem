
package br.com.banksystem.util;

import java.util.Scanner;

import br.com.banksystem.service.BancoService;

public class Menu {

    private Scanner scanner = new Scanner(System.in);
    private final BancoService bancoService;

    public Menu(BancoService bancoService) {
        this.bancoService = bancoService;
    }

    public void exibir() {

        int opcao;

        do {
            System.out.println("\n================================");
            System.out.println("         BANK SYSTEM");
            System.out.println("================================");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Consultar saldo");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("5 - Transferir");
            System.out.println("6 - Extrato");
            System.out.println("0 - Sair");
            System.out.println("================================");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:
                    criarConta();
                    break;

                case 2:
                    System.out.print("Número da conta: ");
                    int numeroConsulta = scanner.nextInt();

                    bancoService.consultarSaldo(numeroConsulta);
                    break;

                case 3:
                    System.out.print("Número da conta: ");
                    int numeroDeposito = scanner.nextInt();

                    System.out.print("Valor do depósito: ");
                    double valorDeposito = scanner.nextDouble();

                    bancoService.depositar(numeroDeposito, valorDeposito);
                    break;

                case 4:
                    System.out.print("Número da conta: ");
                    int numeroSaque = scanner.nextInt();

                    System.out.print("Valor do saque: ");
                    double valorSaque = scanner.nextDouble();

                    bancoService.sacar(numeroSaque, valorSaque);
                    break;

                case 5:
                    System.out.print("Conta de origem: ");
                    int origem = scanner.nextInt();

                    System.out.print("Conta de destino: ");
                    int destino = scanner.nextInt();

                    System.out.print("Valor da transferência: ");
                    double valorTransferencia = scanner.nextDouble();

                    bancoService.transferir(origem, destino, valorTransferencia);
                    break;

                case 6:
                    System.out.print("Número da conta: ");
                    int numeroExtrato = scanner.nextInt();

                    bancoService.exibirExtrato(numeroExtrato);
                    break;

                case 0:
                    System.out.println("Obrigado por utilizar o BankSystem!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private void criarConta() {

        System.out.print("Número da conta: ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nome do cliente: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("E-mail: ");
        String email = scanner.nextLine();

        System.out.println("\nTipo de conta:");
        System.out.println("1 - Conta Corrente");
        System.out.println("2 - Conta Poupança");
        System.out.print("Escolha: ");

        int tipo = scanner.nextInt();
        scanner.nextLine();

        bancoService.criarConta(numero, nome, cpf, email, tipo);
    }
}