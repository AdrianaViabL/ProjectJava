
import java.util.Scanner;

public class Calculate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma opção para calcular:");
        System.out.println("somar - minus - multi - divi");
        String value = scanner.nextLine();
        System.out.println("digite o primeiro valor a ser calculo:");
        int x = Integer.parseInt(scanner.nextLine());
        System.out.println("digite o segundo valor a ser calculo:");
        int y = Integer.parseInt(scanner.nextLine());
        System.out.println("esse foi o valor calculado");
        
        if (value.equals("somar")){
            sum(x, y);
        }else if (value.equals("minus")){
            minus(x, y);
        } else if (value.equals("multi")){
            multi(x, y);
        } else if (value.equals("divi")){
            div(x, y);
        } else {
            System.out.println("instrução inválida");
        }
    }
    
    static void sum(int x, int y){
        System.out.println(x + y);
    }
    static void minus(int x, int y){
        System.out.println(x - y);
    }
    
    static void multi(int x, int y){
        System.out.println(x * y);
    }
    static void div(int x, int y){
        System.out.println(x / y);
    }
}
