package Questoes_java;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Questoes;
        //
        do {
            System.out.println("============================================");
            System.out.println("Informe qual questao quer fazer !");
            System.out.println("Queatao 1 (FOLHA DE PAGAMENTO) Digite : 1");
            System.out.println("Queatao 2 (CALCULA MEDIA) Digite : 2");
            System.out.println("Queatao 3 (CALCULADORA BASICA) Digite : 3");
            System.out.println("Digite - 0 Para SAIR !");
            System.out.println("============================================");

            Questoes = sc.nextInt();

            switch (Questoes) {
                case 1:
                    System.out.println("Informe sua matricula : ");
                    int m = sc.nextInt();
                    if (m == 123456) {
                        System.out.println("Infome seu Nome : ");
                        String n = sc.next();
                        System.out.println("ATENCAO!! valor INSS : 15%");
                        System.out.println("==========================");
                        System.out.println("Informe seu Salario : ");
                        //
                        double s = sc.nextDouble();
                        double desconto = s * 0.15;
                        double liquido = (s - desconto);

                        System.out.println("O valor liquido e de : " + liquido);
                        sc.close();
                    } else {
                        System.out.println("Matricula invalida !!");
                    }

                    break;

                case 2:
                    System.out.println("Informe seu nome : ");
                    String aluno = sc.next();
                    System.out.println("Informe sua primeira nota : ");
                    float P_nota = sc.nextFloat();
                    System.out.println("Informe sua segunda nota : ");
                    float S_nota = sc.nextFloat();
                    System.out.println("Informe sua terceira nota : ");
                    float T_nota = sc.nextFloat();

                    float media = (P_nota + S_nota + T_nota) / 3;

                    System.out.println("Sua media e de : " + media);
                    if (media >= 7) {
                        System.out.println("Voce esta APROVADO !!! ");

                    } else if (media < 7 && media > 4) {
                        System.out.println("Voce esta na FINAL!!");

                    } else if (media < 4) {
                        System.out.println("voce esta REPROVADO!!");

                    }
                    break;
                case 3:

                    calculadora c = new calculadora();

                    System.out.println("Informe o Pirmeiro Numero: ");
                    c.n1 = sc.nextInt();
                    System.out.println("Informe o segundo Numero: ");
                    c.n2 = sc.nextInt();
                    System.out.println("Qual operacao dejesa fazer ? : ");
                    System.out.println("SOMA, Digite : 1");
                    System.out.println("SUBTRACAO, Digite : 2");
                    System.out.println("MULTIPLICACAO, Digite 3");
                    System.out.println("DIVISAO, Digite 4");
                    int op = sc.nextInt();

                    switch (op) {
                        case 1:
                            System.out.println("O resultado da Soma e : " + c.soma());

                            break;
                        case 2:
                            System.out.println("Oresultado da Subtracao e : " + c.subtrair());

                            break;
                        case 3:
                            System.out.println(" O resultado da Multiplicacao e : " + c.mult());

                            break;
                        case 4:
                            System.out.println("O resultado da Divicao e : " + c.div());

                            break;
                        default:
                            System.out.println("Opcao invalida! favor digite 1, 2, 3 ou 0 .");
                    }
                default:
                    System.out.println("Opcao invalida!");

            }
        } while (Questoes != 0);
           sc.close();
    }
}