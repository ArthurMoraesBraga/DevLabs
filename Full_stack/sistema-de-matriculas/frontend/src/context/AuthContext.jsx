import { createContext, useContext, useMemo, useState } from 'react'
import api from '../services/api.js'

const AuthContext = createContext(null)

export function AuthProvider({ children }) {
  const [usuario, setUsuario] = useState(() => {
    const salvo = localStorage.getItem('usuario')
    return salvo ? JSON.parse(salvo) : null
  })

  async function login(loginUsuario, senha) {
    const { data } = await api.post('/auth/login', { login: loginUsuario, senha })
    const dadosUsuario = {
      nome: data.nome,
      perfil: data.perfil,
      usuarioId: data.usuarioId,
      login: loginUsuario,
    }
    localStorage.setItem('token', data.token)
    localStorage.setItem('usuario', JSON.stringify(dadosUsuario))
    setUsuario(dadosUsuario)
    return dadosUsuario
  }

  function logout() {
    localStorage.removeItem('token')
    localStorage.removeItem('usuario')
    setUsuario(null)
  }

  const valor = useMemo(
    () => ({ usuario, autenticado: !!usuario, login, logout }),
    [usuario],
  )

  return <AuthContext.Provider value={valor}>{children}</AuthContext.Provider>
}

export function useAuth() {
  const ctx = useContext(AuthContext)
  if (!ctx) {
    throw new Error('useAuth deve ser usado dentro de AuthProvider')
  }
  return ctx
}
