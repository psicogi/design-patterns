package com.bytebank.patterns.strategy;

/**
 * PADRÃO STRATEGY
 * Define uma família de algoritmos (taxas), encapsula cada um
 * e os torna intercambiáveis sem alterar a classe Conta.
 */
public interface TaxaOperacao {
    double calcularTaxaDeposito(double valor);
    double calcularTaxaSaque(double valor);
    String descricao();
}
