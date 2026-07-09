# Desafio 001 — Sistema de Conta Bancária

**Tópico:** Orientação a Objetos (POO)
**Nível:** Fácil

## Contexto

Você foi contratado para modelar, em Java puro (sem frameworks, sem Maven/Gradle), um pequeno sistema de contas bancárias. O foco deste desafio **não é a quantidade de funcionalidades**, e sim a qualidade da modelagem orientada a objetos: encapsulamento, responsabilidades bem definidas e um domínio que se protege a si mesmo.

## Requisitos funcionais (obrigatórios)

1. Um **Cliente** possui nome e documento (CPF/CNPJ, pode ser uma `String` simples).
2. Uma **Conta Bancária** possui:
   - Número único da conta.
   - Um titular (`Cliente`).
   - Um saldo.
3. A conta deve suportar as seguintes operações:
   - `depositar(valor)`
   - `sacar(valor)`
   - `transferir(valor, contaDestino)`
   - `consultarSaldo()`
4. A conta deve manter um **histórico/extrato** de todas as operações realizadas (tipo da operação, valor e algum identificador de data/hora — pode usar `LocalDateTime.now()`).
5. Crie uma classe de demonstração (`Main` ou similar) com um `main(String[] args)` que:
   - Mostre pelo menos um fluxo de sucesso (depósito, saque, transferência entre duas contas).
   - Mostre pelo menos um fluxo de erro tratado (ex: tentar sacar mais do que o saldo permite) **sem** deixar o programa estourar uma stack trace crua no console — o erro deve ser tratado de forma clara e informativa.

## Regras de negócio

- Não é permitido depositar valor menor ou igual a zero.
- Não é permitido sacar valor menor ou igual a zero.
- Não é permitido sacar (ou transferir) valor maior que o saldo disponível.
- O saldo de uma conta **nunca** pode ser alterado diretamente de fora da classe — toda alteração de saldo deve ser resultado de uma operação de negócio (depósito, saque, transferência), com as regras acima sendo respeitadas.
- Cada conta deve ter um número único (a forma de gerar esse número é livre).

## Requisitos técnicos

- Java puro, sem bibliotecas externas.
- Organize o código em quantas classes fizerem sentido — não é esperado que tudo fique em uma única classe.
- O código deve compilar e executar sem erros (`javac` + `java`).

## Bônus (opcional, soma pontos extras, não é obrigatório)

- Modelar mais de um tipo de conta (ex: Conta Corrente com limite de cheque especial, Conta Poupança com rendimento) usando herança/polimorfismo de forma que o restante do sistema (extrato, transferência, etc.) não precise saber qual é o tipo concreto da conta.
- Representar dinheiro com um tipo próprio em vez de usar `double`/`float` diretamente, e explicar (em comentário ou no próprio design) por que essa escolha foi feita.

## O que entregar

Coloque todos os seus arquivos `.java` dentro desta pasta (`challenges/001-oop-easy-bank-account/`). Pode organizar em subpastas se quiser simular pacotes, mas não é obrigatório.

## Evaluation criteria

I will evaluate your solution considering:

1. **Real encapsulation** — is the internal state protected? Are the invariants (business rules) enforced inside the class itself, rather than by external code that freely manipulates the data?
2. **Cohesion and single responsibility** — does each class have a clear reason to exist and to change?
3. **Absence of an "anemic model"** — does the business logic live in the domain entities (e.g., inside `ContaBancaria`), rather than in an external utility/service class that just manipulates getters/setters?
4. **Error handling** — do business rule violations raise clear, specific exceptions/messages (not a generic `RuntimeException` without context, nor an abrupt `System.exit`)?
5. **Naming and readability** — do class, method, and variable names communicate intent?
6. **Compilation and execution** — does the code compile and run without errors; does the demo flow actually exercise the requested cases?
7. **(Bonus)** correct and purposeful use of inheritance/polymorphism, if you chose to model multiple account types.

Depois da avaliação, também vou compartilhar um approach alternativo de solução para comparação (não necessariamente "melhor", apenas outra perspectiva de design).

Bom trabalho! Quando terminar, me avise para eu avaliar.
