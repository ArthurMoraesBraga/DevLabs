/**
 * Modal genérico com overlay. Use `rodape` para os botões de ação.
 */
export default function Modal({ titulo, aberto, onFechar, children, rodape }) {
  if (!aberto) return null
  return (
    <div className="modal-overlay" onClick={onFechar}>
      <div className="modal" onClick={(e) => e.stopPropagation()} role="dialog" aria-modal="true">
        <div className="modal-header">
          <h2 className="modal-titulo">{titulo}</h2>
          <button className="botao-texto" onClick={onFechar} aria-label="Fechar">
            ✕
          </button>
        </div>
        <div className="card-conteudo">{children}</div>
        {rodape && <div className="modal-footer">{rodape}</div>}
      </div>
    </div>
  )
}
