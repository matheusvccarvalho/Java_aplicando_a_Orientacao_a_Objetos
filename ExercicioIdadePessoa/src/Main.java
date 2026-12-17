//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    PeopleData people = new PeopleData();

    people.setNome("Matheus Carvalho");
    people.setIdade(20);

    people.exibirDados();
    people.verificarIdade();

    }
}