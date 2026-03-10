# Sales System - Java JDBC

Sistema de vendas backend desenvolvido em **Java** utilizando **JDBC** e **MySQL**.

O projeto simula um pequeno sistema de vendas contendo cadastro de clientes, produtos e criação de pedidos.

Este projeto foi desenvolvido com foco em praticar conceitos de **arquitetura backend** como:

* Arquitetura em camadas
* Repository Pattern
* Service Layer
* Tratamento de Exceptions
* Transações com JDBC
* Integração com MySQL
* Uso de Docker para banco de dados

---

# Tecnologias utilizadas

* Java
* JDBC
* MySQL
* Docker
* Git / GitHub

---

# Arquitetura do projeto

O projeto segue uma arquitetura em camadas:

```
application  -> interação com usuário (Main)
service      -> regras de negócio
repository   -> acesso ao banco de dados
model        -> entidades do sistema
exceptions   -> exceções personalizadas
connection   -> conexão com banco de dados
```

Fluxo da aplicação:

```
Main -> Service -> Repository -> Banco de dados
```

---

# Estrutura do projeto

```
src
 ├── application
 │     └── Main.java
 │
 ├── model
 │     ├── Cliente.java
 │     └── Produto.java
 │
 ├── repository
 │     ├── ClienteRepository.java
 │     ├── ProdutoRepository.java
 │     └── PedidoRepository.java
 │
 ├── service
 │     ├── ClienteServices.java
 │     ├── ProdutoServices.java
 │     └── PedidoServices.java
 │
 ├── exceptions
 │     ├── Clientes
 │     ├── Produtos
 │     └── Pedido
 │
 └── connection
       └── ConexaoDB.java
```

---

# Funcionalidades

* Cadastro de clientes

* Atualização de clientes

* Listagem de clientes

* Cadastro de produtos

* Atualização de produtos

* Atualização de estoque

* Deletar produtos

* Realizar pedidos

* Controle de estoque

* Transações no banco de dados

---

# Como executar o projeto

### 1 - Clonar repositório

```
git clone https://github.com/Joao-Pedro-A-Miguel/sales-system.git
```

### 2 - Subir banco com Docker

```
docker-compose up -d
```

### 3 - Configurar conexão

Verifique as configurações de conexão em:

```
connection/ConexaoDB.java
```

Exemplo:

```
jdbc:mysql://localhost:3307/Car_sale
```

### 4 - Executar aplicação

Execute a classe:

```
Main.java
```

---

# Banco de dados

Banco utilizado:

```
MySQL
```

Tabelas principais:

* cliente
* produto
* pedido
* item_pedido

---

# Autor

João Pedro

LinkedIn:
💼 [LinkedIn](https://www.linkedin.com/in/jo%C3%A3o-pedro-miguel-b860a43b4/)
