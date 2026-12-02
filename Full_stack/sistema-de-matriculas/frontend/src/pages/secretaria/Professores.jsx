import { useState } from 'react'
import api, { extrairMensagemErro } from '../../services/api.js'
import { useLista } from '../../hooks/useLista.js'
import Loading from '../../components/Loading.jsx'
import Alerta from '../../components/Alerta.jsx'
import Modal from '../../components/Modal.jsx'
import EstadoVazio from '../../components/EstadoVazio.jsx'

const VAZIO = { id: null, nome: '', login: '', senha: '' }

export default function Professores() {
  const { itens, carregando, erro, setErro, recarregar } = useLista('/secretaria/professores')
  const [form, setForm] = useState(VAZIO)
  const [modalAberto, setModalAberto] = useState(false)
  const [confirmarExcluir, setConfirmarExcluir] = useState(null)
  const [sucesso, setSucesso] = useState('')
  const [salvando, setSalvando] = useState(false)

  function abrirNovo() {
    setForm(VAZIO)
    setModalAberto(true)
  }
  function abrirEditar(p) {
    setForm({ id: p.id, nome: p.nome, login: p.login, senha: '' })
    setModalAberto(true)
  }

  async function salvar(e) {
    e.preventDefault()
    setSalvando(true)
    setErro('')
    try {
      if (form.id) {
        await api.put(`/secretaria/professores/${form.id}`, form)
      } else {
        await api.post('/secretaria/professores', form)
      }
      setModalAberto(false)
      setSucesso('Professor salvo com sucesso.')
      await recarregar()
    } catch (err) {
      setErro(extrairMensagemErro(err))
    } finally {
      setSalvando(false)
    }
  }

  async function excluir() {
    try {
      await api.delete(`/secretaria/professores/${confirmarExcluir.id}`)
      setConfirmarExcluir(null)
      setSucesso('Professor excluído.')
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
          <h1>Professores</h1>
          <p className="pagina-descricao">Cadastro dos professores do sistema.</p>
        </div>
        <button className="botao botao-primario" onClick={abrirNovo}>
          + Novo professor
        </button>
      </div>

      {erro && <Alerta tipo="erro" onFechar={() => setErro('')}>{erro}</Alerta>}
      {sucesso && <Alerta tipo="sucesso" onFechar={() => setSucesso('')}>{sucesso}</Alerta>}

      {carregando ? (
        <Loading />
      ) : itens.length === 0 ? (
        <EstadoVazio titulo="Nenhum professor" descricao="Cadastre o primeiro professor." />
      ) : (
        <div className="tabela-container">
          <table className="tabela">
            <thead>
              <tr>
                <th>Nome</th>
                <th>Login</th>
                <th style={{ width: 140 }}>Ações</th>
              </tr>
            </thead>
            <tbody>
              {itens.map((p) => (
                <tr key={p.id}>
                  <td>{p.nome}</td>
                  <td>{p.login}</td>
                  <td>
                    <div className="tabela-acoes">
                      <button className="botao botao-secundario botao-pequeno" onClick={() => abrirEditar(p)}>
                        Editar
                      </button>
                      <button
                        className="botao botao-perigo botao-pequeno"
                        onClick={() => setConfirmarExcluir(p)}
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
        titulo={form.id ? 'Editar professor' : 'Novo professor'}
        aberto={modalAberto}
        onFechar={() => setModalAberto(false)}
        rodape={
          <>
            <button className="botao botao-secundario" onClick={() => setModalAberto(false)}>
              Cancelar
            </button>
            <button className="botao botao-primario" form="form-prof" disabled={salvando}>
              {salvando ? 'Salvando...' : 'Salvar'}
            </button>
          </>
        }
      >
        <form id="form-prof" className="formulario" onSubmit={salvar}>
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
              placeholder={form.id ? 'Deixe em branco para manter a atual' : ''}
              required={!form.id}
            />
            <span className="campo-ajuda">A senha é armazenada com hash BCrypt.</span>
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
          Excluir o professor <strong>{confirmarExcluir?.nome}</strong>?
        </p>
      </Modal>
    </>
  )
}
