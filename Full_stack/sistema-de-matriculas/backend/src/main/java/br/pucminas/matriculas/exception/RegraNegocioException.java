package br.pucminas.matriculas.exception;

/**
 * Lançada quando uma regra de negócio é violada (ex.: limite de disciplinas,
 * disciplina lotada, período fechado, matrícula duplicada). Mapeada para
 * HTTP 400 (Bad Request) pelo {@code TratadorDeErros}.
 */
public class RegraNegocioException extends RuntimeException {

    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
