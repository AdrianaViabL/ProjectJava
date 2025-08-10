public class aula33SobrecargaMetodo {
// lidando com sobrecarga de metodos, é quando voce tem um metodo declarado e usa ele novamente com novos parametros

    private String firstName;
    private String lastName;
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public String getFirstName(){
        return this.firstName;
    }

    public String getLastName(){
        return this.lastName;
    }
    public String output(){
        return firstName.toUpperCase() +  " " + lastName.toUpperCase();
    }
    //realizando a sobrecarga de metodo
    public String output(boolean showLastName){
        if(showLastName){
            return output();
        }
        return firstName.toUpperCase();
    }
}
// usando a classe aula33SobrecargaMetodo dentro do proprio arquivo aula33SobrecargaMetodo
class Main {
    public static void main(String[] args) {
         aula33SobrecargaMetodo pessoa = new aula33SobrecargaMetodo();
         pessoa.setFirstName("testeeeee");
         pessoa.setLastName("da silva");
         System.out.println(pessoa.output());
         // usando o metodo com sobrecarga
         System.out.println(pessoa.output(false));
    }
}