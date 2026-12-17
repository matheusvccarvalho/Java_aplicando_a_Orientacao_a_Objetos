public class DataBank {

    private int numeroConta;
    private double saldoConta;
    public String titularConta;

    public int getNumeroConta(){
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta){
        this.numeroConta =numeroConta;
    }

    public double getSaldoConta(){
        return saldoConta;
    }

    public void setSaldoConta(double saldoConta){
        this.saldoConta = saldoConta;
    }

    void exibirDadosBancarios(){
        System.out.println("Titular da conta é o: " +titularConta);
        System.out.println("Número da conta é: " +numeroConta);
        System.out.println("O saldo da sua conta é de: " +saldoConta);
    }

}
