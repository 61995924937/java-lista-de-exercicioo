package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB08 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB08 - Login simples                            *");
		System.out.println("************************************************************");
		System.out.println();

        Scanner captura = new Scanner(System.in);
        
        System.out.print("Digite o usuario: ");
        String usuario = captura.nextLine();
        
        System.out.print("Digite a senha: ");
        String senha = captura.nextLine();
        
        if  (usuario.equals("hugo") && senha.equals("25378"))
        	System.out.println("Acesso permitido");
        else 
        	System.out.println("Login invalido");
        
    }
}