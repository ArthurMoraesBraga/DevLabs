import { useLista } from '../../hooks/useLista.js'
import { formatarMoeda, formatarDataHora } from '../../utils/formatar.js'
import Loading from '../../components/Loading.jsx'
import Alerta from '../../components/Alerta.jsx'
import EstadoVazio from '../../components/EstadoVazio.jsx'

export default function Cobrancas() {
  const { itens, carregando, erro } = useLista('/secretaria/cobrancas')

  return (
    <>
      <div className="pagina-cabecalho">
        <div className="pagina-titulo">
          <h1>Cobranças Geradas</h1>
          <p className="pagina-descricao">
            Notificações enviadas ao sistema de cobranças quando os alunos confirmam a matrícula.
          </p>
        </div>
      </div>

      {erro && <Alerta tipo="erro">{erro}</Alerta>}

      {carregando ? (
        <Loading />
      ) : itens.length === 0 ? (
        <EstadoVazio
          titulo="Nenhuma cobrança"
          descricao="As cobranças aparecem aqui quando um aluno confirma a matrícula do semestre."
        />
      ) : (
        <div className="tabela-container">
          <table className="tabela">
            <thead>
              <tr>
                <th>Aluno</th>
                <th>Semestre</th>
                <th>Disciplinas</th>
                <th>Valor</th>
                <th>Data</th>
              </tr>
            </thead>
            <tbody>
              {itens.map((c) => (
                <tr key={c.id}>
                  <td>{c.alunoNome}</td>
                  <td>{c.semestre}</td>
                  <td>{c.disciplinas.join(', ')}</td>
                  <td>{formatarMoeda(c.valor)}</td>
                  <td>{formatarDataHora(c.data)}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </>
  )
}
