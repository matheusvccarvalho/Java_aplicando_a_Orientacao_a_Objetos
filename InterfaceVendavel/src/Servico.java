public class Servico implements Vendavel{
    private double preco;
    private int quantidade;

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public void getCalcularPrecoFinal() {

        if(quantidade <=3){
            preco = preco - (preco * 15);
            System.out.println("Fazendo " +quantidade + " dias de servico o valor será de " +preco + " reais");

        } else {
            preco = preco - (preco * 0.20);
            System.out.println("Fazendo " +quantidade +" dias de servico o valor será de " +preco + " reais");
        }

    }}


