const MAPA_STATUS = {
  ABERTA: 'badge-info',
  LOTADA: 'badge-erro',
  ATIVA: 'badge-sucesso',
  CANCELADA: 'badge-neutro',
  OBRIGATORIA: 'badge-info',
  OPTATIVA: 'badge-aviso',
}

/** Badge de status. Usa a variação de cor conforme o texto, ou a passada em `variante`. */
export default function Badge({ children, variante }) {
  const classe = variante ? `badge-${variante}` : MAPA_STATUS[children] || 'badge-neutro'
  return <span className={`badge ${classe}`}>{children}</span>
}
