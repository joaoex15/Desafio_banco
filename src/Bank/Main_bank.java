package Bank;

public class Main_bank {

 public static void main(String[] args) {

  ContaCorrente cc = new ContaCorrente(
          "João Rocha",
          "0001-CC",
          1000.0,
          5.0
  );

  System.out.println("=== EXTRATO CONTA CORRENTE ===");
  System.out.println("Titular: " + cc.getTitular());
  System.out.println("Número: " + cc.getNumero());
  System.out.println("Saldo inicial: " + cc.getSaldo());

  cc.depositar(200.0);
  System.out.println("Após depósito: " + cc.getSaldo());

  cc.sacar(100.0);
  System.out.println("Após saque: " + cc.getSaldo());

  System.out.println();

  ContaPoupanca cp = new ContaPoupanca(
          "João Rocha",
          "0002-CP",
          500.0,
          0.05f
  );

  System.out.println("=== EXTRATO CONTA POUPANÇA ===");
  System.out.println("Titular: " + cp.getTitular());
  System.out.println("Número: " + cp.getNumero());
  System.out.println("Saldo inicial: " + cp.getSaldo());

  cp.depositar(200.0);
  System.out.println("Após depósito: " + cp.getSaldo());

  cp.sacar(50.0);
  System.out.println("Após saque: " + cp.getSaldo());
 }
}
