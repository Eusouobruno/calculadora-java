package academy.devdojo.maratonajava.introducao;

import java.util.Scanner;


public class cadastro {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        //String name = "a";
        int age;

        System.out.println("informe a idade do cliente");
        age = sc.nextInt();;// entrada de dados (lendo um valor inteiro)

        if (age < 18) System.out.println("não pode entrar ");
        else {
            System.out.println("pode entrar");
        }


        ///System.out.println("olá "  + name +  " \n idade " + age);


        sc.close();


        //a = ler.nextInt();// entrada de dados (lendo um valor inteiro)

    }}
