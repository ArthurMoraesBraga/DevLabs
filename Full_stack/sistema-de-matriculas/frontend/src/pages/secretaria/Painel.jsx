import { useEffect, useState } from 'react'
import api, { extrairMensagemErro } from '../../services/api.js'
import Loading from '../../components/Loading.jsx'
import Alerta from '../../components/Alerta.jsx'

function Indicador({ label, valor, descricao }) {
  return (
    <div className="card indicador">
      <span className="indicador-label">{label}</span>
      <span className="indicador-valor">{valor}</span>
      {descricao && <span className="indicador-descricao">{descricao}</span>}
    </div>
  )
}

export default function Painel() {
  const [dados, setDados] = useState(null)
  const [carregando, setCarregando] = useState(true)
  const [erro, setErro] = useState('')

  useEffect(() => {
    api
      .get('/secretaria/dashboard')
      .then((r) => setDados(r.data))
      .catch((e) => setErro(extrairMensagemErro(e)))
      .finally(() => setCarregando(false))
  }, [])

  return (
    <>
      <div className="pagina-cabecalho">
        <div className="pagina-titulo">
          <h1>Painel da Secretaria</h1>
          <p className="pagina-descricao">
            Visão geral de alunos, disciplinas, matrículas e cobranças do sistema.
          </p>
        </div>
      </div>

      {erro && <Alerta tipo="erro">{erro}</Alerta>}
      {carregando ? (
        <Loading />
      ) : (
        dados && (
          <>
            <div className="grid-indicadores">
              <Indicador label="Alunos" valor={dados.totalAlunos} descricao="cadastrados" />
              <Indicador label="Disciplinas" valor={dados.totalDisciplinas} descricao="ofertadas" />
              <Indicador
                label="Matrículas ativas"
                valor={dados.totalMatriculasAtivas}
                descricao="no sistema"
              />
              <Indicador
                label="Disciplinas lotadas"
                valor={dados.disciplinasLotadas}
                descricao="com 60 alunos"
              />
            </div>
            <div className="grid-indicadores">
              <Indicador label="Professores" valor={dados.totalProfessores} />
              <Indicador label="Cursos" valor={dados.totalCursos} />
              <Indicador label="Cobranças geradas" valor={dados.totalCobrancas} />
            </div>
          </>
        )
      )}
    </>
  )
}
