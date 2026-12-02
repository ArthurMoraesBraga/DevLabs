export function formatarMoeda(valor) {
  return (valor || 0).toLocaleString('pt-BR', {
    style: 'currency',
    currency: 'BRL',
  })
}

export function formatarDataHora(iso) {
  if (!iso) return '-'
  const data = new Date(iso)
  return data.toLocaleString('pt-BR', {
    day: '2-digit',
    month: '2-digit',
    year: 'numeric',
    hour: '2-digit',
    minute: '2-digit',
  })
}

export function formatarData(iso) {
  if (!iso) return '-'
  // Aceita "yyyy-mm-dd" (LocalDate) sem fuso.
  const [ano, mes, dia] = String(iso).split('-')
  if (ano && mes && dia) return `${dia}/${mes}/${ano}`
  return new Date(iso).toLocaleDateString('pt-BR')
}
