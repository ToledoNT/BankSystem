BankSystem

Sistema bancário desenvolvido em Java, com o objetivo de praticar conceitos de Programação Orientada a Objetos (POO).
Sobre o projeto

O BankSystem é uma aplicação de terminal que permite realizar operações bancárias básicas, como criação de contas, depósitos, saques, transferências e consulta de extrato.
Funcionalidades

    Criar contas bancárias.
    Consultar saldo.
    Realizar depósitos.
    Realizar saques.
    Transferir valores entre contas.
    Consultar extrato bancário.
    Registrar data, horário, tipo e valor das transações.

Tecnologias utilizadas

    Java
    Git
    GitHub

Estrutura do projeto

BankSystem/
├── src/
│   └── main/
│       └── java/
│           └── br/
│               └── com/
│                   └── banksystem/
│                       ├── Main.java
│                       ├── model/
│                       │   ├── Cliente.java
│                       │   ├── Conta.java
│                       │   └── Transacao.java
│                       ├── service/
│                       │   └── BancoService.java
│                       └── util/
│                           └── Menu.java
├── .gitignore
└── README.md

Como executar

É necessário ter o Java JDK instalado.

    Clone o repositório:

git clone URL_DO_REPOSITORIO

    Entre na pasta do projeto:

cd BankSystem

    Compile os arquivos:

mkdir -p bin
javac -d bin $(find src/main/java -name "*.java")

    Execute o sistema:

java -cp bin br.com.banksystem.Main

Objetivo

Este projeto faz parte dos meus estudos de Java e tem como objetivo desenvolver conhecimentos em classes, objetos, encapsulamento, construtores, listas, organização de pacotes e separação de responsabilidades.
