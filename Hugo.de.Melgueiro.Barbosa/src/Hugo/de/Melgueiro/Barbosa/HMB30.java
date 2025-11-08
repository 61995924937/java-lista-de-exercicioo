package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB30 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB30 - Menu até escolher sair                   *");
		System.out.println("************************************************************");
		System.out.println();

    Scanner captura = new Scanner(System.in);

    int opcao = 0;
    while(opcao != 2){
        System.out.println("1 - Mensagem");
        
        System.out.println("2 - Sair");
        
        System.out.print("Escolha: ");
        opcao = captura.nextInt();

        if(opcao == 1){
            System.out.println("Você escolheu a mensagem!");
        }
    }
       System.out.println("Encerrando...");
}
}