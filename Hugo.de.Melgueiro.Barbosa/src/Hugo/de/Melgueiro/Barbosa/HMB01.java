package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB01 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB01 - Número positivo ou negativo              *");
		System.out.println("************************************************************");
		System.out.println();		
		
		Scanner captura = new Scanner(System.in); 

        System.out.print("Digite um número: ");
        int num1 = captura.nextInt();

        if (num1 > 0) {
            System.out.println("Número positivo");
        } else if (num1 < 0) {
            System.out.println("Número negativo");
        } else {
            System.out.println("Zero");
        }
    }
}