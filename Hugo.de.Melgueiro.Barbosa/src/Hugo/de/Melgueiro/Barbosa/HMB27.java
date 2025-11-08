package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB27 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB27 - Quantidade de números ímpares digitados  *");
		System.out.println("************************************************************");
		System.out.println();

	 Scanner captura = new Scanner(System.in);
     
     int i = 1, impar = 0, num1;
     
     while(i <= 5){
         System.out.print("Digite o " + i + "º número: ");
         num1 = captura.nextInt();
         if(num1 % 2 != 0){
             impar++;
         }
         i++;
     }
     System.out.println("Quantidade de ímpares: " + impar);
}
}