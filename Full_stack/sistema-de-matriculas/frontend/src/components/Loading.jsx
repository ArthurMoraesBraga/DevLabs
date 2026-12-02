export default function Loading({ texto = 'Carregando...' }) {
  return (
    <div className="loading">
      <span className="loading-spinner" aria-hidden="true" />
      <span>{texto}</span>
    </div>
  )
}
