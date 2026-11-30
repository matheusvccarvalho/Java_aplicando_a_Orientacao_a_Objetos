public class Music {
    String titulo;
    String nomeArtista;
    int anoLancamento;
    int avaliacao;
    int numAvaliacoes;

    void exibirFicha(){
        System.out.println("O titúlo da música é: " +titulo);
        System.out.println("O nome do artista é: " +nomeArtista);
        System.out.println("O ano de lançamento foi em: " +anoLancamento);
    }

    void avalia(double nota){
        avaliacao += nota;
        numAvaliacoes++;
    }


    double calcularMedia(){
        return avaliacao/ numAvaliacoes;
    }


}
