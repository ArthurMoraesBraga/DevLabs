import { useCallback, useEffect, useState } from 'react'
import api, { extrairMensagemErro } from '../services/api.js'

/**
 * Carrega uma lista de um endpoint GET e expõe estado de carregamento/erro
 * e uma função para recarregar.
 */
export function useLista(url) {
  const [itens, setItens] = useState([])
  const [carregando, setCarregando] = useState(true)
  const [erro, setErro] = useState('')

  const recarregar = useCallback(() => {
    setCarregando(true)
    setErro('')
    return api
      .get(url)
      .then((r) => setItens(r.data))
      .catch((e) => setErro(extrairMensagemErro(e)))
      .finally(() => setCarregando(false))
  }, [url])

  useEffect(() => {
    recarregar()
  }, [recarregar])

  return { itens, setItens, carregando, erro, setErro, recarregar }
}
