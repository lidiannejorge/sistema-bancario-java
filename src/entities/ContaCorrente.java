package entities;

public class ContaCorrente extends Conta {

    private double limite;

    public ContaCorrente(double saldo, int numeroConta, String titular,
                         double limite) {

        super(saldo, numeroConta, titular);
        this.limite = limite;
    }


    @Override
    public boolean sacar(double valor) {
        if (valor > 0 && valor <= getSaldo() + limite) {
            saldo -= valor;
            return true;
        }

        return false;
    }

}
