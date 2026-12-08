package ContaBancaria;

public class Ex09 {

    public static void main(String[] args) {
        //vetor de contas com 5 posições
        ContaBancaria[] contas = new ContaBancaria[4];
        contas[0] = new ContaBancaria("João", 400.0, 1234, 5678);
        contas[1] = new ContaBancaria("Maria", 1100.0, 2345, 6789);
        contas[2] = new ContaBancaria("Pedro", 300.0, 3456, 7890);
        contas[3] = new ContaBancaria("Ana", 150.0, 4567, 8901);

        //depósito de 100.00 para cada conta, exibir o nome do titular e o saldo atualizado de cada conta
        for (int i = 0; i < contas.length; i++) {
            contas[i].depositar(100.0);
            System.out.println("Titular: " + contas[i].getTitular() + " - Saldo atualizado: " + contas[i].getSaldo());
        }
    }
}
