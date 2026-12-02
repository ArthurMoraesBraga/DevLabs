import { useTheme } from '../context/ThemeContext.jsx'

const IconeSol = () => (
  <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor"
    strokeWidth="2" strokeLinecap="round" strokeLinejoin="round" aria-hidden="true">
    <circle cx="12" cy="12" r="4" />
    <path d="M12 2v2M12 20v2M4.9 4.9l1.4 1.4M17.7 17.7l1.4 1.4M2 12h2M20 12h2M6.3 17.7l-1.4 1.4M19.1 4.9l-1.4 1.4" />
  </svg>
)

const IconeLua = () => (
  <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor"
    strokeWidth="2" strokeLinecap="round" strokeLinejoin="round" aria-hidden="true">
    <path d="M21 12.8A9 9 0 1 1 11.2 3a7 7 0 0 0 9.8 9.8z" />
  </svg>
)

/** Botão que alterna entre o tema claro e o escuro. */
export default function BotaoTema() {
  const { escuro, alternarTema } = useTheme()
  return (
    <button
      className="botao-tema"
      onClick={alternarTema}
      title={escuro ? 'Mudar para tema claro' : 'Mudar para tema escuro'}
      aria-label={escuro ? 'Mudar para tema claro' : 'Mudar para tema escuro'}
    >
      {escuro ? <IconeSol /> : <IconeLua />}
    </button>
  )
}
