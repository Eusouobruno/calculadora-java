package academy.devdojo.maratonajava.introducao;

import java.util.Scanner;

public class dif {
    public static void main (String[] args){
        Scanner ler = new Scanner(System.in);
        int a, b, c, d, dif;



        System.out.printf("informe o primeiro valor");
        a = ler.nextInt();// entrada de dados (lendo um valor inteiro)

        System.out.printf("informe o primeiro valor");
        b = ler.nextInt();// entrada de dados (lendo um valor inteiro)

        System.out.printf("informe o primeiro valor");
        c = ler.nextInt();// entrada de dados (lendo um valor inteiro)

        System.out.printf("informe o primeiro valor");
        d = ler.nextInt();// entrada de dados (lendo um valor inteiro)

        dif = a * b - c * d;

        System.out.printf("DIFERENCA" +dif);





    }
}
