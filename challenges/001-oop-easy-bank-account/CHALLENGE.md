# Desafio 001 — Sistema de Conta Bancária

**Tópico:** Orientação a Objetos (POO)
**Nível:** Fácil

## Contexto

Você foi contratado para modelar, em Java puro (sem frameworks, sem Maven/Gradle), um pequeno sistema de contas bancárias. O foco deste desafio **não é a quantidade de funcionalidades**, e sim a qualidade da modelagem orientada a objetos: encapsulamento, responsabilidades bem definidas e um domínio que se protege a si mesmo.

## Requisitos funcionais (obrigatórios)

1. Um **Cliente** possui nome e documento (CPF/CNPJ).
2. Uma **Conta Bancária** possui:
   - Número único da conta.
   - Um titular (`Cliente`).
   - Um saldo.
3. A conta deve suportar as seguintes operações: depósito, saque, transferência para outra conta e consulta de saldo.
4. A conta deve manter um **histórico/extrato** de todas as operações realizadas (tipo da operação, valor e um identificador de quando ela ocorreu).
5. Crie uma classe de demonstração (`Main` ou similar) com um `main(String[] args)` que:
   - Mostre pelo menos um fluxo de sucesso (depósito, saque, transferência entre duas contas).
   - Mostre pelo menos um fluxo de erro tratado (ex: tentar sacar mais do que o saldo permite) **sem** deixar o programa estourar uma stack trace crua no console — o erro deve ser tratado de forma clara e informativa.

## Regras de negócio

- Não é permitido depositar valor menor ou igual a zero.
- Não é permitido sacar valor menor ou igual a zero.
- Não é permitido sacar (ou transferir) valor maior que o saldo disponível.
- Cada conta deve ter um número único (a forma de gerar esse número é livre).

## Requisitos técnicos

- Java puro, sem bibliotecas externas.
- Organize o código em quantas classes fizerem sentido — não é esperado que tudo fique em uma única classe.
- O código deve compilar e executar sem erros (`javac` + `java`).

## Bônus (opcional, soma pontos extras, não é obrigatório)

- Modelar mais de um tipo de conta (ex: Conta Corrente com limite de cheque especial, Conta Poupança com rendimento), de forma que o restante do sistema (extrato, transferência, etc.) não precise saber qual é o tipo concreto da conta.

## O que entregar

Coloque todos os seus arquivos `.java` dentro desta pasta (`challenges/001-oop-easy-bank-account/`). Pode organizar em subpastas se quiser simular pacotes, mas não é obrigatório.

Depois da avaliação, também vou compartilhar um approach alternativo de solução para comparação (não necessariamente "melhor", apenas outra perspectiva de design).

Bom trabalho! Quando terminar, me avise para eu avaliar.
