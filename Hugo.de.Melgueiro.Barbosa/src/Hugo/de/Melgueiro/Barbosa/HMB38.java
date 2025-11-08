package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB38 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB38 - Confirmar saída com 's'                  *");
		System.out.println("************************************************************");
		System.out.println();

	Scanner captura = new Scanner(System.in);

    char resp;
    do {
        System.out.print("Deseja sair? (s/n): ");
        resp = captura.next().toLowerCase().charAt(0);
    } while(resp != 's');

    System.out.println("Programa encerrado.");
}
}