package com.bytebank.patterns.strategy;

/**
 * Estratégia para Conta Poupança:
 * - Depósito: sem taxa
 * - Saque: sem taxa (mas limita saques mensais em uso real)
 */
public class TaxaContaPoupanca implements TaxaOperacao {

    @Override
    public double calcularTaxaDeposito(double valor) {
        return 0.0;
    }

    @Override
    public double calcularTaxaSaque(double valor) {
        return 0.0;
    }

    @Override
    public String descricao() {
        return "Conta Poupança (sem taxas de operação)";
    }
}
