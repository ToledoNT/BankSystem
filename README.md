# BankSystem

Sistema bancário desenvolvido em Java e Spring Boot, com foco em Programação Orientada a Objetos (POO), desenvolvimento backend, API REST, persistência de dados e boas práticas de desenvolvimento.

## Sobre o projeto

O **BankSystem** é uma aplicação bancária desenvolvida em Java, inicialmente executada pelo terminal e posteriormente evoluída para uma aplicação backend utilizando Spring Boot.

O projeto permite cadastrar clientes, criar contas bancárias e realizar operações financeiras, como depósitos, saques e transferências entre contas.

A aplicação possui uma API REST para disponibilizar essas operações por meio de requisições HTTP, além de persistir os dados em um banco PostgreSQL utilizando Spring Data JPA e Hibernate.

Durante o desenvolvimento foram aplicados conceitos de orientação a objetos, arquitetura em camadas, validações, tratamento de exceções e integração com banco de dados.

## Funcionalidades

- Cadastro de clientes.
- Criação de contas bancárias.
- Criação de Conta Corrente e Conta Poupança.
- Consulta de dados da conta.
- Consulta de saldo.
- Realização de depósitos.
- Realização de saques.
- Transferências entre contas.
- Consulta de extrato bancário.
- Registro de data, horário, tipo e valor das transações.
- Validação de CPF.
- Validação de números de conta.
- Validação de valores das operações.
- Verificação de saldo insuficiente.
- Tratamento de exceções para operações inválidas.
- Persistência de clientes, contas e transações no PostgreSQL.
- Atualização dos saldos no banco de dados.
- API REST para acesso às funcionalidades bancárias.
- Autenticação HTTP Basic para proteger os endpoints.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- Hibernate
- PostgreSQL
- Maven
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
- Tratamento de exceções personalizadas.
- Validação de dados.
- Separação de responsabilidades.
- Arquitetura em camadas.
- Desenvolvimento de APIs REST.
- Mapeamento objeto-relacional (ORM).
- Persistência de dados com JPA.
- Relacionamentos entre entidades.
- Injeção de dependências.
- Transações com `@Transactional`.
- Autenticação e proteção de endpoints.

## Arquitetura

O projeto utiliza uma organização em camadas para separar as responsabilidades da aplicação:

- **Model:** representa as entidades e os objetos principais do sistema.
- **Repository:** responsável pelo acesso e pela persistência dos dados.
- **Service:** concentra as regras de negócio e as operações bancárias.
- **Controller:** recebe as requisições HTTP e disponibiliza os endpoints da API.
- **Exception:** concentra as exceções personalizadas.
- **Util:** contém funcionalidades auxiliares da aplicação.
- **Validation:** concentra as validações utilizadas pelo sistema.

## Banco de dados

O projeto utiliza PostgreSQL para armazenar os dados da aplicação.

As principais entidades são:

- **Clientes:** armazenam nome, CPF e e-mail.
- **Contas:** armazenam número, saldo, tipo de conta e relacionamento com o cliente.
- **Transações:** armazenam tipo, valor, data, horário e informações das contas envolvidas.

A persistência é realizada utilizando Spring Data JPA e Hibernate, com mapeamento das entidades Java para as tabelas do banco de dados.

## API REST

A aplicação disponibiliza endpoints HTTP para realizar as operações bancárias.

Entre as operações disponíveis estão:

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/contas` | Criar conta |
| GET | `/api/contas/{numero}` | Consultar conta |
| GET | `/api/contas/{numero}/extrato` | Consultar extrato |
| POST | `/api/contas/{numero}/depositos` | Realizar depósito |
| POST | `/api/contas/{numero}/saques` | Realizar saque |
| POST | `/api/contas/transferencias` | Realizar transferência |

Os endpoints são protegidos por autenticação HTTP Basic.

## Como executar

### Pré-requisitos

- Java JDK 21.
- Maven.
- PostgreSQL instalado e configurado.

### 1. Clone o repositório

```bash
git clone https://github.com/ToledoNT/BankSystem.git
```

### 2. Entre na pasta do projeto

```bash
cd BankSystem
```

### 3. Configure o banco de dados

Crie um banco de dados PostgreSQL chamado `banksystem`.

Configure as variáveis de ambiente no Linux:

```bash
export DB_URL="jdbc:postgresql://localhost:5432/banksystem"
export DB_USER="banksystem_user"
```

Informe a senha do banco:

```bash
read -s DB_PASSWORD
export DB_PASSWORD
```

### 4. Compile o projeto

```bash
mvn clean compile
```

### 5. Execute a API REST

```bash
mvn spring-boot:run
```

A API estará disponível em:

```text
http://localhost:8080
```

A autenticação deve ser configurada conforme as definições do Spring Security. Não utilize credenciais temporárias de desenvolvimento em ambientes de produção.

### 6. Executar a aplicação pelo terminal

O projeto também mantém a opção de execução pelo menu de terminal, utilizando o contexto do Spring:

```bash
mvn spring-boot:run -Dspring-boot.run.main-class=br.com.banksystem.Main
```

## Próximas melhorias

- Implementação de testes automatizados com JUnit e Mockito.
- Documentação da API com Swagger/OpenAPI.
- Aprimoramento da autenticação e autorização.
- Validações com Bean Validation.
- Tratamento global de exceções.
- Containerização com Docker e Docker Compose.
- Desenvolvimento de uma interface web.

## Objetivo

Este projeto tem como objetivo consolidar conhecimentos em Java e aprofundar o aprendizado no desenvolvimento backend com Spring Boot.

Foi desenvolvido como projeto de estudo e portfólio, permitindo praticar desde os fundamentos de Java e Programação Orientada a Objetos até a construção de uma API REST integrada a um banco de dados relacional.

Projeto desenvolvido para fins de estudo, prática e evolução profissional.