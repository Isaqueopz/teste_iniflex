# Teste IniFlex - Sistema de Gestão de Funcionários

Projeto em Java que gerencia dados de funcionários, realizando operações como cálculo de salários, agrupamento por função, e análise de datas de aniversário.

## Pré-requisitos

- **Java 25+** (OpenJDK)
- **Maven 3.6+**
- **IntelliJ IDEA** (recomendado)

## Estrutura do Projeto

```
teste_iniflex/
├── src/
│   ├── Main.java
│   ├── br/com/teste_iniflex/
│   │   ├── model/          (Classes Pessoa e Funcionario)
│   │   ├── service/        (FuncionarioService)
│   │   └── util/           (Formatador, LocalDateDeserializer)
├── resources/
│   └── funcionarios.json   (Dados dos funcionários)
├── pom.xml                 (Dependências Maven)
└── .gitignore
```

## Como Executar

### 1. Clonar ou abrir o projeto

```bash
cd c:\Users\[seu_usuario]\Documents\teste_iniflex
```

### 2. Compilar com Maven

```bash
mvn clean install
```

Ou no **IntelliJ IDEA**:
- `Build > Build Project`

### 3. Executar a aplicação

**Opção 1: IntelliJ IDEA**
- Clique com direito em `Main.java`
- Selecione `Run 'Main.main()'`

**Opção 2: Terminal (Maven)**
```bash
mvn exec:java -Dexec.mainClass="Main"
```

**Opção 3: Terminal (Java direto)**
```bash
java -cp target/classes:target/dependency/* Main
```

## Dados dos Funcionários

Os dados são carregados do arquivo **`resources/funcionarios.json`**.

Para **adicionar ou modificar** um funcionário, edite o arquivo JSON:

```json
{
  "nome": "Novo Funcionário",
  "dataNascimento": "1990-01-15",
  "salario": "3000.00",
  "funcao": "Cargo"
}
```

As datas devem estar no formato **YYYY-MM-DD**.

## Dependências

- **GSON 2.10.1** - Para desserializar JSON

Baixada automaticamente pelo Maven.

## Funcionalidades

O programa executa as seguintes operações:

1. ✅ Carrega dados do JSON
2. ✅ Remove um funcionário ("João")
3. ✅ Aplica aumento de 10% nos salários
4. ✅ Agrupa funcionários por função
5. ✅ Lista aniversariantes nos meses 10 e 12
6. ✅ Encontra o funcionário com maior idade
7. ✅ Ordena alfabeticamente
8. ✅ Calcula total de salários
9. ✅ Calcula quantos salários mínimos cada um ganha

## Solução de Problemas

### Erro: "Cannot resolve symbol 'Gson'"
- Executar: `mvn clean install` para baixar as dependências

### Erro: "Cannot find file funcionarios.json"
- Certifique-se de que o arquivo existe em `resources/funcionarios.json`
- O caminho deve ser relativo à pasta raiz do projeto

### Erro de compilação com o IntelliJ
- Ir em `File > Invalidate Caches` e reiniciar

## Autor

Desenvolvido como projeto de prática em Java.
