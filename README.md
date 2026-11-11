# Sistema de Achados e Perdidos Inteligente

Projeto Integrador N2 de Programação Orientada a Objetos (POO).

## Proposta
Sistema para uma instituição de ensino registrar objetos perdidos e encontrados, organizar os locais dos registros e controlar a devolução dos itens aos proprietários.

## Integrante
- Nome: **PREENCHER COM SEU NOME**

## Tema
Sistema de Achados e Perdidos Inteligente.

## Tecnologias previstas
- Java 17+
- Java Swing (interface gráfica)
- PostgreSQL
- JDBC
- Maven
- Git/GitHub

## Estrutura inicial
- `src/main/java/br/edu/achadosperdidos/model`: classes de domínio.
- `src/main/java/br/edu/achadosperdidos/exception`: exceção personalizada.
- `src/main/java/br/edu/achadosperdidos/app`: ponto de entrada para demonstração inicial.
- `docs/diagrama-classes.mmd`: diagrama inicial em Mermaid.
- `banco.sql`: estrutura inicial do banco relacional.
- `config.exemplo.properties`: modelo de configuração sem credenciais reais.

## Requisitos
- Java 17 ou superior.
- PostgreSQL instalado ou banco PostgreSQL remoto.
- Maven.

## Como compilar
Na pasta do projeto, execute:

```bash
mvn clean package
```

## Como executar a demonstração inicial
```bash
mvn exec:java
```

A demonstração inicial é executada no console apenas para validar as classes de domínio e o polimorfismo. **A versão final terá obrigatoriamente uma interface gráfica Swing**, conforme o enunciado do professor.

## Banco de dados
O arquivo `banco.sql` contém a estrutura inicial. A conexão JDBC, os DAOs e as telas Swing serão implementados nas próximas etapas.

Copie `config.exemplo.properties` para `config.properties` e preencha os dados locais do banco. Nunca versione `config.properties`.

## Situação do projeto
Este pacote representa o checkpoint inicial: tema, entidades/classes de domínio com herança, diagrama de classes inicial e banco SQL. Ainda faltam a interface Swing, DAOs JDBC, testes completos, artigo e slides.
