public class PeopleData {

    private String nome;
    private int idade;

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome =nome;
    }

    public int getIdade(){
        return idade;
    }

    public void setIdade(int idade){
        this.idade =idade;
    }

    void exibirDados(){
        System.out.println("Nome: " +nome);
        System.out.println("Idade: " +idade);
    }



    void verificarIdade(){

        if(idade>=18){
            System.out.println("Maior de idade");
        }
        else{
            System.out.println("Menor de idade");
        }
    }

}
