package academy.devdojo.maratonajava.introducao;

import java.util.Scanner;

public class salario {
    public static void main (String[] args){
        Scanner ler = new Scanner(System.in);

        int numero, horas;
        double valorHora, salario;

        System.out.printf("informe o número do funcionario");
        numero = ler.nextInt();// entrada de dados (lendo um valor inteiro)

        System.out.printf("Informe o número de horas trabalhadas");
        horas = ler.nextInt();// entrada de dados (lendo um valor inteiro)

        System.out.printf("Informe o valor recebido por hora");
        valorHora = ler.nextDouble();

        salario = valorHora * horas;


        System.out.println("NUMBER = " + numero);
        System.out.printf("SALARY = U$ %.2f%n", salario);


    }
}
