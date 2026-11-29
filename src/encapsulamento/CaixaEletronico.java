package encapsulamento;

public class CaixaEletronico {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Jose alvez",0, 42578);

        //Deposito
        conta.depositar(1230.00);
        System.out.println("Depósito realizado: R$ 1230.00");

        //Sacar
        conta.sacar(500.00);
        System.out.println("Saque de R$ 500");

        System.out.println("Saldo da Conta: R$ " + conta.getSaldo());
    }
}
