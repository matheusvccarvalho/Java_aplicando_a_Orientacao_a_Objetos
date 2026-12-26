public class Carro {

    private String modelo;
    private double fipeAno1;
    private double fipeAno2;
    private double fipeAno3;

    void exibirDados(){
        System.out.println("O modelo do veículo escolhido é: " +getModelo());
        System.out.println("A média de valores é a de: " +calcularPrecos());
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getFipeAno1() {
        return fipeAno1;
    }

    public void setFipeAno1(double fipeAno1) {
        this.fipeAno1 = fipeAno1;
    }

    public double getFipeAno2() {
        return fipeAno2;
    }

    public void setFipeAno2(double fipeAno2) {
        this.fipeAno2 = fipeAno2;
    }

    public double getFipeAno3() {
        return fipeAno3;
    }

    public void setFipeAno3(double fipeAno3) {
        this.fipeAno3 = fipeAno3;
    }

     double calcularPrecos() {
        return (fipeAno1 + fipeAno2 + fipeAno3) / 3;
    }

    public void calcularMaiorPreco(){

        if(fipeAno1>fipeAno2 && fipeAno1>fipeAno3){
            System.out.println("O maior valor é o " +getFipeAno1());
        }
        else if(fipeAno2>fipeAno1 && fipeAno2>fipeAno3){
            System.out.println("O maior valor é o: " +getFipeAno2());
        }
        else{
            System.out.println("O maior valor é o: " +getFipeAno3());
        }
    }

    public void calcularMenorPreco(){

        if(fipeAno1<fipeAno2 && fipeAno1<fipeAno3){
            System.out.println("O menor valor é o " +getFipeAno1());
        }
        else if(fipeAno2<fipeAno1 && fipeAno2<fipeAno3){
            System.out.println("O menor valor é o: " +getFipeAno2());
        }
        else{
            System.out.println("O menor valor é o: " +getFipeAno3());
        }
    }



}


