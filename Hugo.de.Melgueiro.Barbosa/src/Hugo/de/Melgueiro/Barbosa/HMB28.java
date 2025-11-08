package Hugo.de.Melgueiro.Barbosa;

public class HMB28 {

	public static void main(String[] args) {
		System.out.println("************************************************************");
		System.out.println("* Aluno: Hugo de Melgueiro Barbosa - RA: 0025378           *");
		System.out.println("* Classe: HMB28 - Soma dos pares entre 1 e 100             *");
		System.out.println("************************************************************");
		System.out.println();

	 int i = 1, soma = 0;
     
     while(i <= 100){
         if(i % 2 == 0){
             soma += i;
         }
         i++;
     }
     System.out.println("Soma dos pares = " + soma);
 }
}