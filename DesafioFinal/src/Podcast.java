public class Podcast extends Audio{
    private String nomeApresentador;
    private int numeroEpisodio;
    private String categoriaPodcast;

    public String getNomeApresentador() {
        return nomeApresentador;
    }

    public void setNomeApresentador(String nomeApresentador) {
        this.nomeApresentador = nomeApresentador;
    }

    public int getNumeroEpisodio() {
        return numeroEpisodio;
    }

    public void setNumeroEpisodio(int numeroEpisodio) {
        this.numeroEpisodio = numeroEpisodio;
    }

    public String getCategoriaPodcast() {
        return categoriaPodcast;
    }

    public void setCategoriaPodcast(String categoriaPodcast) {
        this.categoriaPodcast = categoriaPodcast;
    }

    @Override
    public int calcularPopularidade(){
        return (getTotalDeReproducoes() * 2) + (getCurtidas() * 3);
    }

    public void exibirDadosPodcast(){
        String mensagem = String.format("Titulo do Programa: %s \n" +
                "Categoria do Programa: %s\n" +
                "Apresentadores: %s \n" +
                "Numero de curtidas: %s \n" +
                "Duração em minutos: %s \n" +
                "Total de Reproduções %s \n" +
                "Popularidade: %s",getTitulo(),getCategoriaPodcast(),getNomeApresentador(),getCurtidas(),getDuracao(),getTotalDeReproducoes(),calcularPopularidade() );
                 System.out.println(mensagem);
    }
}
