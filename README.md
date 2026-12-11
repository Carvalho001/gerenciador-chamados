# API REST — Gerenciamento de Chamados

## 1. Descrição

Projeto acadêmico desenvolvido em Java e Spring Boot para gerenciar chamados de suporte técnico. A API permite cadastrar, listar, consultar, atualizar, excluir e filtrar chamados por diferentes critérios.

Nesta segunda etapa do projeto, a aplicação foi evoluída para utilizar persistência de dados com PostgreSQL e Spring Data JPA, permitindo que os chamados permaneçam armazenados mesmo após o encerramento da aplicação.

## 2. Tecnologias utilizadas

- Java 27
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- JSON
- Postman
- pgAdmin 4

## 3. Como executar

1. Instale o JDK compatível com o projeto.
2. Instale o PostgreSQL e o pgAdmin 4.
3. Crie um banco de dados chamado `gerenciador_chamados`.
4. Clone o repositório.
5. Abra o projeto na IDE.
6. Configure as credenciais do PostgreSQL no arquivo `application.properties`.
7. Execute a classe `GerenciadorChamadosApplication`.
8. Acesse os endpoints utilizando a base `http://localhost:8081`.

### Configuração do banco de dados

No arquivo `application.properties`, configure:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/gerenciador_chamados
spring.datasource.username=postgres
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8081
```

Substitua `SUA_SENHA` pela senha configurada no PostgreSQL.

## 4. Endpoints

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/chamados` | Lista todos os chamados |
| GET | `/chamados/{id}` | Busca um chamado por ID |
| GET | `/chamados/setor?nome=financeiro` | Filtra por setor |
| GET | `/chamados/prioridade?nivel=alta` | Filtra por prioridade |
| GET | `/chamados/busca?texto=impressora` | Busca pelo título |
| GET | `/chamados/criticos` | Lista chamados de alta prioridade não resolvidos |
| GET | `/chamados/resumo` | Retorna quantidades por status e total |
| POST | `/chamados` | Cadastra um novo chamado |
| PUT | `/chamados/{id}` | Atualiza um chamado existente |
| DELETE | `/chamados/{id}` | Exclui um chamado |

### Códigos HTTP utilizados

- `200 OK`: operação realizada com sucesso.
- `201 Created`: chamado cadastrado com sucesso.
- `204 No Content`: chamado excluído com sucesso.
- `404 Not Found`: chamado não encontrado.

## 5. Funcionamento do Spring Boot

O Spring Boot inicializa a aplicação web e disponibiliza um servidor HTTP. Quando uma requisição chega, o Spring identifica o endpoint correspondente e encaminha a execução ao método do Controller associado à rota.

O Controller processa a solicitação, utiliza o Repository para acessar os dados e retorna a resposta correspondente ao cliente.

## 6. Função do Controller

O Controller recebe as requisições HTTP, interpreta os parâmetros, executa as operações necessárias e retorna as respostas em JSON.

Nesta versão, o Controller utiliza o `ChamadoRepository` para realizar as operações de consulta, cadastro, atualização e exclusão dos chamados.

Diferentemente da primeira versão, os dados não são mais mantidos em uma coleção `ArrayList`.

## 7. Persistência com Spring Data JPA e PostgreSQL

A aplicação utiliza o Spring Data JPA para realizar a comunicação entre os objetos Java e o banco de dados PostgreSQL.

A classe `Chamado` foi configurada como uma entidade JPA por meio das anotações `@Entity` e `@Table`, permitindo que seus dados sejam armazenados na tabela `chamados`.

O `ChamadoRepository` estende `JpaRepository`, disponibilizando métodos prontos para operações como salvar, consultar, atualizar e excluir registros.

Também foram criados métodos de consulta para filtrar os chamados por setor, prioridade, título e status.

Dessa forma, os dados permanecem armazenados no PostgreSQL mesmo quando a aplicação é encerrada ou reiniciada.

## 8. Diferença entre Entity e DTO

