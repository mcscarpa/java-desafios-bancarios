# 🏦 Java Desafios Bancários

Coleção de desafios de programação em **Java** com tema bancário, voltados para quem está começando e quer praticar os fundamentos da linguagem: leitura de entrada, strings, comparação de texto e estruturas condicionais.

## 📚 Conteúdos praticados

- Leitura de dados com `Scanner` (`next()` e `nextLine()`)
- Comparação de strings com `equals` (diferença entre `equals` e `==`)
- Estruturas condicionais: `if`, `else` e operadores lógicos (`||`)
- Boas práticas de saída para plataformas de correção automática
- Conceitos de `switch`, `yield`, `while`, `do while` e `continue`

## 🧩 Desafios

| # | Desafio | Descrição | Entrada | Saída |
|---|---------|-----------|---------|-------|
| 01 | Validação de operação | Verifica se o código é exatamente `DEPOSITO`, `SAQUE` ou `TRANSFERENCIA` | 1 palavra | `VALID` ou `INVALID` |
| 02 | Validação de código de agência | Compara o código informado com o esperado, respeitando maiúsculas e minúsculas | 2 linhas | `ACESSO LIBERADO` ou `ACESSO NEGADO` |

## 📁 Estrutura do repositório

```
.
├── README.md
├── desafio1
│   └── Main.java
└── desafio2
    └── Main.java
```

## ▶️ Como executar

Pré-requisito: **JDK 8 ou superior** instalado.

```bash
# entrar na pasta do desafio
cd desafio-01-validacao-operacao

# compilar
javac Main.java

# executar
java Main
```

Exemplo de execução do desafio 01:

```
$ echo "DEPOSITO" | java Main
VALID
```

## 💡 Dicas aprendidas

- Use `equals` para comparar textos. O `==` compara referências, não o conteúdo.
- `equalsIgnoreCase` ignora maiúsculas e minúsculas, então evite quando a comparação precisa ser exata.
- Não imprima mensagens extras (como "Digite o código:") em desafios com correção automática. A saída deve conter apenas o que foi pedido.
- Se o compilador acusar `cannot find symbol`, confira a grafia dos nomes de variáveis.
- `var` só funciona do Java 10 em diante. Para ampla compatibilidade, use tipos explícitos como `String` e `Scanner`.

## 🛠️ Tecnologias

- Java
- Git e GitHub

## 📄 Licença

Projeto de estudo, livre para uso e consulta.
