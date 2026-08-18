package application;

import entities.Conta;

public class Program {

    public static void main(String[] args) {

        Conta conta = new Conta("Lidiane", 1001);

        System.out.println("Titular: " + conta.getTitular());
        System.out.println("Conta: " + conta.getNumero());
        System.out.println("Saldo: " + conta.getSaldo());

        conta.depositar(500.0);

        System.out.println("Saldo após depósito: " + conta.getSaldo());

    }
}