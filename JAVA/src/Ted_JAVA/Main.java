package Ted_JAVA;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Funcionario funcionario = new Funcionario();

        System.out.print("Informe a matrícula do funcionário: ");
        funcionario.setMatricula(sc.nextInt());
        sc.nextLine(); // limpar o buffer

        System.out.print("Informe o nome do funcionário: ");
        funcionario.setNome(sc.nextLine());

        System.out.print("Informe o salário bruto: ");
        funcionario.setSalarioBruto(sc.nextDouble());

        // Exibir contracheque
        funcionario.exibirContracheque();

        sc.close();
    }
}




