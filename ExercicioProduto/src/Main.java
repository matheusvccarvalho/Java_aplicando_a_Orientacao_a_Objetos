//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    ProductData produto = new ProductData();

    produto.setNome("Iphone 17 pro max");
    produto.setPreco(4500);

    produto.exbirInformacoes();
    produto.calcularDesconto();

    }
}