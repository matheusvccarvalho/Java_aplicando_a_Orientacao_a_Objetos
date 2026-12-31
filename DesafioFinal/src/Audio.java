public class Audio {
    private String titulo;
    private double duracao;
    private int totalDeReproducoes;
    private int curtidas;

    public void setTotalDeReproducoes(int totalDeReproducoes) {
        this.totalDeReproducoes = totalDeReproducoes;
    }

    public void setCurtidas(int curtidas) {
        this.curtidas = curtidas;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getDuracao() {
        return duracao;
    }

    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }

    public int getTotalDeReproducoes() {
        return totalDeReproducoes;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public void reproduzir(){
        System.out.println("Reproduzindo " +getTitulo());
    }

    public void curtidas(int curtidas){
        this.curtidas = curtidas;
    }

    public int calcularPopularidade(){
        return (totalDeReproducoes * 2) + (curtidas * 3);
    }
}
