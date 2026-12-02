<div align="center">

<h1>🎓 Academus — Sistema de Matrículas 📚</h1>

<p>
  Sistema web para gestão das matrículas de um semestre: a secretaria mantém
  cursos, disciplinas, professores e alunos e controla os períodos de matrícula;
  o aluno se matricula respeitando limites e vagas e é cobrado ao confirmar;
  o professor acompanha os alunos de cada turma.
</p>

<div align="center">
  <img
    src="https://visitor-badge.laobi.icu/badge?page_id=ArthurMoraesBraga.SistemaDeMatriculas"
    alt="Contador de visitas"
  />
  <br>
  <img
    src="https://skillicons.dev/icons?i=react,vite,java,spring,maven,mongodb,git,github"
    alt="Tecnologias utilizadas"
  />
</div>

<p>
  <strong>React • Vite • Java • Spring Boot • Spring Data MongoDB • MongoDB Atlas • JWT</strong>
</p>

</div>

---

<table>
  <tr>
    <td width="800px">
      <div align="justify">
        O <b>Sistema de Matrículas</b> foi desenvolvido no <b>Laboratório 03</b> da disciplina <b>Desenvolvimento e Integração de Aplicações Web (DIAW)</b> do curso de <b>Engenharia de Software da PUC Minas</b>, sob orientação do <a href="https://github.com/joaopauloaramuni">Prof. Dr. João Paulo Aramuni</a>. O sistema informatiza as matrículas de uma universidade: a <i>secretaria</i> gera o currículo do semestre e mantém disciplinas, professores, alunos e cursos; os <i>alunos</i> se matriculam em até <b>4 disciplinas obrigatórias e 2 optativas</b> durante o período de matrícula; e os <i>professores</i> consultam os alunos de cada disciplina. Cada disciplina aceita até <b>60 alunos</b> e só é <b>ativada</b> se tiver pelo menos <b>3 inscritos</b> ao fim do período. Ao confirmar a matrícula, o <b>sistema de cobranças</b> é notificado. O back-end usa <b>Spring Boot</b> em camadas com persistência no <b>MongoDB Atlas</b> via <b>Spring Data MongoDB</b>, e o front-end usa <b>React + Vite</b>.
      </div>
    </td>
    <td>
      <div>
        <img src="https://joaopauloaramuni.github.io/image/logo_ES_vertical.png" alt="Logo Engenharia de Software PUC Minas" width="120px"/>
      </div>
    </td>
  </tr>
</table>

---

## 🚧 Status do Projeto

