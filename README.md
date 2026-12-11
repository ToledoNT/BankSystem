# BankSystem

Sistema bancário desenvolvido em Java, com foco em Programação Orientada a Objetos (POO), organização de código, persistência de dados e boas práticas de desenvolvimento.

## Sobre o projeto

O **BankSystem** é uma aplicação bancária executada pelo terminal, desenvolvida para praticar Java na construção de um sistema com operações financeiras e integração com banco de dados.

A aplicação permite cadastrar clientes, criar contas bancárias e realizar operações como depósitos, saques e transferências. Os dados são armazenados em um banco PostgreSQL, permitindo manter os cadastros e saldos mesmo após o encerramento do programa.

O desenvolvimento acontece de forma incremental, aplicando conceitos de orientação a objetos, validações, tratamento de exceções e separação de responsabilidades.

## Funcionalidades

- Cadastro de clientes.
- Criação de contas bancárias.
- Criação de Conta Corrente e Conta Poupança.
- Consulta de saldo.
- Realização de depósitos.
- Realização de saques.
- Transferências entre contas.
- Consulta de extrato bancário.
- Registro de data, horário, tipo e valor das transações.
- Validação de CPF.
- Validação de números de conta.
- Tratamento de exceções para operações inválidas.
- Persistência de clientes e contas no PostgreSQL.
- Atualização dos saldos no banco de dados.
- Registro de transações no banco de dados.
- Recuperação das contas cadastradas ao iniciar o sistema.

## Tecnologias utilizadas

- Java 21
- Maven
- PostgreSQL
- JDBC
- SQL
- Git
- GitHub

## Conceitos aplicados

- Programação Orientada a Objetos (POO).
- Classes e objetos.
- Encapsulamento.
- Herança.
- Polimorfismo.
- Interfaces.
- Construtores.
- Listas e coleções.
- Tratamento de exceções.
- Validação de dados.
- Separação de responsabilidades.
- Organização em camadas.
- Conexão e manipulação de banco de dados.
- Operações SQL com PreparedStatement.
- Relacionamentos entre tabelas.
- Transações no banco de dados.

## Banco de dados

O projeto utiliza PostgreSQL para armazenar os dados da aplicação.

O banco possui três tabelas principais:

- **clientes:** armazena nome, CPF e e-mail dos clientes.
- **contas:** armazena número, saldo, tipo de conta e relacionamento com o cliente.
- **transacoes:** armazena tipo, valor, data e horário, conta de origem e conta de destino.

Os relacionamentos são implementados por meio de chaves estrangeiras (Foreign Keys).

A comunicação com o PostgreSQL é realizada utilizando JDBC, com consultas parametrizadas por PreparedStatement.

## Estrutura do projeto

```text
BankSystem/
├── src/
│   └── main/
│       └── java/
│           └── br/
│               └── com/
│                   └── banksystem/
│                       ├── Main.java
│                       ├── database/
│                       │   └── DatabaseConnection.java
│                       ├── exception/
│                       │   └── ValidacaoException.java
│                       ├── interfaces/
│                       │   └── OperacaoBancaria.java
│                       ├── model/
│                       │   ├── Cliente.java
│                       │   ├── Conta.java
│                       │   ├── ContaCorrente.java
│                       │   ├── ContaPoupanca.java
│                       │   └── Transacao.java
│                       ├── repository/
│                       │   ├── ClienteRepository.java
│                       │   ├── ContaRepository.java
│                       │   └── TransacaoRepository.java
│                       ├── service/
│                       │   └── BancoService.java
│                       ├── util/
│                       │   └── Menu.java
│                       └── validation/
│                           └── CpfValidator.java
├── pom.xml
├── .gitignore
└── README.md
```

## Como executar

### Pré-requisitos

- Java JDK 21.
- Maven.
- PostgreSQL instalado e configurado.
- Banco de dados `banksystem` criado com as tabelas necessárias.

### 1. Clone o repositório

```bash
git clone https://github.com/ToledoNT/BankSystem.git
```

### 2. Entre na pasta do projeto

```bash
cd BankSystem
```

### 3. Configure as variáveis de ambiente

No Linux, configure os dados de conexão com o PostgreSQL:

```bash
export DB_URL="jdbc:postgresql://localhost:5432/banksystem"
export DB_USER="banksystem_user"
```

Informe a senha do banco:

```bash
read -s DB_PASSWORD
```

Depois pressione Enter e execute:

```bash
export DB_PASSWORD
```

### 4. Compile o projeto

```bash
mvn clean compile
```

### 5. Execute o sistema

```bash
mvn exec:java -Dexec.mainClass="br.com.banksystem.Main"
```

Após a inicialização, o menu bancário estará disponível no terminal.

## Próximas melhorias

- Implementação de testes automatizados.
- Melhorias na consulta e persistência do extrato bancário.
- Desenvolvimento de uma API REST utilizando Spring Boot.
- Implementação de autenticação e controle de acesso.
- Desenvolvimento de uma interface web.

## Objetivo

Este projeto tem como objetivo consolidar meus conhecimentos em Java e desenvolver habilidades na construção de aplicações backend, aplicando orientação a objetos, integração com banco de dados, organização de código e boas práticas de desenvolvimento.

Projeto desenvolvido para fins de estudo, prática e evolução profissional.