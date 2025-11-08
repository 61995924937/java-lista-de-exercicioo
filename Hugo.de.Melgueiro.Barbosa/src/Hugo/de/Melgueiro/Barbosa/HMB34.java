package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB34 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB34 - Pedir senha até acertar                  *");
		System.out.println("************************************************************");
		System.out.println();

	 Scanner captura = new Scanner(System.in);

     int senha = 25378, dig;
     do {
         System.out.print("Digite a senha: ");
         dig = captura.nextInt();
     } while(dig != senha);

     System.out.println("Acesso liberado!");
}
}