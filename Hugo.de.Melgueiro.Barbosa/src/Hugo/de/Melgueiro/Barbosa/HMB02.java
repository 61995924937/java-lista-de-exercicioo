package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB02 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB02 - Par ou ímpar                             *");
		System.out.println("************************************************************");
		System.out.println();
		
		Scanner captura = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num1 = captura.nextInt();

        if (num1 % 2 == 0) {
            System.out.println("Par");
        } else {
            System.out.println("Ímpar");
        }

    }
}