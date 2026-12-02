import axios from 'axios'

const baseURL = import.meta.env.VITE_API_URL || 'http://localhost:8080/api'

const api = axios.create({ baseURL })

// Rotas públicas não devem levar o token (evita enviar um token velho/ inválido
// no login/cadastro, o que poderia causar respostas inesperadas).
function ehRotaPublica(url = '') {
  return url.includes('/auth/')
}

// Interceptor de request: injeta o token JWT no header Authorization.
api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token')
  if (token && !ehRotaPublica(config.url)) {
    config.headers.Authorization = `Bearer ${token}`
  }
  return config
})

// Interceptor de response: em 401/403 numa rota protegida, limpa a sessão e
// redireciona pro login (evita ficar preso com um token antigo/ inválido).
api.interceptors.response.use(
  (response) => response,
  (error) => {
    const status = error.response?.status
    const url = error.config?.url || ''
    if ((status === 401 || status === 403) && !ehRotaPublica(url)) {
      localStorage.removeItem('token')
      localStorage.removeItem('usuario')
      if (window.location.pathname !== '/login') {
        window.location.href = '/login'
      }
    }
    return Promise.reject(error)
  },
)

/** Extrai a mensagem de erro padronizada do back-end ({ mensagem: "..." }). */
export function extrairMensagemErro(error, padrao = 'Ocorreu um erro inesperado.') {
  return error?.response?.data?.mensagem || error?.message || padrao
}

export default api
