public abstract class Conta {

    protected static final String AGENCIA_PADRAO = "0001";
    protected String agencia;
    protected int numero;
    protected double saldo;
    protected Cliente cliente;

    public Conta(Cliente cliente, int numero) {
        this.agencia = AGENCIA_PADRAO;
        this.numero = numero;
        this.cliente = cliente;
    }

    public void sacar(double valor) {
        if(valor <= saldo) {
            saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente!");
        }
    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void transferir(double valor, Conta contaDestino) {
        if(valor <= saldo) {
            this.sacar(valor);
            contaDestino.depositar(valor);
        } else {
            System.out.println("Saldo insuficiente para transferência!");
        }
    }

    public abstract void imprimirExtrato();
}