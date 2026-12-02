// Semestre corrente usado pelas telas de aluno/currículo.
// Deve bater com o semestre criado pelo seed do back-end (DataSeeder).
export const SEMESTRE_ATUAL = '2026/2'

export const PERFIS = {
  ALUNO: 'ALUNO',
  PROFESSOR: 'PROFESSOR',
  SECRETARIA: 'SECRETARIA',
}

export const ROTA_INICIAL_POR_PERFIL = {
  ALUNO: '/aluno',
  PROFESSOR: '/professor',
  SECRETARIA: '/secretaria',
}

// Mapeamento Período (1 a 8) -> semestre (string gravada nas disciplinas).
// Deve bater com os semestres usados no DataSeeder do back-end.
export const PERIODOS = [
  { periodo: 1, semestre: '2026/1', rotulo: '1º Período (2026/1)' },
  { periodo: 2, semestre: '2026/2', rotulo: '2º Período (2026/2)' },
  { periodo: 3, semestre: '2027/1', rotulo: '3º Período (2027/1)' },
  { periodo: 4, semestre: '2027/2', rotulo: '4º Período (2027/2)' },
  { periodo: 5, semestre: '2028/1', rotulo: '5º Período (2028/1)' },
  { periodo: 6, semestre: '2028/2', rotulo: '6º Período (2028/2)' },
  { periodo: 7, semestre: '2029/1', rotulo: '7º Período (2029/1)' },
  { periodo: 8, semestre: '2029/2', rotulo: '8º Período (2029/2)' },
]
