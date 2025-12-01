# Desafio Target - TDD com JUnit 5

Projeto desenvolvido aplicando **Test-Driven Development (TDD)** com **JUnit 5** para resolver 3 desafios práticos.

## 🎯 Desafios Implementados

### 1. Cálculo de Comissões
Sistema que processa vendas e calcula comissões baseado em regras de negócio:
- Vendas abaixo de R$100,00 → **sem comissão**
- Vendas entre R$100,00 e R$500,00 → **1% de comissão**
- Vendas a partir de R$500,00 → **5% de comissão**

### 2. Controle de Estoque
Sistema completo de gerenciamento de estoque com:
- Movimentações de **entrada** e **saída**
- ID único para cada movimentação
- Descrição e timestamp
- Validações de estoque negativo
- Histórico completo de movimentações

### 3. Cálculo de Juros
Calculadora de juros para pagamentos em atraso:
- Taxa de **2,5% ao dia**
- Cálculo preciso de dias em atraso
- Tratamento de datas futuras e presentes

## 🧪 Metodologia TDD

Todo o código foi desenvolvido seguindo o ciclo **Red-Green-Refactor**:

1. 🔴 **Red**: Escrever teste que falha
2. 🟢 **Green**: Implementar código mínimo para passar
3. 🔵 **Refactor**: Refatorar mantendo testes verdes

## 🚀 Tecnologias

- **Java 11+**
- **JUnit 5** (Jupiter) - Framework de testes moderno
- **Gson** - Processamento de JSON
- **Maven** - Gerenciamento de build

## 📦 Recursos JUnit 5 Utilizados

- `@DisplayName` - Nomes descritivos para testes
- `@ParameterizedTest` - Testes parametrizados com múltiplos casos
- `@CsvSource` - Dados de teste em formato CSV
- `@Nested` - Organização de testes em classes aninhadas
- `@BeforeEach` - Setup antes de cada teste
- Assertions modernas e fluentes

## 🎯 Comandos Rápidos

```bash
# Navegar para o projeto
cd "C:\Users\Franciney\Desktop\Desafio Target"

# Executar TODOS os testes
mvn clean test

# Executar teste específico
mvn test -Dtest=ComissaoCalculadoraTest

# Compilar e executar aplicação
mvn clean compile exec:java

# Gerar JAR
mvn clean package
```
## 📁 Estrutura do Projeto

```
Desafio Target/
├── src/
│   ├── main/
│   │   ├── java/com/target/desafio/
│   │   │   ├── App.java                          # Aplicação principal
│   │   │   ├── comissao/
│   │   │   │   ├── ComissaoCalculadora.java      # Calculadora de comissão
│   │   │   │   ├── Venda.java                    # Modelo de venda
│   │   │   │   └── VendaProcessador.java         # Processador de vendas
│   │   │   ├── estoque/
│   │   │   │   ├── EstoqueGerenciador.java       # Gerenciador de estoque
│   │   │   │   ├── MovimentacaoEstoque.java      # Modelo de movimentação
│   │   │   │   ├── Produto.java                  # Modelo de produto
│   │   │   │   └── TipoMovimentacao.java         # Enum de tipos
│   │   │   └── juros/
│   │   │       └── JurosCalculadora.java         # Calculadora de juros
│   │   └── resources/
│   │       ├── vendas.json                        # Dados de vendas
│   │       └── estoque.json                       # Dados de estoque
│   └── test/
│       └── java/com/target/desafio/
│           ├── comissao/
│           │   ├── ComissaoCalculadoraTest.java   # Testes de comissão
│           │   └── VendaProcessadorTest.java      # Testes de vendas
│           ├── estoque/
│           │   ├── EstoqueGerenciadorTest.java    # Testes de estoque
│           │   └── MovimentacaoEstoqueTest.java   # Testes de movimentação
│           └── juros/
│               └── JurosCalculadoraTest.java      # Testes de juros
├── pom.xml                                        # Configuração Maven
└── README.md                                      # Este arquivo
```

## 🔧 Pré-requisitos

- **Java 11** ou superior
- **Maven 3.6+**

## ⚙️ Como Executar

