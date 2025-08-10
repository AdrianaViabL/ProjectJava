
import java.util.Scanner;

public class aula20 {
    public static void main(String[] args) {
        String password = "1234";
        System.out.println("Digite a sua senha: ");
        Scanner scanner = new Scanner(System.in);
        String pass = scanner.nextLine();
        // fazer a comparação com == nesse caso, retornara false, pq o == compara endereço de armazenamento em memória, nao o conteudo dos objetos O.o
        System.out.println(password.equals(pass));
    }
}
