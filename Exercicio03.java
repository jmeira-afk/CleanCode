package CodigoLimpo;

import java.util.Scanner;

public class Exercicio03 {

    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        int a[] = new int [2];
        int b[] = new int [2];
        int c[] = new int [4];
        
        for (int i = 0; i < 2; i++) {
            System.out.print("Informe o " + 1  + "º valor do vetor a : ");
            a[i] = ler.nextInt();
            c[i] = a[i];
            
            System.out.print("Informe o "  + 1 + "º valor do vetor b: ");
            b[i] = ler.nextInt();
            c[i + 2] = b[i];
        }

        for (int i = 0; i < 4; i++) {
        	System.out.println("Posição " + i + ": " + c[i]);
        
        }

        ler.close();
    }
}