# Diagramas em Mermaid (renderizam direto no GitHub)

Além dos fontes `.puml` (PlantUML), os mesmos diagramas estão aqui em Mermaid,
que o GitHub renderiza automaticamente na visualização do arquivo.

## 1. Diagrama de Casos de Uso

```mermaid
graph LR
  Aluno([Aluno])
  Professor([Professor])
  Secretaria([Secretaria])
  Cobranca([Sistema de Cobrancas])

  subgraph Sistema de Matriculas
    Login[Fazer Login]
    Matricular[Matricular em Disciplina]
    Cancelar[Cancelar Matricula]
    Confirmar[Confirmar Matricula do Semestre]
    ConsultarAlunos[Consultar Alunos da Disciplina]
    Curriculo[Gerar Curriculo]
    Disciplinas[Manter Disciplinas]
    Professores[Manter Professores]
    Alunos[Manter Alunos]
    Cursos[Manter Cursos]
    Periodo[Gerenciar Periodo de Matricula]
    Encerrar[Encerrar Periodo]
    Notificar[Notificar Cobranca]
  end

  Aluno --> Login
  Professor --> Login
  Secretaria --> Login

  Aluno --> Matricular
  Aluno --> Cancelar
  Aluno --> Confirmar

  Professor --> ConsultarAlunos

  Secretaria --> Curriculo
  Secretaria --> Disciplinas
  Secretaria --> Professores
  Secretaria --> Alunos
  Secretaria --> Cursos
  Secretaria --> Periodo
  Secretaria --> Encerrar

  Confirmar -. include .-> Notificar
  Notificar --> Cobranca
```

## 2. Diagrama de Classes

```mermaid
classDiagram
  class Usuario {
    <<abstract>>
    -String id
    -String nome
    -String login
    -String senha
    -Perfil perfil
  }
  class Aluno {
    -String matricula
    +matricular(d, semestre, tipo) Matricula
    +cancelarMatricula(m) void
  }
  class Professor {
    -List~String~ disciplinasIds
    +leciona(disciplinaId) boolean
  }
  class Secretaria {
    +gerarCurriculo() Curriculo
  }
  class Curso {
    -String id
    -String nome
    -int creditos
    -List~String~ disciplinasIds
  }
  class Disciplina {
    -String id
    -String codigo
    -String nome
    -int creditos
    -double valor
    -String semestre
    -TipoMatricula tipo
    -StatusDisciplina status
    -int capacidadeMaxima
    -int minimoAlunos
    -int totalMatriculados
    +verificarVagas() boolean
    +ativarOuCancelar() StatusDisciplina
  }
  class Matricula {
    -String id
    -String alunoId
    -String disciplinaId
    -String semestre
    -TipoMatricula tipo
    -StatusMatricula status
    -LocalDateTime dataMatricula
    +cancelar() void
  }
  class PeriodoMatricula {
    -String id
    -String semestre
    -LocalDate dataInicio
    -LocalDate dataFim
    -boolean encerrado
    +estaAberto() boolean
  }
  class Curriculo {
    -String id
    -String semestre
    -String cursoId
    -List~String~ disciplinasIds
  }
  class SistemaCobranca {
    <<interface>>
    +notificar(aluno, semestre, matriculas) Cobranca
  }
  class SistemaCobrancaImpl {
    +notificar(aluno, semestre, matriculas) Cobranca
  }
  class Cobranca {
    -String id
    -String alunoId
    -String semestre
    -List~String~ disciplinas
    -double valor
    -LocalDateTime data
  }

  Usuario <|-- Aluno
  Usuario <|-- Professor
  Usuario <|-- Secretaria
  SistemaCobranca <|.. SistemaCobrancaImpl
  SistemaCobrancaImpl ..> Cobranca : cria
  Aluno --> Curso : pertence
  Curso o-- Disciplina : composto por
  Disciplina --> Professor : lecionada por
  Matricula --> Aluno
  Matricula --> Disciplina
  Curriculo --> Curso
  Curriculo --> Disciplina : oferta
  PeriodoMatricula --> Matricula : rege
```

## 3. Diagrama de Arquitetura / Componentes

```mermaid
flowchart TD
  Usuario([Usuario: Aluno / Professor / Secretaria])
  Front[Frontend React + Vite<br/>React Router, Axios, interceptor JWT]
  Security[Spring Security + JWT<br/>filtro + autorizacao por perfil]
  Controller[Controllers REST<br/>/api/auth, /api/aluno, /api/professor, /api/secretaria]
  Service[Services<br/>regras de negocio]
  Repository[Repositories<br/>Spring Data MongoDB]
  Cobranca[SistemaCobranca<br/>interface + impl]
  Mongo[(MongoDB Atlas<br/>sistema_matriculas)]

  Usuario --> Front
  Front -->|HTTP + Bearer JWT| Security
  Security --> Controller
  Controller --> Service
  Service --> Repository
  Service -->|notificar| Cobranca
  Cobranca -->|grava Cobranca| Repository
  Repository -->|CRUD| Mongo
```

## 4. Sequência — Login

```mermaid
sequenceDiagram
  actor Usuario
  participant Front as Login (React)
  participant Controller as AuthController
  participant Service as AuthService
  participant Repo as UsuarioRepository
  participant Jwt as JwtService

  Usuario->>Front: informa login e senha
  Front->>Controller: POST /api/auth/login
  Controller->>Service: login(loginRequest)
  Service->>Repo: findByLogin(login)
  Repo-->>Service: Usuario (hash BCrypt)
  Service->>Jwt: gerarToken(usuario)
  Jwt-->>Service: token JWT
  Service-->>Controller: LoginResponse(token, nome, perfil)
  Controller-->>Front: 200 OK + token
  Front-->>Usuario: painel do perfil
```

## 5. Sequência — Matrícula + Cobrança

```mermaid
sequenceDiagram
  actor Aluno
  participant Front as Matricula (React)
  participant Controller as AlunoController
  participant Service as MatriculaService
  participant Mat as MatriculaRepository
  participant Disc as DisciplinaRepository
  participant Cob as SistemaCobranca

  Aluno->>Front: clica em "Matricular"
  Front->>Controller: POST /api/aluno/matriculas
  Controller->>Service: matricular(alunoId, disciplinaId)
  Service->>Mat: valida periodo, duplicidade e limites (4+2)
  Service->>Disc: valida vagas / status (max 60)
  Service->>Mat: save(matricula)
  Service->>Disc: registrarMatricula()
  Service-->>Controller: MatriculaDTO
  Controller-->>Front: 201 Created

  Aluno->>Front: clica em "Confirmar matricula"
  Front->>Controller: POST /api/aluno/matriculas/confirmar
  Controller->>Service: confirmarMatricula(alunoId, semestre)
  Service->>Mat: matriculas ativas do semestre
  Service->>Cob: notificar(aluno, semestre, matriculas)
  Cob-->>Service: Cobranca gravada no MongoDB
  Service-->>Controller: CobrancaDTO
  Controller-->>Front: cobranca gerada
```
