import { useState } from 'react'
import { Link, useLocation, useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext.jsx'
import { ROTA_INICIAL_POR_PERFIL } from '../config.js'
import { extrairMensagemErro } from '../services/api.js'
import Alerta from '../components/Alerta.jsx'
import BotaoTema from '../components/BotaoTema.jsx'

export default function Login() {
  const { login } = useAuth()
  const navigate = useNavigate()
  const location = useLocation()
  const [loginUsuario, setLoginUsuario] = useState('')
  const [senha, setSenha] = useState('')
  const [erro, setErro] = useState('')
  const [sucesso, setSucesso] = useState(location.state?.sucesso || '')
  const [carregando, setCarregando] = useState(false)

  async function enviar(e) {
    e.preventDefault()
    setErro('')
    setCarregando(true)
    try {
      const usuario = await login(loginUsuario.trim(), senha)
      navigate(ROTA_INICIAL_POR_PERFIL[usuario.perfil] || '/', { replace: true })
    } catch (err) {
      setErro(extrairMensagemErro(err, 'Usuário ou senha inválidos.'))
    } finally {
      setCarregando(false)
    }
  }

  return (
    <div className="login">
      <div style={{ position: 'fixed', top: '1rem', right: '1rem' }}>
        <BotaoTema />
      </div>
      <div className="login-card">
        <div className="login-header">
          <div className="login-logo">🎓</div>
          <h1 className="login-titulo">Academus</h1>
          <p className="login-descricao">Sistema de Matrículas · entre com seu usuário e senha</p>
        </div>

        {sucesso && <Alerta tipo="sucesso" onFechar={() => setSucesso('')}>{sucesso}</Alerta>}
        {erro && <Alerta tipo="erro" onFechar={() => setErro('')}>{erro}</Alerta>}

        <form className="formulario" onSubmit={enviar} style={{ marginTop: '1rem' }}>
          <div className="campo">
            <label className="campo-label" htmlFor="login">
              Usuário <span className="campo-obrigatorio">*</span>
            </label>
            <input
              id="login"
              className="input"
              value={loginUsuario}
              onChange={(e) => setLoginUsuario(e.target.value)}
              placeholder="ex.: secretaria, professor1, aluno1"
              autoFocus
              required
            />
          </div>

          <div className="campo">
            <label className="campo-label" htmlFor="senha">
              Senha <span className="campo-obrigatorio">*</span>
            </label>
            <input
              id="senha"
              type="password"
              className="input"
              value={senha}
              onChange={(e) => setSenha(e.target.value)}
              placeholder="••••••"
              required
            />
          </div>

          <button className="botao botao-primario botao-largo" disabled={carregando}>
            {carregando ? 'Entrando...' : 'Entrar'}
          </button>
        </form>

        <p className="texto-secundario" style={{ marginTop: '1rem', textAlign: 'center' }}>
          Não tem conta? <Link to="/cadastro" className="botao-texto">Cadastre-se</Link>
        </p>
      </div>
    </div>
  )
}
