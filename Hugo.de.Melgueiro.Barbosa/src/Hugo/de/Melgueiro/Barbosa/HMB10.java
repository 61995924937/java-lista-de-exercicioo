package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB10 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB10 - Ano bissexto                             *");
		System.out.println("************************************************************");
		System.out.println();
		
        Scanner captura = new Scanner(System.in);
        
        System.out.print("Digite o ano: ");      
        int num1 = captura.nextInt();       
        if  ((num1%4==0 && num1%100!=0) || num1%400==0) 
        	System.out.println("Bissexto");
        else 
        	System.out.println("Nao bissexto");
        
    }
}
