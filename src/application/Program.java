package application;

import entities.Account;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        final int SLOTS_CONTAS = 5;
        String numeroConta;
        String titularConta;
        double depositoInicial = 0;
        double quantidade;
        char escolha;
        int opcao;

        System.out.print("Bem vindo ao nosso banco! Digite 1 para iniciarmos o cadastro da sua conta:  ");
        opcao = sc.nextInt();
        sc.nextLine();

        Account[] contasCadastradas = new Account[SLOTS_CONTAS];

        while (opcao != 6) {
            switch (opcao) {
                case 1:
                    for (int i = 0; i < SLOTS_CONTAS; i++)
                        if (contasCadastradas[i] == null) {

                            System.out.print("Insira o número de 12 digitos da sua conta bancaria: ");
                            numeroConta = sc.nextLine();

                            while (numeroConta.length() != 12) {
                                System.out.print("O número da conta deve ter exatamente 12 números. Tente novamente: ");
                                numeroConta = sc.nextLine();
                            }
                            System.out.println("Número da conta cadastrado com sucesso.");

                            System.out.print("Insira o nome do titular da conta: ");
                            titularConta = sc.nextLine();

                            System.out.print("Deseja fazer um deposito inicial? S/N ");
                            escolha = sc.next().charAt(0);

                            if (escolha == 's') {
                                System.out.print("Digite a quantidade que deseja depositar inicialmente: ");
                                depositoInicial = sc.nextDouble();
                            } else if (escolha == 'n') {
                                System.out.println("Você optou por não depositar um valor inicial.");
                            }
                            contasCadastradas[i] = new Account(numeroConta, titularConta, depositoInicial);
                            break;
                        } else {
                            System.out.println("Limite de contas cadastradas atingido.");
                        }
                    break;

                case 2:
                    System.out.print("Insira a quantidade que deseja depositar: ");
                    quantidade = sc.nextDouble();
                    contasCadastradas[0].depositarDinheiro(quantidade);
                    System.out.println("Você depositou R$ " + quantidade);
                    break;
                case 3:
                    System.out.print("Insira a quantidade que deseja sacar: ");
                    quantidade = sc.nextDouble();
                    contasCadastradas[0].sacarDinheiro(quantidade);
                    System.out.println("Você sacou R$" + quantidade);
                    break;

                case 4:
                    contasCadastradas[0].mostrarExtrato();
                    break;
                case 5:
                    for (int i = 0; i < SLOTS_CONTAS; i++) {
                        if (contasCadastradas[i] != null) {
                            System.out.println("Exibindo relátorio de contas cadastradas");
                            contasCadastradas[i].mostrarExtrato();
                            System.out.println("----------------------------------------");
                        }
                    }
                    break;
                default:
                    System.out.print("Opção invalida, tente novamente: ");
                    opcao = sc.nextInt();
            }

            System.out.printf("%nEscolha uma das opções abaixo:%n%n1. Cadastrar nova conta%n2. Depositar dinheiro%n3. Sacar dinheiro%n4. Consultar extrato%n5. Mostrar relatorio de contas cadastradas %n6. Sair do aplicativo%n");
            opcao = sc.nextInt();
        }


        for (int i = 0; i < SLOTS_CONTAS; i++) {
            if (contasCadastradas[i] != null) {
                System.out.println("Exibindo relátorio de contas cadastradas");
                contasCadastradas[i].mostrarExtrato();
                System.out.println("----------------------------------------");
            }
        }


        System.out.println("Fechando aplicativo...");

        sc.close();
    }
}