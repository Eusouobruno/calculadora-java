package cursoAlura;

import java.util.Scanner;

public class calculadora {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a;
        int b;
        String operador;
        double resultado;


        System.out.println("informe o primeiro numero");
        a = sc.nextInt();// entrada de dados (lendo um valor inteiro)

        System.out.println("informe o segundo numero");
        b = sc.nextInt();

        System.out.println("informe a operação (+, -, *,/): ");
        operador = sc.next();

        if (operador.equals("+")) {
            resultado = a + b;
            System.out.println("Resultado: " + resultado);

        } else if (operador.equals("-")) {
            resultado = a - b;
            System.out.println("Resultado: " + resultado);

        } else if (operador.equals("*")) {
            resultado = a * b;
            System.out.println("Resultado: " + resultado);

        }
        else if (operador.equals("/")) {
            if (b != 0) {
                resultado = (double) a / b; // conversão pra double, senão fica divisão inteira
                System.out.println("Resultado: " + resultado);
            } else {
                System.out.println("Erro: divisão por zero!");
            }
        }
        else {
            System.out.println("Operador inválido!");
        }


    }


}