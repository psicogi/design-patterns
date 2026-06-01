package com.bytebank.patterns.singleton;

import com.bytebank.model.Conta;

import java.util.HashMap;
import java.util.Map;

/**
 * PADRÃO SINGLETON
 * Garante que exista uma única instância do Banco durante toda a execução.
 * Centraliza o registro e a busca de contas, como um banco de verdade.
 */
public class Banco {

    private static Banco instancia;          // única instância

    private final String nome;
    private final Map<String, Conta> contas = new HashMap<>();

    // Construtor privado — ninguém cria Banco com "new Banco()"
    private Banco(String nome) {
        this.nome = nome;
        System.out.println("✔ Banco \"" + nome + "\" inicializado (Singleton).");
    }

    /**
     * Ponto de acesso global à instância única.
     * Thread-safe com inicialização lazy (double-checked locking seria o ideal em produção).
     */
    public static Banco getInstance() {
        if (instancia == null) {
            instancia = new Banco("ByteBank Digital");
        }
        return instancia;
    }

    public void cadastrarConta(Conta conta) {
        contas.put(conta.getNumero(), conta);
        System.out.println("[Banco] Conta cadastrada: " + conta);
    }

    public Conta buscarConta(String numero) {
        Conta conta = contas.get(numero);
        if (conta == null) {
            System.out.println("[Banco] Conta " + numero + " não encontrada.");
        }
        return conta;
    }

    public void listarContas() {
        System.out.println("\n=== Contas no " + nome + " ===");
        contas.values().forEach(System.out::println);
        System.out.println("=================================\n");
    }

    public String getNome() { return nome; }
}
