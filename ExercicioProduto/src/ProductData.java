public class ProductData {

    private String nome;
    private double preco;
    private double novoPreco;

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome=nome;
    }

    public double getPreco(){
        return preco;
    }

    public void setPreco(double preco){
        this.preco=preco;
    }

    public void exbirInformacoes(){
        System.out.println("O produto é o: " +nome);
        System.out.println("O preço é: " +preco);
    }

    public void calcularDesconto(){
        novoPreco = preco - (preco*0.10);
        System.out.println("O novo preco é " +novoPreco);
    }


}
