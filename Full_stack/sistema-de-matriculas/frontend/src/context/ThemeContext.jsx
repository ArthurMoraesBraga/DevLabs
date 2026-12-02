import { createContext, useContext, useEffect, useMemo, useState } from 'react'

const ThemeContext = createContext(null)

function temaInicial() {
  const salvo = localStorage.getItem('tema')
  if (salvo === 'claro' || salvo === 'escuro') {
    return salvo
  }
  // Primeira visita: respeita a preferência do sistema operacional.
  const prefereEscuro =
    window.matchMedia && window.matchMedia('(prefers-color-scheme: dark)').matches
  return prefereEscuro ? 'escuro' : 'claro'
}

export function ThemeProvider({ children }) {
  const [tema, setTema] = useState(temaInicial)

  useEffect(() => {
    document.documentElement.setAttribute('data-tema', tema)
    localStorage.setItem('tema', tema)
  }, [tema])

  function alternarTema() {
    setTema((t) => (t === 'escuro' ? 'claro' : 'escuro'))
  }

  const valor = useMemo(
    () => ({ tema, alternarTema, escuro: tema === 'escuro' }),
    [tema],
  )

  return <ThemeContext.Provider value={valor}>{children}</ThemeContext.Provider>
}

export function useTheme() {
  const ctx = useContext(ThemeContext)
  if (!ctx) {
    throw new Error('useTheme deve ser usado dentro de ThemeProvider')
  }
  return ctx
}
