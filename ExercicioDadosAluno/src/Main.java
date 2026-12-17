//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    AlunoData aluno1 = new AlunoData("Matheus", 10, 9, 8);
    AlunoData aluno2 = new AlunoData("Nicholas", 10, 8,9);

        System.out.println("Aluno 1:");
        System.out.println("Nome: " +aluno1.getNome());
        System.out.println("Nota 1: " +aluno1.getNota1());
        System.out.println("Nota 2: " +aluno1.getNota2());
        System.out.println("Nota 3: " +aluno1.getNota3());
        System.out.println("Média do aluno: " +aluno1.calcularNota());

        System.out.println("Aluno 2:");
        System.out.println("Nome: " +aluno2.getNome());
        System.out.println("Nota 1: " +aluno2.getNota1());
        System.out.println("Nota 2: " +aluno2.getNota2());
        System.out.println("Nota 3: " +aluno2.getNota3());
        System.out.println("Média do aluno: " +aluno2.calcularNota());



    }
}