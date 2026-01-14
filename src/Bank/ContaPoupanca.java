package Bank;

public class ContaPoupanca extends Conta {

    private Float Rendimento;

    public ContaPoupanca(String Titulo, String Numero, Double Saldo, Float Rendimento) {
        super(Titulo, Numero, Saldo);
        this.Rendimento = Rendimento;
    }

    public Float getRendimento() {
        return Rendimento;
    }

    public void setRendimento(Float rendimento) {
        Rendimento = rendimento;
    }

    @Override
    public void Depositar(Double valor) {
        double valorFinal = valor + (valor * Rendimento);
        super.Depositar(valorFinal);
    }
}
