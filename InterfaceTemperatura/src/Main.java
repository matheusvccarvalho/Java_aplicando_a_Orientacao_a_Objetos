//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    ConversorTemperaturaPadrao conversao1 = new ConversorTemperaturaPadrao();
    conversao1.setGrausCelsius(34.5);
    conversao1.setGrausFahreint(33.3);

    String mensagem = String.format("A conversao de %.2f graus Celsius para graus Fahrenheit é de %.2f graus. \n" +
            "A conversao de %.2f graus Fahrenheit para graus Celsius é de %.2f graus.",conversao1.getGrausCelsius(),conversao1.getCelsiusParaFahreint(), conversao1.getGrausFahreint(), conversao1.getFahrenheitParaCelsius());
        System.out.println(mensagem);


    }
}