package cursoAlura;

import java.util.Scanner;

public class Multi {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int A ;
        int B ;

        System.out.println("informe o numero");
        A = sc.nextInt();;// entrada de dados (lendo um valor inteiro)

        System.out.println("informe o numero");
        B = sc.nextInt();;// entrada de dados (lendo um valor inteiro)


        if (A % B == 0 || B % A == 0) {
            System.out.println("Sao multiplos");
        }
        else {
            System.out.println("Nao sao Multiplos");
        }


    }
}

