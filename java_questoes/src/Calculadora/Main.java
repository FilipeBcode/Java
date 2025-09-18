package Calculadora;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {


        calculadora c = new calculadora();
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o Pirmeiro Numero: ");
        c.n1 = sc.nextInt();
        System.out.println("Informe o segundo Numero: ");
        c.n2 = sc.nextInt();

        System.out.println("total soma : " + c.soma());
        System.out.println("Total subtracao : " + c.subtrair());
        System.out.println("Total multiplicacao : " + c.mult());
        System.out.println("Total divicao : " + c.div());

    }
}
