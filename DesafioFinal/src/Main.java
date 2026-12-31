//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

     Musica mensagemDoAlem = new Musica();
     mensagemDoAlem.setGeneroMusical("Sertanejo");
     mensagemDoAlem.setNomeAlbum("As Gargantas de Ouro do Brasil");
     mensagemDoAlem.setNomeArtista("Milionario & José Rico");
     mensagemDoAlem.setCurtidas(100000);
     mensagemDoAlem.setDuracao(2.45);
     mensagemDoAlem.setTitulo("Mensagem do Além");
     mensagemDoAlem.setTotalDeReproducoes(200000);

     mensagemDoAlem.exibirDadosMusicais();


     Podcast mfRural = new Podcast();
     mfRural.setTitulo("MF Rural");
     mfRural.setCategoriaPodcast("Agro");
     mfRural.setNomeApresentador("Roberto Lucas e Valter Celani");
     mfRural.setCurtidas(20000);
     mfRural.setDuracao(94);
     mfRural.setTotalDeReproducoes(70000);

     mfRural.exibirDadosPodcast();

    }
}