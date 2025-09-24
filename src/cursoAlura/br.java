package cursoAlura;

import java.util.Scanner;


public class br {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        String Dia;

        switch (x) {
            case 1:
             Dia = "DOMINGO";
             break;

            case 2:
                Dia = "Segunda";
                break;

            case 3:
                Dia = "terça";
                break;

            case 4:
                Dia = "quarta";
                break;

            case 5:
                Dia = "quinta";
                break;

            case 6:
                Dia = "sexta";
                break;

            case 7:
                Dia = "sabado";
                break;

            default:
                Dia = "valor indefinido";
                break;

        }
        System.out.println("dia da semana" + Dia);
        sc.close();



    }
}
