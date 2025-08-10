
import java.util.ArrayList;
import java.util.List;

// atividade precisa ser AJUSTADAAAAAAAAAAAAAAAAAAAAAA
public class aula25arrays {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>(); //cria uma lista com tamanho dinamico <> esse simbolo da a referencia de algo que é dinamico
        for (int i = 0; i < 10; i++) {
            User actual = new User("teste" + i, "da silva");
            users.add(actual);
        }
    }
}
