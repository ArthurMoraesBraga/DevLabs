export default function EstadoVazio({ titulo = 'Nada por aqui', descricao, acao }) {
  return (
    <div className="estado-vazio">
      <div className="estado-vazio-titulo">{titulo}</div>
      {descricao && <p className="estado-vazio-descricao">{descricao}</p>}
      {acao}
    </div>
  )
}
