public class Musica extends Audio{
    private String nomeArtista;
    private String nomeAlbum;
    private String generoMusical;

    public String getNomeAlbum() {
        return nomeAlbum;
    }

    public void setNomeAlbum(String nomeAlbum) {
        this.nomeAlbum = nomeAlbum;
    }

    public String getNomeArtista() {
        return nomeArtista;
    }

    public void setNomeArtista(String nomeArtista) {
        this.nomeArtista = nomeArtista;
    }

    public String getGeneroMusical() {
        return generoMusical;
    }

    public void setGeneroMusical(String generoMusical) {
        this.generoMusical = generoMusical;
    }

    @Override
    public int calcularPopularidade(){
        return (getTotalDeReproducoes() * 2) + (getCurtidas() * 3);
    }

    public void exibirDadosMusicais(){
        String mensagem = String.format("Titulo da música : %s \n" +
                        "Genero Musical:%s \n" +
                "Nome do album: %s \n" +
                "Nome do artista: %s \n" +
                "Numero de curtidas: %s\n" +
                "Duracao da musica: %s \n" +
                "Numero de Reproduções: %s \n" +
                "Popularidade: %s" ,getTitulo(),generoMusical,getNomeAlbum(),getNomeArtista(),getCurtidas(),getDuracao(),getTotalDeReproducoes(),calcularPopularidade());
                System.out.println(mensagem);
    }



}
