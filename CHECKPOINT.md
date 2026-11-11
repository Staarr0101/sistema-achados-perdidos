# Checkpoint — 11/11/2026

## Tema
Sistema de Achados e Perdidos Inteligente.

## Integrante
PREENCHER COM SEU NOME.

## Problema que o sistema resolve
Em instituições de ensino, objetos esquecidos ou encontrados podem ficar sem identificação e sem um processo organizado de devolução. O sistema centraliza os registros de objetos perdidos e encontrados, seus locais e as devoluções realizadas.

## Escopo inicial
1. Cadastrar pessoas.
2. Registrar objetos perdidos.
3. Registrar objetos encontrados.
4. Registrar locais dos acontecimentos.
5. Registrar a devolução de um objeto encontrado ao proprietário.
6. Em etapa posterior, pesquisar possíveis correspondências por descrição, categoria, marca, cor e local.

## Classes de domínio (6 entidades principais)
- `Pessoa`: pessoa que registra um objeto ou participa de uma devolução.
- `Local`: local físico relacionado ao registro.
- `Objeto` (abstrata): atributos e regras comuns a qualquer objeto.
- `ObjetoPerdido`: especialização de `Objeto`.
- `ObjetoEncontrado`: especialização de `Objeto`.
- `Devolucao`: registro da devolução e composição com `ComprovanteDevolucao`.

A interface `Identificavel` é implementada por `Pessoa` e `Objeto`. A enumeração `StatusObjeto` representa os estados do objeto. `RegraNegocioException` representa erros de regra de negócio.

## Herança e polimorfismo
`ObjetoPerdido` e `ObjetoEncontrado` herdam de `Objeto` e chamam `super(...)`. Ambas sobrescrevem `gerarResumo()` com `@Override`. A demonstração inicial armazena os dois tipos em `List<Objeto>` e percorre a lista chamando o método sobrescrito.

## Classe abstrata
`Objeto` é abstrata porque representa um conceito geral e define `gerarResumo()` como método abstrato. O sistema deve instanciar as especializações concretas.

## Interface
`Identificavel` define o contrato `getIdentificador()`, implementado por `Pessoa` e `Objeto`.

## Composição
`Devolucao` cria e mantém um `ComprovanteDevolucao`. O comprovante representa parte integrante do registro de devolução e seu ciclo de vida é controlado por ele.

## Banco de dados
O arquivo `banco.sql` cria tabelas relacionais para pessoas, locais, objetos, objetos perdidos, objetos encontrados e devoluções, com chaves estrangeiras.

## Próximas etapas
- Validar o SQL no PostgreSQL.
- Implementar conexão JDBC e DAOs com `PreparedStatement`.
- Criar interface Swing com inserir, listar e excluir.
- Implementar alteração, consulta JOIN e transação para buscar o ponto extra.
- Escrever artigo e preparar slides.
