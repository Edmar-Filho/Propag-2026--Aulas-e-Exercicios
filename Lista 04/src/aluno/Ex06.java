package aluno;

public class Ex06 {

    public static void main(String[] args) {

        Aluno[] alunos = new Aluno[5];
        alunos[0] = new Aluno("João", 8.5, 7.0);
        alunos[1] = new Aluno("Maria", 9.0, 6.5);
        alunos[2] = new Aluno("Pedro", 7.5, 8.0);
        alunos[3] = new Aluno("Ana", 6.0, 9.5);
        alunos[4] = new Aluno("Carlos", 8.0, 8.5);

        //busca linear para encontrar um aluno pelo nome e falar a média do aluno encontrado, caso não encontre, exibir uma mensagem informando que o aluno não foi encontrado. Em seguida, exibir os alunos com média maior que 7.0

        String nomeBusca = "Pedro";
        boolean alunoEncontrado = false;
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i].getNome().equalsIgnoreCase(nomeBusca)) {
                System.out.println("Aluno encontrado: " + alunos[i].getNome() + " - Média: " + alunos[i].calcularMedia());
                alunoEncontrado = true;
                break;
            }
        }
        if (!alunoEncontrado) {
            System.out.println("Aluno não encontrado.");
        }

        //faça a busca linear mas desta vez utilize um nome que não existe no vetor de alunos, para testar a mensagem de aluno não encontrado

        nomeBusca = "Fernanda";
        alunoEncontrado = false;
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i].getNome().equalsIgnoreCase(nomeBusca)) {
                System.out.println("Aluno encontrado: " + alunos[i].getNome() + " - Média: " + alunos[i].calcularMedia());
                alunoEncontrado = true;
                break;
            }
        }
        if (!alunoEncontrado) {
            System.out.println("Aluno não encontrado.");
        }

    }
}
