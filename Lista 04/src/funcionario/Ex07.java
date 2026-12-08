package funcionario;

public class Ex07 {

    //vetor com 4 funcionários, exibir os funcionários com salário maior que 2000.00
    public static void main(String[] args) {

        Funcionario[] funcionarios = new Funcionario[4];
        funcionarios[0] = new Funcionario("João", 1500.00);
        funcionarios[1] = new Funcionario("Maria", 2500.00);
        funcionarios[2] = new Funcionario("Pedro", 3000.00);
        funcionarios[3] = new Funcionario("Ana", 1800.00);

        System.out.println("Funcionários com salário maior que 1000.00:");
        for (int i = 0; i < funcionarios.length; i++) {
            if (funcionarios[i].getSalario() > 1000.00) {
                System.out.println(funcionarios[i].getNome() + " - Salário: " + funcionarios[i].getSalario());
            }

            //aumento de 40% para o primeiro funcionário e 10% para os demais funcionários, exibir o nome e o novo salário de cada funcionário
            if (i == 0) {
                funcionarios[i].setSalario(funcionarios[i].getSalario() * 1.4);
            } else {
                funcionarios[i].setSalario(funcionarios[i].getSalario() * 1.1);
            }

            // exibir o nome e o novo salário de cada funcionário
            System.out.println(funcionarios[i].getNome() + " - Novo Salário: " + funcionarios[i].getSalario());

        }
    }

}
