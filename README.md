# Motor de Conciliação e Regras Bancárias

Motor CLI em **Java 21 puro** para conciliação financeira de operações de Renda Fixa (extrato interno bancário vs. arquivo de liquidação de câmara externa B3/CIP), aplicando cálculo tributário regressivo (IOF e IR) com precisão decimal e detecção de inconsistências em tempo linear $O(n)$.

## Problema Resolvido
No fechamento diário de operações de renda fixa, divergências entre o registro interno da instituição e o retorno da câmara de liquidação podem gerar risco financeiro e operacional. Este motor automatiza o cruzamento dos dois arquivos CSV e identifica:

- **Duplicidades** no extrato interno e no arquivo externo (`Set`);
- **Divergências de valor** com precisão de centavos (`BigDecimal`);
- **Divergências de status** (`LIQUIDADO`, `PENDENTE`, `CANCELADO`);
- **Operações faltantes** (registradas internamente, ausentes na câmara externa);
- **Operações órfãs** (presentes na câmara externa, inexistentes no registro interno);
- **Resiliência a dados corrompidos** (linhas malformadas são isoladas e reportadas sem interromper o lote).

## Regras Financeiras Implementadas
- **Precisão monetária:** uso estrito de `BigDecimal` com `RoundingMode.HALF_UP` (2 casas decimais).
- **Isenção tributária:** ativos `LCI` e `LCA` isentos de IOF e IR.
- **IOF regressivo:** aplicado sobre o rendimento para prazos inferiores a 30 dias (`CDB` e `TESOURO`).
- **IR regressivo:** alíquotas de 22,5% (até 180 dias), 20% (181–360), 17,5% (361–720) e 15% (acima de 720 dias) sobre o rendimento líquido de IOF.

## Stack
- **Java 21** (sem frameworks — foco em fundamentos, Collections, complexidade e POO)
- **Maven**
- **JUnit 5** (testes unitários de regras financeiras e cenários de conciliação)

## Estrutura do Projeto
```text
src/
 ├── main/java/com/banco/conciliador/
 │    ├── model/      # Entidades imutáveis e enums de domínio
 │    ├── service/    # Leitura resiliente de CSV, tributação e motor O(n)
 │    └── Main.java   # Ponto de entrada CLI e geração de relatório
 └── test/java/com/banco/conciliador/
      └── service/    # Testes unitários (JUnit 5)
data/
 ├── pequeno/         # Massa de validação funcional com casos de borda
 └── grande/          # Massa de 50.000 registros para benchmark de performance
```

## Como Executar
```bash
# Rodar testes unitários
mvn test

# Compilar e executar
mvn compile
java -cp target/classes com.banco.conciliador.Main
```

## Benchmark (50.000 registros)
| Abordagem | Complexidade | Tempo Médio |
| :--- | :---: | :---: |
| Busca linear (`for` aninhado) | $O(n^2)$ | *a preencher* |
| Indexação via `HashMap` | $O(n)$ | *a preencher* |
