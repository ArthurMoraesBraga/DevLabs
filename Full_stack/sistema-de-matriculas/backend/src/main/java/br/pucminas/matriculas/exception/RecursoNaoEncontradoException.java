package br.pucminas.matriculas.exception;

/**
 * Lançada quando uma entidade solicitada não existe. Mapeada para
 * HTTP 404 (Not Found) pelo {@code TratadorDeErros}.
 */
public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
