package com.bytebank.model;

import com.bytebank.patterns.observer.NotificacaoObserver;
import com.bytebank.patterns.strategy.TaxaOperacao;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Conta — usa dois padrões:
 *  - STRATEGY: taxa de operação é injetada e pode ser trocada em tempo de execução
 *  - OBSERVER:  qualquer número de "ouvintes" pode ser registrado para receber notificações
 */
public class Conta {

    // --- Encapsulamento ---
    private final String numero;
    private final String titular;
    private double saldo;
    private TaxaOperacao taxaOperacao;          // Strategy
    private final List<NotificacaoObserver> observers = new ArrayList<>();  // Observer

    // --- Construtor ---
    public Conta(String numero, String titular, double saldoInicial, TaxaOperacao taxaOperacao) {
        if (saldoInicial < 0) throw new IllegalArgumentException("Saldo inicial não pode ser negativo.");
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.taxaOperacao = taxaOperacao;
    }

    // --- Observer: gerenciamento de ouvintes ---
    public void adicionarObserver(NotificacaoObserver observer) {
        observers.add(observer);
    }

    public void removerObserver(NotificacaoObserver observer) {
        observers.remove(observer);
    }

    private void notificarObservers(String operacao, double valor) {
        for (NotificacaoObserver obs : observers) {
            obs.notificar(numero, operacao, valor, saldo);
        }
    }

    // --- Strategy: permite trocar a política de taxas dinamicamente ---
    public void setTaxaOperacao(TaxaOperacao taxaOperacao) {
        this.taxaOperacao = taxaOperacao;
        System.out.println("[Conta " + numero + "] Modalidade alterada para: " + taxaOperacao.descricao());
    }

    // --- Operações bancárias ---
    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido.");
            return;
        }
        double taxa = taxaOperacao.calcularTaxaDeposito(valor);
        saldo += (valor - taxa);
        notificarObservers("DEPÓSITO", valor);
    }

    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
            return;
        }
        double taxa = taxaOperacao.calcularTaxaSaque(valor);
        double totalDebito = valor + taxa;
        if (totalDebito > saldo) {
            System.out.printf("[Conta %s] Saldo insuficiente. Necessário: R$ %.2f | Disponível: R$ %.2f%n",
                    numero, totalDebito, saldo);
            return;
        }
        saldo -= totalDebito;
        notificarObservers("SAQUE", valor);
    }

    // --- Getters ---
    public double getSaldo() { return saldo; }
    public String getNumero() { return numero; }
    public String getTitular() { return titular; }

    @Override
    public String toString() {
        return String.format("Conta[%s | %s | Saldo: R$ %.2f | %s]",
                numero, titular, saldo, taxaOperacao.descricao());
    }
}
