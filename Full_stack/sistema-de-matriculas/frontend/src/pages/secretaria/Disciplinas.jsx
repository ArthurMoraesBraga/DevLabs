import { useEffect, useState } from 'react'
import api, { extrairMensagemErro } from '../../services/api.js'
import { useLista } from '../../hooks/useLista.js'
import { SEMESTRE_ATUAL } from '../../config.js'
import { formatarMoeda } from '../../utils/formatar.js'
import Loading from '../../components/Loading.jsx'
import Alerta from '../../components/Alerta.jsx'
import Modal from '../../components/Modal.jsx'
import Badge from '../../components/Badge.jsx'
import EstadoVazio from '../../components/EstadoVazio.jsx'

const VAZIO = {
  id: null,
  codigo: '',
  nome: '',
  creditos: 4,
  valor: 0,
  professorId: '',
  cursoId: '',
  semestre: SEMESTRE_ATUAL,
  tipo: 'OBRIGATORIA',
}

export default function Disciplinas() {
  const { itens, carregando, erro, setErro, recarregar } = useLista('/secretaria/disciplinas')
  const [professores, setProfessores] = useState([])
  const [cursos, setCursos] = useState([])
  const [form, setForm] = useState(VAZIO)
  const [modalAberto, setModalAberto] = useState(false)
  const [confirmarExcluir, setConfirmarExcluir] = useState(null)
  const [sucesso, setSucesso] = useState('')
  const [salvando, setSalvando] = useState(false)

  useEffect(() => {
    api.get('/secretaria/professores').then((r) => setProfessores(r.data)).catch(() => {})
    api.get('/secretaria/cursos').then((r) => setCursos(r.data)).catch(() => {})
  }, [])

  function abrirNovo() {
    setForm(VAZIO)
    setModalAberto(true)
  }
  function abrirEditar(d) {
    setForm({
      id: d.id,
      codigo: d.codigo,
      nome: d.nome,
      creditos: d.creditos,
      valor: d.valor,
      professorId: d.professorId || '',
      cursoId: d.cursoId || '',
      semestre: d.semestre,
      tipo: d.tipo,
    })
    setModalAberto(true)
  }

  async function salvar(e) {
    e.preventDefault()
    setSalvando(true)
    setErro('')
    try {
      if (form.id) {
        await api.put(`/secretaria/disciplinas/${form.id}`, form)
      } else {
        await api.post('/secretaria/disciplinas', form)
      }
      setModalAberto(false)
      setSucesso('Disciplina salva com sucesso.')
      await recarregar()
    } catch (err) {
      setErro(extrairMensagemErro(err))
    } finally {
      setSalvando(false)
    }
  }

  async function excluir() {
    try {
      await api.delete(`/secretaria/disciplinas/${confirmarExcluir.id}`)
      setConfirmarExcluir(null)
      setSucesso('Disciplina excluída.')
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
          <h1>Disciplinas</h1>
          <p className="pagina-descricao">
            Disciplinas ofertadas por semestre. Capacidade máxima de 60 alunos cada.
          </p>
        </div>
        <button className="botao botao-primario" onClick={abrirNovo}>
          + Nova disciplina
        </button>
      </div>

      {erro && <Alerta tipo="erro" onFechar={() => setErro('')}>{erro}</Alerta>}
      {sucesso && <Alerta tipo="sucesso" onFechar={() => setSucesso('')}>{sucesso}</Alerta>}

      {carregando ? (
        <Loading />
      ) : itens.length === 0 ? (
        <EstadoVazio titulo="Nenhuma disciplina" descricao="Cadastre a primeira disciplina." />
      ) : (
        <div className="tabela-container">
          <table className="tabela">
            <thead>
              <tr>
                <th>Código</th>
                <th>Nome</th>
                <th>Tipo</th>
                <th>Prof.</th>
                <th>Valor</th>
                <th>Vagas</th>
                <th>Status</th>
                <th style={{ width: 140 }}>Ações</th>
              </tr>
            </thead>
            <tbody>
              {itens.map((d) => (
                <tr key={d.id}>
                  <td>{d.codigo}</td>
                  <td>{d.nome}</td>
                  <td><Badge>{d.tipo}</Badge></td>
                  <td>{d.professorNome || '-'}</td>
                  <td>{formatarMoeda(d.valor)}</td>
                  <td>
                    {d.totalMatriculados}/{d.capacidadeMaxima}
                  </td>
                  <td><Badge>{d.status}</Badge></td>
                  <td>
                    <div className="tabela-acoes">
                      <button className="botao botao-secundario botao-pequeno" onClick={() => abrirEditar(d)}>
                        Editar
                      </button>
                      <button
                        className="botao botao-perigo botao-pequeno"
                        onClick={() => setConfirmarExcluir(d)}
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
        titulo={form.id ? 'Editar disciplina' : 'Nova disciplina'}
        aberto={modalAberto}
        onFechar={() => setModalAberto(false)}
        rodape={
          <>
            <button className="botao botao-secundario" onClick={() => setModalAberto(false)}>
              Cancelar
            </button>
            <button className="botao botao-primario" form="form-disc" disabled={salvando}>
              {salvando ? 'Salvando...' : 'Salvar'}
            </button>
          </>
        }
      >
        <form id="form-disc" className="formulario" onSubmit={salvar}>
          <div className="formulario-grid">
            <div className="campo">
              <label className="campo-label">Código <span className="campo-obrigatorio">*</span></label>
              <input
                className="input"
                value={form.codigo}
                onChange={(e) => setForm({ ...form, codigo: e.target.value })}
                required
              />
            </div>
            <div className="campo">
              <label className="campo-label">Semestre <span className="campo-obrigatorio">*</span></label>
              <input
                className="input"
                value={form.semestre}
                onChange={(e) => setForm({ ...form, semestre: e.target.value })}
                required
              />
            </div>
          </div>
          <div className="campo">
            <label className="campo-label">Nome <span className="campo-obrigatorio">*</span></label>
            <input
              className="input"
              value={form.nome}
              onChange={(e) => setForm({ ...form, nome: e.target.value })}
              required
            />
          </div>
          <div className="formulario-grid">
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
            <div className="campo">
              <label className="campo-label">Valor (R$)</label>
              <input
                type="number"
                min="0"
                step="0.01"
                className="input"
                value={form.valor}
                onChange={(e) => setForm({ ...form, valor: Number(e.target.value) })}
              />
            </div>
          </div>
          <div className="formulario-grid">
            <div className="campo">
              <label className="campo-label">Tipo <span className="campo-obrigatorio">*</span></label>
              <select
                className="select"
                value={form.tipo}
                onChange={(e) => setForm({ ...form, tipo: e.target.value })}
              >
                <option value="OBRIGATORIA">Obrigatória</option>
                <option value="OPTATIVA">Optativa</option>
              </select>
            </div>
            <div className="campo">
              <label className="campo-label">Professor</label>
              <select
                className="select"
                value={form.professorId}
                onChange={(e) => setForm({ ...form, professorId: e.target.value })}
              >
                <option value="">— Selecione —</option>
                {professores.map((p) => (
                  <option key={p.id} value={p.id}>
                    {p.nome}
                  </option>
                ))}
              </select>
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
          Excluir a disciplina <strong>{confirmarExcluir?.nome}</strong>?
        </p>
      </Modal>
    </>
  )
}
