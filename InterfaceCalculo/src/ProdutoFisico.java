public class ProdutoFisico implements Calculavel{
    private double preco;

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public double getCalcularPrecoFinal() {
        return preco - (preco*0.10);
    }
}
