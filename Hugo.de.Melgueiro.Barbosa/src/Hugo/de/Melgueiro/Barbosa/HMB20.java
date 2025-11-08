package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB20 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB20 - Números de Fibonacci (n termos)          *");
		System.out.println("************************************************************");
		System.out.println();

		Scanner captura = new Scanner(System.in);
        System.out.print("Digite o número de termos: ");
        int num1 = captura.nextInt();
        int s1 = 0, s2 = 1, s3;

        System.out.print("Sequência: ");
        for(int i = 1; i <= num1; i++){
            System.out.print(s1 + " ");
            s3 = s1 + s2;
            s1 = s2;
            s2 = s3;
}
}
}