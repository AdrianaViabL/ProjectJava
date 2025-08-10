public class App {
    public static void main(String[] args) throws Exception {
        // usando uma classe criada (conteudo da aula 21)
        User userA = new User();
        new User("teste", "da silva");
        // userA.firstName = "teste"; // conteudo da aula 21
        // userA.lastName = "ultimo";

        // conteudo da aula 23
        userA.setFirstName("teste");
        userA.setLastName("logado");
        System.out.println(userA.getFirstName() + ' ' + userA.getLastName());
        userA.JuntaNome();
    }
}
