<h1 align="center">
  <img alt="Logo" src="./.github/logo.webp" width="20%">
</h1>

<h3 align="center">
  Finanças JPA
</h3>

<p align="center">Laboratório prático para estudo de persistência com JPA e Hibernate</p>

<p align="center">
  <img alt="GitHub top language" src="https://img.shields.io/github/languages/top/dvargas42/financas-jpa?color=%257F49">

  <a href="https://www.linkedin.com/in/daniel-santos-040983ab/" target="_blank" rel="noopener noreferrer">
    <img alt="Made by" src="https://img.shields.io/badge/made%20by-daniel%20vargas-%257F49">
  </a>

  <img alt="Repository size" src="https://img.shields.io/github/repo-size/dvargas42/financas-jpa?color=%257F49">

  <a href="https://github.com/dvargas42/financas-jpa/commits/master">
    <img alt="GitHub last commit" src="https://img.shields.io/github/last-commit/dvargas42/financas-jpa?color=%257F49">
  </a>

  <a href="https://github.com/dvargas42/financas-jpa/issues">
    <img alt="Repository issues" src="https://img.shields.io/github/issues/dvargas42/financas-jpa?color=%257F49">
  </a>

  <img alt="GitHub" src="https://img.shields.io/github/license/dvargas42/financas-jpa?color=%257F49">
</p>


## 📝 Sumário

- [Visão Geral](#-visão-geral)
- [Tecnologias](#-tecnologias)
- [Como Executar](#-como-executar)
  - [Pré-requisitos](#-pré-requisitos)
  - [Execução no Eclipse](#-execução-no-eclipse)
- [Contribuindo](#-contribuindo)
- [Licença](#-licença)


## 🔮 Visão Geral

**Finanças JPA** é um **laboratório prático** desenvolvido para estudo de persistência de dados utilizando **JPA 2.0** com **Hibernate 4.1.9**.  
O projeto simula o gerenciamento de lançamentos financeiros, explorando operações de CRUD, transações e relacionamentos entre entidades.

## 🚀 Tecnologias

Principais tecnologias utilizadas no projeto:

- [Java SE 1.7](https://www.oracle.com/java/technologies/javase/javase7-archive-downloads.html)
- [Hibernate 4.1.9.Final](https://hibernate.org/orm/)
- [JPA 2.0](https://jakarta.ee/specifications/persistence/)
- [MySQL Connector 5.1.7](https://dev.mysql.com/downloads/connector/j/)
- [JBoss Logging 3.1](https://docs.jboss.org/)
- [Javassist 3.17](https://www.javassist.org/)
- [docker](https://www.docker.com/)

## ⚙️ Como Executar

### Pré-requisitos

- [Java JDK 7+](https://www.oracle.com/java/technologies/javase/javase7-archive-downloads.html)
- [Eclipse IDE for Enterprise Java Developers](https://www.eclipse.org/ide/)
- [Banco de Dados MySQL](https://www.postgresql.org/)

### Execução no Eclipse

1. **Clone o repositório:**

   ```bash
   git clone https://github.com/dvargas42/financas-jpa.git
  ```
2. **Importe o projeto:**
  - Vá em `File > Import > Existing Projects into Workspace`

Escolha o diretório clonado

3. **Configure o banco de dados:**
  - Ajuste as credenciais no arquivo persistence.xml
  - Crie o schema financas no PostgreSQL ou MySQL

4. **Execute a aplicação:**
  - Clique com o botão direito → Run As > Java Application

## 🔰 Contribuindo

**Faça um fork deste repositório**

```bash
$ gh repo fork dvargas42/financas-jpa
```
**Siga os passos abaixo**

```bash
$ git clone your-fork-url && cd financas-jpa
$ git checkout -b minha-feature
$ git commit -m 'feat: minha nova feature'
$ git push origin minha-feature
```

Após o merge do seu pull request, você pode excluir a branch.

## 🎗 Licença

Este projeto está licenciado sob a **Licença MIT** — veja o arquivo [LICENSE](LICENSE) para mais detalhes.

---

Feito com 💜 por **Daniel Vargas** 👋  
[Veja meu LinkedIn](https://www.linkedin.com/in/daniel-santos-040983ab/)