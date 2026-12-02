import { NavLink, useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext.jsx'
import BotaoTema from './BotaoTema.jsx'

const MENUS = {
  SECRETARIA: [
    { to: '/secretaria', label: 'Painel', fim: true },
    { to: '/secretaria/cursos', label: 'Cursos' },
    { to: '/secretaria/disciplinas', label: 'Disciplinas' },
    { to: '/secretaria/professores', label: 'Professores' },
    { to: '/secretaria/alunos', label: 'Alunos' },
    { to: '/secretaria/periodos', label: 'Períodos' },
    { to: '/secretaria/curriculo', label: 'Currículo' },
    { to: '/secretaria/cobrancas', label: 'Cobranças' },
  ],
  ALUNO: [
    { to: '/aluno', label: 'Matrícula', fim: true },
    { to: '/aluno/cobrancas', label: 'Minhas cobranças' },
  ],
  PROFESSOR: [{ to: '/professor', label: 'Minhas disciplinas', fim: true }],
}

const TITULO_PERFIL = {
  SECRETARIA: 'Secretaria',
  ALUNO: 'Aluno',
  PROFESSOR: 'Professor',
}

export default function Layout({ children }) {
  const { usuario, logout } = useAuth()
  const navigate = useNavigate()
  const menu = MENUS[usuario?.perfil] || []

  const iniciais = (usuario?.nome || '?')
    .split(' ')
    .map((p) => p[0])
    .slice(0, 2)
    .join('')
    .toUpperCase()

  function sair() {
    logout()
    navigate('/login', { replace: true })
  }

  return (
    <div className="app">
      <header className="header">
        <div className="header-logo">
          <span aria-hidden="true">🎓</span>
          <span>Sistema de Matrículas</span>
        </div>
        <div className="header-acoes">
          <BotaoTema />
          <div className="usuario">
            <div className="usuario-avatar">{iniciais}</div>
            <div className="flex flex-col">
              <strong style={{ fontSize: '0.875rem' }}>{usuario?.nome}</strong>
              <span className="texto-secundario" style={{ fontSize: '0.75rem' }}>
                {TITULO_PERFIL[usuario?.perfil]}
              </span>
            </div>
          </div>
          <button className="botao botao-secundario botao-pequeno" onClick={sair}>
            Sair
          </button>
        </div>
      </header>

      <div className="layout">
        <aside className="sidebar">
          <div className="sidebar-titulo">Menu</div>
          <nav className="sidebar-menu">
            {menu.map((item) => (
              <NavLink
                key={item.to}
                to={item.to}
                end={item.fim}
                className={({ isActive }) => `sidebar-link ${isActive ? 'ativo' : ''}`}
              >
                {item.label}
              </NavLink>
            ))}
          </nav>
        </aside>

        <main className="conteudo-principal">
          <div className="pagina">{children}</div>
        </main>
      </div>
    </div>
  )
}
