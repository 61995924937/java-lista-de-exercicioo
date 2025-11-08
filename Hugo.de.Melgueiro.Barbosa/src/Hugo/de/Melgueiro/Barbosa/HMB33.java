package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB33 {

	public static void main(String[] args) {
	System.out.println("************************************************************");
	System.out.println("* Aluno: Daniel Gino Martins Junior - RA: 0023662          *");
	System.out.println("* Classe: DGMJ33 - Menu com opção de sair                  *");
	System.out.println("************************************************************");
	System.out.println();

	Scanner captura = new Scanner(System.in);

    int opcao;
    
    do {
        System.out.println("1 - Mensagem");
        System.out.println("2 - Sair");
        System.out.print("Escolha: ");
        opcao = captura.nextInt();

        if(opcao == 1){
            System.out.println("Você escolheu a mensagem!");
        }
    } while(opcao != 2);

    System.out.println("Programa encerrado.");
}
}