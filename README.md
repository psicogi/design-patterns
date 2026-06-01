# ByteBank — Design Patterns em Java

Projeto demonstrando **3 Design Patterns** clássicos aplicados a um sistema bancário.

## Padrões Implementados

| Padrão | Classe | Propósito |
|--------|--------|-----------|
| **Singleton** | `Banco` | Instância única do banco para toda a aplicação |
| **Strategy** | `TaxaOperacao` | Políticas de taxas intercambiáveis sem alterar `Conta` |
| **Observer** | `NotificacaoObserver` | Notificações desacopladas (SMS, E-mail) por transação |

---

## Estrutura do Projeto

```
bytebank-patterns/
├── Main.java
└── src/main/java/com/bytebank/
    ├── model/
    │   ├── Conta.java          ← usa Strategy + Observer
    │   └── TipoConta.java
    └── patterns/
        ├── singleton/
        │   └── Banco.java      ← SINGLETON
        ├── strategy/
        │   ├── TaxaOperacao.java       (interface)
        │   ├── TaxaContaCorrente.java  (saque: R$ 2,50 de taxa)
        │   └── TaxaContaPoupanca.java  (sem taxas)
        └── observer/
            ├── NotificacaoObserver.java  (interface)
            ├── NotificacaoSMS.java
            └── NotificacaoEmail.java
```

---

## Como Compilar e Executar

```bash
# Na raiz do projeto
javac -d out \
  src/main/java/com/bytebank/model/TipoConta.java \
  src/main/java/com/bytebank/patterns/strategy/TaxaOperacao.java \
  src/main/java/com/bytebank/patterns/strategy/TaxaContaCorrente.java \
  src/main/java/com/bytebank/patterns/strategy/TaxaContaPoupanca.java \
  src/main/java/com/bytebank/patterns/observer/NotificacaoObserver.java \
  src/main/java/com/bytebank/patterns/observer/NotificacaoSMS.java \
  src/main/java/com/bytebank/patterns/observer/NotificacaoEmail.java \
  src/main/java/com/bytebank/model/Conta.java \
  src/main/java/com/bytebank/patterns/singleton/Banco.java \
  Main.java

java -cp out Main
```

---

## Saída Esperada

```
✔ Banco "ByteBank Digital" inicializado (Singleton).
Singleton verificado: true
[Banco] Conta cadastrada: Conta[CC-001 | Ana Lima | Saldo: R$ 1000,00 | Conta Corrente (saque: R$ 2,50 de taxa)]
[Banco] Conta cadastrada: Conta[PP-002 | Bruno Souza | Saldo: R$ 500,00 | Conta Poupança (sem taxas de operação)]

──── Operações na Conta Corrente (CC-001) ────
[SMS -> (82) 99999-0001] Conta CC-001 | DEPÓSITO de R$ 500,00 | Saldo: R$ 1500,00
[EMAIL -> ana@email.com] Movimentação detectada na conta CC-001: DEPÓSITO R$ 500,00. Saldo atual: R$ 1500,00
[SMS -> (82) 99999-0001] Conta CC-001 | SAQUE de R$ 200,00 | Saldo: R$ 1297,50
[EMAIL -> ana@email.com] Movimentação detectada na conta CC-001: SAQUE R$ 200,00. Saldo atual: R$ 1297,50

──── Operações na Conta Poupança (PP-002) ────
[SMS -> (82) 99999-0002] Conta PP-002 | DEPÓSITO de R$ 300,00 | Saldo: R$ 800,00
[SMS -> (82) 99999-0002] Conta PP-002 | SAQUE de R$ 100,00 | Saldo: R$ 700,00

──── Troca de Strategy em tempo de execução ────
[Conta CC-001] Modalidade alterada para: Conta Poupança (sem taxas de operação)
[SMS -> (82) 99999-0001] Conta CC-001 | SAQUE de R$ 50,00 | Saldo: R$ 1247,50

──── Tentativa de saque sem saldo suficiente ────
[Conta PP-002] Saldo insuficiente. Necessário: R$ 999,00 | Disponível: R$ 700,00

=== Contas no ByteBank Digital ===
Conta[CC-001 | Ana Lima    | Saldo: R$ 1247,50 | Conta Poupança (sem taxas de operação)]
Conta[PP-002 | Bruno Souza | Saldo: R$ 700,00  | Conta Poupança (sem taxas de operação)]
=================================
```

---

## Resumo dos Padrões

### Singleton — `Banco`
- Construtor `private` impede `new Banco()`
- `getInstance()` cria a instância na primeira chamada e retorna a mesma depois
- Centraliza o registro de contas como um banco real

### Strategy — `TaxaOperacao`
- Interface define o contrato: `calcularTaxaDeposito()` e `calcularTaxaSaque()`
- `TaxaContaCorrente` cobra R$ 2,50 por saque; `TaxaContaPoupanca` não cobra nada
- A `Conta` recebe a estratégia via construtor ou `setTaxaOperacao()` — aberta para extensão, fechada para modificação (OCP)

### Observer — `NotificacaoObserver`
- A `Conta` mantém uma lista de observers e os notifica após cada operação
- Novos canais (push, WhatsApp, log) se adicionam sem tocar em `Conta`
- Desacopla completamente a lógica bancária da lógica de notificação
