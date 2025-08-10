
public class aula36Static {
    // a partir do momento que voce declara uma variavel como static, ela pertence a classe inteira, ela deixa de pertencer somente a instancia do objeto
    public static void main(String[] args) {
        User nome1 = new User("alex", "da silva");
        User nome2 = new User("alex", "da silva");

        nome1.setCount(1);
        nome1.setCount(1);
        nome1.setCount(1);

        nome2.setCount(2);
        nome2.setCount(2);
        nome2.setCount(2);

        // o 'esperado' seria o valor printado ser nome1 = 3 e nome2 = 6, mas por ser uma variavel static, 
        // o resultado sera 9, a soma de tudo, ou seja, é tratado como uma unica variavel dentro da classe,
        // mesmo tendo sido 'declarado' duas vezes
        System.out.println("nome1 = " + nome1.getCount());
        System.out.println("nome2 = " + nome2.getCount());
    }
}
