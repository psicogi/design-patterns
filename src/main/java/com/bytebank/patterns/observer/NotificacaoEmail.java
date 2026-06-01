package com.bytebank.patterns.observer;

/**
 * Implementação do Observer: simula envio de e-mail ao cliente.
 */
public class NotificacaoEmail implements NotificacaoObserver {

    private final String email;

    public NotificacaoEmail(String email) {
        this.email = email;
    }

    @Override
    public void notificar(String numeroConta, String operacao, double valor, double saldoAtual) {
        System.out.printf("[EMAIL -> %s] Movimentação detectada na conta %s: %s R$ %.2f. Saldo atual: R$ %.2f%n",
                email, numeroConta, operacao, valor, saldoAtual);
    }
}
