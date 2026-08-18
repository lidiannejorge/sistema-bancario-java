package entities;

public class ContaPoupanca  extends Conta {

     private double taxaRendimento;

    public ContaPoupanca(double saldo, int numeroConta, String titular, double taxaRendimento) {


        super(saldo, numeroConta, titular);
        this.taxaRendimento = taxaRendimento;
    }


    public void renderJuros() {
        double rendimento = getSaldo() * taxaRendimento;
        depositar(rendimento);
    }

    
}

