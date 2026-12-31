public class TabuadaMultiplicacao implements Tabuada{

    private int numero;
    private int resultado = 0;

    public int getResultado() {
        return resultado;
    }

    public void setResultado(int resultado) {
        this.resultado = resultado;
    }


    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    @Override
    public void getmostrarTabuada() {
        for (int i = 1; i < 11; i++) {
             resultado = numero *i;
            String mensagem = String.format("%s x %s é igual a %s",i,numero,resultado);
            System.out.println(mensagem);
        }
}}
