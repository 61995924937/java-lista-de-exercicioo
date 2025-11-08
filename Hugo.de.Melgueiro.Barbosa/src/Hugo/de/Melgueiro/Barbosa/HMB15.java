package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB15 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB15 - Fatorial de um número                    *");
		System.out.println("************************************************************");
		System.out.println();

		Scanner captura = new Scanner(System.in);
        
        System.out.print("Digite um numero: ");
        
        int num1 = captura.nextInt(), fator = 1;
        
        for(int i=1;i<=num1;i++) fator*=i;
        System.out.println(fator);	        
    }
}