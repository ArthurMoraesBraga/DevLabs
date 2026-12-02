import { Navigate, Route, Routes } from 'react-router-dom'
import { useAuth } from './context/AuthContext.jsx'
import { ROTA_INICIAL_POR_PERFIL } from './config.js'
import RotaProtegida from './components/RotaProtegida.jsx'
import Layout from './components/Layout.jsx'

import Login from './pages/Login.jsx'
import Cadastro from './pages/Cadastro.jsx'

// Secretaria
import SecretariaPainel from './pages/secretaria/Painel.jsx'
import SecretariaCursos from './pages/secretaria/Cursos.jsx'
import SecretariaDisciplinas from './pages/secretaria/Disciplinas.jsx'
import SecretariaProfessores from './pages/secretaria/Professores.jsx'
import SecretariaAlunos from './pages/secretaria/Alunos.jsx'
import SecretariaPeriodos from './pages/secretaria/Periodos.jsx'
import SecretariaCurriculo from './pages/secretaria/Curriculo.jsx'
import SecretariaCobrancas from './pages/secretaria/Cobrancas.jsx'

// Aluno
import AlunoMatricula from './pages/aluno/Matricula.jsx'
import AlunoCobrancas from './pages/aluno/Cobrancas.jsx'

// Professor
import ProfessorDisciplinas from './pages/professor/Disciplinas.jsx'

function Protegida({ perfil, children }) {
  return (
    <RotaProtegida perfil={perfil}>
      <Layout>{children}</Layout>
    </RotaProtegida>
  )
}

function Inicio() {
  const { usuario, autenticado } = useAuth()
  if (!autenticado) return <Navigate to="/login" replace />
  return <Navigate to={ROTA_INICIAL_POR_PERFIL[usuario.perfil] || '/login'} replace />
}

export default function App() {
  return (
    <Routes>
      <Route path="/" element={<Inicio />} />
      <Route path="/login" element={<Login />} />
      <Route path="/cadastro" element={<Cadastro />} />

      {/* Secretaria */}
      <Route path="/secretaria" element={<Protegida perfil="SECRETARIA"><SecretariaPainel /></Protegida>} />
      <Route path="/secretaria/cursos" element={<Protegida perfil="SECRETARIA"><SecretariaCursos /></Protegida>} />
      <Route path="/secretaria/disciplinas" element={<Protegida perfil="SECRETARIA"><SecretariaDisciplinas /></Protegida>} />
      <Route path="/secretaria/professores" element={<Protegida perfil="SECRETARIA"><SecretariaProfessores /></Protegida>} />
      <Route path="/secretaria/alunos" element={<Protegida perfil="SECRETARIA"><SecretariaAlunos /></Protegida>} />
      <Route path="/secretaria/periodos" element={<Protegida perfil="SECRETARIA"><SecretariaPeriodos /></Protegida>} />
      <Route path="/secretaria/curriculo" element={<Protegida perfil="SECRETARIA"><SecretariaCurriculo /></Protegida>} />
      <Route path="/secretaria/cobrancas" element={<Protegida perfil="SECRETARIA"><SecretariaCobrancas /></Protegida>} />

      {/* Aluno */}
      <Route path="/aluno" element={<Protegida perfil="ALUNO"><AlunoMatricula /></Protegida>} />
      <Route path="/aluno/cobrancas" element={<Protegida perfil="ALUNO"><AlunoCobrancas /></Protegida>} />

      {/* Professor */}
      <Route path="/professor" element={<Protegida perfil="PROFESSOR"><ProfessorDisciplinas /></Protegida>} />

      <Route path="*" element={<Inicio />} />
    </Routes>
  )
}
