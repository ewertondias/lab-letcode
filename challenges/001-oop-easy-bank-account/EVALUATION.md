# Avaliação — Desafio 001: Sistema de Conta Bancária

**Nota: 8/10**

## Verificação de compilação/execução

Compilei (`javac`) e executei (`java`) `Main.java` junto com as classes de `model/` e `exception/`: compilou sem erros e todos os fluxos rodaram como esperado — os dois fluxos de sucesso (depósito/saque/transferência e conta poupança) e os quatro fluxos de erro tratado (depósito inválido, saque inválido, saque acima do saldo, transferência acima do saldo) imprimem mensagens claras, sem stack trace cru no console.

## O que foi ótimo

- **`Amount` como value object que se protege a si mesmo**: a validação de "valor <= 0 é inválido" mora no construtor compacto do record, então é impossível criar um `Amount` inválido e passá-lo para qualquer operação — a regra de negócio não depende de cada chamador lembrar de validar.
- **Bônus estrutural bem resolvido**: `BankAccount` é abstrata, e todo o resto do sistema (`Main`, extrato, transferência) trabalha só com a referência `BankAccount`, sem nunca precisar saber se é `CheckingAccount` ou `SavingAccount`. É exatamente o desacoplamento que o bônus pedia.
- **Uso de `BigDecimal`** para dinheiro (evita os erros clássicos de precisão de `double`/`float`), com `compareTo` usado corretamente nas comparações em vez de `equals`.
- **Records para value objects imutáveis** (`Amount`, `Document`, `Client`), e `Client.pf(...)` / `Client.pj(...)` como factory methods estáticos — uma forma limpa de criar clientes PF/PJ sem expor o tipo de documento na chamada.
- **Hierarquia de exceções de negócio específica** (`InvalidAmountException`, `InvalidWithdrawAmountException`, `InvalidTransferException`, `OverdraftLimitExceededException`), o que deixa os `catch` no `Main` expressivos.

## O que foi bom

- Todas as regras de negócio obrigatórias (depósito/saque ≤ 0, saque/transferência > saldo, número único de conta) estão implementadas e exercitadas nos testes do `Main`.
- Extrato (`Statement`) guarda tipo, valor e timestamp, cobrindo o requisito de histórico.
- Organização em pacotes `model`/`exception`, mostrando cuidado com a separação mesmo sem exigência de camadas.
- Enums (`OperationTypeEnum`, `DocumentTypeEnum`) em vez de strings mágicas.

## O que poderia ser melhor

1. **Rendimento da `SavingAccount` fica incorreto a partir do segundo depósito.** O campo `yield` acumula o total de rendimento já pago em todos os depósitos anteriores, e esse total acumulado (não só o rendimento do depósito atual) é somado de novo ao saldo a cada novo depósito. Fazendo dois depósitos seguidos (100 e depois 200), o saldo esperado seria 315, mas o resultado real fica em 320 — o rendimento anterior entra em dobro. Isso não aparece no `Main` porque cada conta poupança do teste recebe só um depósito; vale revisar o que exatamente deveria ser somado ao saldo em cada chamada.
2. **Limite de cheque especial da `CheckingAccount` não é respeitado de forma acumulada.** A verificação atual compara apenas o valor do saque contra o limite (`amount > overdraftLimit`), não o saldo resultante. Isso permite ultrapassar o limite combinando vários saques (ex.: dois saques de 400 a partir de saldo zero levam a conta a -800, mesmo com limite de 500). Um sinal adicional de que algo ficou incompleto: os dois branches do `if`/`else` dentro do método fazem exatamente a mesma coisa (atualizar saldo e registrar a operação) — a distinção pretendida entre "dentro do limite" e "entrando no cheque especial" não chegou a se traduzir em comportamento diferente.
3. **Duplicação e acesso direto ao campo `protected balance`.** `BankAccount`, `CheckingAccount` e `SavingAccount` manipulam `this.balance` diretamente e repetem o par "atualizar saldo + registrar operação" em cada método. Centralizar essa invariante (por exemplo, via um método protegido único que as subclasses chamam) evitaria repetir essa lógica em três lugares.
4. **Número mágico**: `overdraftLimit = BigDecimal.valueOf(500)` está hardcoded sem constante nomeada, inconsistente com `SavingAccount`, que corretamente extraiu `INTEREST_RATE` como constante.
5. **Nomenclatura confusa**: dentro de `registerOperation`, a variável local `statement` tem o mesmo nome do campo `this.statement` (uma `List`) — compila e funciona, mas exige atenção redobrada na leitura.
6. **Casos de borda não cobertos**: transferência para a própria conta, destino nulo, e o fato de `transfer()` não ter sido sobrescrito em `CheckingAccount` — ou seja, uma conta corrente não consegue usar o cheque especial numa transferência, só num saque (pode ser intencional, mas vale confirmar se é a regra desejada).
