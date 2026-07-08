# Sistema de Gerenciamento de Biblioteca Digital

Atividade desenvolvida para a **EBAC** com o objetivo de aplicar conceitos avançados da linguagem Java em um projeto prático.

## Objetivo

Desenvolver um sistema capaz de gerenciar livros e usuários de uma biblioteca digital, permitindo cadastrar, listar, buscar, emprestar e devolver livros, além de persistir os dados utilizando serialização.

## Tecnologias Utilizadas

- Java
- Programação Orientada a Objetos (POO)
- Exceptions
- Serialização de Objetos
- Arquivos `.dat`
- Collections e Generics
- Stream API
- Expressões Lambda
- Comparable e Comparator

## Funcionalidades

### Livros

- Cadastro de livros
- Listagem de livros
- Busca por título (case insensitive)
- Ordenação por título
- Ordenação por ano de publicação
- Listagem por autor
- Agrupamento de livros por autor
- Listagem de livros disponíveis
- Listagem de livros emprestados

### Usuários

- Cadastro de usuários
- Listagem de usuários
- Busca por e-mail
- Validação para impedir e-mails duplicados

### Empréstimos

- Empréstimo de livros
- Devolução de livros
- Histórico de empréstimos
- Exceção personalizada para livros indisponíveis

### Persistência

- Salvamento automático dos livros
- Salvamento automático dos usuários
- Carregamento automático dos dados utilizando arquivos `.dat`

## Conceitos Aplicados

- Programação Orientada a Objetos
- Encapsulamento
- Tratamento de Exceções
- Exceções Personalizadas
- Serializable
- Streams
- Lambdas
- Collections
- Generics
- Comparable
- Comparator
- Optional