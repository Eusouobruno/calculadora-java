
package academy.devdojo.maratonajava.introducao;

import java.util.Scanner;

public class calculadora {

    public static void main (String[] args) {
        Scanner ler = new Scanner(System.in);
        int a, b;

        System.out.printf("informe o primeiro valor");
        a = ler.nextInt();// entrada de dados (lendo um valor inteiro)

        System.out.printf("informe o segundo valor");
        b = ler.nextInt();// entrada de dados (lendo um valor inteiro)


        //o sinal de porcentagem significa o numero inteiro o D é como se fosse o numero a,b a barra é quebra de linhda
        System.out.printf("%d + %d = %3d\n", a, b, (a + b));


    }
}
