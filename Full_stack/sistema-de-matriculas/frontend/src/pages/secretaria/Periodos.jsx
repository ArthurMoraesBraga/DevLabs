import { useState } from 'react'
import api, { extrairMensagemErro } from '../../services/api.js'
import { useLista } from '../../hooks/useLista.js'
import { SEMESTRE_ATUAL } from '../../config.js'
import { formatarData } from '../../utils/formatar.js'
import Loading from '../../components/Loading.jsx'
import Alerta from '../../components/Alerta.jsx'
import Modal from '../../components/Modal.jsx'
import Badge from '../../components/Badge.jsx'
import EstadoVazio from '../../components/EstadoVazio.jsx'

const VAZIO = { id: null, semestre: SEMESTRE_ATUAL, dataInicio: '', dataFim: '' }

export default function Periodos() {
  const { itens, carregando, erro, setErro, recarregar } = useLista('/secretaria/periodos')
  const [form, setForm] = useState(VAZIO)
  const [modalAberto, setModalAberto] = useState(false)
  const [confirmarEncerrar, setConfirmarEncerrar] = useState(null)
  const [sucesso, setSucesso] = useState('')
  const [salvando, setSalvando] = useState(false)

  function abrirNovo() {
    setForm(VAZIO)
    setModalAberto(true)
  }

  async function salvar(e) {
    e.preventDefault()
    setSalvando(true)
    setErro('')
    try {
      await api.post('/secretaria/periodos', form)
      setModalAberto(false)
      setSucesso('Período criado com sucesso.')
      await recarregar()
    } catch (err) {
      setErro(extrairMensagemErro(err))
    } finally {
      setSalvando(false)
    }
  }

  async function encerrar() {
    const periodo = confirmarEncerrar
    setConfirmarEncerrar(null)
    setErro('')
    try {
      const { data } = await api.post(`/secretaria/periodos/${periodo.id}/encerrar`)
      const ativas = data.filter((d) => d.status === 'ATIVA').length
      const canceladas = data.filter((d) => d.status === 'CANCELADA').length
      setSucesso(
        `Período encerrado. ${ativas} disciplina(s) ATIVADA(s) e ${canceladas} CANCELADA(s) (mínimo de 3 alunos).`,
      )
      await recarregar()
    } catch (err) {
      setErro(extrairMensagemErro(err))
    }
  }

  return (
    <>
      <div className="pagina-cabecalho">
        <div className="pagina-titulo">
          <h1>Períodos de Matrícula</h1>
          <p className="pagina-descricao">
            Abra o período para permitir matrículas e encerre para ativar/cancelar as disciplinas.
          </p>
        </div>
        <button className="botao botao-primario" onClick={abrirNovo}>
          + Novo período
        </button>
      </div>

      {erro && <Alerta tipo="erro" onFechar={() => setErro('')}>{erro}</Alerta>}
      {sucesso && <Alerta tipo="sucesso" onFechar={() => setSucesso('')}>{sucesso}</Alerta>}

      {carregando ? (
        <Loading />
      ) : itens.length === 0 ? (
        <EstadoVazio titulo="Nenhum período" descricao="Crie um período de matrícula." />
      ) : (
        <div className="tabela-container">
          <table className="tabela">
            <thead>
              <tr>
                <th>Semestre</th>
                <th>Início</th>
                <th>Fim</th>
                <th>Situação</th>
                <th style={{ width: 160 }}>Ações</th>
              </tr>
            </thead>
            <tbody>
              {itens.map((p) => (
                <tr key={p.id}>
                  <td>{p.semestre}</td>
                  <td>{formatarData(p.dataInicio)}</td>
                  <td>{formatarData(p.dataFim)}</td>
                  <td>
                    {p.encerrado ? (
                      <Badge variante="neutro">Encerrado</Badge>
                    ) : p.aberto ? (
                      <Badge variante="sucesso">Aberto</Badge>
                    ) : (
                      <Badge variante="aviso">Fechado</Badge>
                    )}
                  </td>
                  <td>
                    <button
                      className="botao botao-perigo botao-pequeno"
                      disabled={p.encerrado}
                      onClick={() => setConfirmarEncerrar(p)}
                    >
                      Encerrar período
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      <Modal
        titulo="Novo período de matrícula"
        aberto={modalAberto}
        onFechar={() => setModalAberto(false)}
        rodape={
          <>
            <button className="botao botao-secundario" onClick={() => setModalAberto(false)}>
              Cancelar
            </button>
            <button className="botao botao-primario" form="form-periodo" disabled={salvando}>
              {salvando ? 'Salvando...' : 'Salvar'}
            </button>
          </>
        }
      >
        <form id="form-periodo" className="formulario" onSubmit={salvar}>
          <div className="campo">
            <label className="campo-label">Semestre <span className="campo-obrigatorio">*</span></label>
            <input
              className="input"
              value={form.semestre}
              onChange={(e) => setForm({ ...form, semestre: e.target.value })}
              required
            />
          </div>
          <div className="formulario-grid">
            <div className="campo">
              <label className="campo-label">Data de início <span className="campo-obrigatorio">*</span></label>
              <input
                type="date"
                className="input"
                value={form.dataInicio}
                onChange={(e) => setForm({ ...form, dataInicio: e.target.value })}
                required
              />
            </div>
            <div className="campo">
              <label className="campo-label">Data de fim <span className="campo-obrigatorio">*</span></label>
              <input
                type="date"
                className="input"
                value={form.dataFim}
                onChange={(e) => setForm({ ...form, dataFim: e.target.value })}
                required
              />
            </div>
          </div>
        </form>
      </Modal>

      <Modal
        titulo="Encerrar período"
        aberto={!!confirmarEncerrar}
        onFechar={() => setConfirmarEncerrar(null)}
        rodape={
          <>
            <button className="botao botao-secundario" onClick={() => setConfirmarEncerrar(null)}>
              Cancelar
            </button>
            <button className="botao botao-perigo" onClick={encerrar}>
              Encerrar
            </button>
          </>
        }
      >
        <p>
          Ao encerrar o período <strong>{confirmarEncerrar?.semestre}</strong>, as disciplinas com
          pelo menos 3 alunos ficarão <strong>ATIVAS</strong> e as demais{' '}
          <strong>CANCELADAS</strong>. Esta ação não pode ser desfeita.
        </p>
      </Modal>
    </>
  )
}
