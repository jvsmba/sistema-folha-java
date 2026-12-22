# Sistema de Folha de Pagamento em Java

Aplicação de console para cadastrar funcionários e emitir o relatório da folha de pagamento. Projeto acadêmico desenvolvido no curso de Análise e Desenvolvimento de Sistemas (ADS) da **UNIFACS**, com foco em Programação Orientada a Objetos.

## Funcionalidades

- Cadastro de funcionários dos tipos Padrão, Comissionado e Produção, armazenados em um `ArrayList`
- Matrícula única e validação das entradas (campos obrigatórios e faixas numéricas)
- Cálculo da remuneração de acordo com o tipo de vínculo
- Relatório da folha com valores formatados em reais

| Vínculo | Cálculo |
|---|---|
| Padrão | Salário base |
| Comissionado | Salário base + (total de vendas × percentual de comissão / 100) |
| Produção | Salário base + (peças produzidas × valor por peça) |

O salário base é fixo em R$ 2.000,00. Os dados ficam apenas em memória e são perdidos ao encerrar o programa.

## Conceitos de POO aplicados

- **Abstração:** `Funcionario` é uma classe abstrata com o que é comum a todos os vínculos.
- **Encapsulamento:** atributos privados, acessados por métodos que validam os valores.
- **Herança:** `FuncionarioPadrao`, `FuncionarioComissionado` e `FuncionarioProducao` estendem `Funcionario`.
- **Polimorfismo:** o relatório percorre uma `List<Funcionario>` e cada objeto executa sua própria versão de `calcularRemuneracaoTotal()`, `obterCategoria()` e `detalharAdicional()`.

## Estrutura do projeto

```
sistema-folha-java/
├── src/
│   ├── Funcionario.java              # Classe base abstrata
│   ├── FuncionarioPadrao.java        # Vínculo padrão
│   ├── FuncionarioComissionado.java  # Vínculo com comissão
│   ├── FuncionarioProducao.java      # Vínculo por produção
│   └── SistemaFolha.java             # Menu, cadastro e relatório (main)
├── .gitignore
└── README.md
```

## Como compilar e executar

Requer JDK 17 ou superior.

```bash
git clone https://github.com/jvsmba/sistema-folha-java.git
cd sistema-folha-java
javac -encoding UTF-8 -d out src/*.java
java -cp out SistemaFolha
```

Nos valores decimais, use vírgula ou ponto, sem separador de milhar (ex.: `1500,50`).
