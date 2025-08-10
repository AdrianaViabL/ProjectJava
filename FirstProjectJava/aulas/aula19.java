public class aula19 {
    // lidando com strings - aula 19
    public static void main(String[] args){
        String x = "   Ola mundo, esse é o novo ola mundo  ";
        System.out.println(x.length()); // vendo quantos caracteres existem nessa string
        System.out.println(x + " valor concatenado"); // concatenando texto com a string existente
        System.out.println(x.contains("novo")); // valida se a string existe dentro da variavel
        System.out.println(x.indexOf("mundo"));  // ele procura e mostra o inicio de um caractere que esta sendo buscado
        System.out.println(x.lastIndexOf("mundo")); // mostra a localizaçao do ultimo item procurado na string
        System.out.println(x.toUpperCase()); // vai deixar todas as letras maiusculas
        System.out.println(x.toLowerCase()); // vai deixar todas as letras minusculas
        System.out.println(x.trim()); // remove espaços extras a esquerda e a direita
        System.out.println(x.substring(14)); // mostra a string a partir da posição indicada
        System.out.println(x.equals("ola")); // valida se a string é igual ao que esta sendo comparado dentro do equal()
    }
}
