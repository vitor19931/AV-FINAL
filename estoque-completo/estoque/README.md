# Controle de Estoque — Spring Boot + MySQL

Sistema web de controle de estoque com autenticação, categorias, produtos, movimentações de entrada/saída e histórico.


## Arquitetura (pacotes em `src/main/java/com/senai/estoque`)

model | Entidades JPA: `Usuario`, `Categoria`, `Produto`, `Movimentacao`, `TipoMovimentacao` |
`repository | Interfaces Spring Data JPA |
service | Regras de negócio e transações |
|controller | API REST (`/api/...`) |
config` | `SecurityConfig` (BCrypt, login por formulário, logout) |
dto / `exception` | Objetos de entrada/saída com validação e tratamento de erros |

Front-end em `src/main/resources/static` (`*.html`, `css/estilo.css`, `js/app.js`).

## Pré-requisitos

- JDK 17 ou superior
- MySQL 8 em execução (porta 3306)
- Maven (ou use o `mvnw` incluído)

## Como configurar e executar

1. **Banco de dados** — execute o script `banco/script_estoque_senai.sql` no MySQL Workbench ou pelo terminal:
   ```bash
   mysql -u root -p < banco/script_estoque_senai.sql
   ```
   (Opcional: a aplicação também cria o banco/tabelas sozinha com `ddl-auto=update`.)
2. **Credenciais** — em `src/main/resources/application.properties` ajuste, se necessário:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=SUA_SENHA
   ```
3. **Executar**
   ```bash
   ./mvnw spring-boot:run        
   mvnw.cmd spring-boot:run      
   ```
   ou rode a classe `EstoqueApplication` pela IDE.
4. **Acessar** `http://localhost:8080` → será redirecionado ao login.
5. Clique em **Cadastre-se**, crie um usuário e faça login.

## Fluxo sugerido de uso

1. Cadastre uma ou mais **Categorias**.
2. Cadastre **Produtos** (o usuário responsável é o usuário logado).
3. Em **Movimentações**, registre entradas e saídas.
4. Consulte o **Histórico**.

## Requisitos atendidos

| Requisito | Onde |
|---|---|
| RF01 Login / logout / mensagem de erro | `SecurityConfig`, `login.html` |
| RF02 Cadastro de usuários (BCrypt, login único) | `UsuarioService`, `cadastro.html` |
| RF03 CRUD de categorias (bloqueia exclusão com produtos) | `CategoriaService`, `categorias.html` |
| RF04 Produto com categoria e usuário responsável automático | `ProdutoService.cadastrar` |
| RF05 CRUD + pesquisa por nome de produtos | `ProdutoService`, `produtos.html` |
| RF06 Movimentação (entrada/saída, quantidade > 0, sem saída acima do estoque, transação única) | `MovimentacaoService.registrar` (`@Transactional` + lock pessimista) |
| RF07 Histórico | `historico.html`, `GET /api/movimentacoes` |

## Endpoints da API (requerem autenticação, exceto `POST /api/usuarios`)

| Método | Rota | Descrição |
|---|---|---|
| POST | `/api/usuarios` | Cadastrar usuário |
| GET | `/api/usuarios/me` | Usuário logado |
| GET/POST | `/api/categorias` | Listar (`?nome=`) / cadastrar |
| GET/PUT/DELETE | `/api/categorias/{id}` | Buscar / alterar / excluir |
| GET/POST | `/api/produtos` | Listar (`?nome=`) / cadastrar |
| GET/PUT/DELETE | `/api/produtos/{id}` | Buscar / alterar / excluir |
| GET/POST | `/api/movimentacoes` | Histórico (`?produto=`) / registrar |

## Documentação do banco

- Modelo lógico: `docs/MODELO_LOGICO.md`
- Modelo físico: `banco/script_estoque_senai.sql`
