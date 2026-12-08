package aluno;

public class Ex02 {

    //exibir os alunos com média maior que 7.0
    public static void main(String[] args) {

        Aluno[] alunos = new Aluno[4];
        alunos[0] = new Aluno("João", 3.5, 7.0);
        alunos[1] = new Aluno("Maria", 9.0, 6.5);
        alunos[2] = new Aluno("Pedro", 7.5, 2.0);
        alunos[3] = new Aluno("Ana", 10.0, 9.5);

        System.out.println("Alunos com média maior que 7.0:");
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i].calcularMedia() > 7.0) {
                System.out.println(alunos[i].getNome() + " - Nota 1: " + alunos[i].getNota1() + " || Nota 2: " + alunos[i].getNota2() + " || Média: " + alunos[i].calcularMedia());
            }
        }
    }

}
