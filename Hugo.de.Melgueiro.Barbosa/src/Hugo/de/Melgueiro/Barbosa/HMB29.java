package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB29 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB29 - Contar dígitos de um número              *");
		System.out.println("************************************************************");
		System.out.println();

    Scanner captura = new Scanner(System.in);

    System.out.print("Digite um número positivo: ");
    int num1 = captura.nextInt();
    int digitos = 0;

    while(num1 > 0){
        num1 /= 10;
        digitos++;
    }

    System.out.println("Quantidade de dígitos: " + digitos);

}
}