🧵 ForumHub - API REST para Fórum de Discussões








📌 Descrição

ForumHub é uma API REST desenvolvida com Spring Boot, inspirada no sistema de fórum da plataforma Alura. Permite criar, listar, editar e excluir tópicos de discussão, com autenticação, autorização e validações de negócio.

✨ Funcionalidades
✅ CRUD de Tópicos

Criar: Novo tópico

Listar: Todos os tópicos ou por ID

Atualizar: Tópico existente

Excluir: Tópico (apenas pelo autor)

🔐 Autenticação e Autorização

Login via JWT

Proteção de rotas

Acesso baseado na autoria dos tópicos

⚙️ Validações de Negócio

Campos obrigatórios

Prevenção de duplicidade

Autorização para modificar/excluir tópicos

🧾 Documentação

Swagger/OpenAPI interativo

Fácil de testar via interface web

🛠️ Tecnologias Utilizadas

Java 11

Spring Boot 2.7.18

Spring Security

Spring Data JPA

H2 Database (ambiente de dev)

JWT

Bean Validation

Swagger / OpenAPI

JUnit 5

Maven

📁 Estrutura do Projeto
src/
├── main/
│   ├── java/com/alura/forumhub/
│   │   ├── config/         # Configurações (Swagger, erros)
│   │   ├── controller/     # REST Controllers
│   │   ├── dto/            # DTOs
│   │   ├── model/          # Entidades JPA
│   │   ├── repository/     # Repositórios
│   │   ├── security/       # Segurança e JWT
│   │   └── service/        # Lógica de negócio
│   └── resources/
│       ├── application.properties
│       └── data.sql        # Dados iniciais
└── test/
    └── java/com/alura/forumhub/controller/
        └── Controller Tests

🧬 Modelo de Dados
Entidades

Usuário

id, nome, email, senha, ativo, dataCriacao

Curso

id, nome, categoria

Tópico

id, titulo, mensagem, dataCriacao, status, autor, curso

Resposta

id, mensagem, dataCriacao, solucao, autor, topico

Relacionamentos

Usuário 1:N Tópico

Curso 1:N Tópico

Usuário 1:N Resposta

Tópico 1:N Resposta

▶️ Como Executar
✔️ Pré-requisitos

Java 11+

Maven 3.6+

🚀 Passos
# 1. Clone o repositório
git clone <url-do-repositorio>
cd forumhub

# 2. Compile o projeto
./mvnw clean compile

# 3. Execute a aplicação
./mvnw spring-boot:run

🌐 Acesso

API: http://localhost:8080

Swagger: http://localhost:8080/swagger-ui.html

H2 Console: http://localhost:8080/h2-console

🛢️ Configuração H2
Parâmetro	Valor
URL	jdbc:h2:mem:forumhub
Usuário	sa
Senha	(vazio)
🔗 Endpoints da API
🔑 Autenticação

POST /login - Login e obtenção do token JWT

🧵 Tópicos

GET /topicos - Lista tópicos (paginado)

GET /topicos/{id} - Tópico por ID

POST /topicos - Criação (autenticado)

PUT /topicos/{id} - Atualização (autenticado e autor)

DELETE /topicos/{id} - Exclusão (autenticado e autor)

📦 Exemplos de Uso
🔐 Login
curl -X POST http://localhost:8080/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "usuario@email.com",
    "senha": "123456"
  }'

➕ Criar Tópico
curl -X POST http://localhost:8080/topicos \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <seu-token-jwt>" \
  -d '{
    "titulo": "Dúvida sobre Spring Boot",
    "mensagem": "Como configurar o Spring Security?",
    "cursoId": 1
  }'

📄 Listar Tópicos
curl -X GET http://localhost:8080/topicos \
  -H "Authorization: Bearer <seu-token-jwt>"

🧪 Testes

Execute os testes com:

./mvnw test


Inclui:

Integração de controllers

Autenticação/autorização

Validações e erros

✅ Validações Implementadas
Entrada

Título: obrigatório (5–200 caracteres)

Mensagem: obrigatória (mínimo 10)

Email: formato válido

Senha: obrigatória

Regra de Negócio

Sem tópicos duplicados (título + mensagem)

Somente o autor pode editar/excluir seus tópicos

JWT obrigatório (exceto login)

❗ Tratamento de Erros
Código	Descrição
400	Requisição inválida
401	Token ausente/inválido
403	Sem permissão
404	Recurso não encontrado
500	Erro interno
🔐 Segurança

Autenticação stateless com JWT

Senhas criptografadas com BCrypt

Proteção CSRF desativada (para API REST)

Headers de segurança configurados

Restrições baseadas em autoria

🤝 Contribuição

Este projeto foi desenvolvido como parte do Challenge Back End da Alura, aplicando boas práticas de APIs REST com Spring Boot.

📄 Licença

Este projeto está sob a licença MIT
