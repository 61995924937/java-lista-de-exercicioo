package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB04 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB04 - Pode votar?                              *");
		System.out.println("************************************************************");
		System.out.println();

		
        Scanner captura = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = captura.nextInt();

        if (idade >= 16) {
            System.out.println("Pode votar");
        } else {
            System.out.println("Não pode votar");
}
}
}	