[![Versão](https://img.shields.io/badge/Versão-v1.0.0-blue?style=for-the-badge)](#) ![Status](https://img.shields.io/badge/Status-Funcional-269B65?style=for-the-badge) ![Java](https://img.shields.io/badge/Java-25-007ec6?style=for-the-badge&logo=openjdk&logoColor=white) ![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.x-007ec6?style=for-the-badge&logo=springboot&logoColor=white) ![Maven](https://img.shields.io/badge/Maven-Wrapper-007ec6?style=for-the-badge&logo=apachemaven&logoColor=white) ![React](https://img.shields.io/badge/React-18-007ec6?style=for-the-badge&logo=react&logoColor=white) ![Vite](https://img.shields.io/badge/Vite-6-007ec6?style=for-the-badge&logo=vite&logoColor=white) ![MongoDB](https://img.shields.io/badge/MongoDB-Atlas-47A248?style=for-the-badge&logo=mongodb&logoColor=white) ![Licença](https://img.shields.io/badge/Licença-MIT-007ec6?style=for-the-badge&logo=opensourceinitiative)

| Etapa do laboratório | Situação |
| :--- | :---: |
| Modelo de Análise (Casos de Uso + Histórias de Usuário no README) | ✅ Concluída |
| Projeto Estrutural (Diagrama de Classes + projeto Spring Boot com classes, atributos e métodos) | ✅ Concluída |
| Autenticação (login de alunos, professores e secretaria com validação de senha) | ✅ Concluída |
| Protótipo: matrícula, cancelamento, vagas e cobrança | ✅ Concluído |
| Persistência no MongoDB Atlas via Spring Data MongoDB | ✅ Concluída |
| Testes unitários das regras de negócio (JUnit 5 + Mockito) | ✅ Concluídos |
| Correção dos diagramas conforme feedback em aula | 🔄 Contínua |

---

## 📚 Índice
- [Links Úteis](#-links-úteis)
- [Sobre o Projeto](#-sobre-o-projeto)
- [Funcionalidades Principais](#-funcionalidades-principais)
- [Histórias de Usuário](#-histórias-de-usuário)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Arquitetura](#-arquitetura)
  - [Diagramas](#diagramas)
- [Instalação e Execução](#-instalação-e-execução)
  - [Pré-requisitos](#pré-requisitos)
  - [Variáveis de Ambiente](#-variáveis-de-ambiente)
    - [1 Back-end (Spring Boot)](#1-back-end-spring-boot)
    - [2 Front-end (React, Vite)](#2-front-end-react-vite)
  - [Instalação de Dependências](#-instalação-de-dependências)
    - [Front-end (React)](#front-end-react)
    - [Back-end (Spring Boot)](#back-end-spring-boot)
  - [Inicialização do Banco de Dados (MongoDB Atlas)](#-inicialização-do-banco-de-dados-mongodb-atlas)
  - [Como Executar a Aplicação](#-como-executar-a-aplicação)
    - [Terminal 1: Back-end (Spring Boot)](#terminal-1-back-end-spring-boot)
    - [Terminal 2: Front-end (React, Vite)](#terminal-2-front-end-react-vite)
- [Deploy](#-deploy)
- [Estrutura de Pastas](#-estrutura-de-pastas)
- [Demonstração](#-demonstração)
  - [Aplicação Web](#-aplicação-web)
  - [Exemplo de saída no Terminal (API)](#-exemplo-de-saída-no-terminal-api)
- [Testes](#-testes)
- [Documentações utilizadas](#-documentações-utilizadas)
- [Autores](#-autores)
- [Contribuição](#-contribuição)
- [Licença](#-licença)

---

## 🔗 Links Úteis
* 🌐 **Demo Online:** ainda não publicada (execução local, veja [Como Executar](#-como-executar-a-aplicação)).
* 📖 **Documentação:**
  * [Histórias de Usuário](#-histórias-de-usuário)
  * [Diagramas UML (PlantUML)](docs/diagramas)
  * [Diagramas em Mermaid (renderizam no GitHub)](docs/diagramas/diagramas.mermaid.md)
  * [Endpoints da API](#-endpoints-da-api)
* 📄 **Template de README do professor:** [template_README.md](https://github.com/joaopauloaramuni/desenvolvimento-e-integracao-de-aplicacoes-web/blob/main/TEMPLATES/template_README.md)

---

## 📝 Sobre o Projeto

**Por que existe:** a cada semestre a universidade precisa organizar a oferta de disciplinas e processar as matrículas dos alunos, respeitando limites, prazos e a cobrança das disciplinas cursadas.

**Problema que resolve:** feito à mão, esse processo é trabalhoso e sujeito a erros (turmas acima da capacidade, alunos com disciplinas demais, matrículas fora do prazo, cobranças esquecidas). O sistema centraliza tudo e aplica as regras automaticamente.

**Contexto:** projeto acadêmico do LAB03 (DIAW – PUC Minas), seguindo a especificação do professor. O sistema é dividido em dois subsistemas:
1. **Gestão de matrículas, períodos e cobranças** → back-end Spring Boot.
2. **Construção dinâmica das páginas web** → front-end React + Vite.

**Regras principais do domínio:**
- O sistema só pode ser usado após **login** (alunos, professores e secretaria), com senha validada.
- A **secretaria** gera o currículo de cada semestre e mantém disciplinas, professores, alunos e cursos.
- Cada **curso** tem nome, número de créditos e é composto por várias disciplinas.
- O **aluno** pode se matricular em no máximo **4 obrigatórias** (1ª opção) e **2 optativas** (alternativas) por semestre.
- Matrícula e cancelamento só são permitidos dentro de um **período de matrícula aberto**.
- Cada disciplina aceita no máximo **60 alunos**; ao chegar a 60, fica **LOTADA** e as inscrições são encerradas.
- Ao **encerrar o período**, a disciplina com **≥ 3 alunos** fica **ATIVA** e a com **< 3** fica **CANCELADA**.
- Ao **confirmar a matrícula** do semestre, o **sistema de cobranças** é notificado para cobrar o aluno.
- O **professor** vê os alunos matriculados em cada disciplina que leciona.
- Um aluno **não pode se matricular duas vezes** na mesma disciplina no mesmo semestre.
- As senhas ficam com **hash BCrypt**, nunca em texto puro.

Ciclo de vida da disciplina:

```
ABERTA ──60 alunos──▶ LOTADA
   │                    │
   └────────┬───────────┘
            │ encerrar período
            ├── ≥ 3 alunos ──▶ ATIVA
            └── < 3 alunos ──▶ CANCELADA
```

Ciclo de vida da matrícula:

```
(período aberto) ──matricular──▶ ATIVA ──cancelar (período aberto)──▶ CANCELADA
                                   │
                                   └──confirmar semestre──▶ cobrança gerada no Sistema de Cobranças
```

---

## ✨ Funcionalidades Principais

- 🔐 **Autenticação:** login com usuário e senha (hash BCrypt), token **JWT** e rotas protegidas por perfil no back-end e no front-end.
- 🧑‍💼 **Secretaria:** painel de indicadores (alunos, disciplinas, matrículas, disciplinas lotadas); CRUD de cursos, disciplinas, professores e alunos; geração do currículo do semestre.
- 🗓️ **Períodos de matrícula:** abrir, editar e **encerrar** períodos; ao encerrar, as disciplinas são ativadas ou canceladas automaticamente.
- 🎓 **Matrícula (aluno):** disciplinas em cards com **barra de vagas (x/60)**; seleção de até 4 obrigatórias e 2 optativas; resumo da matrícula; cancelamento durante o período.
- 💳 **Cobrança:** ao confirmar a matrícula, o sistema de cobranças (simulado) registra aluno, semestre, disciplinas, valor total e data; o aluno vê em **Minhas cobranças** e a secretaria vê todas.
- 👨‍🏫 **Professor:** lista das disciplinas que leciona e tabela com os alunos matriculados em cada uma.
- ⚠️ **Erros padronizados:** respostas JSON `{ "mensagem": "..." }` com o status HTTP adequado, exibidas como alertas no front-end.
- 🌱 **Seed automático:** na primeira execução, cria usuários de teste, um curso, 8 disciplinas e um período aberto.

| Requisito do enunciado | Onde está implementado |
| :--- | :--- |
| Login obrigatório para todos os usuários | `AuthController`, `AuthService`, `JwtService`, `JwtAuthenticationFilter`, `SecurityConfig`, tela `Login` |
| Secretaria gera o currículo do semestre | `CurriculoService`, `POST /api/secretaria/curriculos` |
| Secretaria mantém disciplinas, professores, alunos e cursos | `SecretariaController`, `DisciplinaService`, `ProfessorService`, `AlunoCrudService`, `CursoService` |
| Curso com nome, créditos e várias disciplinas | `Curso`, `Disciplina` |
| 4 obrigatórias + 2 optativas por aluno | `MatriculaService`, `Aluno.matricular()`, `TipoMatricula` |
| Períodos de matrícula (matricular e cancelar) | `PeriodoMatricula`, `PeriodoMatriculaService`, `MatriculaService` |
| Máximo de 60 alunos por disciplina | `Disciplina.verificarVagas()`, `StatusDisciplina.LOTADA` |
| Disciplina ativa com ≥ 3 alunos, senão cancelada | `PeriodoMatriculaService` (encerrar), `Disciplina.ativarOuCancelar()` |
| Notificação ao sistema de cobranças | `SistemaCobranca` (interface), `SistemaCobrancaImpl`, `Cobranca` |
| Professor consulta alunos por disciplina | `ProfessorController`, `GET /api/professor/disciplinas/{id}/alunos` |
| Senhas validadas no login | `BCryptPasswordEncoder` em `SecurityConfig`, `AutenticacaoService` |

---

## 📋 Histórias de Usuário

### 🔐 Autenticação (todos os perfis)

**H01 — Login.** Como **usuário** (aluno, professor ou secretaria), quero **entrar com login e senha**, para **acessar as funcionalidades do meu perfil com segurança**.
- *Critérios:* a senha é validada contra o hash BCrypt; em caso de credenciais inválidas, exibe mensagem de erro clara; em caso de sucesso, recebo um token JWT e sou redirecionado ao painel do meu perfil.

### 🎓 Aluno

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

### 👨‍🏫 Professor

**H07 — Consultar alunos da disciplina.** Como **professor**, quero **ver os alunos matriculados em cada disciplina que leciono**, para **acompanhar minhas turmas**.
- *Critérios:* vejo apenas as minhas disciplinas; ao abrir uma, vejo a lista de alunos com tipo de matrícula e data.

### 🧑‍💼 Secretaria

**H08 — Manter cadastros (CRUD).** Como **secretaria**, quero **cadastrar, editar e excluir cursos, disciplinas, professores e alunos**, para **manter os dados do semestre**.
- *Critérios:* operações de CRUD completas; logins duplicados são rejeitados; senhas são salvas com hash BCrypt.

**H09 — Gerar currículo.** Como **secretaria**, quero **gerar o currículo de um curso para o semestre**, para **organizar as disciplinas ofertadas**.
- *Critérios:* o currículo reúne as disciplinas do curso naquele semestre.

**H10 — Gerenciar período de matrícula.** Como **secretaria**, quero **abrir e encerrar períodos de matrícula**, para **controlar quando os alunos podem se matricular**.
- *Critérios:* fora do período, matrícula e cancelamento são bloqueados.

**H11 — Encerrar período (ativar/cancelar disciplinas).** Como **secretaria**, quero **encerrar o período**, para **ativar as disciplinas com alunos suficientes e cancelar as demais**.
- *Critérios:* ao encerrar, disciplina com **≥ 3 alunos** fica **ATIVA**; com **< 3** fica **CANCELADA**.

**H12 — Acompanhar indicadores e cobranças.** Como **secretaria**, quero **ver indicadores (alunos, disciplinas, matrículas, lotadas) e a lista de cobranças geradas**, para **ter visão geral do semestre**.
- *Critérios:* painel com os números principais e tela com todas as cobranças.

### 💳 Sistema de Cobranças

**H13 — Receber notificação de cobrança.** Como **sistema de cobranças**, quero **ser notificado quando um aluno confirma a matrícula**, para **registrar a cobrança das disciplinas do semestre**.
- *Critérios:* a notificação grava uma cobrança (aluno, semestre, disciplinas, valor, data) no MongoDB, que fica visível nas telas da secretaria e do aluno.

---

## 🛠 Tecnologias Utilizadas

As ferramentas, frameworks e bibliotecas abaixo foram utilizados na construção do projeto. Recomenda-se o uso das versões listadas (ou superiores) para garantir a compatibilidade.

### 💻 Front-end

* **Framework/Biblioteca:** React 18
* **Linguagem:** JavaScript (ES2022+) com JSX
* **Roteamento:** React Router 6 (rotas protegidas por perfil)
* **Requisições HTTP:** Axios, com interceptor que envia o JWT e trata o `401`
* **Estilização:** CSS puro (`src/styles/global.css`) com variáveis de cor, espaçamento e componentes (sem Tailwind nem bibliotecas de UI)
* **Gerenciamento de Estado:** Context API (`AuthContext`) + `useState` + hook `useLista`
* **Build Tool:** Vite 6

### 🖥️ Back-end

* **Linguagem/Runtime:** Java 25 (JDK)
* **Framework:** Spring Boot 4.0.x (Spring Web MVC, Spring Security, Bean Validation)
* **Build e dependências:** Apache Maven (com Maven Wrapper)
* **Banco de Dados:** MongoDB Atlas (nuvem)
* **Acesso a dados:** Spring Data MongoDB (`MongoRepository`)
* **Autenticação:** Spring Security + JWT (stateless, com `jjwt`) + BCrypt
* **Integração externa:** API REST do Canvas (importa apenas os nomes das disciplinas no seed; ver [Integração com a API do Canvas](#-integração-com-a-api-do-canvas-opcional))

### 🧪 Testes

* **Framework:** JUnit 5
* **Mocks:** Mockito

### ⚙️ Infraestrutura & DevOps

* **Controle de versão:** Git + GitHub
* **Modelagem:** PlantUML e Mermaid
* **Monorepo:** `concurrently` para subir back-end e front-end com um comando

---

## 🏗 Arquitetura

O Sistema de Matrículas é um **monólito em duas aplicações** (back-end e front-end) que se comunicam por **HTTP/JSON (REST)**.

**Back-end — arquitetura em camadas**

| Camada | Pacote | Responsabilidade |
| :--- | :--- | :--- |
| **Model** | `model` | Entidades de domínio com métodos de domínio (ex.: `Aluno.matricular()`, `Disciplina.verificarVagas()`, `Disciplina.ativarOuCancelar()`) e enums |
| **View** | front-end React | Construção dinâmica das páginas web a partir do JSON da API |
| **Controller** | `controller` | Endpoints REST, recebimento/retorno de DTOs e validação de entrada (`@Valid`) |
| Service | `service` | **Todas as regras de negócio** (limites, vagas, período, cobrança) e orquestração dos casos de uso |
| Repository | `repository` | Acesso a dados via Spring Data MongoDB (interfaces `MongoRepository`) sobre o MongoDB Atlas |
| DTO | `dto` | Objetos de entrada e saída da API (a senha nunca é exposta) |
| Security | `security` | Emissão e validação do JWT, filtro de autenticação e carregamento do usuário |
| Config | `config` | Regras de acesso por perfil, CORS, BCrypt e seed inicial (`DataSeeder`) |
| Exception | `exception` | Exceções de negócio e handler global (`TratadorDeErros`) |

**Padrões adotados:** Repository, Service Layer, DTO, Strategy/Interface (`SistemaCobranca` + `SistemaCobrancaImpl`, o que permite trocar a implementação da cobrança) e tratamento centralizado de exceções.

**Fluxo de uma requisição:**
```
React (pages) → services/api.js (Axios) → [HTTP + Bearer JWT]
  → JwtAuthenticationFilter → Controller → Service → Model / Repository (Spring Data MongoDB)
  → MongoDB Atlas → DTO de resposta → JSON → React atualiza a tela
```

**Fluxo da matrícula e da cobrança:** o aluno chama `POST /api/aluno/matriculas`; o `MatriculaService` valida período, duplicidade, vagas e limites, grava a matrícula e atualiza a disciplina. Ao confirmar o semestre (`POST /api/aluno/matriculas/confirmar`), o service chama `SistemaCobranca.notificar(...)`, que grava a cobrança no MongoDB.

**Decisões e trade-offs:**
- **MongoDB Atlas + Spring Data MongoDB:** os repositórios são interfaces `MongoRepository`; não há schema para migrar, e as coleções são criadas na primeira gravação.
- **Herança `Usuario` → `Aluno` / `Professor` / `Secretaria`:** um único login para todos os perfis. Os três tipos ficam na mesma coleção `usuarios`, e o Spring Data grava um campo `_class` para distinguir o tipo.
- **Relacionamentos:** `@DBRef` em relações "ricas" (`Disciplina.professor`, `Disciplina.curso`, `Aluno.curso`); a `Matricula` guarda ids e campos denormalizados (nome, código, valor) para consultas e exibição simples.
- **Contador `totalMatriculados` na `Disciplina`:** avalia a lotação (60) e o mínimo (3) sem precisar contar as matrículas a cada consulta.
- **JWT stateless** em vez de sessão no servidor: não guarda estado no back-end; em troca, o logout é feito descartando o token no front-end.

### Diagramas

Os diagramas foram modelados em PlantUML (pasta [`docs/diagramas`](docs/diagramas)) e exportados como PNG/SVG em [`docs/diagramas/img`](docs/diagramas/img) para visualização direta no GitHub. Há também uma versão em **Mermaid** em [`diagramas.mermaid.md`](docs/diagramas/diagramas.mermaid.md).

#### Diagrama de Casos de Uso

<div align="center">
  <img src="docs/diagramas/img/casos-de-uso.png" alt="Diagrama de Casos de Uso" width="720px"/>
</div>

#### Diagrama de Classes (Modelo)

<div align="center">
  <img src="docs/diagramas/img/classes.png" alt="Diagrama de Classes" width="820px"/>
</div>

#### Diagrama de Arquitetura / Componentes

<div align="center">
  <img src="docs/diagramas/img/arquitetura.png" alt="Diagrama de Arquitetura" width="720px"/>
</div>

#### Diagramas de Sequência (login e matrícula)

| 🔐 Login | 🎓 Matrícula |
| :---: | :---: |
| <img src="docs/diagramas/img/sequencia-login.png" alt="Diagrama de Sequência do Login" width="420px"/> | <img src="docs/diagramas/img/sequencia-matricula.png" alt="Diagrama de Sequência da Matrícula" width="420px"/> |

> [!NOTE]
> Para reexportar as imagens após editar os `.puml`, rode na pasta `docs/diagramas`:
> `java -jar plantuml.jar -tpng -o img *.puml` (baixe o `plantuml.jar` do [site oficial](https://plantuml.com/download); o jar não é versionado).

#### Histórico das versões dos modelos

Conforme o projeto evolui, os modelos são revisados. As versões anteriores ficam em [`docs/diagramas/versoes`](docs/diagramas/versoes) para registrar as mudanças:

| Modelo | Versão inicial (v1) | Versão atual | O que mudou |
| :--- | :--- | :--- | :--- |
| Casos de Uso | — | [`casos-de-uso.puml`](docs/diagramas/casos-de-uso.puml) · [PNG](docs/diagramas/img/casos-de-uso.png) | Versão inicial. |
| Classes | — | [`classes.puml`](docs/diagramas/classes.puml) · [PNG](docs/diagramas/img/classes.png) | Versão inicial. |
| Arquitetura | — | [`arquitetura.puml`](docs/diagramas/arquitetura.puml) · [PNG](docs/diagramas/img/arquitetura.png) | Versão inicial. |

> [!TIP]
> 💡 Ao corrigir um diagrama com o feedback da aula, copie a versão antiga para `docs/diagramas/versoes/` (ex.: `classes-v1.puml`) e descreva a mudança nesta tabela.

---

## 🔧 Instalação e Execução

### Pré-requisitos

* **Java JDK:** versão **25** (`java -version` deve mostrar 25)
* **Apache Maven:** não precisa instalar, o projeto inclui o **Maven Wrapper** (`mvnw` / `mvnw.cmd`)
* **Node.js:** versão LTS (**v18** ou superior), para o front-end React
* **Gerenciador de Pacotes:** npm
* **Conta no MongoDB Atlas:** um cluster criado (o plano gratuito M0 serve)

---

### 🔑 Variáveis de Ambiente

Configure as variáveis de ambiente de cada parte da aplicação.

#### 1 Back-end (Spring Boot)

As credenciais **não ficam** em `application.properties` (versionado). Ele lê os valores das variáveis de ambiente abaixo. Há modelos em [`backend/.env.example`](backend/.env.example) e [`application.properties.example`](backend/src/main/resources/application.properties.example).

| Variável | Descrição | Exemplo |
| :--- | :--- | :--- |
| `MONGODB_URI` | String de conexão do MongoDB Atlas | `mongodb+srv://arthurmbaam_db_user:<db_password>@arthurmoraes.txvukfs.mongodb.net/` |
| `JWT_SECRET` | Chave secreta para assinar os tokens JWT (longa e aleatória) | `troque_por_uma_chave_longa_e_segura` |
| `CANVAS_URL` | URL base do Canvas da instituição (opcional) | `https://pucminas.instructure.com` |
| `CANVAS_TOKEN` | Token de acesso pessoal do Canvas, usado só para importar os **nomes** das disciplinas (opcional) | `seu_token_do_canvas` |
| `CANVAS_TURMAS` | Filtro opcional de turmas a importar (vazio = todas) | *(vazio)* |
| `CANVAS_INCLUIR_CONCLUIDAS` | Se `true`, inclui também as disciplinas já concluídas na importação | `true` |

String de conexão a usar no back-end:

```
MONGODB_URI=mongodb+srv://arthurmbaam_db_user:<db_password>@arthurmoraes.txvukfs.mongodb.net/
```

> [!IMPORTANT]
> Substitua `<db_password>` pela senha do usuário do banco (sem os sinais `< >`). **Não faça commit da senha.** Se a senha tiver `@`, `#`, `/` ou `:`, codifique esses caracteres (ex.: `@` vira `%40`).

Para gerar um `JWT_SECRET` aleatório:

```bash
node -e "console.log(require('crypto').randomBytes(64).toString('base64'))"
```

**Como definir as variáveis:**

**Windows (CMD):**
```cmd
set MONGODB_URI=mongodb+srv://arthurmbaam_db_user:SUA_SENHA@arthurmoraes.txvukfs.mongodb.net/
set JWT_SECRET=sua_chave_gerada
```

**Windows (PowerShell):**
```powershell
$env:MONGODB_URI = "mongodb+srv://arthurmbaam_db_user:SUA_SENHA@arthurmoraes.txvukfs.mongodb.net/"
$env:JWT_SECRET  = "sua_chave_gerada"
```

**Linux / macOS (bash/zsh):**
```bash
export MONGODB_URI="mongodb+srv://arthurmbaam_db_user:SUA_SENHA@arthurmoraes.txvukfs.mongodb.net/"
export JWT_SECRET="sua_chave_gerada"
```

**IntelliJ IDEA:** *Run → Edit Configurations →* `SistemaMatriculasApplication` *→ Environment variables* → adicione `MONGODB_URI` e `JWT_SECRET`.

> [!NOTE]
> No CMD e no PowerShell, as variáveis valem só para a janela em que foram definidas. Defina-as na mesma janela em que vai rodar o back-end.

##### 🎓 Integração com a API do Canvas (opcional)

O projeto usa a **API REST do Canvas** (LMS da PUC Minas) como fonte dos **nomes das disciplinas** do curso. A ideia é popular o sistema com matérias reais em vez de dados totalmente fictícios.

- **Como funciona:** com `CANVAS_URL` e `CANVAS_TOKEN` definidos, as disciplinas dos cursos do aluno no Canvas são consultadas (endpoint `GET /api/v1/courses`) e os **nomes** são usados para montar as disciplinas do 1º e 2º períodos no seed (`DataSeeder`). Os períodos seguintes (3º ao 8º) são complementados com disciplinas típicas do curso.
- **O que é importado:** apenas o **nome** e o período de cada disciplina. **Nenhuma nota, avaliação ou dado pessoal é importado** — o sistema só precisa das disciplinas para permitir a matrícula.
- **Como obter o token:** no Canvas, acesse *Conta → Configurações → Tokens de Acesso Aprovados → + Novo Token*, e copie o valor para `CANVAS_TOKEN`.
- **É opcional:** se as variáveis do Canvas não forem definidas, o seed usa a lista de disciplinas padrão embutida no projeto, e tudo continua funcionando.

> [!WARNING]
> O `CANVAS_TOKEN` é um segredo pessoal (dá acesso à sua conta no Canvas). Mantenha-o **apenas** no arquivo `backend/.env` (que está no `.gitignore`) e **nunca** faça commit dele. Se expor o token, revogue-o no Canvas e gere outro.

#### 2 Front-end (React, Vite)

Crie o arquivo `frontend/.env` a partir de `frontend/.env.example` (opcional, pois o valor padrão já aponta para o back-end local). Em projetos **Vite**, as variáveis precisam do prefixo `VITE_` para ficarem disponíveis no código do cliente.

| Variável | Descrição | Exemplo |
| :--- | :--- | :--- |
| `VITE_API_URL` | URL base da API Spring Boot | `http://localhost:8080/api` |

---

### 📦 Instalação de Dependências

1. **Clone o repositório:**

```bash
git clone https://github.com/ArthurMoraesBraga/DevLabs.git
cd DevLabs/Full_stack/sistema-de-matriculas
```

2. **Instale tudo de uma vez (opcional):** instala o `concurrently` da raiz e as dependências do front-end.

```bash
npm run setup
```

#### Front-end (React)

```bash
cd frontend
npm install
cd ..
```

#### Back-end (Spring Boot)

```bash
cd backend
./mvnw clean install        # Windows: mvnw.cmd clean install
cd ..
```

---

### 🍃 Inicialização do Banco de Dados (MongoDB Atlas)

A persistência usa **MongoDB Atlas** com **Spring Data MongoDB**. Não há schema nem migrações: as coleções são criadas na primeira gravação, e o `DataSeeder` popula os dados de demonstração **apenas se o banco estiver vazio**. O banco usado é `sistema_matriculas`.

**Configure o Atlas:**

1. Crie uma conta e um **cluster** gratuito em [mongodb.com/atlas](https://www.mongodb.com/atlas).
2. Em **Database Access**, crie um **usuário do banco** com senha (ex.: `arthurmbaam_db_user`). Guarde a senha.
3. Em **Network Access**, libere o seu IP (*Add Current IP Address*) ou `0.0.0.0/0` apenas para testes.
4. Em **Clusters → Connect → Drivers**, copie a **connection string** (`mongodb+srv://...`).
5. Defina a variável `MONGODB_URI` com essa string, trocando `<db_password>` pela senha real.

> [!IMPORTANT]
> Se aparecer **timeout** ao conectar, o seu IP não está liberado em *Network Access*. Se aparecer **authentication failed**, confira o usuário e a senha do banco (não é o login do site do Atlas).

> [!NOTE]
> O seed **preserva** os dados existentes: ele só cria os dados de demonstração se o banco estiver vazio. Os cadastros feitos na tela não são apagados ao reiniciar. Para **recriar tudo do zero** (apagando o banco e recriando o seed), rode uma única vez com a flag explícita:
> ```
> cd backend && mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--app.reseed=true"
> ```

---

### ⚡ Como Executar a Aplicação

Execute a aplicação em modo de desenvolvimento em **dois terminais separados**. Defina as [variáveis de ambiente](#1-back-end-spring-boot) no terminal do back-end antes de iniciá-lo.

#### Terminal 1: Back-end (Spring Boot)

```bash
cd backend
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```
🚀 *O back-end estará disponível em **http://localhost:8080**.*

#### Terminal 2: Front-end (React, Vite)

```bash
cd frontend
npm run dev
```
🎨 *O front-end estará disponível em **http://localhost:5173**.*

#### ⚡ Rodar tudo com um comando

Na raiz do projeto, depois de `npm run setup`:

```bash
npm run all          # Windows
npm run all:unix     # Linux/macOS
```

Sobe o back-end e o front-end ao mesmo tempo (via `concurrently`). As variáveis `MONGODB_URI` e `JWT_SECRET` precisam estar definidas no mesmo terminal.

#### 👤 Usuários de demonstração

Criados pelo seed na primeira execução.

| Perfil | Usuário | Senha |
| :--- | :--- | :--- |
| Secretaria | `secretaria` | `123456` |
| Professor | `professor1` | `123456` |
| Professor | `professor2` | `123456` |
| Aluno | `aluno1` | `123456` |
| Aluno | `aluno2` | `123456` |
| Aluno | `aluno3` | `123456` |
| Aluno | `aluno4` | `123456` |

O seed também cria **1 curso**, **8 disciplinas** (6 obrigatórias + 2 optativas) e **1 período de matrícula aberto** para o semestre `2026/2`.

**Roteiro de teste:**
1. Entre como `aluno1`, matricule-se em 4 obrigatórias e 2 optativas. Tente uma 5ª obrigatória e veja o erro.
2. Confirme a matrícula e abra **Minhas cobranças** para ver a cobrança gerada.
3. Repita com `aluno2` e `aluno3` em algumas das mesmas disciplinas.
4. Entre como `professor1` e veja os alunos matriculados nas suas disciplinas.
5. Entre como `secretaria`, confira o painel e as cobranças e **encerre o período**: disciplinas com 3 ou mais alunos ficam **ATIVAS** e as demais, **CANCELADAS**.
6. Volte como aluno e veja que matricular e cancelar ficaram bloqueados.

---

## 🚀 Deploy

1. **Build do projeto:**

```bash
# Front-end: gera a pasta frontend/dist
cd frontend
npm run build

# Back-end: gera o .jar em backend/target
cd ../backend
./mvnw clean package
```

2. **Configuração do ambiente de produção:** defina as variáveis de ambiente no seu provedor (Railway, Render, Vercel etc.). Configure `MONGODB_URI` e `JWT_SECRET` para o back-end e a **URL da API** (`VITE_API_URL`) para o front-end. No Atlas, libere em *Network Access* o IP do servidor.

3. **Execução em produção:**

```bash
java -jar backend/target/*.jar
npx serve -s frontend/dist
```

> 🔑 Em produção, configure `VITE_API_URL` com a URL pública da API e libere no CORS do back-end a URL pública do front-end.

---

## 📂 Estrutura de Pastas

```
sistema-de-matriculas/
├── .gitignore                   # 🧹 Ignora target, node_modules, .env etc.
├── LICENSE                      # ⚖️ Licença MIT.
├── README.md                    # 📘 Documentação principal.
├── package.json                 # 📦 Scripts do monorepo (npm run setup / all).
│
├── backend/                     # 📁 Aplicação Spring Boot (camadas)
│   ├── mvnw / mvnw.cmd          # 🛠️ Maven Wrapper.
│   ├── pom.xml                  # 🛠️ Build e dependências (Maven).
│   ├── .env.example             # 🧩 Modelo das variáveis de ambiente.
│   └── src/
│       ├── main/java/br/pucminas/matriculas/
│       │   ├── SistemaMatriculasApplication.java  # ▶️ Classe principal.
│       │   ├── config/          # 🔧 SecurityConfig (acesso, CORS, BCrypt) e DataSeeder.
│       │   ├── controller/      # 🎮 Endpoints REST (Auth, Aluno, Professor, Secretaria).
│       │   ├── dto/             # ✉️ Requests e responses da API.
│       │   ├── exception/       # 💥 Exceções de negócio e TratadorDeErros.
│       │   ├── model/           # 🧬 Usuario, Aluno, Professor, Secretaria, Curso, Disciplina,
│       │   │   └── enums/       #    Matricula, PeriodoMatricula, Curriculo, Cobranca + enums.
│       │   ├── repository/      # 🗄️ Repositórios Spring Data MongoDB (MongoRepository).
│       │   ├── security/        # 🛡️ JwtService, JwtAuthenticationFilter e usuário autenticado.
│       │   └── service/         # ⚙️ Regras de negócio + SistemaCobranca.
│       ├── main/resources/
│       │   ├── application.properties          # ⚙️ Configuração (sem segredos; usa env vars).
│       │   └── application.properties.example  # 🧩 Modelo de configuração.
│       └── test/java/...        # 🧪 Testes JUnit 5 + Mockito.
│
├── frontend/                    # 📁 Aplicação React + Vite
│   ├── .env.example             # 🧩 Variáveis de ambiente do front-end.
│   ├── index.html
│   ├── package.json             # 📦 Dependências e scripts.
│   ├── vite.config.js
│   └── src/
│       ├── components/          # 🧱 Layout, RotaProtegida, Modal, Alerta, Badge, Loading, EstadoVazio.
│       ├── context/             # 🔐 AuthContext (sessão e perfil).
│       ├── hooks/               # 🪝 useLista.
│       ├── pages/               # 📄 Login + secretaria/ + aluno/ + professor/.
│       ├── services/            # 🔌 api.js (Axios + interceptor JWT).
│       ├── styles/              # 🎨 global.css.
│       ├── utils/               # 🛠️ Funções auxiliares.
│       ├── App.jsx              # 🧭 Rotas.
│       └── main.jsx             # ▶️ Ponto de entrada.
│
└── docs/                        # 📚 Documentação
    └── diagramas/               # 📐 Casos de uso, classes, arquitetura e sequência
        ├── *.puml               #    (PlantUML), diagramas.mermaid.md,
        ├── img/                 #    imagens exportadas (PNG/SVG)
        └── versoes/             #    e versões anteriores dos modelos.
```

---

## 🎥 Demonstração

### 🌐 Aplicação Web

> [!TIP]
> 💡 Salve os prints em `docs/screenshots/` com os nomes abaixo e eles aparecem automaticamente.

#### 🔐 Login

| 🌙 Tema escuro | ☀️ Tema claro |
| :---: | :---: |
| <img src="docs/screenshots/login-escuro.png" alt="Tela de login — tema escuro" width="420px"/> | <img src="docs/screenshots/login-claro.png" alt="Tela de login — tema claro" width="420px"/> |

#### 📝 Cadastro

| 🌙 Tema escuro | ☀️ Tema claro |
| :---: | :---: |
| <img src="docs/screenshots/cadastro-escuro.png" alt="Tela de cadastro — tema escuro" width="420px"/> | <img src="docs/screenshots/cadastro-claro.png" alt="Tela de cadastro — tema claro" width="420px"/> |

#### 🧑‍💼 Secretaria

**📊 Painel de indicadores** (total de alunos, disciplinas, matrículas, lotadas, etc.):

| 🌙 Tema escuro | ☀️ Tema claro |
| :---: | :---: |
| <img src="docs/screenshots/secretaria-painel-escuro.png" alt="Painel da Secretaria — tema escuro" width="420px"/> | <img src="docs/screenshots/secretaria-painel-claro.png" alt="Painel da Secretaria — tema claro" width="420px"/> |

**📘 CRUD de cursos:**

| 🌙 Tema escuro | ☀️ Tema claro |
| :---: | :---: |
| <img src="docs/screenshots/secretaria-cursos-escuro.png" alt="CRUD de Cursos — tema escuro" width="420px"/> | <img src="docs/screenshots/secretaria-cursos-claro.png" alt="CRUD de Cursos — tema claro" width="420px"/> |

**📚 CRUD de disciplinas** (com as matérias importadas do Canvas):

| 🌙 Tema escuro | ☀️ Tema claro |
| :---: | :---: |
| <img src="docs/screenshots/secretaria-disciplinas-escuro.png" alt="CRUD de Disciplinas — tema escuro" width="420px"/> | <img src="docs/screenshots/secretaria-disciplinas-claro.png" alt="CRUD de Disciplinas — tema claro" width="420px"/> |

**👨‍🏫 CRUD de professores:**

| 🌙 Tema escuro | ☀️ Tema claro |
| :---: | :---: |
| <img src="docs/screenshots/secretaria-professores-escuro.png" alt="CRUD de Professores — tema escuro" width="420px"/> | <img src="docs/screenshots/secretaria-professores-claro.png" alt="CRUD de Professores — tema claro" width="420px"/> |

**🎓 CRUD de alunos:**

| 🌙 Tema escuro | ☀️ Tema claro |
| :---: | :---: |
| <img src="docs/screenshots/secretaria-alunos-escuro.png" alt="CRUD de Alunos — tema escuro" width="420px"/> | <img src="docs/screenshots/secretaria-alunos-claro.png" alt="CRUD de Alunos — tema claro" width="420px"/> |

**🗓️ Períodos de matrícula** (abrir e encerrar — ao encerrar, ativa/cancela disciplinas):

| 🌙 Tema escuro | ☀️ Tema claro |
| :---: | :---: |
| <img src="docs/screenshots/secretaria-periodos-escuro.png" alt="Períodos de Matrícula — tema escuro" width="420px"/> | <img src="docs/screenshots/secretaria-periodos-claro.png" alt="Períodos de Matrícula — tema claro" width="420px"/> |

**💳 Cobranças geradas:**

| 🌙 Tema escuro | ☀️ Tema claro |
| :---: | :---: |
| <img src="docs/screenshots/secretaria-cobrancas-escuro.png" alt="Cobranças geradas — tema escuro" width="420px"/> | <img src="docs/screenshots/secretaria-cobrancas-claro.png" alt="Cobranças geradas — tema claro" width="420px"/> |

#### 🎓 Aluno

**📝 Matrícula** (seletor de período, busca e cards com barra de vagas):

| 🌙 Tema escuro | ☀️ Tema claro |
| :---: | :---: |
| <img src="docs/screenshots/aluno-matricula-escuro.png" alt="Tela de matrícula do aluno — tema escuro" width="420px"/> | <img src="docs/screenshots/aluno-matricula-claro.png" alt="Tela de matrícula do aluno — tema claro" width="420px"/> |

**💳 Minhas cobranças** (geradas ao confirmar a matrícula do semestre):

| 🌙 Tema escuro | ☀️ Tema claro |
| :---: | :---: |
| <img src="docs/screenshots/aluno-cobrancas-escuro.png" alt="Minhas cobranças — tema escuro" width="420px"/> | <img src="docs/screenshots/aluno-cobrancas-claro.png" alt="Minhas cobranças — tema claro" width="420px"/> |

#### 👨‍🏫 Professor

**📚 Minhas disciplinas** (as que o professor leciona; clicar mostra os alunos):

| 🌙 Tema escuro | ☀️ Tema claro |
| :---: | :---: |
| <img src="docs/screenshots/professor-disciplinas-escuro.png" alt="Disciplinas do professor — tema escuro" width="420px"/> | <img src="docs/screenshots/professor-disciplinas-claro.png" alt="Disciplinas do professor — tema claro" width="420px"/> |

**👥 Alunos matriculados na disciplina:**

| 🌙 Tema escuro | ☀️ Tema claro |
| :---: | :---: |
| <img src="docs/screenshots/professor-alunos-escuro.png" alt="Alunos matriculados — tema escuro" width="420px"/> | <img src="docs/screenshots/professor-alunos-claro.png" alt="Alunos matriculados — tema claro" width="420px"/> |

### 💻 Exemplo de Saída no Terminal (API)

#### 1. Login

```bash
curl -X POST 'http://localhost:8080/api/auth/login' \
     -H 'Content-Type: application/json' \
     -d '{"login": "aluno1", "senha": "123456"}'
```

**Saída esperada:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "nome": "Aluno 1",
  "perfil": "ALUNO",
  "usuarioId": "6750f1c2a1b2c3d4e5f60718"
}
```

#### 2. Matricular em uma disciplina

```bash
curl -X POST 'http://localhost:8080/api/aluno/matriculas' \
     -H 'Authorization: Bearer <token>' \
     -H 'Content-Type: application/json' \
     -d '{"disciplinaId": "<id-da-disciplina>"}'
```

**Saída esperada (resumida):**
```json
{
  "id": "6750f2d9a1b2c3d4e5f60720",
  "alunoNome": "Aluno 1",
  "disciplinaCodigo": "ESW001",
  "disciplinaNome": "Programação Web",
  "disciplinaValor": 850.0,
  "semestre": "2026/2",
  "tipo": "OBRIGATORIA",
  "status": "ATIVA",
  "dataMatricula": "2026-12-02T14:30:00"
}
```

#### 3. Erro de regra de negócio

```json
{
  "mensagem": "Você já está matriculado nesta disciplina neste semestre."
}
```

#### 🔌 Endpoints da API

Base: `http://localhost:8080/api`. Todas as rotas, exceto o login, exigem o header `Authorization: Bearer <token>`.

| Método | Rota | Acesso | Descrição |
| :--- | :--- | :--- | :--- |
| POST | `/auth/login` | público | Autentica e retorna `{ token, nome, perfil, usuarioId }` |
| GET | `/aluno/disciplinas?semestre=` | aluno | Disciplinas disponíveis no semestre |
| GET | `/aluno/matriculas?semestre=` | aluno | Minhas matrículas no semestre |
| POST | `/aluno/matriculas` | aluno | Matricular em uma disciplina |
| DELETE | `/aluno/matriculas/{id}` | aluno | Cancelar uma matrícula |
| POST | `/aluno/matriculas/confirmar?semestre=` | aluno | Confirmar matrícula e gerar cobrança |
| GET | `/aluno/cobrancas` | aluno | Minhas cobranças |
| GET | `/professor/disciplinas` | professor | Disciplinas que leciono |
| GET | `/professor/disciplinas/{id}/alunos` | professor | Alunos matriculados na disciplina |
| GET | `/secretaria/dashboard` | secretaria | Indicadores do painel |
| GET/POST/PUT/DELETE | `/secretaria/cursos[/{id}]` | secretaria | CRUD de cursos |
| GET/POST/PUT/DELETE | `/secretaria/disciplinas[/{id}]` | secretaria | CRUD de disciplinas |
| GET/POST/PUT/DELETE | `/secretaria/professores[/{id}]` | secretaria | CRUD de professores |
| GET/POST/PUT/DELETE | `/secretaria/alunos[/{id}]` | secretaria | CRUD de alunos |
| GET/POST/PUT/DELETE | `/secretaria/periodos[/{id}]` | secretaria | CRUD de períodos de matrícula |
| POST | `/secretaria/periodos/{id}/encerrar` | secretaria | Encerrar período (ativa/cancela disciplinas) |
| GET/POST | `/secretaria/curriculos` | secretaria | Listar / gerar currículo |
| GET | `/secretaria/curriculos/{semestre}/{cursoId}` | secretaria | Consultar currículo |
| GET | `/secretaria/cobrancas` | secretaria | Listar cobranças geradas |

Erros seguem o formato JSON `{ "mensagem": "..." }`: `400` para regra de negócio ou validação, `401` para login inválido, `403` para perfil sem acesso e `404` para recurso não encontrado.

---

## 🧪 Testes

Os testes unitários (JUnit 5 + Mockito) cobrem as regras de negócio.

```bash
cd backend
./mvnw test          # Windows: mvnw.cmd test
```

Para gerar o pacote (compila e roda os testes):

```bash
./mvnw clean package
```

| Teste | Regra verificada |
| :--- | :--- |
| `MatriculaServiceTest` | Matrícula válida; limite de 4 obrigatórias; limite de 2 optativas; disciplina lotada (60); a 60ª matrícula deixa a disciplina LOTADA; bloqueio fora do período; matrícula duplicada; confirmação que notifica a cobrança; confirmar sem matrículas. |
| `PeriodoMatriculaServiceTest` | Encerrar período: ≥ 3 alunos → ATIVA, < 3 → CANCELADA; não encerrar período já encerrado. |
| `SistemaCobrancaImplTest` | Notificação de cobrança soma os valores e persiste; método de domínio `Aluno.matricular()`. |

---

## 🔗 Documentações utilizadas

* 📖 **Front-end:** [Documentação oficial do **React**](https://react.dev/learn)
* 📖 **Build Tool:** [Guia do **Vite**](https://vite.dev/guide/)
* 📖 **Roteamento:** [Documentação do **React Router**](https://reactrouter.com/)
* 📖 **Back-end:** [Documentação oficial do **Spring Boot**](https://docs.spring.io/spring-boot/index.html)
* 📖 **Acesso a dados:** [Referência do **Spring Data MongoDB**](https://docs.spring.io/spring-data/mongodb/reference/)
* 📖 **Banco de Dados:** [Documentação do **MongoDB Atlas**](https://www.mongodb.com/docs/atlas/)
* 📖 **Segurança:** [Documentação do **Spring Security**](https://docs.spring.io/spring-security/reference/)
* 📖 **JWT:** [**JJWT** (Java JWT)](https://github.com/jwtk/jjwt)
* 📖 **Modelagem:** [Documentação do **PlantUML**](https://plantuml.com/)
* 📖 **Guia de Estilo:** [**Conventional Commits**](https://www.conventionalcommits.org/en/v1.0.0/)

---

## 👥 Autores

| 👤 Nome | :octocat: GitHub |
| :--- | :---: |
| **Arthur Moraes** | <a href="https://github.com/ArthurMoraesBraga"><img src="https://img.shields.io/badge/GitHub-ArthurMoraesBraga-181717?style=for-the-badge&logo=github" alt="GitHub de Arthur Moraes"/></a> |

> [!TIP]
> 💡 Adicione aqui os demais integrantes do grupo, se houver.

---

## 🤝 Contribuição

1. Faça um `fork` do projeto.
2. Crie uma branch para sua feature (`git checkout -b feature/minha-feature`).
3. Faça commit das mudanças (`git commit -m 'feat: adiciona nova funcionalidade X'`), seguindo [Conventional Commits](https://www.conventionalcommits.org/en/v1.0.0/).
4. Faça o `push` para a branch (`git push origin feature/minha-feature`).
5. Abra um **Pull Request (PR)**.

---

## 📄 Licença

Este projeto é distribuído sob a **[Licença MIT](./LICENSE)**.

---

## Identidade visual (front-end)

O front-end usa um CSS global em `frontend/src/styles/global.css` com variáveis em `:root` para cores (azul `#183b56` como cor primária e verde `#21856b` como destaque), cores de status (sucesso, aviso, erro, info), tipografia, espaçamentos, raios, sombras e transições. As classes seguem nomes em português (`.card`, `.botao-primario`, `.tabela`, `.badge`, `.modal`, `.sidebar`, `.login-card`), e há componentes específicos do domínio, como `.disciplina-card` e a **barra de vagas** (`.vagas-barra`), que muda de cor quando a disciplina está perto de lotar ou lotada.

O layout é responsivo (pontos de quebra em 1100px, 768px e 480px) e respeita `prefers-reduced-motion` para quem prefere menos animações.

---

<div align="center">

<h3>👨‍💻 Desenvolvedor</h3>

<p><strong>Arthur Moraes</strong></p>

<p>Engenharia de Software | PUC Minas</p>

<a href="https://github.com/ArthurMoraesBraga">
  <img src="https://img.shields.io/badge/GitHub-ArthurMoraesBraga-181717?style=for-the-badge&logo=github" alt="GitHub"/>
</a>

<p>Desenvolvido com React ⚛️ e Spring Boot 🍃</p>

</div>
