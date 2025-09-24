package academy.devdojo.maratonajava.introducao;

public class aula04Operadores  {
    public static void main (String[] args) {
        int number01= 10;
        int number02= 20;
        int resultado= number02+number01;
        System.out.println(resultado);




        //%
        int resto = 21 % 7;
        System.out.println(resto);


        //< > <= >=  == !=
        boolean isDezMaiorQueVinte = 10 > 20;
        boolean isDezMenorQueVinte = 10 < 20;
        boolean isDezIgualVinte = 10 == 20;
        boolean isDezIgualDez = 20 == 20;
        boolean isDezDiferenteDez = 10 != 10;
        System.out.println("isDezMaiorQueVinte "+isDezMaiorQueVinte);
        System.out.println("isDezMenorQueVinte "+isDezMenorQueVinte);
        System.out.println("isDezIgualVinte "+isDezIgualVinte);
        System.out.println("isDezIgualDez "+isDezIgualDez);
        System.out.println("isDezDiferenteDez"+isDezDiferenteDez);


        // and                 || ou

        int idade = 35;
        float salario = 3500F;
        boolean isDentroDaLeiMaiorQueTrinta = idade < 30 && salario >= 4612;
        boolean isDentroDaLeiMenorQueTrinta = idade < 30 && salario >= 3381;
        System.out.println("isDentroDaLeiMaiorQueTrinta" + isDentroDaLeiMaiorQueTrinta);
        System.out.println("isDentroDaLeiMenorQueTrinta" + isDentroDaLeiMenorQueTrinta);




        double valorTotalContaCorrente = 200;
        double ValorTotalContaPoupança = 10000;
        float ValorReal= 5000;

        boolean isPlayCincoCompravel = valorTotalContaCorrente > ValorReal || ValorTotalContaPoupança > ValorReal;
        System.out.println("isPlayCincoCompravel"+ isPlayCincoCompravel);






    }
}
