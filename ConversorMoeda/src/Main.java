//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

     ConversorMoeda real = new ConversorMoeda();
     real.setValor(78);

     String mensagem = String.format("A conversao de %.2f reais  para dolares é de %.2f dolares.", real.getValor(),real.getconverterDolarParaReal());
     System.out.println(mensagem);


    }
}