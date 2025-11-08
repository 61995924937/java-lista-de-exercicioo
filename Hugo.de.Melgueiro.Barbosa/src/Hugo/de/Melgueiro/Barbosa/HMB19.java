package Hugo.de.Melgueiro.Barbosa;

import java.util.Scanner;

public class HMB19 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB19 - Verificar se um número é primo           *");
		System.out.println("************************************************************");
		System.out.println();

        Scanner captura = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num1 = captura.nextInt();
        int div = 0;

        for(int i = 1; i <= num1; i++){
            if(num1 % i == 0){
                div++;
}
}

        if(div == 2){
            System.out.println("O número é primo.");
        } else {
            System.out.println("O número não é primo.");
}
}
}