package Bank;

public abstract class Conta {

    private String titular;
    private String numero;
    private Double saldo;

    public Conta(String titular, String numero, Double saldo) {
        this.titular = titular;
        this.numero = numero;
        this.saldo = saldo;
    }

    protected Conta() {}

    public String getTitular() {
        return titular;
    }

    public String getNumero() {
        return numero;
    }

    public Double getSaldo() {
        return saldo;
    }

    public void depositar(Double valor) {
        saldo += valor;
    }

    public void sacar(Double valor) {
        saldo -= valor;
    }
}
