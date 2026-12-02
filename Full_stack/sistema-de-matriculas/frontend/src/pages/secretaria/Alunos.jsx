import { useEffect, useState } from 'react'
import api, { extrairMensagemErro } from '../../services/api.js'
import { useLista } from '../../hooks/useLista.js'
import Loading from '../../components/Loading.jsx'
import Alerta from '../../components/Alerta.jsx'
import Modal from '../../components/Modal.jsx'
import EstadoVazio from '../../components/EstadoVazio.jsx'

const VAZIO = { id: null, nome: '', login: '', senha: '', matricula: '', cursoId: '' }

export default function Alunos() {
  const { itens, carregando, erro, setErro, recarregar } = useLista('/secretaria/alunos')
  const [cursos, setCursos] = useState([])
  const [form, setForm] = useState(VAZIO)
  const [modalAberto, setModalAberto] = useState(false)
  const [confirmarExcluir, setConfirmarExcluir] = useState(null)
  const [sucesso, setSucesso] = useState('')
  const [salvando, setSalvando] = useState(false)

  useEffect(() => {
    api.get('/secretaria/cursos').then((r) => setCursos(r.data)).catch(() => {})
  }, [])

  function abrirNovo() {
    setForm(VAZIO)
    setModalAberto(true)
  }
  function abrirEditar(a) {
    setForm({
      id: a.id,
      nome: a.nome,
      login: a.login,
      senha: '',
      matricula: a.matricula || '',
      cursoId: a.cursoId || '',
    })
    setModalAberto(true)
  }

  async function salvar(e) {
    e.preventDefault()
    setSalvando(true)
    setErro('')
    try {
      if (form.id) {
        await api.put(`/secretaria/alunos/${form.id}`, form)
      } else {
        await api.post('/secretaria/alunos', form)
      }
      setModalAberto(false)
      setSucesso('Aluno salvo com sucesso.')
      await recarregar()
    } catch (err) {
      setErro(extrairMensagemErro(err))
    } finally {
      setSalvando(false)
    }
  }

  async function excluir() {
    try {
      await api.delete(`/secretaria/alunos/${confirmarExcluir.id}`)
      setConfirmarExcluir(null)
      setSucesso('Aluno excluído.')
      await recarregar()
    } catch (err) {
      setErro(extrairMensagemErro(err))
      setConfirmarExcluir(null)
    }
  }

  return (
    <>
      <div className="pagina-cabecalho">
        <div className="pagina-titulo">
          <h1>Alunos</h1>
          <p className="pagina-descricao">Cadastro dos alunos e vínculo com o curso.</p>
        </div>
        <button className="botao botao-primario" onClick={abrirNovo}>
          + Novo aluno
        </button>
      </div>

      {erro && <Alerta tipo="erro" onFechar={() => setErro('')}>{erro}</Alerta>}
      {sucesso && <Alerta tipo="sucesso" onFechar={() => setSucesso('')}>{sucesso}</Alerta>}

      {carregando ? (
        <Loading />
      ) : itens.length === 0 ? (
        <EstadoVazio titulo="Nenhum aluno" descricao="Cadastre o primeiro aluno." />
      ) : (
        <div className="tabela-container">
          <table className="tabela">
            <thead>
              <tr>
                <th>Nome</th>
                <th>Login</th>
                <th>Matrícula</th>
                <th>Curso</th>
                <th style={{ width: 140 }}>Ações</th>
              </tr>
            </thead>
            <tbody>
              {itens.map((a) => (
                <tr key={a.id}>
                  <td>{a.nome}</td>
                  <td>{a.login}</td>
                  <td>{a.matricula}</td>
                  <td>{a.cursoNome || '-'}</td>
                  <td>
                    <div className="tabela-acoes">
                      <button className="botao botao-secundario botao-pequeno" onClick={() => abrirEditar(a)}>
                        Editar
                      </button>
                      <button
                        className="botao botao-perigo botao-pequeno"
                        onClick={() => setConfirmarExcluir(a)}
                      >
                        Excluir
                      </button>
                    </div>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      <Modal
        titulo={form.id ? 'Editar aluno' : 'Novo aluno'}
        aberto={modalAberto}
        onFechar={() => setModalAberto(false)}
        rodape={
          <>
            <button className="botao botao-secundario" onClick={() => setModalAberto(false)}>
              Cancelar
            </button>
            <button className="botao botao-primario" form="form-aluno" disabled={salvando}>
              {salvando ? 'Salvando...' : 'Salvar'}
            </button>
          </>
        }
      >
        <form id="form-aluno" className="formulario" onSubmit={salvar}>
          <div className="formulario-grid">
            <div className="campo">
              <label className="campo-label">Nome <span className="campo-obrigatorio">*</span></label>
              <input
                className="input"
                value={form.nome}
                onChange={(e) => setForm({ ...form, nome: e.target.value })}
                required
              />
            </div>
            <div className="campo">
              <label className="campo-label">Matrícula <span className="campo-obrigatorio">*</span></label>
              <input
                className="input"
                value={form.matricula}
                onChange={(e) => setForm({ ...form, matricula: e.target.value })}
                required
              />
            </div>
          </div>
          <div className="formulario-grid">
            <div className="campo">
              <label className="campo-label">Login <span className="campo-obrigatorio">*</span></label>
              <input
                className="input"
                value={form.login}
                onChange={(e) => setForm({ ...form, login: e.target.value })}
                required
              />
            </div>
            <div className="campo">
              <label className="campo-label">
                Senha {form.id ? '' : <span className="campo-obrigatorio">*</span>}
              </label>
              <input
                type="password"
                className="input"
                value={form.senha}
                onChange={(e) => setForm({ ...form, senha: e.target.value })}
                placeholder={form.id ? 'Deixe em branco para manter' : ''}
                required={!form.id}
              />
            </div>
          </div>
          <div className="campo">
            <label className="campo-label">Curso</label>
            <select
              className="select"
              value={form.cursoId}
              onChange={(e) => setForm({ ...form, cursoId: e.target.value })}
            >
              <option value="">— Selecione —</option>
              {cursos.map((c) => (
                <option key={c.id} value={c.id}>
                  {c.nome}
                </option>
              ))}
            </select>
          </div>
        </form>
      </Modal>

      <Modal
        titulo="Confirmar exclusão"
        aberto={!!confirmarExcluir}
        onFechar={() => setConfirmarExcluir(null)}
        rodape={
          <>
            <button className="botao botao-secundario" onClick={() => setConfirmarExcluir(null)}>
              Cancelar
            </button>
            <button className="botao botao-perigo" onClick={excluir}>
              Excluir
            </button>
          </>
        }
      >
        <p>
          Excluir o aluno <strong>{confirmarExcluir?.nome}</strong>?
        </p>
      </Modal>
    </>
  )
}
