package aluno;

public class Ex01 {

    public static void main(String[] args) {

        Aluno[] alunos = new Aluno[4];
        alunos[0] = new Aluno("João", 8.5, 7.0);
        alunos[1] = new Aluno("Maria", 9.0, 6.5);
        alunos[2] = new Aluno("Pedro", 7.5, 8.0);
        alunos[3] = new Aluno("Ana", 6.0, 9.5);

        for (int i = 0; i < alunos.length; i++) {
        System.out.println(alunos[i].getNome() + " - Nota 1: " + alunos[i].getNota1() + " || Nota 2: " + alunos[i].getNota2() + " || Média: " + alunos[i].calcularMedia());
        }
    }

}