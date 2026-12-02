/**
 * Mensagem do sistema. tipo: sucesso | aviso | erro | info.
 */
export default function Alerta({ tipo = 'info', children, onFechar }) {
  if (!children) return null
  return (
    <div className={`alerta alerta-${tipo}`} role="alert" style={{ justifyContent: 'space-between' }}>
      <span>{children}</span>
      {onFechar && (
        <button className="botao-texto botao-pequeno" onClick={onFechar} aria-label="Fechar">
          ✕
        </button>
      )}
    </div>
  )
}
