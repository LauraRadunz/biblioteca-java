<h1 align="center">Sistema de Biblioteca</h1>
<p align="center">Cadastro de livros, clientes e funcionários, com controle de empréstimos e renovações</p>
<p align="center"><em>Library management desktop app in Java (Swing + JDBC, MVC with DAO)</em></p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white" alt="Java 21">
  <img src="https://img.shields.io/badge/interface-Swing-5382A1" alt="Swing">
  <img src="https://img.shields.io/badge/MySQL-JDBC-4479A1?logo=mysql&logoColor=white" alt="MySQL via JDBC">
  <img src="https://img.shields.io/badge/build-Maven-C71A36?logo=apachemaven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/badge/licença-MIT-blue" alt="Licença MIT">
</p>

---

> **English summary:** Desktop library management system built for a Java class at IFPR. It manages books, customers, staff and loans, enforcing rules such as stock availability and a limit of three renewals per loan. The code follows the MVC pattern with a DAO layer over plain JDBC and a MySQL database. The first version used JOptionPane dialogs; it was later rewritten with a tabbed Swing interface. The interface is in Portuguese.

Sistema desktop para a rotina de uma biblioteca, feito na disciplina de programação em Java, com a interface, as regras e o acesso ao banco separados em camadas.

## Funcionalidades

A tela principal tem quatro abas:

- **Livros**: cadastro com autor, ano e quantidade de exemplares; busca por título
- **Clientes**: cadastro com telefone e CPF (único)
- **Funcionários**: cadastro com salário
- **Empréstimos**: registra quem pegou qual livro e qual funcionário atendeu; renovação, devolução e consulta dos empréstimos de um cliente

### Regras de negócio

- Só dá para emprestar um livro se houver exemplar disponível (`total − emprestados`).
- Cada empréstimo pode ser renovado **até 3 vezes**; cada renovação empurra a devolução para 15 dias depois.
- Empréstimo já devolvido não pode ser renovado.
- Ao emprestar ou devolver, o contador de exemplares emprestados do livro é atualizado no banco.

Essas regras ficam nos *controllers*, e não na interface, então valem para qualquer tela que use o sistema.

## Arquitetura

```mermaid
flowchart LR
    V[view<br/>telas Swing] --> C[controller<br/>regras de negócio]
    C --> D[model.dao<br/>SQL via JDBC]
    D --> B[(MySQL)]
    C -. usa .-> M[model<br/>Livro, Cliente, Funcionario, Emprestimo]
```

```
src/main/java/br/edu/ifpr/biblioteca/
├── view/              ← janela principal com abas e um painel por cadastro
├── controller/        ← validações e regras (disponibilidade, limite de renovações)
└── model/
    ├── Livro, Cliente, Funcionario, Emprestimo
    └── dao/           ← consultas SQL e a ConnectionFactory
banco/
├── schema.sql         ← cria o banco e as tabelas
└── dados-exemplo.sql  ← alguns livros para testar
Docs/Arquivados/       ← primeira versão, com JOptionPane, guardada para comparação
```

### Evolução

A primeira versão usava caixas de diálogo (`JOptionPane`) para tudo. Depois reescrevi a interface com **Swing e abas**, mantendo os *controllers* e os DAOs. Como as regras não estavam presas à interface, trocar a tela não exigiu mexer nelas. A versão antiga está em [`Docs/Arquivados`](Docs/Arquivados).

### Por que o banco ficou na nuvem

O trabalho era em MySQL, usando o banco local de cada computador. Só que as aulas aconteciam em laboratórios diferentes e eu também programava em casa, então a cada máquina era preciso criar o banco de novo. Para resolver isso, coloquei o banco no **TiDB Cloud**, um serviço compatível com MySQL: qualquer computador em que eu abrisse o projeto já encontrava os mesmos dados. Para isso, a conexão usa SSL obrigatório.

Hoje a conexão é configurada por variáveis de ambiente, então o sistema funciona tanto com um MySQL local quanto com um banco na nuvem.

## Rodando

É preciso ter o **Java 21**, o **Maven** e um **MySQL** (local ou na nuvem).

1. Crie o banco e as tabelas rodando [`banco/schema.sql`](banco/schema.sql) e, se quiser, [`banco/dados-exemplo.sql`](banco/dados-exemplo.sql).
2. Configure a conexão por variáveis de ambiente. Sem elas, o sistema tenta `localhost:3306`, banco `biblioteca`, usuário `root`, sem senha.

| Variável | Padrão |
|---|---|
| `DB_HOST` | `localhost` |
| `DB_PORT` | `3306` |
| `DB_NAME` | `biblioteca` |
| `DB_USER` | `root` |
| `DB_PASSWORD` | vazio |
| `DB_SSL` | `false` (use `true` para bancos na nuvem, como o TiDB Cloud) |

3. Rode:

```bash
mvn compile exec:java
```

ou abra o projeto no VS Code / IntelliJ e execute a classe `br.edu.ifpr.biblioteca.view.Main`.

## Autora

**Laura Radünz Pedro**, estudante do Técnico em Informática Integrado ao Ensino Médio, IFPR – Campus Cascavel (2025).

## Licença

Copyright © 2025 Laura Radünz Pedro.

Este projeto está sob a licença MIT. Veja o arquivo [`LICENSE`](LICENSE).

*This project is licensed under the MIT License. See [`LICENSE`](LICENSE).*
