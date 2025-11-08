package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB39 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB39 - Validar número entre 1 e 5               *");
		System.out.println("************************************************************");
		System.out.println();
		
		Scanner captura = new Scanner(System.in);

	    int num1;
	    do {
	        System.out.print("Digite um número entre 1 e 5: ");
	        num1 = captura.nextInt();
	    } while(num1 < 1 || num1 > 5);

	    System.out.println("Número aceito: " + num1);
	}
	}