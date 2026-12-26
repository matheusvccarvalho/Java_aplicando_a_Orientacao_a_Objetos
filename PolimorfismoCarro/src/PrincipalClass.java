//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class PrincipalClass {
    public static void main(String[] args) {

     Carro carro = new Carro();

     carro.setModelo("Ferrari");
     carro.setFipeAno1(45000);
     carro.setFipeAno2(50000);
     carro.setFipeAno3(55000);

     carro.exibirDados();
     carro.calcularMaiorPreco();
     carro.calcularMenorPreco();

     ModeloCarro modelo = new ModeloCarro();
     modelo.setAnoVeiculo(1980);
     modelo.setCor("Vermelha");
     System.out.println("O ano do modelo é o: " +modelo.getAnoVeiculo());
     System.out.println("A cor do veículo é: " +modelo.getCor());


    }
}