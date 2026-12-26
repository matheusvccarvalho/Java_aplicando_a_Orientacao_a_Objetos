public class ContaBancaria {
    private double saldo;

    public double getSaldo(){
        return saldo;
    }

    public void depositar(double valor){
        saldo +=valor;
        System.out.println("Deposito de " +valor + " realaizado! " +" Saldo atual de " +getSaldo() + " reais.");
    }

    public void debitar(double valor){

        if(valor<=0){
            System.out.println("Valor deve ser maior que zero!");
        }
        else if (valor>saldo){
            System.out.println("Não é possivel deibitar um valor maior que o que tem na conta, oreia!");
        }
        else{
            saldo -=valor;
            System.out.println("Saque de " +valor + " reais" +" realizado! " +" Saldo atual de " +getSaldo() +" reais.");
        }

    }

}