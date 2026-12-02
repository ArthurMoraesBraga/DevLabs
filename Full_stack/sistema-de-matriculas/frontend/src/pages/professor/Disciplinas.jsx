import { useEffect, useState } from 'react'
import api, { extrairMensagemErro } from '../../services/api.js'
import { formatarMoeda, formatarDataHora } from '../../utils/formatar.js'
import Loading from '../../components/Loading.jsx'
import Alerta from '../../components/Alerta.jsx'
import Badge from '../../components/Badge.jsx'
import EstadoVazio from '../../components/EstadoVazio.jsx'

export default function Disciplinas() {
  const [disciplinas, setDisciplinas] = useState([])
  const [carregando, setCarregando] = useState(true)
  const [erro, setErro] = useState('')

  const [selecionada, setSelecionada] = useState(null)
  const [alunos, setAlunos] = useState([])
  const [carregandoAlunos, setCarregandoAlunos] = useState(false)

  useEffect(() => {
    api
      .get('/professor/disciplinas')
      .then((r) => setDisciplinas(r.data))
      .catch((e) => setErro(extrairMensagemErro(e)))
      .finally(() => setCarregando(false))
  }, [])

  async function verAlunos(d) {
    setSelecionada(d)
    setCarregandoAlunos(true)
    setErro('')
    try {
      const { data } = await api.get(`/professor/disciplinas/${d.id}/alunos`)
      setAlunos(data)
    } catch (err) {
      setErro(extrairMensagemErro(err))
      setAlunos([])
    } finally {
      setCarregandoAlunos(false)
    }
  }

  return (
    <>
      <div className="pagina-cabecalho">
        <div className="pagina-titulo">
          <h1>Minhas Disciplinas</h1>
          <p className="pagina-descricao">
            Clique em uma disciplina para ver os alunos matriculados.
          </p>
        </div>
      </div>

      {erro && <Alerta tipo="erro" onFechar={() => setErro('')}>{erro}</Alerta>}

      {carregando ? (
        <Loading />
      ) : disciplinas.length === 0 ? (
        <EstadoVazio
          titulo="Nenhuma disciplina"
          descricao="Você ainda não está vinculado a nenhuma disciplina."
        />
      ) : (
        <div className="disciplinas-grid">
          {disciplinas.map((d) => (
            <div
              key={d.id}
              className={`disciplina-card ${selecionada?.id === d.id ? 'matricula-opcao-selecionada' : ''}`}
            >
              <div className="disciplina-card-header">
                <div className="disciplina-nome">{d.nome}</div>
                <Badge>{d.status}</Badge>
              </div>
              <div className="disciplina-info">
                <span>{d.codigo}</span>
                <span>· {d.creditos} créditos</span>
                <span>· {formatarMoeda(d.valor)}</span>
                <span>· {d.totalMatriculados}/{d.capacidadeMaxima} alunos</span>
              </div>
              <div className="disciplina-acoes">
                <button className="botao botao-primario botao-pequeno" onClick={() => verAlunos(d)}>
                  Ver alunos
                </button>
              </div>
            </div>
          ))}
        </div>
      )}

      {selecionada && (
        <div className="card mt-4">
          <div className="card-header">
            <div>
              <div className="card-titulo">Alunos — {selecionada.nome}</div>
              <div className="card-descricao">{selecionada.codigo}</div>
            </div>
            <button className="botao botao-secundario botao-pequeno" onClick={() => setSelecionada(null)}>
              Fechar
            </button>
          </div>

          {carregandoAlunos ? (
            <Loading texto="Carregando alunos..." />
          ) : alunos.length === 0 ? (
            <EstadoVazio
              titulo="Nenhum aluno matriculado"
              descricao="Ainda não há alunos matriculados nesta disciplina."
            />
          ) : (
            <div className="tabela-container">
              <table className="tabela">
                <thead>
                  <tr>
                    <th>Aluno</th>
                    <th>Tipo</th>
                    <th>Data da matrícula</th>
                  </tr>
                </thead>
                <tbody>
                  {alunos.map((m) => (
                    <tr key={m.id}>
                      <td>{m.alunoNome}</td>
                      <td><Badge>{m.tipo}</Badge></td>
                      <td>{formatarDataHora(m.dataMatricula)}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          )}
        </div>
      )}
    </>
  )
}
