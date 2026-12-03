package br.pucminas.matriculas.integration;

import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Transforma os cursos do Canvas em disciplinas do Sistema de Matrículas.
 *
 * <p>Regras da importação:</p>
 * <ul>
 *   <li>Cursos com matrícula ativa no Canvas viram disciplinas do semestre atual.</li>
 *   <li>Cursos concluídos ({@code CANVAS_INCLUIR_CONCLUIDAS=true}) vão para o
 *       semestre do termo no Canvas, ou para o semestre anterior se o termo não tiver data.</li>
 *   <li>O Canvas não informa créditos, valor nem tipo. Por isso, em cada semestre,
 *       as {@value #QTD_OBRIGATORIAS} primeiras disciplinas em ordem alfabética são
 *       obrigatórias (4 créditos) e as demais, optativas (2 créditos).</li>
 *   <li>O código da disciplina é {@code CNV<id do curso no Canvas>}.</li>
 *   <li>{@code CANVAS_TURMAS} filtra pelo nome: termos separados por vírgula são
 *       exigidos; termos com {@code !} na frente são excluídos.
 *       Ex.: {@code CANVAS_TURMAS=!Biblioteca,!Ambientação}.</li>
 * </ul>
 *
 * <p>Se o Canvas não estiver configurado, falhar ou não trouxer nenhuma
 * disciplina para o semestre atual, devolve uma lista vazia e o seed usa a
 * lista padrão.</p>
 */
@Service
public class ImportadorDisciplinasCanvas {

    private static final Logger log = LoggerFactory.getLogger(ImportadorDisciplinasCanvas.class);

    static final int QTD_OBRIGATORIAS = 5;
    private static final int CREDITOS_OBRIGATORIA = 4;
    private static final int CREDITOS_OPTATIVA = 2;
    private static final double VALOR_OBRIGATORIA = 850.0;
    private static final double VALOR_OPTATIVA = 550.0;

    private final CanvasClient canvasClient;
    private final String turmas;
    private final boolean incluirConcluidas;

    public ImportadorDisciplinasCanvas(CanvasClient canvasClient,
                                       @Value("${CANVAS_TURMAS:}") String turmas,
                                       @Value("${CANVAS_INCLUIR_CONCLUIDAS:true}") boolean incluirConcluidas) {
        this.canvasClient = canvasClient;
        this.turmas = turmas == null ? "" : turmas;
        this.incluirConcluidas = incluirConcluidas;
    }

    /**
     * Consulta o Canvas e monta as disciplinas (ainda não salvas no banco).
     *
     * @return disciplinas importadas, ou lista vazia para o seed usar a lista padrão
     */
    public List<Disciplina> importar(Curso curso, List<Professor> professores,
                                    String semestreAtual, String semestreAnterior) {
        if (!canvasClient.estaConfigurado()) {
            log.info("Canvas: CANVAS_TOKEN não definido. Usando a lista padrão de disciplinas.");
            return List.of();
        }

        List<CursoCanvas> cursosCanvas = new ArrayList<>();
        try {
            cursosCanvas.addAll(canvasClient.listarCursos(CursoCanvas.ATIVO));
            if (incluirConcluidas) {
                cursosCanvas.addAll(canvasClient.listarCursos(CursoCanvas.CONCLUIDO));
            }
        } catch (RestClientResponseException e) {
            if (e.getStatusCode().isSameCodeAs(HttpStatus.UNAUTHORIZED)) {
                log.warn("Canvas: token recusado (401). Gere um novo token no Canvas. Usando a lista padrão.");
            } else {
                log.warn("Canvas: a API respondeu HTTP {}. Usando a lista padrão.", e.getStatusCode().value());
            }
            return List.of();
        } catch (RestClientException e) {
            log.warn("Canvas: não foi possível acessar a API ({}). Usando a lista padrão.", e.getMessage());
            return List.of();
        }

        log.info("Canvas: {} curso(s) recebido(s) da API.", cursosCanvas.size());

        // Agrupa por semestre, sem repetir o mesmo curso nem o mesmo nome no semestre.
        Map<String, List<CursoCanvas>> porSemestre = new LinkedHashMap<>();
        Set<Long> idsVistos = new HashSet<>();
        Set<String> nomesVistos = new HashSet<>();
        for (CursoCanvas c : cursosCanvas) {
            if (!passaNoFiltro(c.nome()) || !idsVistos.add(c.id())) {
                continue;
            }
            String semestre = c.concluido()
                    ? semestreDoTermo(c.inicioTermo(), semestreAnterior)
                    : semestreAtual;
            if (nomesVistos.add(semestre + "|" + c.nome().toLowerCase(Locale.ROOT))) {
                porSemestre.computeIfAbsent(semestre, s -> new ArrayList<>()).add(c);
            }
        }

        if (!porSemestre.containsKey(semestreAtual)) {
            log.warn("Canvas: nenhum curso ativo para o semestre {} (confira CANVAS_TURMAS). "
                    + "Usando a lista padrão.", semestreAtual);
            return List.of();
        }

        List<Disciplina> disciplinas = new ArrayList<>();
        int contador = 0;
        for (Map.Entry<String, List<CursoCanvas>> grupo : porSemestre.entrySet()) {
            List<CursoCanvas> ordenados = grupo.getValue().stream()
                    .sorted(Comparator.comparing(CursoCanvas::nome, String.CASE_INSENSITIVE_ORDER))
                    .toList();
            for (int i = 0; i < ordenados.size(); i++) {
                boolean obrigatoria = i < QTD_OBRIGATORIAS;
                CursoCanvas c = ordenados.get(i);
                Disciplina d = new Disciplina(
                        "CNV" + c.id(),
                        c.nome(),
                        obrigatoria ? CREDITOS_OBRIGATORIA : CREDITOS_OPTATIVA,
                        obrigatoria ? VALOR_OBRIGATORIA : VALOR_OPTATIVA,
                        grupo.getKey(),
                        obrigatoria ? TipoMatricula.OBRIGATORIA : TipoMatricula.OPTATIVA);
                d.setProfessor(professores.get(contador++ % professores.size()));
                d.setCurso(curso);
                disciplinas.add(d);
            }
            log.info("Canvas: {} disciplina(s) importada(s) para {}.", ordenados.size(), grupo.getKey());
        }
        return disciplinas;
    }

    /** Converte a data de início do termo em semestre: jan–jun = /1, jul–dez = /2. */
    static String semestreDoTermo(LocalDate inicio, String padrao) {
        if (inicio == null) {
            return padrao;
        }
        return inicio.getYear() + "/" + (inicio.getMonthValue() <= 6 ? 1 : 2);
    }

    boolean passaNoFiltro(String nome) {
        String nomeMinusculo = nome.toLowerCase(Locale.ROOT);
        List<String> termos = Arrays.stream(turmas.split(","))
                .map(String::trim)
                .filter(t -> !t.isEmpty())
                .map(t -> t.toLowerCase(Locale.ROOT))
                .toList();

        List<String> exigidos = termos.stream().filter(t -> !t.startsWith("!")).toList();
        List<String> excluidos = termos.stream().filter(t -> t.startsWith("!"))
                .map(t -> t.substring(1)).filter(t -> !t.isEmpty()).toList();

        if (excluidos.stream().anyMatch(nomeMinusculo::contains)) {
            return false;
        }
        return exigidos.isEmpty() || exigidos.stream().anyMatch(nomeMinusculo::contains);
    }
}
