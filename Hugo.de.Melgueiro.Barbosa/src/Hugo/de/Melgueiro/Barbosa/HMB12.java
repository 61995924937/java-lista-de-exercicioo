package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB12 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB12 - Tabuada de um número                     *");
		System.out.println("************************************************************");
		System.out.println();


        Scanner captura = new Scanner(System.in);
        
        System.out.print("Digite um numero para tabuada: ");
        
        int tabuada = captura.nextInt();
        
        for(int i=1;i<=10;i++) 
        System.out.println(tabuada+" x "+i+" = "+(tabuada*i));
	}
}
