# bank-atm-fiap# 🏧 FIAP Bank ATM

Sistema de Caixa Eletrônico desenvolvido em Java como parte do Checkpoint 1 da FIAP.

## 📋 Sobre o Projeto

Simulação de um terminal de autoatendimento (ATM) que roda via console, utilizando estruturas fundamentais da linguagem Java sem banco de dados ou orientação a objetos avançada.

## ⚙️ Funcionalidades

### Fase A — Cadastro e Autenticação
- Cadastro do nome completo do cliente com tratamento de espaços
- Validação de senha forte com os seguintes critérios:
  - Mínimo 8 caracteres
  - Ao menos um número
  - Ao menos uma letra maiúscula
  - Ao menos um caractere especial
- Login com limite de **3 tentativas** — acesso bloqueado após errar 3 vezes

### Fase B — Menu Principal
- `[1]` Consultar Saldo
- `[2]` Fazer Depósito (com validação de valor positivo)
- `[3]` Fazer Saque (com validação de saldo suficiente e valor positivo)
- `[4]` Sair

## 🛠️ Tecnologias

- Java
- Scanner (entrada de dados via console)

## 🚀 Como Executar

1. Clone o repositório:
```bash
git clone https://github.com/SEU_USUARIO/SEU_REPOSITORIO.git
```

2. Compile o arquivo:
```bash
javac Main.java
```

3. Execute:
```bash
java Main
```

## 📏 Regras Técnicas

- Uso obrigatório da classe `Scanner` para entrada de dados
- Comparação de Strings com `.equals()` — nunca com `==`
- Saldo armazenado como `double` — nunca como `String`
- Variáveis com nomes descritivos seguindo o padrão camelCase

## 👤 Autor

Lucas Zanella Clemente — FIAP
