import { useCallback, useEffect, useMemo, useState } from 'react'
import api, { extrairMensagemErro } from '../../services/api.js'
import { SEMESTRE_ATUAL, PERIODOS } from '../../config.js'
import { formatarMoeda } from '../../utils/formatar.js'
import Loading from '../../components/Loading.jsx'
import Alerta from '../../components/Alerta.jsx'
import Badge from '../../components/Badge.jsx'
import Modal from '../../components/Modal.jsx'
import EstadoVazio from '../../components/EstadoVazio.jsx'

const MAX_OBRIGATORIAS = 4
const MAX_OPTATIVAS = 2

function BarraVagas({ ocupadas, total }) {
  const pct = Math.min(100, Math.round((ocupadas / total) * 100))
  const classe =
    ocupadas >= total ? 'vagas-progresso-lotada' : pct >= 80 ? 'vagas-progresso-alerta' : ''
  return (
    <div className="vagas">
      <div className="vagas-info">
        <span>Vagas</span>
        <span>
          {ocupadas}/{total}
        </span>
      </div>
      <div className="vagas-barra">
        <div className={`vagas-progresso ${classe}`} style={{ width: `${pct}%` }} />
      </div>
    </div>
  )
}

export default function Matricula() {
  const [semestre, setSemestre] = useState(SEMESTRE_ATUAL)
  const [busca, setBusca] = useState('')
  const [disciplinas, setDisciplinas] = useState([])
  const [matriculas, setMatriculas] = useState([])
  const [carregando, setCarregando] = useState(true)
  const [erro, setErro] = useState('')
  const [sucesso, setSucesso] = useState('')
  const [confirmarCancelar, setConfirmarCancelar] = useState(null)
  const [confirmando, setConfirmando] = useState(false)

  const carregar = useCallback(async () => {
    setCarregando(true)
    setErro('')
    try {
      const [d, m] = await Promise.all([
        api.get('/aluno/disciplinas', { params: { semestre } }),
        api.get('/aluno/matriculas', { params: { semestre } }),
      ])
      setDisciplinas(d.data)
      setMatriculas(m.data)
    } catch (err) {
      setErro(extrairMensagemErro(err))
    } finally {
      setCarregando(false)
    }
  }, [semestre])

  useEffect(() => {
    carregar()
  }, [carregar])

  const periodoAtual = PERIODOS.find((p) => p.semestre === semestre)

  const ativas = useMemo(() => matriculas.filter((m) => m.status === 'ATIVA'), [matriculas])
  const obrigatorias = ativas.filter((m) => m.tipo === 'OBRIGATORIA')
  const optativas = ativas.filter((m) => m.tipo === 'OPTATIVA')
  const idsMatriculados = new Set(ativas.map((m) => m.disciplinaId))

  const disciplinasFiltradas = useMemo(() => {
    const termo = busca.trim().toLowerCase()
    if (!termo) return disciplinas
    return disciplinas.filter(
      (d) =>
        d.nome.toLowerCase().includes(termo) ||
        (d.codigo || '').toLowerCase().includes(termo),
    )
  }, [disciplinas, busca])

  async function matricular(disciplina) {
    setErro('')
    setSucesso('')
    try {
      await api.post('/aluno/matriculas', { disciplinaId: disciplina.id })
      setSucesso(`Matrícula em "${disciplina.nome}" realizada.`)
      await carregar()
    } catch (err) {
      setErro(extrairMensagemErro(err))
    }
  }

  async function cancelar() {
    const m = confirmarCancelar
    setConfirmarCancelar(null)
    setErro('')
    setSucesso('')
    try {
      await api.delete(`/aluno/matriculas/${m.id}`)
      setSucesso(`Matrícula em "${m.disciplinaNome}" cancelada.`)
      await carregar()
    } catch (err) {
      setErro(extrairMensagemErro(err))
    }
  }

  async function confirmarSemestre() {
    setConfirmando(true)
    setErro('')
    setSucesso('')
    try {
      const { data } = await api.post('/aluno/matriculas/confirmar', null, {
        params: { semestre },
      })
      setSucesso(
        `Matrícula confirmada! Cobrança de ${formatarMoeda(data.valor)} gerada (${data.disciplinas.length} disciplina(s)).`,
      )
      await carregar()
    } catch (err) {
      setErro(extrairMensagemErro(err))
    } finally {
      setConfirmando(false)
    }
  }

  return (
    <>
      <div className="pagina-cabecalho">
        <div className="pagina-titulo">
          <h1>Matrícula — {periodoAtual ? periodoAtual.rotulo : semestre}</h1>
          <p className="pagina-descricao">
            Escolha o período, pesquise as disciplinas e matricule-se em até{' '}
            {MAX_OBRIGATORIAS} obrigatórias e {MAX_OPTATIVAS} optativas. Ao finalizar,
            confirme para gerar a cobrança.
          </p>
        </div>
      </div>

      <div className="filtros">
        <div className="filtro">
          <label className="campo-label" htmlFor="periodo">Período</label>
          <select
            id="periodo"
            className="select"
            value={semestre}
            onChange={(e) => setSemestre(e.target.value)}
          >
            {PERIODOS.map((p) => (
              <option key={p.semestre} value={p.semestre}>
                {p.rotulo}
              </option>
            ))}
          </select>
        </div>
        <div className="busca">
          <label className="campo-label" htmlFor="busca">Pesquisar disciplina</label>
          <input
            id="busca"
            className="input"
            placeholder="Digite o nome ou o código da disciplina..."
            value={busca}
            onChange={(e) => setBusca(e.target.value)}
          />
        </div>
      </div>

      {erro && <Alerta tipo="erro" onFechar={() => setErro('')}>{erro}</Alerta>}
      {sucesso && <Alerta tipo="sucesso" onFechar={() => setSucesso('')}>{sucesso}</Alerta>}

      {carregando ? (
        <Loading />
      ) : (
        <>
          <div className="matricula-resumo">
            <div className="card indicador">
              <span className="indicador-label">Obrigatórias</span>
              <span className="indicador-valor">
                {obrigatorias.length}/{MAX_OBRIGATORIAS}
              </span>
            </div>
            <div className="card indicador">
              <span className="indicador-label">Optativas</span>
              <span className="indicador-valor">
                {optativas.length}/{MAX_OPTATIVAS}
              </span>
            </div>
          </div>

          {ativas.length > 0 && (
            <div className="card mb-4">
              <div className="card-header">
                <div className="card-titulo">Minha matrícula</div>
                <button
                  className="botao botao-sucesso botao-pequeno"
                  onClick={confirmarSemestre}
                  disabled={confirmando}
                >
                  {confirmando ? 'Confirmando...' : 'Confirmar matrícula'}
                </button>
              </div>
              <div className="matricula-opcoes">
                {ativas.map((m) => (
                  <div key={m.id} className="matricula-opcao matricula-opcao-selecionada">
                    <div className="matricula-opcao-info">
                      <strong>{m.disciplinaNome}</strong>
                      <span className="texto-secundario">
                        {m.disciplinaCodigo} · <Badge>{m.tipo}</Badge> · {formatarMoeda(m.disciplinaValor)}
                      </span>
                    </div>
                    <button
                      className="botao botao-perigo botao-pequeno"
                      onClick={() => setConfirmarCancelar(m)}
                    >
                      Cancelar
                    </button>
                  </div>
                ))}
              </div>
            </div>
          )}

          <h2 className="mb-4">
            Disciplinas disponíveis{' '}
            <span className="texto-secundario" style={{ fontSize: '0.875rem', fontWeight: 400 }}>
              ({disciplinasFiltradas.length})
            </span>
          </h2>

          {disciplinasFiltradas.length === 0 ? (
            <EstadoVazio
              titulo="Nenhuma disciplina encontrada"
              descricao={
                busca
                  ? 'Nenhuma disciplina corresponde à sua busca neste período.'
                  : 'Não há disciplinas ofertadas neste período.'
              }
            />
          ) : (
          <div className="disciplinas-grid">
            {disciplinasFiltradas.map((d) => {
              const jaMatriculado = idsMatriculados.has(d.id)
              const lotada = d.status === 'LOTADA' || d.totalMatriculados >= d.capacidadeMaxima
              const cancelada = d.status === 'CANCELADA'
              const limiteAtingido =
                (d.tipo === 'OBRIGATORIA' && obrigatorias.length >= MAX_OBRIGATORIAS) ||
                (d.tipo === 'OPTATIVA' && optativas.length >= MAX_OPTATIVAS)
              const bloqueado = jaMatriculado || lotada || cancelada || limiteAtingido

              return (
                <div key={d.id} className="disciplina-card">
                  <div className="disciplina-card-header">
                    <div className="disciplina-nome">{d.nome}</div>
                    <Badge>{d.tipo}</Badge>
                  </div>
                  <div className="disciplina-info">
                    <span>{d.codigo}</span>
                    <span>· {d.creditos} créditos</span>
                    <span>· {formatarMoeda(d.valor)}</span>
                    {d.professorNome && <span>· {d.professorNome}</span>}
                  </div>

                  <BarraVagas ocupadas={d.totalMatriculados} total={d.capacidadeMaxima} />

                  {lotada && !jaMatriculado && (
                    <Alerta tipo="erro">Disciplina lotada (60 alunos).</Alerta>
                  )}
                  {cancelada && <Alerta tipo="aviso">Disciplina cancelada.</Alerta>}
                  {jaMatriculado && <Alerta tipo="sucesso">Você já está matriculado.</Alerta>}
                  {limiteAtingido && !jaMatriculado && !lotada && !cancelada && (
                    <Alerta tipo="aviso">
                      Limite de {d.tipo === 'OBRIGATORIA' ? MAX_OBRIGATORIAS : MAX_OPTATIVAS}{' '}
                      {d.tipo === 'OBRIGATORIA' ? 'obrigatórias' : 'optativas'} atingido.
                    </Alerta>
                  )}

                  <div className="disciplina-acoes">
                    <button
                      className="botao botao-primario botao-pequeno"
                      disabled={bloqueado}
                      onClick={() => matricular(d)}
                    >
                      Matricular
                    </button>
                  </div>
                </div>
              )
            })}
          </div>
          )}
        </>
      )}

      <Modal
        titulo="Cancelar matrícula"
        aberto={!!confirmarCancelar}
        onFechar={() => setConfirmarCancelar(null)}
        rodape={
          <>
            <button className="botao botao-secundario" onClick={() => setConfirmarCancelar(null)}>
              Voltar
            </button>
            <button className="botao botao-perigo" onClick={cancelar}>
              Cancelar matrícula
            </button>
          </>
        }
      >
        <p>
          Cancelar a matrícula em <strong>{confirmarCancelar?.disciplinaNome}</strong>?
        </p>
      </Modal>
    </>
  )
}
