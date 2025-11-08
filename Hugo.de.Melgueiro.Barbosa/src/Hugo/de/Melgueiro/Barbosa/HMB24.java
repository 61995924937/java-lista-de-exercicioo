package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB24 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB24 - Verificar se um número é positivo         *");
		System.out.println("************************************************************");
		System.out.println();

    Scanner captura = new Scanner(System.in);
    
    int num1;
    
    do {
        System.out.print("Digite um número positivo: ");
        num1 = captura.nextInt();
        
    } while(num1 <= 0);

    System.out.println("Número aceito: " + num1);
}
}