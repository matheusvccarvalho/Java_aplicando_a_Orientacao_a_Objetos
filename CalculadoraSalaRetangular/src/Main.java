//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

     CalculadoraSalaRetangular calculo1 = new CalculadoraSalaRetangular();
     calculo1.setAltura(70);
     calculo1.setLargura(23.45);
     
     String resultado = String.format("A Área total de um retangulo com %.2f metros de Altura e de %.2f metros de Largura é de %.2f. \n" +
             "Já o Perímetro é de %.2f. ",calculo1.getAltura(),calculo1.getLargura(),calculo1.getCalcularArea(),calculo1.getCalcularPerimetro());
        System.out.println(resultado);
    }
}