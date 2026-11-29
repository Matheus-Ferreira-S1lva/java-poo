package encapsulamento;

public class ContaBancaria {
    private String titular;
    private Integer numeroConta;
    private double saldo;

    public ContaBancaria(String titular, double saldo, Integer numeroConta) {
        this.titular = titular;
        this.saldo = saldo;
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double deposito) {
        if (deposito > 0) {
            saldo += deposito;
        }
    }

    public void sacar(double saque) {
        if  (saque > 0 && saldo >= saque) {
            saldo -= saque;
        }
    }
}
