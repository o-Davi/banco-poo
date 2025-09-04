# 🏦 Sistema Bancário em Java (POO)

Este projeto implementa um **sistema bancário simples** utilizando os **quatro pilares da Programação Orientada a Objetos (POO)**:
- **Abstração**
- **Encapsulamento**
- **Herança**
- **Polimorfismo**

---

## 📌 Cenário
Um banco oferece aos seus clientes dois tipos de contas:
- **Conta Corrente**
- **Conta Poupança**

As contas permitem realizar:
- **Depósito**
- **Saque**
- **Transferência** entre contas da própria instituição.

Além disso:
- A **Conta Corrente** possui taxa de saque.
- A **Conta Poupança** pode render juros.

---

## 🛠 Tecnologias
- Java 17+ (pode rodar em versões anteriores também)
- IDE recomendada: IntelliJ IDEA ou VS Code

---

## 📊 Diagrama de Classes

```mermaid
classDiagram
    class Conta {
        -int numero
        -String agencia
        -double saldo
        -String cliente
        +Conta(int numero, String agencia, String cliente)
        +depositar(double valor)
        +sacar(double valor) boolean
        +transferir(double valor, Conta destino) boolean
        +getSaldo() double
        +getCliente() String
        +getNumero() int
        +getAgencia() String
    }

    class ContaCorrente {
        -double taxaSaque
        +ContaCorrente(int numero, String agencia, String cliente)
        +sacar(double valor) boolean
    }

    class ContaPoupanca {
        +ContaPoupanca(int numero, String agencia, String cliente)
        +renderJuros(double taxa)
    }

    Conta <|-- ContaCorrente
    Conta <|-- ContaPoupanca
    BancoApp --> Conta

