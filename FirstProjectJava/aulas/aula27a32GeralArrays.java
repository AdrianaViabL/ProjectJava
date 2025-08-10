
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class aula27a32GeralArrays {
    public static void main(String[] args) {
        // sequencia de fibonacci
        Scanner input = new Scanner(System.in);
        int f1 = 0;
        int f2 = 1;
        int limit = input.nextInt();
        while (f2 < limit) {
            int fn = f1 + f2;
            if (fn > limit)
                break;
            System.out.println(fn);
            f1 = f2;
            f2 = fn;
        }

        // mexendo com ordenação (aula 28)
        int[] numbers = new int[]{20, 0, 2,50, 100, 1, 2, 8, 4};
        Arrays.sort(numbers);
        System.out.println(numbers);
        System.out.println(Arrays.toString(numbers)); // ordenando a lista numerica

        // comparando arrays  - aula 29
        int[] numbersA = new int[]{1,2, 2,};
        int[] numbersB = new int[]{1,2, 2,};

        System.out.println(numbersA == numbersB); // compara a referencia, o endereço de memoria
        System.out.println(numbersA.equals(numbersB));  // compara a referencia, o endereço de memoria
        System.out.println(numbersA + " " + numbersB); //imprimindo a referencia das variaveis (seus endereços em memoria)
        System.out.println(Arrays.equals(numbersA, numbersB)); // comparando o conteudo das variaveis

        // aula 30 preenchendo arrays
        String[] names = new String[10];
        names[0] = "20";
        System.out.println(Arrays.toString(names));
        Arrays.fill(names, "qualquer coisa"); // com o fill é possivel preencher com dados genericos, os dados vao ocupar todos os espaços dentro do array
        System.out.println(Arrays.toString(names));


        // aula 31 métodos de arrays
        List<String> names1 = new ArrayList<>();
        // adicionando dados em um array
        names1.add("nome1");
        names1.add("nome2");
        names1.add("nome3");
        names1.add("abacaxi");
        //buscando um elemento pelo indice
        for(int i = 0; i < names1.size();i ++){
            System.out.println(names1.get(i));
        }
        //buscando valores dentro de um array
        int index = names1.indexOf("abacaxi");
        System.out.println(index);
        // OU
        System.out.println(names1.indexOf("nome2"));

        System.out.println("verifica se o array esta vazio = " + names1.isEmpty()); // verifica se a lista esta vazia
        // verifica valores dentro de um array ou o tamanho da lista
        System.out.println("tem o texto 'nome3'? " + names1.contains("nome3"));
        System.out.println("tem o texto 'nome30'? " + names1.contains("nome30"));
        System.out.println("qual o tamanho desse array? " + names1.size());
        // limpando um array
        // System.out.println(names1.clear());  // ele nao retorna nada, entao isso dará erro
        names1.clear();
        System.out.println("verifica se o array esta vazio = " + names1.isEmpty()); // verifica se a lista esta vazia
        System.out.println("======================================================");

        // ordenando ARRAYS aula 32
        List<String> names32 = new ArrayList<>();
        names32.add("nome 1");
        names32.add("nome 5");
        names32.add("nome 7");
        names32.add("nome 3");
        names32.add("nome 2");
        //ele ordena o que existe dentro do array
        Collections.sort(names32);
        // uma forma diferente de fazer um for, usando o formato e iterando com a lista criada anteriormente
        for(String name : names32){
            System.out.println(name);
        }
    }
}
