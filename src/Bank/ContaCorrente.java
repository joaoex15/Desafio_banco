package Bank;

public class ContaCorrente extends Conta {

    private Double Taxa;

    public ContaCorrente(String Titulo, String Numero, Double Saldo, Double Taxa) {
        super(Titulo, Numero, Saldo);
        this.Taxa = Taxa;
    }

    public Double getTaxa() {
        return Taxa;
    }

    public void setTaxa(Double taxa) {
        Taxa = taxa;
    }

    @Override
    public void Depositar(Double valor) {
        Double saldoFinal = valor - Taxa;
        super.Depositar(saldoFinal);
    }
}
