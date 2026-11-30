//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Music musica = new Music();

        musica.titulo = "Poeira da Estrada";
        musica.nomeArtista = "Daniel";
        musica.anoLancamento = 2000;
        musica.exibirFicha();

        musica.avalia(8.4);
        musica.avalia(8.4);
        musica.avalia(8.4);

        System.out.println(musica.calcularMedia());

    }
}