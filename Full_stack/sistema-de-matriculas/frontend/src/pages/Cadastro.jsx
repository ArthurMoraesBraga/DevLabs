import { useEffect, useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext.jsx'
import api, { extrairMensagemErro } from '../services/api.js'
import Alerta from '../components/Alerta.jsx'
import BotaoTema from '../components/BotaoTema.jsx'

const VAZIO = { nome: '', login: '', senha: '', confirmarSenha: '', matricula: '', cursoId: '' }

export default function Cadastro() {
  const { registrar } = useAuth()
  const navigate = useNavigate()
  const [form, setForm] = useState(VAZIO)
  const [cursos, setCursos] = useState([])
  const [erro, setErro] = useState('')
  const [carregando, setCarregando] = useState(false)

  useEffect(() => {
    api.get('/auth/cursos').then((r) => setCursos(r.data)).catch(() => {})
  }, [])

  function alterar(campo, valor) {
    setForm((f) => ({ ...f, [campo]: valor }))
  }

  async function enviar(e) {
    e.preventDefault()
    setErro('')
    if (form.senha !== form.confirmarSenha) {
      setErro('As senhas não conferem.')
      return
    }
    if (form.senha.length < 6) {
      setErro('A senha deve ter pelo menos 6 caracteres.')
      return
    }
    setCarregando(true)
    try {
      await registrar({
        nome: form.nome.trim(),
        login: form.login.trim(),
        senha: form.senha,
        matricula: form.matricula.trim(),
        cursoId: form.cursoId || null,
      })
      // Cadastro feito: leva para o login com mensagem de sucesso.
      navigate('/login', {
        replace: true,
        state: { sucesso: 'Conta criada com sucesso! Faça login para entrar.' },
      })
    } catch (err) {
      setErro(extrairMensagemErro(err, 'Não foi possível concluir o cadastro.'))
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
          <h1 className="login-titulo">Criar conta de aluno</h1>
          <p className="login-descricao">Preencha seus dados para se cadastrar</p>
        </div>

        {erro && <Alerta tipo="erro" onFechar={() => setErro('')}>{erro}</Alerta>}

        <form className="formulario" onSubmit={enviar} style={{ marginTop: '1rem' }}>
          <div className="campo">
            <label className="campo-label" htmlFor="nome">
              Nome completo <span className="campo-obrigatorio">*</span>
            </label>
            <input
              id="nome"
              className="input"
              value={form.nome}
              onChange={(e) => alterar('nome', e.target.value)}
              required
              autoFocus
            />
          </div>

          <div className="campo">
            <label className="campo-label" htmlFor="matricula">
              Matrícula <span className="campo-obrigatorio">*</span>
            </label>
            <input
              id="matricula"
              className="input"
              value={form.matricula}
              onChange={(e) => alterar('matricula', e.target.value)}
              required
            />
          </div>

          <div className="campo">
            <label className="campo-label" htmlFor="login">
              Login (usuário) <span className="campo-obrigatorio">*</span>
            </label>
            <input
              id="login"
              className="input"
              value={form.login}
              onChange={(e) => alterar('login', e.target.value)}
              required
            />
          </div>

          <div className="campo">
            <label className="campo-label" htmlFor="curso">Curso</label>
            <select
              id="curso"
              className="select"
              value={form.cursoId}
              onChange={(e) => alterar('cursoId', e.target.value)}
            >
              <option value="">— Selecione (opcional) —</option>
              {cursos.map((c) => (
                <option key={c.id} value={c.id}>
                  {c.nome}
                </option>
              ))}
            </select>
          </div>

          <div className="campo">
            <label className="campo-label" htmlFor="senha">
              Senha <span className="campo-obrigatorio">*</span>
            </label>
            <input
              id="senha"
              type="password"
              className="input"
              value={form.senha}
              onChange={(e) => alterar('senha', e.target.value)}
              placeholder="mínimo 6 caracteres"
              required
            />
          </div>

          <div className="campo">
            <label className="campo-label" htmlFor="confirmar">
              Confirmar senha <span className="campo-obrigatorio">*</span>
            </label>
            <input
              id="confirmar"
              type="password"
              className="input"
              value={form.confirmarSenha}
              onChange={(e) => alterar('confirmarSenha', e.target.value)}
              required
            />
          </div>

          <button className="botao botao-primario botao-largo" disabled={carregando}>
            {carregando ? 'Cadastrando...' : 'Criar conta'}
          </button>
        </form>

        <p className="texto-secundario" style={{ marginTop: '1rem', textAlign: 'center' }}>
          Já tem conta? <Link to="/login" className="botao-texto">Entrar</Link>
        </p>
      </div>
    </div>
  )
}
