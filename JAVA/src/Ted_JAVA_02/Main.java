package Ted_JAVA_02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Criando contas:
        ContaBancaria conta1 = new ContaBancaria(1234,"Filipe Barbosa",5000);
        ContaBancaria conta2 = new ContaBancaria(5678,"Jose de lima", 2000);


        int opcao;
        do {
            System.out.println("=======STRONG_BANK=======");
            System.out.println("Selecione uma das opçoes abaixo: ");
            System.out.println("CONSULTAR SALDO - 1");
            System.out.println("DEPOSITAR - 2");
            System.out.println("SACAR - 3");
            System.out.println("TRANSFERIR - 4");
            System.out.println("SAIR - 0");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("O saldo da conta é : " + conta1.getSaldo());
                    break;
                case 2:
                    System.out.println("Infomre o valor a ser depositado : ");
                    double valorDeposito = sc.nextDouble();
                    conta1.depositar(valorDeposito);
                    break;
                case 3:
                    System.out.println("Informe o valor que deseja sacar : ");
                    double valorSaque = sc.nextDouble();
                    conta1.sacar(valorSaque);
                    break;
                case 4:
                    System.out.println("Informe o valor que deseja trnasferir : ");
                    double valorTransf = sc.nextDouble();
                    System.out.println("Informe o numero da conta para onde deseja transferir :");
                    int numConta = sc.nextInt();
                    conta1.transferir(conta2, valorTransf);
                    break;
                case 0:
                    System.out.println("SAINDO DO SISTEMA !");
                    break;
                default:
                    System.out.println("Opcao invalida tente novamente ");
            }
        }while (opcao != 0);
        sc.close();
    }
}
