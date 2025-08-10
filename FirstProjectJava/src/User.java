
public class User {
    // atividade da aula 21 (as variaveis foram declaradas como public nessa aula)
    //o que uma classe deve ter = membros - propriedades e metodos (comportamentos)
    // membros (propriedades)
    private String firstName;
    private String lastName;

    public User(){
        
    }
    // estrutura do construtor (aula 25) - voce pode ter varios construtores dentro de uma classe, mas eles DEVEM ter propriedades distintas
    // dessa forma o User pode ser usado diretamente na inicialização, ao armazenar os dados na criação do objeto
    public User(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // comportamento  (metodo) - nao retorna nada
    public void JuntaNome(){
        System.out.println(firstName + " " + lastName); 
    }

    // retorna uma string
    public String JuntaNome2(){
        return firstName + " " + lastName;
    }

    // metodo da aula 23 - getters e setters
    // SETTER
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    // GETTER
    public String getFirstName(){
        return firstName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }
    public String getLastName(){
        return lastName;
    }

    // aula sobre o parametro STATIC  - aula 36

    private static int count;
    public void setCount(int count){
        this.count = this.count + count;
    }

    public int getCount(){
        return this.count;
    }
}
