package com.bytebank.patterns.strategy;

/**
 * Estratégia para Conta Corrente:
 * - Depósito: sem taxa
 * - Saque: taxa fixa de R$ 2,50
 */
public class TaxaContaCorrente implements TaxaOperacao {

    private static final double TAXA_SAQUE = 2.50;

    @Override
    public double calcularTaxaDeposito(double valor) {
        return 0.0;
    }

    @Override
    public double calcularTaxaSaque(double valor) {
        return TAXA_SAQUE;
    }

    @Override
    public String descricao() {
        return "Conta Corrente (saque: R$ " + String.format("%.2f", TAXA_SAQUE) + " de taxa)";
    }
}
