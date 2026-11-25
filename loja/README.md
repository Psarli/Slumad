# Criando Banco de dados no SQL Workbench
Em `loja\banco_de_dados` copie o script "banco.txt" e cole no MySQL Workbench;
Não existe senha, caso peça senha, coloque "Admin@123";
A port é 3306;
Em caso de dúvida, ver "print mysql.png" para mais configurações;


# Slumad — Sistema de Gerenciamento de Açaí

O Slumad é uma aplicação web para o gerenciamento de uma loja de açaí. O sistema permite cadastrar produtos, acompanhar quantidades disponíveis, registrar vendas e consultar o faturamento por produto e período.

Projeto desenvolvido em equipe por estudantes do curso de Sistemas de Informação.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Thymeleaf
- MySQL
- HTML e CSS
- Maven Wrapper
- GitHub Copilot
  - Uso para criação de Export PDF
  - Checagem e Correção de erros
  - Uso para ajuste de responsabilidade visual dos elementos do projeto

## Funcionalidades

### Cadastro de produtos
- Cadastro de produtos com nome, quantidade disponível, estoque e preço atual.
- Consulta, atualização e exclusão de produtos.

### Registro de vendas
- Seleção de um produto cadastrado e consulta do preço unitário.
- Validação da quantidade solicitada e do estoque disponível.
- Registro da venda com quantidade, preço unitário e data.
- Atualização da quantidade disponível após a venda.

### Relatórios
- Consulta das vendas e filtragem por produto e período.
- Exibição do valor de cada venda e do total correspondente aos filtros.
- Exportação do relatório para PDF pela opção de impressão do navegador. Na janela aberta, escolha “Salvar como PDF”.

### API de produtos
- Consulta dos produtos cadastrados.
- Cadastro, atualização e exclusão de produtos pelos endpoints REST em `/api/produtos`.

## Estrutura do projeto

```text
loja/
├── src/main/java/com/slumad/loja/
│   ├── controller/       # Páginas, relatórios e API
│   ├── model/            # Produtos e vendas
│   ├── repository/       # Acesso aos dados com JPA
│   ├── service/          # Regras de negócio das vendas
│   └── LojaApplication.java
├── src/main/resources/
│   ├── static/
│   │   ├── css/          # Estilos das páginas
│   │   ├── html/         # Páginas HTML e views Thymeleaf
│   │   ├── imagens/
│   │   └── js/
│   └── application.properties
├── src/test/java/        # Testes automatizados
├── pom.xml
├── mvnw
└── README.md
```

## Requisitos

- Java JDK 21.
- MySQL Server.
- MySQL Workbench (opcional).
- VS Code ou outra IDE Java.

## Configuração do banco de dados

Inicie o MySQL e crie o banco e as tabelas usados pela aplicação. O projeto não cria as tabelas automaticamente (`spring.jpa.hibernate.ddl-auto=none`).

```sql
CREATE DATABASE slumad_acai;
USE slumad_acai;

CREATE TABLE produto (
    id_produto INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    quantidade INT NOT NULL,
    estoque DECIMAL(10, 2) NOT NULL,
    preco_atual DECIMAL(10, 2) NOT NULL
);

CREATE TABLE venda (
    id_venda INT AUTO_INCREMENT PRIMARY KEY,
    id_produto INT NOT NULL,
    data_venda DATETIME NOT NULL,
    quantidade INT NOT NULL,
    valor_unitario DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (id_produto) REFERENCES produto(id_produto)
);
```

Configurações utilizadas em `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/slumad_acai
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
server.port=8081
spring.jpa.hibernate.ddl-auto=none
spring.thymeleaf.prefix=classpath:/static/html/
```

Cada desenvolvedor deve configurar suas credenciais locais. A senha é lida da variável de ambiente `DB_PASSWORD`.


## Como executar

### Windows (PowerShell)

```powershell
cd loja
$env:DB_PASSWORD = Read-Host "Digite a senha do MySQL"
.\mvnw.cmd spring-boot:run
```

### Linux ou macOS

```bash
cd loja
read -s -p "Digite a senha do MySQL: " DB_PASSWORD
export DB_PASSWORD
printf '\n'
bash ./mvnw spring-boot:run
```

Quando a aplicação iniciar, abra [http://localhost:8081/](http://localhost:8081/).

## Páginas e endpoints

- `/` — página inicial.
- `/cadastro` — cadastro e gerenciamento de produtos.
- `/vendas` — registro de vendas.
- `/relatorios` — relatório com filtros por produto e período.
- `/api/produtos` — API REST para consulta e gerenciamento de produtos.

Para executar os testes, configure o MySQL e `DB_PASSWORD` e rode:

```bash
bash ./mvnw test
```