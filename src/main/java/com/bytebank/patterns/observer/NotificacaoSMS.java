package com.bytebank.patterns.observer;

/**
 * Implementação do Observer: simula envio de SMS ao cliente.
 */
public class NotificacaoSMS implements NotificacaoObserver {

    private final String telefone;

    public NotificacaoSMS(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public void notificar(String numeroConta, String operacao, double valor, double saldoAtual) {
        System.out.printf("[SMS -> %s] Conta %s | %s de R$ %.2f | Saldo: R$ %.2f%n",
                telefone, numeroConta, operacao, valor, saldoAtual);
    }
}
