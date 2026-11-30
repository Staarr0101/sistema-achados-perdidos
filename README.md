# Sistema de Achados e Perdidos Inteligente

**Autor:** Guilherme Willee  
**Disciplina:** Programação Orientada a Objetos  
**Tipo:** Projeto individual

## Sobre o projeto

O Sistema de Achados e Perdidos Inteligente é uma aplicação desktop desenvolvida em Java para auxiliar no registro, organização e gerenciamento de objetos perdidos e encontrados em instituições.

O sistema permite cadastrar objetos, visualizar registros em uma interface gráfica e armazenar as informações em um banco de dados PostgreSQL.

## Tecnologias utilizadas

- Java 17
- Java Swing
- PostgreSQL
- JDBC
- SQL
- Git e GitHub

## Funcionalidades

- Cadastro de objetos perdidos e encontrados.
- Registro de descrição, categoria, marca e cor.
- Associação de pessoas e locais.
- Listagem de registros em tabela gráfica.
- Exclusão de registros.
- Persistência de dados no PostgreSQL.
- Validações de regras de negócio.
- Tratamento de exceções personalizadas.

## Conceitos de POO aplicados

- **Encapsulamento:** atributos privados e controle de acesso.
- **Herança:** `ObjetoPerdido` e `ObjetoEncontrado` herdam de `Objeto`.
- **Abstração:** classe `Objeto` abstrata e método abstrato `gerarResumo()`.
- **Polimorfismo:** utilização de `List<Objeto>` para tratar diferentes tipos de objetos.
- **Interface:** contrato `Identificavel`.
- **Composição:** relacionamento entre `Devolucao` e `ComprovanteDevolucao`.
- **Sobrescrita:** implementação específica de `gerarResumo()` nas subclasses.
- **Exceção personalizada:** `RegraNegocioException`.

Identificadores e datas de registro são mantidos sem setters para preservar a identidade dos registros e evitar alterações indevidas em informações essenciais.

## Banco de dados

O projeto utiliza PostgreSQL com estrutura relacional, incluindo tabelas relacionadas, chaves primárias e estrangeiras.

As operações de acesso aos dados são organizadas na camada DAO, utilizando `PreparedStatement` e operações transacionais para o cadastro.

O script de criação do banco está disponível em:

`banco.sql`

## Estrutura do projeto

```text
src/
└── main/
    └── java/
        └── br/edu/achadosperdidos/
            ├── app/
            ├── dao/
            ├── exception/
            ├── model/
            └── view/

docs/
└── diagrama-classes.mmd

banco.sql
config.exemplo.properties
pom.xml
README.md
```

## Requisitos

- JDK 17 ou superior.
- PostgreSQL instalado e funcionando.
- Banco de dados configurado.
- Driver JDBC do PostgreSQL.

## Configuração

1. Crie o banco de dados PostgreSQL.
2. Execute o script `banco.sql`.
3. Configure suas credenciais locais no arquivo `config.properties`, baseado no `config.exemplo.properties`.
4. Certifique-se de que o driver JDBC esteja disponível.

## Objetivo acadêmico

O projeto foi desenvolvido individualmente como atividade de Programação Orientada a Objetos, com o objetivo de aplicar conceitos de modelagem, organização de classes, herança, polimorfismo, persistência e desenvolvimento de interface gráfica.

---

**Guilherme Willee**