A Entity representa a estrutura dos dados que serão armazenados no banco de dados. Neste projeto, a classe `Chamado` é responsável por representar os registros da tabela `chamados`.

Os DTOs (Data Transfer Objects) são utilizados para transportar dados entre a API e o cliente, sem expor diretamente a entidade do banco de dados.

Foram criadas duas classes:

- `ChamadoRequestDTO`: recebe os dados enviados pelo cliente para cadastrar ou atualizar um chamado.
- `ChamadoResponseDTO`: organiza os dados que serão enviados pela API nas respostas.

Essa separação facilita a organização do código e o controle das informações recebidas e retornadas pela aplicação.

## 9. Cadastro, atualização e exclusão

Além das operações de consulta já existentes, a API passou a disponibilizar duas novas operações:

- **PUT:** permite atualizar os dados de um chamado existente a partir do seu ID.
- **DELETE:** permite excluir um chamado existente a partir do seu ID.

Caso o ID informado não exista, a API retorna o código HTTP `404 Not Found`.

No cadastro, a API retorna `201 Created` e o ID é gerado automaticamente pelo PostgreSQL.

## 10. Inicialização dos dados de teste

A aplicação possui uma classe chamada `DataInitializer`, responsável por inserir dez chamados fictícios no banco de dados durante a inicialização.

Antes de inserir os registros, a aplicação verifica se já existem chamados cadastrados. Caso o banco já possua registros, os dados iniciais não são inseridos novamente.

Isso evita duplicações e permite que os dados permaneçam armazenados entre as execuções da aplicação.

## 11. Testes

Os testes foram realizados utilizando o Postman, verificando os endpoints da API, os códigos HTTP retornados e as operações de cadastro, consulta, atualização e exclusão.

Também foi realizado um teste de persistência, encerrando e reiniciando a aplicação para confirmar que os chamados continuavam disponíveis no PostgreSQL.

#### Imagens de testes do Trabalho 1
![teste 1.png](imagensDeTeste/teste%201.png)

![teste 2.png](imagensDeTeste/teste%202.png)

![teste 3.png](imagensDeTeste/teste%203.png)

![teste 4.png](imagensDeTeste/teste%204.png)

![teste 5.png](imagensDeTeste/teste%205.png)

![teste 6.png](imagensDeTeste/teste%206.png)

![teste 7.png](imagensDeTeste/teste%207.png)

![teste 8.png](imagensDeTeste/teste%208.png)

![teste 9.png](imagensDeTeste/teste%209.png)

![teste 10.png](imagensDeTeste/teste%2010.png)

#### Imagens de testes do trabalho 2

![banco de dados.png](imagensDeTeste/banco%20de%20dados.png)

![teste 1 - trabalho 2.png](imagensDeTeste/teste%201%20-%20trabalho%202.png)

![teste 2 -  trabalho 2.png](imagensDeTeste/teste%202%20-%20%20trabalho%202.png)

![teste 3 - trabalho 2.png](imagensDeTeste/teste%203%20-%20trabalho%202.png)

![teste 4 - trabalho 2.png](imagensDeTeste/teste%204%20-%20trabalho%202.png)

![teste 5 - Trabalho 2.png](imagensDeTeste/teste%205%20-%20Trabalho%202.png)

![teste 6 - trabalho 2.png](imagensDeTeste/teste%206%20-%20trabalho%202.png)

![teste 7 - trabalho 2.png](imagensDeTeste/teste%207%20-%20trabalho%202.png)

![teste 8 - trabalho 2.png](imagensDeTeste/teste%208%20-%20trabalho%202.png)

![teste 9 - trabalho 2.png](imagensDeTeste/teste%209%20-%20trabalho%202.png)

![teste 10 - trabalho 2.png](imagensDeTeste/teste%2010%20-%20trabalho%202.png)

![teste 11 - trabalho 2.png](imagensDeTeste/teste%2011%20-%20trabalho%202.png)


## Aluno

### Erlan Gleidson Barbosa Carvalho

## Disciplina

### MATA76 - Linguagens para Aplicação Comercial

## Professor

### Joselito Júnior