### 1. Executar Testes (TDD)

```bash
mvn clean test
```

Este comando irá:
- Compilar todo o código
- Executar todos os testes do JUnit 5
- Exibir relatório de testes

### 2. Executar Aplicação

```bash
mvn clean compile exec:java
```

Ou compile e execute manualmente:

```bash
mvn clean package
java -cp target/desafio-target-1.0.0.jar com.target.desafio.App
```

## 📊 Cobertura de Testes

Todos os componentes possuem testes abrangentes:

### Desafio 1 - Comissões
- ✅ Testes de regras de comissão (< 100, < 500, >= 500)
- ✅ Testes parametrizados com vários valores
- ✅ Validação de valores negativos e zero
- ✅ Testes de carregamento JSON
- ✅ Testes de agrupamento por vendedor
- ✅ Testes de cálculo total

### Desafio 2 - Estoque
- ✅ Testes de criação de movimentações
- ✅ Testes de IDs únicos
- ✅ Testes de entrada/saída de estoque
- ✅ Validações de estoque negativo
- ✅ Validações de produto inexistente
- ✅ Testes de histórico

### Desafio 3 - Juros
- ✅ Testes de cálculo de dias em atraso
- ✅ Testes de aplicação de 2,5% ao dia
- ✅ Testes parametrizados com várias datas
- ✅ Validações de valores e datas nulas
- ✅ Cenários reais (1 semana, 1 mês de atraso)

## 🎮 Menu Interativo

A aplicação possui um menu interativo para testar cada desafio:

```
╔════════════════════════════════════════════════════════╗
║      DESAFIO TARGET - Aplicação de TDD com JUnit 5    ║
╚════════════════════════════════════════════════════════╝

============================================================
                    MENU PRINCIPAL
============================================================
1️⃣  - Desafio 1: Cálculo de Comissões
2️⃣  - Desafio 2: Controle de Estoque
3️⃣  - Desafio 3: Cálculo de Juros
0️⃣  - Sair
============================================================
```

## 💡 Exemplos de Uso

### Exemplo 1: Cálculo de Comissão
```java
ComissaoCalculadora calc = new ComissaoCalculadora();
double comissao = calc.calcularComissao(1200.50); // R$ 60.03 (5%)
```

### Exemplo 2: Movimentação de Estoque
```java
EstoqueGerenciador gerenciador = new EstoqueGerenciador();
gerenciador.carregarEstoqueInicial();

MovimentacaoEstoque mov = gerenciador.registrarMovimentacao(
    101,                           // Código do produto
    TipoMovimentacao.ENTRADA,      // Tipo
    50,                            // Quantidade
    "Compra de fornecedor X"       // Descrição
);

int estoqueAtual = gerenciador.consultarEstoque(101); // Retorna 200
```

### Exemplo 3: Cálculo de Juros
```java
JurosCalculadora calc = new JurosCalculadora();
LocalDate vencimento = LocalDate.of(2025, 11, 1);
LocalDate hoje = LocalDate.of(2025, 11, 11); // 10 dias de atraso

double valorTotal = calc.calcularValorComJuros(1000.00, vencimento, hoje);
// Retorna R$ 1.250,00 (10 dias * 2,5% = 25% de multa)
```

## 📝 Aprendizados TDD

Este projeto demonstra na prática:

1. **Testes Antes do Código**: Todos os testes foram escritos antes da implementação
2. **Design Emergente**: A estrutura do código emergiu dos requisitos dos testes
3. **Refatoração Segura**: Com testes verdes, refatorações são seguras
4. **Documentação Viva**: Testes servem como documentação executável
5. **Cobertura Natural**: TDD garante alta cobertura de testes naturalmente

## 🏆 Boas Práticas Aplicadas

- ✅ Código limpo e legível
- ✅ Métodos pequenos e focados
- ✅ Nomenclatura descritiva
- ✅ Tratamento de exceções
- ✅ Validações de entrada
- ✅ Separação de responsabilidades
- ✅ Uso de constantes
- ✅ Comentários JavaDoc

## 📄 Licença

Este projeto foi desenvolvido para fins educacionais como parte do Desafio Target.

---

