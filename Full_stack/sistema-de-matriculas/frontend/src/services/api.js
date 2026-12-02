import axios from 'axios'

const baseURL = import.meta.env.VITE_API_URL || 'http://localhost:8080/api'

const api = axios.create({ baseURL })

// Interceptor de request: injeta o token JWT no header Authorization.
api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token')
  if (token) {
    config.headers.Authorization = `Bearer ${token}`
  }
  return config
})

// Interceptor de response: em 401, limpa a sessão e redireciona pro login.
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response && error.response.status === 401) {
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
