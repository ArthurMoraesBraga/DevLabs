import { useState } from 'react'
import api, { extrairMensagemErro } from '../../services/api.js'
import { useLista } from '../../hooks/useLista.js'
import Loading from '../../components/Loading.jsx'
import Alerta from '../../components/Alerta.jsx'
import Modal from '../../components/Modal.jsx'
import EstadoVazio from '../../components/EstadoVazio.jsx'

const VAZIO = { id: null, nome: '', creditos: 0 }

export default function Cursos() {
  const { itens, carregando, erro, setErro, recarregar } = useLista('/secretaria/cursos')
  const [form, setForm] = useState(VAZIO)
  const [modalAberto, setModalAberto] = useState(false)
  const [confirmarExcluir, setConfirmarExcluir] = useState(null)
  const [sucesso, setSucesso] = useState('')
  const [salvando, setSalvando] = useState(false)

  function abrirNovo() {
    setForm(VAZIO)
    setModalAberto(true)
  }
  function abrirEditar(c) {
    setForm({ id: c.id, nome: c.nome, creditos: c.creditos })
    setModalAberto(true)
  }

  async function salvar(e) {
    e.preventDefault()
    setSalvando(true)
    setErro('')
    try {
      if (form.id) {
        await api.put(`/secretaria/cursos/${form.id}`, form)
      } else {
        await api.post('/secretaria/cursos', form)
      }
      setModalAberto(false)
      setSucesso('Curso salvo com sucesso.')
      await recarregar()
    } catch (err) {
      setErro(extrairMensagemErro(err))
    } finally {
      setSalvando(false)
    }
  }

  async function excluir() {
    try {
      await api.delete(`/secretaria/cursos/${confirmarExcluir.id}`)
      setConfirmarExcluir(null)
      setSucesso('Curso excluído.')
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
          <h1>Cursos</h1>
          <p className="pagina-descricao">Cadastro de cursos (nome e número de créditos).</p>
        </div>
        <button className="botao botao-primario" onClick={abrirNovo}>
          + Novo curso
        </button>
      </div>

      {erro && <Alerta tipo="erro" onFechar={() => setErro('')}>{erro}</Alerta>}
      {sucesso && <Alerta tipo="sucesso" onFechar={() => setSucesso('')}>{sucesso}</Alerta>}

      {carregando ? (
        <Loading />
      ) : itens.length === 0 ? (
        <EstadoVazio titulo="Nenhum curso" descricao="Cadastre o primeiro curso." />
      ) : (
        <div className="tabela-container">
          <table className="tabela">
            <thead>
              <tr>
                <th>Nome</th>
                <th>Créditos</th>
                <th>Disciplinas</th>
                <th style={{ width: 140 }}>Ações</th>
              </tr>
            </thead>
            <tbody>
              {itens.map((c) => (
                <tr key={c.id}>
                  <td>{c.nome}</td>
                  <td>{c.creditos}</td>
                  <td>{c.disciplinasIds?.length || 0}</td>
                  <td>
                    <div className="tabela-acoes">
                      <button className="botao botao-secundario botao-pequeno" onClick={() => abrirEditar(c)}>
                        Editar
                      </button>
                      <button
                        className="botao botao-perigo botao-pequeno"
                        onClick={() => setConfirmarExcluir(c)}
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
        titulo={form.id ? 'Editar curso' : 'Novo curso'}
        aberto={modalAberto}
        onFechar={() => setModalAberto(false)}
        rodape={
          <>
            <button className="botao botao-secundario" onClick={() => setModalAberto(false)}>
              Cancelar
            </button>
            <button className="botao botao-primario" form="form-curso" disabled={salvando}>
              {salvando ? 'Salvando...' : 'Salvar'}
            </button>
          </>
        }
      >
        <form id="form-curso" className="formulario" onSubmit={salvar}>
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
            <label className="campo-label">Créditos <span className="campo-obrigatorio">*</span></label>
            <input
              type="number"
              min="1"
              className="input"
              value={form.creditos}
              onChange={(e) => setForm({ ...form, creditos: Number(e.target.value) })}
              required
            />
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
          Tem certeza que deseja excluir o curso <strong>{confirmarExcluir?.nome}</strong>?
        </p>
      </Modal>
    </>
  )
}
