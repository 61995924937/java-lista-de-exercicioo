package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB25 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB25 - Tabuada com while                        *");
		System.out.println("************************************************************");
		System.out.println();

        Scanner captura = new Scanner(System.in);
        System.out.print("Digite um número: ");
        
        int num1 = captura.nextInt();
        
        int i = 1;

        while(i <= 10){
            System.out.println(num1 + " x " + i + " = " + (num1 * i));
            i++;
}

}
}