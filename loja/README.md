# Slumad — Sistema de Gerenciamento de Açaí

O Slumad é uma aplicação web desenvolvida para auxiliar no gerenciamento de uma loja de açaí, permitindo cadastrar produtos, registrar vendas, controlar quantidades disponíveis e consultar relatórios.

Projeto desenvolvido em equipe por estudantes do curso de Sistemas de Informação.

## Tecnologias utilizadas

- Java
- Spring Boot
- Spring Data JPA
- Thymeleaf
- MySQL
- HTML e CSS
- Maven

## Funcionalidades

### Cadastro de produtos
- Cadastro de produtos com nome, quantidade e preço.
- Consulta dos produtos cadastrados.
- Atualização e exclusão de produtos.

### Registro de vendas
- Seleção de produtos cadastrados no banco.
- Consulta do preço unitário.
- Registro de vendas.
- Atualização automática da quantidade disponível após a venda.

### Relatórios
- Consulta das vendas realizadas.
- Filtros por produto e período.
- Visualização dos valores das vendas.
- Cálculo do faturamento registrado.

## Estrutura do projeto

```text
loja/
├── src/main/java/com/slumad/loja/
│   ├── controller/
│   ├── model/
│   ├── repository/
│   ├── service/
│   └── LojaApplication.java
├── src/main/resources/
│   ├── static/
│   │   ├── css/
│   │   ├── html/
│   │   └── imagens/
│   ├── templates/
│   └── application.properties
├── pom.xml
└── README.md
```

## Requisitos

- Java JDK 21 ou compatível.
- Maven.
- MySQL Server.
- MySQL Workbench (opcional).
- VS Code ou outra IDE Java.

## Configuração do banco de dados

1. Inicie o serviço MySQL.
2. Conecte-se ao servidor local pelo MySQL Workbench.
3. Execute o script de criação do banco `slumad_acai`.
4. Confirme a criação das tabelas `produto`, `venda` e `caixa`.

Configurações utilizadas em `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/slumad_acai
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
server.port=8081
```

Cada desenvolvedor deve utilizar sua própria senha do MySQL, configurada na variável de ambiente `DB_PASSWORD`.

**Não publique senhas pessoais no GitHub.**

## Como executar

Abra um terminal PowerShell na pasta principal do repositório.

### 1. Entrar no projeto

```powershell
cd loja
```

### 2. Configurar a senha do MySQL

```powershell
$env:DB_PASSWORD = Read-Host "Digite a senha do MySQL"
```

A variável ficará disponível durante a sessão atual do terminal.

### 3. Iniciar a aplicação

```powershell
mvn