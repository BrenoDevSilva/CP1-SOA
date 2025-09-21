# Clínica API — Spring Boot (SOA)

# Informações:

- Professor Salatiel Marinho
- Breno Silva - RM99275

API REST para gerenciamento de Pacientes, Médicos e Consultas de uma clínica, desenvolvida com Spring Boot e conectada a um banco de dados Oracle.

## Requisitos
- Java 21
- Maven 3.9+
- Acesso ao banco de dados Oracle (configurado no `application.yml`)

## Como Rodar

1. **Configuração do Banco**: O projeto está configurado para se conectar a um banco de dados Oracle. As credenciais (URL, usuário e senha) devem ser ajustadas no arquivo `src/main/resources/application.yml`.

2. **Executar a Aplicação**:
    ```bash
    mvn spring-boot:run
    ```

3. **Documentação Interativa (Swagger UI)**:
   Após iniciar a aplicação, acesse a documentação completa dos endpoints em:
   [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

## Endpoints da API com Exemplos

### Pacientes

#### 1. Criar um novo paciente
- **Endpoint**: `POST /pacientes`
- **Descrição**: Cadastra um novo paciente no sistema.
- **Exemplo de Corpo (JSON)**:
    ```json
    {
      "nome": "Ana Souza",
      "cpf": "12345678901",
      "email": "ana.souza@example.com"
    }
    ```
- **Resposta de Sucesso**: `201 Created`

#### 2. Listar pacientes
- **Endpoint**: `GET /pacientes`
- **Descrição**: Retorna uma lista paginada de todos os pacientes.
- **Exemplo de Requisição**:
  `GET http://localhost:8080/pacientes?page=0&size=10&sort=nome,asc`
- **Resposta de Sucesso**: `200 OK`

---

### Médicos

#### 1. Criar um novo médico
- **Endpoint**: `POST /medicos`
- **Descrição**: Cadastra um novo médico.
- **Exemplo de Corpo (JSON)**:
    ```json
    {
      "nome": "Dr. Ricardo Alves",
      "crm": "123456"
    }
    ```
- **Resposta de Sucesso**: `201 Created`

#### 2. Listar todos os médicos
- **Endpoint**: `GET /medicos`
- **Descrição**: Retorna uma lista paginada de todos os médicos.
- **Exemplo de Requisição**:
  `GET http://localhost:8080/medicos`
- **Resposta de Sucesso**: `200 OK`

#### 3. Buscar médico por ID
- **Endpoint**: `GET /medicos/{id}`
- **Descrição**: Retorna os detalhes de um médico específico.
- **Exemplo de Requisição**:
  `GET http://localhost:8080/medicos/1`
- **Resposta de Sucesso**: `200 OK`

#### 4. Atualizar dados de um médico
- **Endpoint**: `PUT /medicos/{id}`
- **Descrição**: Atualiza o nome de um médico existente.
- **Exemplo de Requisição**:
  `PUT http://localhost:8080/medicos/1`
- **Exemplo de Corpo (JSON)**:
    ```json
    {
      "nome": "Dr. Ricardo Alves da Silva"
    }
    ```
- **Resposta de Sucesso**: `200 OK`

#### 5. Excluir um médico
- **Endpoint**: `DELETE /medicos/{id}`
- **Descrição**: Remove um médico do sistema.
- **Exemplo de Requisição**:
  `DELETE http://localhost:8080/medicos/1`
- **Resposta de Sucesso**: `204 No Content`

---

### Consultas

#### 1. Agendar uma nova consulta
- **Endpoint**: `POST /consultas`
- **Descrição**: Agenda uma nova consulta para um paciente com um médico.
- **Exemplo de Corpo (JSON)**:
    ```json
    {
      "pacienteId": 1,
      "medicoId": 1,
      "dataHora": "2025-09-22T15:00:00"
    }
    ```
- **Resposta de Sucesso**: `201 Created`

#### 2. Cancelar uma consulta
- **Endpoint**: `DELETE /consultas/{id}`
- **Descrição**: Cancela uma consulta previamente agendada.
- **Exemplo de Requisição**:
  `DELETE http://localhost:8080/consultas/1`
- **Resposta de Sucesso**: `204 No Content`

---

### Evoluções do Projeto

Foram sugeridas 3 melhorias para o projeto, das quais uma foi implementada:

- **Cancelamento de Consultas (IMPLEMENTADO)**: Adicionada a funcionalidade para cancelar uma consulta agendada, com a regra de negócio de não permitir o cancelamento de consultas que já ocorreram.
- **Adicionar Especialidade ao Médico (Sugerido)**: Uma possível evolução seria adicionar um campo de especialidade ao médico e permitir a busca por essa especialidade.
- **Implementar Autenticação e Autorização (Sugerido)**: Para aumentar a segurança, o próximo passo seria proteger a API com Spring Security e JWT, definindo permissões para diferentes tipos de usuários.