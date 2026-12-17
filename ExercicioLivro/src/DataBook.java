public class DataBook {
    private String titulo;
    private String autor;

    public  DataBook(String titulo, String autor){
        this.titulo = titulo;
        this.autor = autor;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo=titulo;
    }

    public String getAutor(){
        return autor;
    }

    public void setAutor(String autor){
        this.autor=autor;
    }

    public void exibirDados(){
        System.out.println("Titulo do livro: " +getTitulo());
        System.out.println("Autor do livro: " +getAutor());
    }


}
