# 🏢 API de Gerenciamento Empresarial

API REST desenvolvida para realizar o gerenciamento de **empresas, funcionários e produtos**.

O sistema permite realizar operações de **cadastro, consulta, alteração e exclusão (CRUD)** das entidades, mantendo o relacionamento entre empresas e funcionários.

## 🚀 Tecnologias utilizadas

* Java
* Spring Boot
* Spring Data JPA
* Maven
* MySQL


## 📋 Funcionalidades

A API permite realizar operações CRUD para:

### 🏢 Empresas

* Cadastrar empresas
* Listar empresas
* Buscar uma empresa por ID
* Alterar dados de uma empresa
* Excluir uma empresa

### 👨‍💼 Funcionários

* Cadastrar funcionários
* Listar funcionários
* Buscar um funcionário por ID
* Alterar dados de um funcionário
* Excluir um funcionário
* Associar um funcionário a uma empresa existente

### 📦 Produtos

* Cadastrar produtos
* Listar produtos
* Buscar um produto por ID
* Alterar dados de um produto
* Excluir um produto

## 🔗 Relacionamento entre Empresa e Funcionário

O sistema possui um relacionamento **1-N (um para muitos)** entre `Empresa` e `Funcionário`.

Isso significa que:

* Uma empresa pode possuir vários funcionários.
* Cada funcionário pertence a uma empresa.
* O funcionário é cadastrado informando o **ID da empresa** à qual pertence.

### Exemplo

Uma empresa:

```json
{
  "id": 1,
  "nome": "Tech Solutions",
  "cnpj": "12.345.678/0001-90"
}
```

Pode possuir vários funcionários:

```json
{
  "id": 1,
  "nome": "João Silva",
  "cargo": "Desenvolvedor",
  "empresaId": 1
}
```

```json
{
  "id": 2,
  "nome": "Maria Souza",
  "cargo": "Analista",
  "empresaId": 1
}
```

Nesse exemplo, os funcionários `1` e `2` pertencem à empresa `1`.

## 🔄 Operações CRUD

A API utiliza os principais métodos HTTP:

| Método   | Operação | Descrição                    |
| -------- | -------- | ---------------------------- |
| `POST`   | Create   | Cadastra um novo registro    |
| `GET`    | Read     | Lista ou consulta registros  |
| `PUT`    | Update   | Altera um registro existente |
| `DELETE` | Delete   | Exclui um registro           |

## 🌐 Endpoints

### Empresas

```text
POST   /empresaCTR/salvarEmpresa
GET    /empresaCTR/listarTodasEmpresas
GET    /empresaCTR/editar/{id}
GET    /empresaCTR/formCadastro
DELETE /empresaCTR/excluirEmpresa/{id}
```

### Funcionários

```text
POST   /funcionarioCTR/salvarFuncionario
GET    /funcionarioCTR/listarFuncionario
GET    /funcionarioCTR/editarFuncionario/{id}
GET    /funcionarioCTR/formCadastro
DELETE /funcionarios/excluirFuncionario/{id}
```

### Produtos

```text
POST   /produtos
GET    /produtos
GET    /produtos/{id}
PUT    /produtos/{id}
DELETE /produtos/{id}
```

> Os endpoints acima representam a estrutura utilizada pela API. Caso os caminhos definidos no projeto sejam diferentes, eles devem ser ajustados de acordo com os Controllers.

## 📌 Exemplo de cadastro de funcionário

Para cadastrar um funcionário, deve ser informado o ID da empresa à qual ele pertence:

```json
{
  "nome": "Carlos Oliveira",
  "cargo": "Desenvolvedor",
  "empresaId": 1
}
```

O `empresaId` estabelece a relação entre o funcionário e sua respectiva empresa.

## 🗃️ Modelo de relacionamento

```text
EMPRESA
   │
   │ 1
   │
   │
   │ N
   ▼
FUNCIONÁRIO
```

Uma única empresa pode estar relacionada a **N funcionários**, enquanto cada funcionário está relacionado a **uma empresa**.

## ⚙️ Como executar o projeto

### 1. Clone o repositório

```bash
git clone URL_DO_SEU_REPOSITORIO
```

### 2. Acesse a pasta

```bash
cd nome-do-projeto
```

### 3. Execute a aplicação

Com Maven:

```bash
mvn spring-boot:run
```

Ou execute a classe principal da aplicação diretamente pela IDE.

## 🧪 Testando a API

A API pode ser testada utilizando ferramentas como:

* Postman
* Insomnia
* Thunder Client
* Swagger, caso configurado no projeto

Os testes podem ser realizados enviando requisições `POST`, `GET`, `PUT` e `DELETE` para os respectivos endpoints.

## 🎯 Objetivo do projeto

O projeto tem como objetivo aplicar conceitos de desenvolvimento de **APIs REST**, incluindo:

* Operações CRUD;
* Arquitetura de aplicações Spring Boot;
* Persistência de dados com JPA/Hibernate;
* Relacionamentos entre entidades;
* Requisições HTTP;
* Organização de Controllers, Services e Repositories;
* Modelagem de relacionamentos **1-N**.

## 🔮 Possíveis melhorias

* [ ] Implementar validação dos dados recebidos
* [ ] Adicionar tratamento global de exceções
* [ ] Implementar paginação
* [ ] Adicionar documentação com Swagger/OpenAPI
* [ ] Implementar autenticação e autorização
* [ ] Criar testes automatizados
* [ ] Adicionar filtros e pesquisas
* [ ] Implementar DTOs para comunicação com a API

## 👨‍💻 Autor

Desenvolvido por **Luís Guilherme** como projeto de estudo em desenvolvimento de APIs REST com Spring Boot.
