
import java.util.Random;

public class MeuPrimeiroPrograma {
    // Visibilidade das varaiveis
    // variavel que pode ser acessada de qualquer lugar
    public static int teste;

    // variavel do tipo padrao, elas podem ser acessadas dentro do escopo local, em outra pasta ele nao sera achado
    static String stringue;

    // variavel do tipo privada, so a classe atual pode acessar essa variavel)
    private static String x;

    // vai ser explicado '-'
    protected static int y;

    public static void main(String[] args) {
        System.out.println("ola mundo");
        var login = "teste";
        System.out.println(login);
        teste(1, 2);
        // parte do codigo da aula 10 = aplicativo pra gerar numeros da mega sena
        Random generate = new Random();
        
        var i = 0;
        while(i < 6 ){
            int nextNumb = generate.nextInt(60);
            System.out.println(nextNumb);
            i++;
        }
        // exemplo de FOR
        // System.out.println("*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*-*");
        // for(int a = 0; a < 6; a++){
        //     int nextNumb = generate.nextInt(60);
        //     System.out.println(nextNumb);
        //     i++;
        // }

        // exemplo de uso de fixador de valor de variavel (uma 'tupla')
        // final int valor = 3.14159
    }
    // criação de uma funçao 
    static void teste(int x, int y){
        // System.out.println(x - y);
        // System.out.println(x + y);
        // System.out.println(x / y);
        // System.out.println(x * y);
    }
}
