package br.pucminas.matriculas.integration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.time.Duration;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Cliente HTTP da API REST do Canvas (LMS da PUC Minas).
 *
 * <p>Consulta {@code GET /api/v1/courses} com o token pessoal do usuário
 * ({@code Authorization: Bearer <token>}) e segue a paginação do Canvas,
 * que vem no header {@code Link} com {@code rel="next"}.</p>
 *
 * <p>Configuração (variáveis de ambiente ou {@code backend/.env}):</p>
 * <ul>
 *   <li>{@code CANVAS_URL}: URL base do Canvas (padrão {@code https://pucminas.instructure.com}).</li>
 *   <li>{@code CANVAS_TOKEN}: token de acesso pessoal. Sem ele, a integração fica desligada.</li>
 * </ul>
 */
@Component
public class CanvasClient {

    private static final int POR_PAGINA = 100;
    /** Limite de segurança para não entrar em loop se a paginação vier errada. */
    private static final int MAX_PAGINAS = 20;
    private static final Pattern LINK_NEXT = Pattern.compile("<([^>]+)>\\s*;\\s*rel=\"next\"");

    private final String baseUrl;
    private final String token;
    private final RestClient restClient;

    public CanvasClient(@Value("${CANVAS_URL:https://pucminas.instructure.com}") String baseUrl,
                        @Value("${CANVAS_TOKEN:}") String token) {
        String url = baseUrl == null ? "" : baseUrl.trim();
        this.baseUrl = url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
        this.token = token == null ? "" : token.trim();

        HttpClient http = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
        JdkClientHttpRequestFactory fabrica = new JdkClientHttpRequestFactory(http);
        fabrica.setReadTimeout(Duration.ofSeconds(20));

        this.restClient = RestClient.builder()
                .requestFactory(fabrica)
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + this.token)
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    /** A integração só é usada quando há token configurado. */
    public boolean estaConfigurado() {
        return !token.isBlank() && !baseUrl.isBlank();
    }

    /**
     * Lista os cursos do usuário dono do token.
     *
     * @param estadoMatricula {@link CursoCanvas#ATIVO} ou {@link CursoCanvas#CONCLUIDO}
     * @return cursos encontrados, já seguindo todas as páginas
     * @throws org.springframework.web.client.RestClientException se o Canvas
     *         recusar o token, estiver fora do ar ou demorar demais
     */
    public List<CursoCanvas> listarCursos(String estadoMatricula) {
        URI primeiraPagina = UriComponentsBuilder.fromUriString(baseUrl)
                .path("/api/v1/courses")
                .queryParam("enrollment_state", estadoMatricula)
                .queryParam("include[]", "term")
                .queryParam("per_page", POR_PAGINA)
                .encode()
                .build()
                .toUri();

        List<CursoCanvas> cursos = new ArrayList<>();
        URI pagina = primeiraPagina;
        int lidas = 0;

        while (pagina != null && lidas < MAX_PAGINAS) {
            ResponseEntity<List<Map<String, Object>>> resposta = restClient.get()
                    .uri(pagina)
                    .retrieve()
                    .toEntity(new ParameterizedTypeReference<List<Map<String, Object>>>() { });
            lidas++;

            List<Map<String, Object>> corpo = resposta.getBody();
            if (corpo != null) {
                for (Map<String, Object> item : corpo) {
                    CursoCanvas curso = converter(item, estadoMatricula);
                    if (curso != null) {
                        cursos.add(curso);
                    }
                }
            }

            pagina = proximaPagina(resposta.getHeaders().getFirst(HttpHeaders.LINK), primeiraPagina);
        }
        return cursos;
    }

    private CursoCanvas converter(Map<String, Object> item, String estado) {
        // Cursos com acesso restrito por data vêm só com o id, sem nome.
        if (Boolean.TRUE.equals(item.get("access_restricted_by_date"))) {
            return null;
        }
        Object nome = item.get("name");
        if (!(item.get("id") instanceof Number id) || nome == null || nome.toString().isBlank()) {
            return null;
        }
        return new CursoCanvas(id.longValue(), nome.toString().trim(), estado, inicioDoTermo(item.get("term")));
    }

    private LocalDate inicioDoTermo(Object termo) {
        if (termo instanceof Map<?, ?> mapa && mapa.get("start_at") instanceof String inicio) {
            try {
                return OffsetDateTime.parse(inicio).toLocalDate();
            } catch (DateTimeParseException e) {
                return null;
            }
        }
        return null;
    }

    /**
     * Lê o header Link e devolve a próxima página. Só aceita links para o mesmo
     * host do Canvas, para o token nunca ser enviado a outro servidor.
     */
    private URI proximaPagina(String headerLink, URI origem) {
        if (headerLink == null) {
            return null;
        }
        Matcher m = LINK_NEXT.matcher(headerLink);
        if (!m.find()) {
            return null;
        }
        URI proxima = URI.create(m.group(1));
        boolean mesmoHost = origem.getHost() != null
                && origem.getHost().equalsIgnoreCase(proxima.getHost())
                && "https".equalsIgnoreCase(proxima.getScheme());
        return mesmoHost ? proxima : null;
    }
}
