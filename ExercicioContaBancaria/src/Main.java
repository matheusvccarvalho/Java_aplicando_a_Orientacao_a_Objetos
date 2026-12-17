//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    DataBank data = new DataBank();

    data.titularConta = "Matheus Carvalho";
    data.setNumeroConta(12345678);
    data.setSaldoConta(450.90);

    data.exibirDadosBancarios();


    }
}