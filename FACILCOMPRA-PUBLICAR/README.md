# FACILCOMPRA — versão 0.2 (autenticação inicial)

Marketplace em desenvolvimento: Java 21 / Spring Boot, React / Vite e PostgreSQL.

## Requisitos
- Docker Desktop instalado e iniciado.
- Conexão com a internet na primeira compilação.

## Configurar o administrador
Antes de iniciar, copie `.env.example` para `.env` na raiz e substitua todos os valores:

```env
ADMIN_EMAIL=admin@seudominio.com
ADMIN_PASSWORD=uma-senha-forte-com-12-caracteres-ou-mais
JWT_SECRET=gere-uma-chave-aleatoria-com-pelo-menos-64-caracteres
POSTGRES_PASSWORD=uma-senha-forte-para-o-banco
```

Não use os valores de exemplo em produção. O administrador é criado apenas se `ADMIN_EMAIL` e `ADMIN_PASSWORD` estiverem definidos e o e-mail ainda não existir.

## Executar
Na pasta do projeto:

```bash
docker compose up --build
```

Acesse `http://localhost:5173`. API: `http://localhost:8080`.

Para parar: `Ctrl+C`, depois `docker compose down`. Para apagar o banco local e todos os dados: `docker compose down -v`.

## Funcionalidades implementadas nesta versão
- Catálogo público de produtos.
- Cadastro e login de clientes com senha BCrypt.
- Emissão e validação de token JWT.
- Endpoint autenticado `GET /api/auth/me`.
- Papéis CUSTOMER, SELLER e ADMIN.
- Cadastro público de vendedor por `POST /api/auth/register-seller`; vendedor começa pendente e não recebe permissão de gestão.
- Criação opcional de administrador via variáveis de ambiente.
- Migrations versionadas com Flyway; Hibernate em modo `validate`.
- Checkout exige login; criação de pedido exige papel CUSTOMER ou ADMIN.
- Consulta de todos os pedidos e alteração de status restritas ao ADMIN.
- Escrita de produtos restrita ao ADMIN nesta etapa, para não permitir que vendedores alterem produtos de outras lojas antes da implementação de propriedade/isolamento por loja.
- Frontend com tela de login/cadastro, token de sessão e acesso administrativo condicionado ao papel.

## Rotas principais
- `POST /api/auth/register` — cadastro de cliente: `{ "name": "Nome", "email": "email@exemplo.com", "password": "senha-com-8-ou-mais" }`.
- `POST /api/auth/register-seller` — solicitação de conta de vendedor (aprovação ainda não implementada).
- `POST /api/auth/login` — login: `{ "email": "...", "password": "..." }`.
- `GET /api/auth/me` — perfil do usuário, requer `Authorization: Bearer <token>`.
- `GET /api/products` — catálogo público.
- `POST /api/products`, `PUT /api/products/{id}`, `DELETE /api/products/{id}` — ADMIN apenas.
- `POST /api/orders` — cliente autenticado; o checkout atual ainda não valida estoque/transação nem vincula o pedido ao usuário.
- `GET /api/orders` — cliente autenticado recebe somente pedidos vinculados ao e-mail da conta; ADMIN recebe todos.
- `PATCH /api/orders/{id}/status` — ADMIN apenas.

## Teste rápido da API
Depois de iniciar o Docker, crie um cliente:

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H 'Content-Type: application/json' \
  -d '{"name":"Cliente Teste","email":"cliente@exemplo.com","password":"SenhaForte123"}'
```

Use o token retornado para consultar o perfil:

```bash
curl http://localhost:8080/api/auth/me -H 'Authorization: Bearer COLE_O_TOKEN_AQUI'
```

## Limitações / próximos passos
- Ainda falta aprovação administrativa de vendedores e associação de produtos/lojas ao proprietário; por segurança, vendedores não podem escrever produtos nesta versão.
- Pedidos são vinculados ao e-mail da conta autenticada e o cliente consulta somente os próprios pedidos; ainda falta isolamento de pedidos por vendedor e cálculo seguro de valores/estoque no servidor.
- Falta validação transacional de estoque, cálculo de frete, cupons e integração de pagamentos reais (Pix/cartão/split).
- O painel web ainda é básico e precisa de fluxo de aprovação e gestão por vendedor.
- Não publicar em produção antes de implementar rate limiting, HTTPS, política LGPD, gestão de segredos, testes automatizados, auditoria e revisão de segurança.
- Capacitor ainda não foi adicionado. A interface é responsiva no navegador; empacotamento Android/iOS é uma etapa posterior. Para compilar iOS é necessário macOS com Xcode.
