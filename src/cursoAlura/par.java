package cursoAlura;

import java.util.Scanner;

public class par {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        int x ;

        System.out.println("informe o numero");
        x = sc.nextInt();;// entrada de dados (lendo um valor inteiro)

        if (x %2 ==0)
            System.out.println("é par ");
         else {
            System.out.println("é impar");
        }

    }
}

