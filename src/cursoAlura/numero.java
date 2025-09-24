package cursoAlura;

import java.util.Scanner;

public class numero {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        int x ;

        System.out.println("informe o numero");
        x = sc.nextInt();;// entrada de dados (lendo um valor inteiro)

        if (x < 10) System.out.println("é negtivo ");
        else {
            System.out.println("nao negativo");
        }

    }
    }

