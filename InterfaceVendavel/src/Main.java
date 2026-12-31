//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    Produto computador = new Produto();
    computador.setPreco(2990.90);
    computador.setQuantidade(10);
    computador.getCalcularPrecoFinal();

    Servico servico = new Servico();
    servico.setPreco(3000);
    servico.setQuantidade(15);
    servico.getCalcularPrecoFinal();


    }
}