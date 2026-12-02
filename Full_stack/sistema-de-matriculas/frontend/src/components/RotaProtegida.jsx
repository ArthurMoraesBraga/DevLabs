import { Navigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext.jsx'
import { ROTA_INICIAL_POR_PERFIL } from '../config.js'

/**
 * Protege rotas por autenticação e perfil. Se não logado, manda pro login.
 * Se logado mas sem o perfil exigido, manda pro painel do próprio perfil.
 */
export default function RotaProtegida({ perfil, children }) {
  const { usuario, autenticado } = useAuth()

  if (!autenticado) {
    return <Navigate to="/login" replace />
  }

  if (perfil && usuario.perfil !== perfil) {
    return <Navigate to={ROTA_INICIAL_POR_PERFIL[usuario.perfil] || '/login'} replace />
  }

  return children
}
