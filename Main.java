import com.bytebank.model.Conta;
import com.bytebank.patterns.observer.NotificacaoEmail;
import com.bytebank.patterns.observer.NotificacaoSMS;
import com.bytebank.patterns.singleton.Banco;
import com.bytebank.patterns.strategy.TaxaContaCorrente;
import com.bytebank.patterns.strategy.TaxaContaPoupanca;

/**
 * Demonstração dos três Design Patterns aplicados ao ByteBank:
 *
 *  1. SINGLETON  → Banco (instância única, acesso global)
 *  2. STRATEGY   → TaxaOperacao (política de taxas intercambiável)
 *  3. OBSERVER   → NotificacaoSMS / NotificacaoEmail (notificações desacopladas)
 */
public class Main {

    public static void main(String[] args) {

        // ────────────────────────────────────────────────
        // 1. SINGLETON — obtemos a instância única do Banco
        // ────────────────────────────────────────────────
        Banco banco = Banco.getInstance();
        Banco mesmoObjeto = Banco.getInstance();   // retorna a MESMA instância
        System.out.println("Singleton verificado: " + (banco == mesmoObjeto));  // true

        // ────────────────────────────────────────────────
        // 2. STRATEGY — cada conta tem sua política de taxa
        // ────────────────────────────────────────────────
        Conta contaCorrente = new Conta("CC-001", "Ana Lima",    1000.00, new TaxaContaCorrente());
        Conta contaPoupanca = new Conta("PP-002", "Bruno Souza",  500.00, new TaxaContaPoupanca());

        // ────────────────────────────────────────────────
        // 3. OBSERVER — registramos ouvintes nas contas
        // ────────────────────────────────────────────────
        contaCorrente.adicionarObserver(new NotificacaoSMS("(82) 99999-0001"));
        contaCorrente.adicionarObserver(new NotificacaoEmail("ana@email.com"));

        contaPoupanca.adicionarObserver(new NotificacaoSMS("(82) 99999-0002"));

        // Cadastra no Banco (Singleton)
        banco.cadastrarConta(contaCorrente);
        banco.cadastrarConta(contaPoupanca);

        System.out.println("\n──── Operações na Conta Corrente (CC-001) ────");
        contaCorrente.depositar(500.00);    // sem taxa de depósito
        contaCorrente.sacar(200.00);        // saque com taxa de R$ 2,50

        System.out.println("\n──── Operações na Conta Poupança (PP-002) ────");
        contaPoupanca.depositar(300.00);    // sem taxa
        contaPoupanca.sacar(100.00);        // sem taxa

        System.out.println("\n──── Troca de Strategy em tempo de execução ────");
        // Ana migra sua conta corrente para poupança (troca a estratégia de taxa)
        contaCorrente.setTaxaOperacao(new TaxaContaPoupanca());
        contaCorrente.sacar(50.00);         // agora sem taxa

        System.out.println("\n──── Tentativa de saque sem saldo suficiente ────");
        contaPoupanca.sacar(999.00);

        // Listagem final via Singleton
        banco.listarContas();
    }
}
