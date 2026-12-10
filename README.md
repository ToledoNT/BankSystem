# BankSystem

Sistema bancário desenvolvido em Java para praticar Programação Orientada a Objetos (POO), organização de código e desenvolvimento de aplicações utilizando boas práticas.

## Sobre o projeto

O **BankSystem** é uma aplicação bancária executada pelo terminal, que permite cadastrar clientes, criar contas bancárias e realizar operações financeiras básicas.

O projeto foi desenvolvido como parte dos meus estudos de Java, evoluindo gradualmente com conceitos de orientação a objetos, validações, tratamento de exceções e separação de responsabilidades.

## Funcionalidades

- Cadastro de clientes e contas bancárias.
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

## Tecnologias utilizadas

- Java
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
│                       ├── service/
│                       │   └── BancoService.java
│                       ├── util/
│                       │   └── Menu.java
│                       └── validation/
│                           └── CpfValidator.java
├── .gitignore
└── README.md
```

## Como executar

É necessário ter o Java JDK instalado.

**1. Clone o repositório:**

```bash
git clone URL_DO_REPOSITORIO
```

**2. Entre na pasta do projeto:**

```bash
cd BankSystem
```

**3. Compile os arquivos:**

```bash
mkdir -p bin
javac -d bin $(find src/main/java -name "*.java")
```

**4. Execute o sistema:**

```bash
java -cp bin br.com.banksystem.Main
```

## Próximas melhorias

- Integração com banco de dados PostgreSQL.
- Desenvolvimento de uma API REST utilizando Spring Boot.
- Implementação de testes automatizados.
- Melhorias na segurança e autenticação.
- Desenvolvimento de uma interface web.

## Objetivo

Este projeto tem como objetivo consolidar meus conhecimentos em Java e desenvolver habilidades na construção de sistemas, aplicando conceitos de programação orientada a objetos, organização de código e boas práticas de desenvolvimento.

Projeto desenvolvido para fins de estudo e evolução profissional.