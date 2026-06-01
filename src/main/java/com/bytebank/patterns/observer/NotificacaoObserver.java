package com.bytebank.patterns.observer;

/**
 * PADRÃO OBSERVER
 * Define o contrato para qualquer "ouvinte" de eventos bancários.
 * Novos notificadores podem ser adicionados sem alterar a Conta.
 */
public interface NotificacaoObserver {
    void notificar(String numeroConta, String operacao, double valor, double saldoAtual);
}
