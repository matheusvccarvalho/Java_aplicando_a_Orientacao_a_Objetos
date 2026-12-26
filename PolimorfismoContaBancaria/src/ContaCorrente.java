public class ContaCorrente extends ContaBancaria{
    private double tarifaMensal = 29;

    public void cobrarTarifaMensal(){
        debitar(tarifaMensal);
        System.out.println("O saldo cobrando uma tarifa de " +tarifaMensal + " reais " +" é de " +getSaldo());

}


    }





