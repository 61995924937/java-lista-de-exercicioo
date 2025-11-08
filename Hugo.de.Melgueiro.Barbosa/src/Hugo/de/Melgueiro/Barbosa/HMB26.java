package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB26 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB26 - Número primo com while                   *");
		System.out.println("************************************************************");
		System.out.println();
		
    Scanner captura = new Scanner(System.in);
    
    System.out.print("Digite um número: ");
    int num1 = captura.nextInt();
    
    int i = 1, divisao = 0;

    while(i <= num1){
        if(num1 % i == 0){
            divisao++;
        }
        i++;
    }

    if(divisao == 2){
        System.out.println("O número é primo.");
    } else {
        System.out.println("O número não é primo.");
}
}
}