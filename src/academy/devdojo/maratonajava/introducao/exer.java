package academy.devdojo.maratonajava.introducao;

import java.util.Scanner;

public class exer {
    public static void main (String[] args) {

            Scanner sc = new Scanner(System.in);  // Cria o leitor

            double pi = 3.14159;  // Aqui a gente guarda o valor do π

            System.out.print("Digite o valor do raio: ");  // Pede o raio pro usuário
            double raio = sc.nextDouble();  // Guarda o número que o usuário digitar

            double area = pi * raio * raio;  // Faz a conta: área = π * raio * raio

            System.out.printf("A área do círculo é: %.4f\n", area);  // Mostra o resultado com 4 números depois da vírgula

            sc.close();  // Fecha o leitor
        }
    }
