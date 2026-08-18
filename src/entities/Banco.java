package entities;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Banco {

    private List<Conta> contas = new ArrayList<>();

    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }

    public Conta buscarConta(int numeroConta) {
        for (Conta conta : contas) {
            if (conta.getNumeroConta() == numeroConta) {
                return conta;
            }
        }

        return null;
    }

    public void listarContas() {
        for (Conta conta : contas) {
            conta.exibirDados();
        }
    }
    public void listarContasEmOrdemAlfabetica() {
        contas.sort(Comparator.comparing(
                Conta::getTitular,
                String.CASE_INSENSITIVE_ORDER
        ));

        for (Conta conta : contas) {
            conta.exibirDados();
        }
    }
}
