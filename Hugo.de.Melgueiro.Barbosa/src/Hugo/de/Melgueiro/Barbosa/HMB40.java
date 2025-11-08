package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB40 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB40 - Ler números e mostrar o maior            *");
		System.out.println("************************************************************");
		System.out.println();

        Scanner captura = new Scanner(System.in);

        int num1, maior = 0;
        do {
            System.out.print("Digite um número (negativo para sair): ");
            num1 = captura.nextInt();
            if(num1 > maior && num1 >= 0){
                maior = num1;
            }
        } while(num1 >= 0);

        System.out.println("Maior número digitado: " + maior);
}
}