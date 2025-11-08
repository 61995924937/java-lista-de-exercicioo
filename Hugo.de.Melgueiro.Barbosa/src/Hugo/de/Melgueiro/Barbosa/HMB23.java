package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB23 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB23 - Senha correta                            *");
		System.out.println("************************************************************");
		System.out.println();

    Scanner captura = new Scanner(System.in);
    
    int senha = 25378, tentativa = 0;
    while(tentativa != senha){
        System.out.print("Digite a senha: ");
        tentativa = captura.nextInt();
}
    System.out.println("Acesso liberado!");

}
}