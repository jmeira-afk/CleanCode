package CodigoLimpo;

import java.util.Scanner;

public class Exercicio01 {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner (System. in) ;
		System. out.print ("Informe um valor: ");

		double a;
		

	a = ler.nextDouble ();

	if (a % 5 == 0)
	System. out.println ("O número " + a + " é multiplo de 5") ;
	if (a % 5 != 0)
	System. out.println ("O número " + a + " não é multiplo de 5");
	ler.close ();

	}

	}


