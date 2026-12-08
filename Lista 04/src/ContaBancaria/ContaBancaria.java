package ContaBancaria;

public class ContaBancaria {
    private String titular;
    private double saldo;
    private int agencia;
    private int numeroConta;

    public ContaBancaria(String titular, double saldo, int agencia, int numeroConta) {
        this.titular = titular;
        this.saldo = saldo;
        this.agencia = agencia;
        this.numeroConta = numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getAgencia() {
        return agencia;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

}
