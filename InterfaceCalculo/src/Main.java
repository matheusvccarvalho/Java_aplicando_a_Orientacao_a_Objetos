//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    Livro pequenoPrincipe = new Livro();
    pequenoPrincipe.setPreco(79.90);

    String mensagemLivro = String.format("O valor original do Livro Pequeno Principe é de %.2f reais, com o desconto de 10%% se torna %.2f reais. ", pequenoPrincipe.getPreco(), pequenoPrincipe.getCalcularPrecoFinal());
    System.out.println(mensagemLivro);

    ProdutoFisico iphone = new ProdutoFisico();
    iphone.setPreco(3990.90);

    String mensagemProduto = String.format("O valor original do iphone é de %.2f reais, com um desconto de 15%% se torna %.2f reais.", iphone.getPreco(),iphone.getCalcularPrecoFinal());
    System.out.println(mensagemProduto);


    }
}