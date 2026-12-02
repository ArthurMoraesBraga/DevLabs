# 🎓 Sistema de Matrículas 👨‍💻

> [!NOTE]
> Sistema web para gestão de matrículas acadêmicas de um semestre: a secretaria mantém cursos, disciplinas, professores e alunos e gerencia os períodos de matrícula; o aluno se matricula em disciplinas (respeitando limites e vagas) e é cobrado ao confirmar; o professor acompanha os alunos de cada turma.

<p align="center">
  <img src="docs/diagramas/img/arquitetura.svg" alt="Logo / Arquitetura do Sistema de Matrículas" width="420"/>
</p>

Trabalho **LAB03** da disciplina **DIAW — Desenvolvimento e Integração de Aplicações Web**, Engenharia de Software, **PUC Minas**. Prof. **João Paulo Carneiro Aramuni**.

---

## 🚧 Status do Projeto

> ✅ Concluído — backend, frontend, diagramas e documentação.

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.x-brightgreen)
![Maven](https://img.shields.io/badge/Maven-Wrapper-blue)
![React](https://img.shields.io/badge/React-18-61dafb)
![Vite](https://img.shields.io/badge/Vite-6-646cff)
![MongoDB](https://img.shields.io/badge/MongoDB-Atlas-47A248)
![License](https://img.shields.io/badge/license-MIT-black)

---

## ▪ Índice

- [🔗 Links Úteis](#-links-úteis)
- [📝 Sobre o Projeto](#-sobre-o-projeto)
- [▪ Histórias de Usuário](#-histórias-de-usuário)
- [▪ Modelos UML](#-modelos-uml)
- [· Funcionalidades Principais](#-funcionalidades-principais)
- [🛠 Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [🏗 Arquitetura](#-arquitetura)
- [📏 Regras de Negócio](#-regras-de-negócio)
- [🔧 Instalação e Execução](#-instalação-e-execução)
- [🔑 Variáveis de Ambiente](#-variáveis-de-ambiente)
- [🍃 Configuração do MongoDB Atlas](#-configuração-do-mongodb-atlas)
- [⚡ Como Executar](#-como-executar)
- [👤 Usuários de Teste](#-usuários-de-teste)
- [🌐 Endpoints da API](#-endpoints-da-api)
- [📂 Estrutura de Pastas](#-estrutura-de-pastas)
- [🎥 Demonstração](#-demonstração)
- [🧪 Testes](#-testes)
- [▪ Documentações Utilizadas](#-documentações-utilizadas)
- [👥 Autores](#-autores)
- [🤝 Contribuição](#-contribuição)
- [🙏 Agradecimentos](#-agradecimentos)
- [⚖ Licença](#-licença)

---

## 🔗 Links Úteis

- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring Data MongoDB](https://spring.io/projects/spring-data-mongodb)
- [MongoDB Atlas](https://www.mongodb.com/atlas)
- [React](https://react.dev/)
- [Vite](https://vite.dev/)
- [Template de README do professor](https://github.com/joaopauloaramuni/desenvolvimento-e-integracao-de-aplicacoes-web/blob/main/TEMPLATES/template_README.md)

---

## 📝 Sobre o Projeto

**Contexto acadêmico.** Este projeto é o trabalho prático **LAB03** da disciplina DIAW (Engenharia de Software — PUC Minas), que exercita o desenvolvimento e a integração de uma aplicação web full stack com autenticação, regras de negócio e persistência em banco de dados na nuvem.

**Problema.** A cada semestre, uma instituição precisa organizar a oferta de disciplinas e processar as matrículas dos alunos, respeitando limites (quantidade de disciplinas por aluno, capacidade das turmas), prazos (período de matrícula) e integrações (cobrança das disciplinas cursadas). Fazer isso manualmente é trabalhoso e sujeito a erros.

**Solução.** Um sistema web com três perfis de acesso (Secretaria, Aluno e Professor), no qual:

- A **secretaria** mantém o cadastro (cursos, disciplinas, professores e alunos), gera o currículo do semestre e controla os períodos de matrícula, encerrando-os quando necessário.
- O **aluno** escolhe suas disciplinas (até 4 obrigatórias e 2 optativas), respeitando vagas e prazos, e confirma a matrícula — o que dispara a cobrança do semestre.
- O **professor** consulta os alunos matriculados em cada disciplina que leciona.

Todas as regras de negócio são validadas no **back-end** (camada de serviço), e o sistema integra-se a um **sistema de cobranças** (simulado) que registra as cobranças geradas.

---

## ▪ Histórias de Usuário

### Autenticação (todos os perfis)

**H01 — Login.** Como **usuário** (aluno, professor ou secretaria), quero **entrar com login e senha**, para **acessar as funcionalidades do meu perfil com segurança**.
- *Critérios:* a senha é validada contra o hash BCrypt; em caso de credenciais inválidas, exibe mensagem de erro clara; em caso de sucesso, recebo um token JWT e sou redirecionado ao painel do meu perfil.

### Aluno

**H02 — Matricular em disciplina.** Como **aluno**, quero **me matricular em disciplinas do semestre**, para **cursá-las**.
- *Critérios:* posso me matricular em no máximo **4 obrigatórias** e **2 optativas**; ao exceder, recebo erro com mensagem clara; só consigo matricular com o período aberto e se houver vaga.

**H03 — Não matricular duas vezes.** Como **aluno**, quero **ser impedido de me matricular duas vezes na mesma disciplina no mesmo semestre**, para **evitar duplicidade**.
- *Critérios:* tentar repetir a matrícula retorna erro; a interface marca a disciplina como "já matriculado".

**H04 — Cancelar matrícula.** Como **aluno**, quero **cancelar uma matrícula feita antes**, para **ajustar minha grade durante o período**.
- *Critérios:* o cancelamento só é permitido com o período aberto; a vaga volta a ficar disponível.

**H05 — Confirmar matrícula e ser cobrado.** Como **aluno**, quero **confirmar a matrícula do semestre**, para **gerar a cobrança das disciplinas que vou cursar**.
- *Critérios:* a confirmação notifica o sistema de cobranças, que registra aluno, semestre, disciplinas, valor total e data; a cobrança aparece na tela "Minhas cobranças".

**H06 — Ver vagas das disciplinas.** Como **aluno**, quero **ver quantas vagas cada disciplina tem (x/60)**, para **decidir em quais me matricular**.
- *Critérios:* cada disciplina mostra uma barra de vagas; disciplinas lotadas ou fora do período ficam bloqueadas, com aviso.

### Professor

**H07 — Consultar alunos da disciplina.** Como **professor**, quero **ver os alunos matriculados em cada disciplina que leciono**, para **acompanhar minhas turmas**.
- *Critérios:* vejo apenas as minhas disciplinas; ao abrir uma, vejo a lista de alunos com tipo de matrícula e data.

### Secretaria

**H08 — Manter cadastros (CRUD).** Como **secretaria**, quero **cadastrar, editar e excluir cursos, disciplinas, professores e alunos**, para **manter os dados do semestre.**
- *Critérios:* operações de CRUD completas; logins duplicados são rejeitados; senhas são salvas com hash BCrypt.

**H09 — Gerar currículo.** Como **secretaria**, quero **gerar o currículo de um curso para o semestre**, para **organizar as disciplinas ofertadas**.
- *Critérios:* o currículo reúne as disciplinas do curso naquele semestre.

**H10 — Gerenciar período de matrícula.** Como **secretaria**, quero **abrir e encerrar períodos de matrícula**, para **controlar quando os alunos podem se matricular**.
- *Critérios:* fora do período, matrícula e cancelamento são bloqueados.

**H11 — Encerrar período (ativar/cancelar disciplinas).** Como **secretaria**, quero **encerrar o período**, para **ativar as disciplinas com alunos suficientes e cancelar as demais**.
- *Critérios:* ao encerrar, disciplina com **≥ 3 alunos** fica **ATIVA**; com **< 3** fica **CANCELADA**.

**H12 — Acompanhar indicadores e cobranças.** Como **secretaria**, quero **ver indicadores (alunos, disciplinas, matrículas, lotadas) e a lista de cobranças geradas**, para **ter visão geral do semestre**.
- *Critérios:* painel com os números principais e tela com todas as cobranças.

### Sistema de Cobranças

**H13 — Receber notificação de cobrança.** Como **sistema de cobranças**, quero **ser notificado quando um aluno confirma a matrícula**, para **registrar a cobrança das disciplinas do semestre**.
- *Critérios:* a notificação grava uma cobrança (aluno, semestre, disciplinas, valor, data) no MongoDB, que fica visível nas telas da secretaria e do aluno.

---

## ▪ Modelos UML

Fontes (PlantUML `.puml`) e imagens exportadas estão em [`docs/diagramas/`](docs/diagramas). Há também uma versão em **Mermaid** que renderiza direto no GitHub em [`docs/diagramas/diagramas.mermaid.md`](docs/diagramas/diagramas.mermaid.md).

### Diagrama de Casos de Uso

![Diagrama de Casos de Uso](docs/diagramas/img/casos-de-uso.png)

### Diagrama de Classes

![Diagrama de Classes](docs/diagramas/img/classes.png)

### Diagrama de Arquitetura / Componentes

![Diagrama de Arquitetura](docs/diagramas/img/arquitetura.png)

### Diagramas de Sequência (login e matrícula)

![Sequência de Login](docs/diagramas/img/sequencia-login.png)

![Sequência de Matrícula](docs/diagramas/img/sequencia-matricula.png)

---

## · Funcionalidades Principais

- 🔐 Login com usuário e senha (JWT) para os três perfis.
- 🧑‍💼 **Secretaria:** painel de indicadores; CRUD de cursos, disciplinas, professores e alunos; períodos de matrícula (abrir/encerrar); geração de currículo; lista de cobranças.
- 🎓 **Aluno:** disciplinas disponíveis em cards com barra de vagas; seleção de 4 obrigatórias + 2 optativas; resumo da matrícula; cancelamento; confirmação que gera cobrança.
- 👨‍🏫 **Professor:** lista das disciplinas que leciona e alunos matriculados em cada uma.
- 🔗 Integração com sistema de cobranças (simulado) persistindo no MongoDB.

---

## 🛠 Tecnologias Utilizadas

**Front-end**
- React 18 + Vite 6 (JavaScript)
- React Router (rotas protegidas por perfil)
- Axios (interceptor de JWT e tratamento de 401)
- CSS puro (sem Tailwind / bibliotecas de UI)

**Back-end**
- Java 25 (JDK 25)
- Spring Boot 4.0.x (Spring Web MVC)
- Spring Data MongoDB
- Spring Security + JWT (stateless) com `jjwt`
- Bean Validation (`jakarta.validation`)
- Apache Maven (com Maven Wrapper)

**Banco de dados**
- MongoDB Atlas (nuvem), via Spring Data MongoDB

**Autenticação**
- Login com usuário e senha; senhas com hash **BCrypt**; autorização por perfil via JWT

**Testes**
- JUnit 5 + Mockito (regras de negócio)

---

## 🏗 Arquitetura

O back-end segue arquitetura em **camadas**:

```
controller  ->  service  ->  repository  ->  MongoDB Atlas
   (REST)       (regras)     (Spring Data)
```

- **controller** — expõe os endpoints REST, recebe/retorna DTOs e aplica validação.
- **service** — concentra **todas as regras de negócio** (limites, vagas, período, cobrança).
- **repository** — `MongoRepository` do Spring Data MongoDB.
- **model** — entidades de domínio (com métodos de domínio) e enums.
- **dto** — objetos de transporte (entrada/saída), para não expor as entidades nem a senha.
- **security** — Spring Security + filtro JWT, `UserDetailsService` e autorização por perfil.
- **config** — segurança, CORS e seed inicial (`DataSeeder`).
- **exception** — exceções de negócio + `@RestControllerAdvice` com resposta JSON `{ "mensagem": "..." }`.

**Padrões utilizados**
- **Repository** — abstração do acesso a dados (Spring Data MongoDB).
- **Service Layer** — regras de negócio isoladas dos controllers.
- **DTO** — desacopla a API do modelo persistido e protege dados sensíveis.
- **Strategy/Interface** — `SistemaCobranca` (interface) + `SistemaCobrancaImpl`, permitindo trocar a implementação da cobrança.

**Fluxo de dados (matrícula + cobrança).** O aluno chama `POST /api/aluno/matriculas`; o `MatriculaService` valida período, duplicidade, vagas e limites, grava a matrícula e atualiza a disciplina. Ao confirmar o semestre (`POST /api/aluno/matriculas/confirmar`), o service chama `SistemaCobranca.notificar(...)`, que grava a cobrança no MongoDB.

**Decisões.**
- Os usuários (`Aluno`, `Professor`, `Secretaria`) herdam de `Usuario` e são persistidos na mesma coleção `usuarios` (o Spring Data grava um campo `_class` para distinguir o tipo).
- Relacionamentos "ricos" usam `@DBRef` (ex.: `Disciplina.professor`, `Disciplina.curso`, `Aluno.curso`); já `Matricula` guarda ids + campos denormalizados (nome, código, valor) para consultas e exibição simples.
- A `Matricula` mantém um contador `totalMatriculados` na `Disciplina` para avaliar lotação (60) e o mínimo (3) com eficiência.

---

## 📏 Regras de Negócio

1. A secretaria gera o currículo de cada semestre e mantém (CRUD) disciplinas, professores, alunos e cursos.
2. Cada curso tem nome, número de créditos e é composto por várias disciplinas.
3. O aluno pode se matricular em no máximo **4 obrigatórias** (1ª opção) e **2 optativas** por semestre; exceder retorna erro com mensagem clara.
4. Existem períodos de matrícula (data início/fim, por semestre); matrícula e cancelamento só são permitidos dentro de um período **aberto**.
5. Durante o período, o aluno pode se matricular e cancelar matrículas feitas antes.
6. Cada disciplina aceita no máximo **60 alunos**; ao chegar a 60, fica **LOTADA** e as inscrições são encerradas automaticamente.
7. Ao encerrar o período (ação da secretaria), a disciplina com **≥ 3 alunos** fica **ATIVA** e a com **< 3** fica **CANCELADA**.
8. Ao confirmar a matrícula do semestre, o sistema notifica o **sistema de cobranças**, que registra uma cobrança (aluno, semestre, disciplinas, valor, data) no MongoDB.
9. O professor acessa o sistema para ver os alunos matriculados em cada disciplina que leciona.
10. Todo usuário tem senha validada no login; as senhas ficam com **hash BCrypt**, nunca em texto puro.
11. Um aluno não pode se matricular duas vezes na mesma disciplina no mesmo semestre.

---

## 🔧 Instalação e Execução

### Pré-requisitos

- **JDK 25** instalado (`java -version` deve mostrar 25).
- **Node.js LTS** (18+; testado com Node 24) e **npm**.
- **Maven Wrapper** já incluído (`mvnw` / `mvnw.cmd`) — não precisa instalar o Maven.
- Conta no **MongoDB Atlas** com um cluster criado.

### Clonar e preparar

```bash
git clone <url-do-repositorio>
cd sistema-de-matriculas

# instala dependências do frontend (e a do monorepo para o "npm run all")
npm run setup
```

---

## 🔑 Variáveis de Ambiente

### Back-end (`backend/`)

| Variável      | Descrição                                            | Exemplo                                                                             |
| ------------- | ---------------------------------------------------- | ----------------------------------------------------------------------------------- |
| `MONGODB_URI` | String de conexão do MongoDB Atlas                   | `mongodb+srv://arthurmbaam_db_user:<db_password>@arthurmoraes.txvukfs.mongodb.net/` |
| `JWT_SECRET`  | Chave secreta para assinar os tokens JWT (longa)     | `troque_por_uma_chave_longa_e_segura`                                               |

String de conexão a usar no back-end:

```
MONGODB_URI=mongodb+srv://arthurmbaam_db_user:<db_password>@arthurmoraes.txvukfs.mongodb.net/
```

> ⚠️ **Substitua `<db_password>` pela senha do usuário do banco (sem os sinais `< >`). Não faça commit da senha.**

Modelo pronto em [`backend/.env.example`](backend/.env.example) e [`backend/src/main/resources/application.properties.example`](backend/src/main/resources/application.properties.example).

**Como definir as variáveis:**

**Windows (PowerShell):**
```powershell
$env:MONGODB_URI = "mongodb+srv://arthurmbaam_db_user:SUA_SENHA@arthurmoraes.txvukfs.mongodb.net/"
$env:JWT_SECRET  = "troque_por_uma_chave_longa_e_segura"
```

**Linux / macOS (bash/zsh):**
```bash
export MONGODB_URI="mongodb+srv://arthurmbaam_db_user:SUA_SENHA@arthurmoraes.txvukfs.mongodb.net/"
export JWT_SECRET="troque_por_uma_chave_longa_e_segura"
```

**IntelliJ IDEA:** Run → Edit Configurations → (classe `SistemaMatriculasApplication`) → *Environment variables* → adicione `MONGODB_URI` e `JWT_SECRET`.

**VS Code:** crie um `.env` (não versionado) ou defina as variáveis no terminal antes de `./mvnw spring-boot:run`; para debug, use `env` no `launch.json`.

### Front-end (`frontend/`)

| Variável       | Descrição                | Exemplo                       |
| -------------- | ------------------------ | ----------------------------- |
| `VITE_API_URL` | URL base da API REST     | `http://localhost:8080/api`   |

Modelo em [`frontend/.env.example`](frontend/.env.example). O valor padrão já é `http://localhost:8080/api`.

---

## 🍃 Configuração do MongoDB Atlas

1. Crie uma conta e um **cluster** gratuito em [mongodb.com/atlas](https://www.mongodb.com/atlas).
2. Em **Database Access**, crie um **usuário do banco** com senha (ex.: `arthurmbaam_db_user`). Guarde a senha.
3. Em **Network Access**, libere o seu IP (ou `0.0.0.0/0` para testes) para permitir a conexão.
4. Em **Clusters → Connect → Drivers**, copie a **connection string** (formato `mongodb+srv://...`).
5. Defina a variável `MONGODB_URI` com essa string, substituindo `<db_password>` pela senha real.
6. Não é preciso criar coleções manualmente: o **seed** cria os dados iniciais automaticamente na primeira execução, se o banco estiver vazio. O nome do banco usado é `sistema_matriculas`.

> O back-end lê a URI de `spring.data.mongodb.uri=${MONGODB_URI}` e o banco de `spring.data.mongodb.database=sistema_matriculas`.

---

## ⚡ Como Executar

Defina as variáveis de ambiente do back-end (seção acima) e então:

**Terminal 1 — back-end:**
```bash
cd backend
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```
API em **http://localhost:8080**.

**Terminal 2 — front-end:**
```bash
cd frontend
npm install
npm run dev
```
App em **http://localhost:5173**.

### Rodar tudo junto (um comando)

Na raiz do projeto, depois de `npm run setup`:

```bash
npm run all
```
Sobe o back-end e o front-end ao mesmo tempo (via `concurrently`). Em Linux/macOS use `npm run all:unix`.

> Mesmo com `npm run all`, as variáveis `MONGODB_URI` e `JWT_SECRET` precisam estar definidas no ambiente onde o back-end sobe.

---

## 👤 Usuários de Teste

Criados pelo seed na primeira execução (senha padrão: `123456`).

| Login         | Senha    | Perfil      |
| ------------- | -------- | ----------- |
| `secretaria`  | `123456` | SECRETARIA  |
| `professor1`  | `123456` | PROFESSOR   |
| `professor2`  | `123456` | PROFESSOR   |
| `aluno1`      | `123456` | ALUNO       |
| `aluno2`      | `123456` | ALUNO       |
| `aluno3`      | `123456` | ALUNO       |
| `aluno4`      | `123456` | ALUNO       |

O seed também cria 1 curso, 8 disciplinas (6 obrigatórias + 2 optativas) e 1 período de matrícula aberto.

---

## 🌐 Endpoints da API

Base: `http://localhost:8080/api`

### Autenticação

| Método | Rota          | Perfil  | Descrição                                        |
| ------ | ------------- | ------- | ------------------------------------------------ |
| POST   | `/auth/login` | público | Autentica e retorna `{ token, nome, perfil }`    |

### Aluno (`ALUNO`)

| Método | Rota                                  | Descrição                                       |
| ------ | ------------------------------------- | ----------------------------------------------- |
| GET    | `/aluno/disciplinas?semestre=`        | Disciplinas disponíveis no semestre             |
| GET    | `/aluno/matriculas?semestre=`         | Minhas matrículas no semestre                   |
| POST   | `/aluno/matriculas`                   | Matricular em uma disciplina                    |
| DELETE | `/aluno/matriculas/{id}`              | Cancelar uma matrícula                          |
| POST   | `/aluno/matriculas/confirmar?semestre=` | Confirmar matrícula e gerar cobrança          |
| GET    | `/aluno/cobrancas`                    | Minhas cobranças                                |

### Professor (`PROFESSOR`)

| Método | Rota                                          | Descrição                                |
| ------ | --------------------------------------------- | ---------------------------------------- |
| GET    | `/professor/disciplinas`                      | Disciplinas que leciono                  |
| GET    | `/professor/disciplinas/{id}/alunos`          | Alunos matriculados na disciplina        |

### Secretaria (`SECRETARIA`)

| Método | Rota                                        | Descrição                                   |
| ------ | ------------------------------------------- | ------------------------------------------- |
| GET    | `/secretaria/dashboard`                     | Indicadores do painel                       |
| GET/POST/PUT/DELETE | `/secretaria/cursos[/{id}]`    | CRUD de cursos                              |
| GET/POST/PUT/DELETE | `/secretaria/disciplinas[/{id}]` | CRUD de disciplinas                       |
| GET/POST/PUT/DELETE | `/secretaria/professores[/{id}]` | CRUD de professores                       |
| GET/POST/PUT/DELETE | `/secretaria/alunos[/{id}]`    | CRUD de alunos                              |
| GET/POST/PUT/DELETE | `/secretaria/periodos[/{id}]`  | CRUD de períodos de matrícula               |
| POST   | `/secretaria/periodos/{id}/encerrar`        | Encerrar período (ativa/cancela disciplinas)|
| GET/POST | `/secretaria/curriculos`                  | Listar / gerar currículo                    |
| GET    | `/secretaria/curriculos/{semestre}/{cursoId}` | Consultar currículo                     |
| GET    | `/secretaria/cobrancas`                     | Listar cobranças geradas                    |

Erros seguem o formato JSON `{ "mensagem": "..." }` com o status HTTP adequado.

---

## 📂 Estrutura de Pastas

```
sistema-de-matriculas/
├── backend/                      # Spring Boot + Maven
│   ├── mvnw / mvnw.cmd           # Maven Wrapper
│   ├── pom.xml
│   ├── .env.example              # modelo das variáveis de ambiente
│   └── src/
│       ├── main/java/br/pucminas/matriculas/
│       │   ├── config/           # SecurityConfig, DataSeeder (seed)
│       │   ├── controller/       # AuthController, Aluno/Professor/SecretariaController
│       │   ├── dto/              # DTOs de entrada/saída
│       │   ├── exception/        # exceções + @RestControllerAdvice
│       │   ├── model/            # Usuario, Aluno, Professor, Secretaria, Curso,
│       │   │   └── enums/        #   Disciplina, Matricula, Periodo, Curriculo, Cobranca + enums
│       │   ├── repository/       # MongoRepository
│       │   ├── security/         # JWT, filtro, UserDetails
│       │   └── service/          # regras de negócio + SistemaCobranca
│       ├── main/resources/
│       │   ├── application.properties
│       │   └── application.properties.example
│       └── test/java/...         # testes JUnit 5 + Mockito
├── frontend/                     # React + Vite
│   ├── .env.example
│   └── src/
│       ├── components/           # Layout, RotaProtegida, Modal, Alerta, Badge...
│       ├── context/              # AuthContext
│       ├── hooks/                # useLista
│       ├── pages/                # Login + secretaria/ + aluno/ + professor/
│       ├── services/             # api.js (Axios + interceptor JWT)
│       ├── styles/               # global.css
│       ├── App.jsx               # rotas
│       └── main.jsx
├── docs/
│   └── diagramas/                # .puml + Mermaid + img/ (PNG/SVG) + versoes/
├── package.json                  # scripts do monorepo (npm run all)
├── .gitignore
└── README.md
```

---

## 🎥 Demonstração

> Adicione aqui os prints de cada tela.

| Tela                         | Print |
| ---------------------------- | ----- |
| Login                        | _(adicionar)_ |
| Painel da Secretaria         | _(adicionar)_ |
| CRUD de Disciplinas          | _(adicionar)_ |
| Períodos de Matrícula        | _(adicionar)_ |
| Cobranças                    | _(adicionar)_ |
| Matrícula (Aluno)            | _(adicionar)_ |
| Minhas Cobranças (Aluno)     | _(adicionar)_ |
| Disciplinas do Professor     | _(adicionar)_ |

---

## 🧪 Testes

Os testes unitários (JUnit 5 + Mockito) cobrem as regras de negócio.

```bash
cd backend
./mvnw test          # Windows: mvnw.cmd test
```

Para gerar o pacote (compila + testes):

```bash
./mvnw clean package
```

**O que os testes cobrem:**

| Teste                            | Regra verificada                                                        |
| -------------------------------- | ----------------------------------------------------------------------- |
| `MatriculaServiceTest`           | Matrícula válida; limite de 4 obrigatórias; limite de 2 optativas; disciplina lotada (60); 60ª matrícula deixa LOTADA; bloqueio fora do período; matrícula duplicada; confirmação que notifica a cobrança; confirmar sem matrículas. |
| `PeriodoMatriculaServiceTest`    | Encerrar período: ≥ 3 alunos → ATIVA, < 3 → CANCELADA; não encerrar período já encerrado. |
| `SistemaCobrancaImplTest`        | Notificação de cobrança soma os valores e persiste; método de domínio `Aluno.matricular()`. |

---

## ▪ Documentações Utilizadas

- [Spring Boot — Reference Documentation](https://docs.spring.io/spring-boot/index.html)
- [Spring Data MongoDB — Reference](https://docs.spring.io/spring-data/mongodb/reference/)
- [MongoDB Atlas — Documentation](https://www.mongodb.com/docs/atlas/)
- [Spring Security](https://docs.spring.io/spring-security/reference/)
- [React — Documentação](https://react.dev/learn)
- [Vite — Guide](https://vite.dev/guide/)
- [JJWT (Java JWT)](https://github.com/jwtk/jjwt)

---

## 👥 Autores

| Nome            | Função                | Contato |
| --------------- | --------------------- | ------- |
| _(seu nome)_    | Desenvolvimento full stack | _(e-mail / GitHub)_ |

> Preencha com os dados dos integrantes do grupo.

---

## 🤝 Contribuição

1. Faça um fork do projeto.
2. Crie uma branch: `git checkout -b minha-feature`.
3. Commit: `git commit -m "feat: minha feature"`.
4. Push: `git push origin minha-feature`.
5. Abra um Pull Request.

---

## 🙏 Agradecimentos

- Ao **Prof. João Paulo Carneiro Aramuni**, pela orientação na disciplina DIAW.
- À **PUC Minas** e aos colegas de curso.
- Às comunidades de **Spring**, **React** e **MongoDB** pela documentação e exemplos.

---

## ⚖ Licença

Este projeto é distribuído sob a **[Licença MIT](https://opensource.org/licenses/MIT)**.
