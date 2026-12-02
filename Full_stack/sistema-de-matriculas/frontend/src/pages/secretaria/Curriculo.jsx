import { useEffect, useState } from 'react'
import api, { extrairMensagemErro } from '../../services/api.js'
import { SEMESTRE_ATUAL } from '../../config.js'
import { formatarMoeda } from '../../utils/formatar.js'
import Loading from '../../components/Loading.jsx'
import Alerta from '../../components/Alerta.jsx'
import Badge from '../../components/Badge.jsx'
import EstadoVazio from '../../components/EstadoVazio.jsx'

export default function Curriculo() {
  const [cursos, setCursos] = useState([])
  const [cursoId, setCursoId] = useState('')
  const [semestre, setSemestre] = useState(SEMESTRE_ATUAL)
  const [curriculo, setCurriculo] = useState(null)
  const [carregando, setCarregando] = useState(false)
  const [erro, setErro] = useState('')
  const [sucesso, setSucesso] = useState('')

  useEffect(() => {
    api.get('/secretaria/cursos').then((r) => {
      setCursos(r.data)
      if (r.data.length) setCursoId(r.data[0].id)
    })
  }, [])

  async function gerar() {
    if (!cursoId) return
    setCarregando(true)
    setErro('')
    setSucesso('')
    try {
      const { data } = await api.post('/secretaria/curriculos', { semestre, cursoId })
      setCurriculo(data)
      setSucesso('Currículo gerado/atualizado com sucesso.')
    } catch (err) {
      setErro(extrairMensagemErro(err))
      setCurriculo(null)
    } finally {
      setCarregando(false)
    }
  }

  return (
    <>
      <div className="pagina-cabecalho">
        <div className="pagina-titulo">
          <h1>Currículo do Semestre</h1>
          <p className="pagina-descricao">
            Gera o currículo reunindo as disciplinas do curso ofertadas no semestre.
          </p>
        </div>
      </div>

      {erro && <Alerta tipo="erro" onFechar={() => setErro('')}>{erro}</Alerta>}
      {sucesso && <Alerta tipo="sucesso" onFechar={() => setSucesso('')}>{sucesso}</Alerta>}

      <div className="filtros">
        <div className="filtro">
          <label className="campo-label">Curso</label>
          <select className="select" value={cursoId} onChange={(e) => setCursoId(e.target.value)}>
            {cursos.map((c) => (
              <option key={c.id} value={c.id}>
                {c.nome}
              </option>
            ))}
          </select>
        </div>
        <div className="filtro">
          <label className="campo-label">Semestre</label>
          <input className="input" value={semestre} onChange={(e) => setSemestre(e.target.value)} />
        </div>
        <button className="botao botao-primario" onClick={gerar} disabled={!cursoId}>
          Gerar currículo
        </button>
      </div>

      {carregando ? (
        <Loading />
      ) : !curriculo ? (
        <EstadoVazio
          titulo="Nenhum currículo gerado"
          descricao="Selecione um curso e um semestre e clique em Gerar currículo."
        />
      ) : curriculo.disciplinas.length === 0 ? (
        <EstadoVazio
          titulo="Currículo vazio"
          descricao="Não há disciplinas deste curso ofertadas neste semestre."
        />
      ) : (
        <div className="card">
          <div className="card-header">
            <div>
              <div className="card-titulo">
                {curriculo.cursoNome} — {curriculo.semestre}
              </div>
              <div className="card-descricao">{curriculo.disciplinas.length} disciplina(s)</div>
            </div>
          </div>
          <div className="tabela-container">
            <table className="tabela">
              <thead>
                <tr>
                  <th>Código</th>
                  <th>Nome</th>
                  <th>Tipo</th>
                  <th>Créditos</th>
                  <th>Valor</th>
                  <th>Status</th>
                </tr>
              </thead>
              <tbody>
                {curriculo.disciplinas.map((d) => (
                  <tr key={d.id}>
                    <td>{d.codigo}</td>
                    <td>{d.nome}</td>
                    <td><Badge>{d.tipo}</Badge></td>
                    <td>{d.creditos}</td>
                    <td>{formatarMoeda(d.valor)}</td>
                    <td><Badge>{d.status}</Badge></td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      )}
    </>
  )
}
