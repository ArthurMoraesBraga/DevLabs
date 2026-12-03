        package br.pucminas.matriculas.config;

        import br.pucminas.matriculas.integration.ImportadorDisciplinasCanvas;
        import br.pucminas.matriculas.model.*;
        import br.pucminas.matriculas.model.enums.TipoMatricula;
        import br.pucminas.matriculas.repository.*;
        import org.slf4j.Logger;
        import org.slf4j.LoggerFactory;
        import org.springframework.beans.factory.annotation.Value;
        import org.springframework.boot.CommandLineRunner;
        import org.springframework.context.annotation.Bean;
        import org.springframework.context.annotation.Configuration;
        import org.springframework.security.crypto.password.PasswordEncoder;

        import java.time.LocalDate;
        import java.util.ArrayList;
        import java.util.List;

        /**
         * Popula o banco com dados iniciais: 1 secretaria, 2 professores, 4 alunos,
         * 1 curso, as disciplinas e 1 período de matrícula aberto. Todas as senhas
         * são "123456" (hash BCrypt).
         *
         * <p>As disciplinas do semestre atual e do anterior vêm da <b>API do Canvas</b>
         * ({@link ImportadorDisciplinasCanvas}) quando {@code CANVAS_TOKEN} está
         * definido. Sem token, ou se o Canvas falhar, usa a lista padrão deste arquivo.
         * Do 3º ao 8º período as disciplinas são complementares (fixas). Nenhuma nota é
         * importada do Canvas, apenas os nomes dos cursos.</p>
         *
         * <p>Por padrão o seed só roda com o banco vazio. Para recriar os dados
         * (apagando usuários, cursos, disciplinas, matrículas, períodos, currículos e
         * cobranças), rode com {@code --app.reseed=true}.</p>
         */
        @Configuration
        public class DataSeeder {

        private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

        private static final String SENHA_PADRAO = "123456";

        /** Semestre corrente (deve bater com SEMESTRE_ATUAL do front-end). */
        private static final String SEMESTRE_ATUAL = "2026/2";

        /** Semestre anterior (cursos concluídos no Canvas sem data de termo vão para cá). */
        private static final String SEMESTRE_ANTERIOR = "2026/1";

        // Só força o re-seed quando passado explicitamente como argumento:
        //   ./mvnw spring-boot:run -Dspring-boot.run.arguments=--app.reseed=true
        // O nome "app.reseed" foi escolhido para NÃO casar (via relaxed binding do
        // Spring) com nenhuma variável de ambiente antiga como SEED_FORCE, evitando
        // que uma variável "presa" no terminal apague os dados a cada execução.
        @Value("${app.reseed:false}")
        private boolean forcarSeed;

        @Bean
        CommandLineRunner seed(UsuarioRepository usuarioRepository,
                                ProfessorRepository professorRepository,
                                AlunoRepository alunoRepository,
                                CursoRepository cursoRepository,
                                DisciplinaRepository disciplinaRepository,
                                PeriodoMatriculaRepository periodoRepository,
                                MatriculaRepository matriculaRepository,
                                CurriculoRepository curriculoRepository,
                                CobrancaRepository cobrancaRepository,
                                ImportadorDisciplinasCanvas importadorCanvas,
                                PasswordEncoder encoder) {
                return args -> {
                boolean vazio = usuarioRepository.count() == 0;

                if (!vazio && !forcarSeed) {
                        log.info("Seed ignorado: o banco já contém dados. "
                                + "Para recriar do zero, rode com --app.reseed=true.");
                        return;
                }

                if (!vazio) {
                        log.warn("app.reseed ativo: apagando dados existentes e recriando o seed...");
                        matriculaRepository.deleteAll();
                        cobrancaRepository.deleteAll();
                        curriculoRepository.deleteAll();
                        disciplinaRepository.deleteAll();
                        periodoRepository.deleteAll();
                        cursoRepository.deleteAll();
                        usuarioRepository.deleteAll();
                }

                log.info("Executando seed inicial do Sistema de Matrículas...");

                // ----- Secretaria -----
                Secretaria secretaria = new Secretaria("Secretaria Acadêmica", "secretaria",
                        encoder.encode(SENHA_PADRAO));
                usuarioRepository.save(secretaria);

                // ----- Professores -----
                Professor professor1 = new Professor("João Paulo Aramuni", "professor1",
                        encoder.encode(SENHA_PADRAO));
                Professor professor2 = new Professor("Maria Fernanda Lima", "professor2",
                        encoder.encode(SENHA_PADRAO));
                professor1 = professorRepository.save(professor1);
                professor2 = professorRepository.save(professor2);

                // ----- Curso -----
                Curso curso = new Curso("Engenharia de Software", 3600);
                curso = cursoRepository.save(curso);

                List<Disciplina> disciplinas = new ArrayList<>();

                // ===== 1º e 2º período: API do Canvas (ou lista padrão) =====
                List<Disciplina> doCanvas = importadorCanvas.importar(
                        curso, List.of(professor1, professor2), SEMESTRE_ATUAL, SEMESTRE_ANTERIOR);
                String origem;
                if (doCanvas.isEmpty()) {
                        disciplinas.addAll(disciplinasPadrao(professor1, professor2, curso));
                        origem = "lista padrão";
                } else {
                        disciplinas.addAll(doCanvas);
                        origem = "API do Canvas";
                }
                log.info("Disciplinas do 1º e 2º período carregadas da {}.", origem);

                // ===== 3º período — 4 obrigatórias + 2 optativas (inventadas) =====
                disciplinas.add(nova("ESW301", "Estrutura de Dados", 4, 900.0, "2027/1",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                disciplinas.add(nova("ESW302", "Banco de Dados", 4, 900.0, "2027/1",
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                disciplinas.add(nova("ESW303", "Programação Orientada a Objetos", 4, 900.0, "2027/1",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                disciplinas.add(nova("ESW304", "Engenharia de Requisitos", 4, 850.0, "2027/1",
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                disciplinas.add(nova("ESW305", "Sistemas Operacionais", 2, 620.0, "2027/1",
                        TipoMatricula.OPTATIVA, professor1, curso));
                disciplinas.add(nova("ESW306", "Programação Funcional", 2, 600.0, "2027/1",
                        TipoMatricula.OPTATIVA, professor2, curso));

                // ===== 4º período — 4 obrigatórias + 2 optativas (inventadas) =====
                disciplinas.add(nova("ESW401", "Arquitetura de Software", 4, 920.0, "2027/2",
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                disciplinas.add(nova("ESW402", "Testes de Software", 4, 850.0, "2027/2",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                disciplinas.add(nova("ESW403", "Gerência de Projetos de Software", 4, 850.0, "2027/2",
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                disciplinas.add(nova("ESW404", "Sistemas Web Avançados", 4, 900.0, "2027/2",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                disciplinas.add(nova("ESW405", "Computação em Nuvem", 2, 600.0, "2027/2",
                        TipoMatricula.OPTATIVA, professor1, curso));
                disciplinas.add(nova("ESW406", "Introdução à Inteligência Artificial", 2, 600.0, "2027/2",
                        TipoMatricula.OPTATIVA, professor2, curso));

                // ===== 5º período — 4 obrigatórias + 2 optativas (inventadas) =====
                disciplinas.add(nova("ESW501", "Sistemas Distribuídos", 4, 940.0, "2028/1",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                disciplinas.add(nova("ESW502", "Redes de Computadores", 4, 900.0, "2028/1",
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                disciplinas.add(nova("ESW503", "Projeto de Software", 4, 920.0, "2028/1",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                disciplinas.add(nova("ESW504", "Banco de Dados Avançado", 4, 900.0, "2028/1",
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                disciplinas.add(nova("ESW505", "Programação para Dispositivos Móveis", 2, 640.0, "2028/1",
                        TipoMatricula.OPTATIVA, professor2, curso));
                disciplinas.add(nova("ESW506", "Computação Gráfica", 2, 640.0, "2028/1",
                        TipoMatricula.OPTATIVA, professor1, curso));

                // ===== 6º período — 4 obrigatórias + 2 optativas (inventadas) =====
                disciplinas.add(nova("ESW601", "Segurança da Informação", 4, 940.0, "2028/2",
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                disciplinas.add(nova("ESW602", "DevOps e Integração Contínua", 4, 900.0, "2028/2",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                disciplinas.add(nova("ESW603", "Qualidade de Software", 4, 860.0, "2028/2",
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                disciplinas.add(nova("ESW604", "Sistemas Inteligentes", 4, 900.0, "2028/2",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                disciplinas.add(nova("ESW605", "Ciência de Dados", 2, 640.0, "2028/2",
                        TipoMatricula.OPTATIVA, professor1, curso));
                disciplinas.add(nova("ESW606", "Internet das Coisas (IoT)", 2, 640.0, "2028/2",
                        TipoMatricula.OPTATIVA, professor2, curso));

                // ===== 7º período — 4 obrigatórias + 2 optativas (inventadas) =====
                disciplinas.add(nova("ESW701", "Trabalho de Conclusão de Curso I", 4, 980.0, "2029/1",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                disciplinas.add(nova("ESW702", "Empreendedorismo em Software", 4, 860.0, "2029/1",
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                disciplinas.add(nova("ESW703", "Computação em Nuvem Avançada", 4, 920.0, "2029/1",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                disciplinas.add(nova("ESW704", "Engenharia de Dados", 4, 900.0, "2029/1",
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                disciplinas.add(nova("ESW705", "Aprendizado de Máquina", 2, 700.0, "2029/1",
                        TipoMatricula.OPTATIVA, professor2, curso));
                disciplinas.add(nova("ESW706", "Blockchain e Aplicações", 2, 700.0, "2029/1",
                        TipoMatricula.OPTATIVA, professor1, curso));

                // ===== 8º período — 4 obrigatórias + 2 optativas (inventadas) =====
                disciplinas.add(nova("ESW801", "Trabalho de Conclusão de Curso II", 4, 980.0, "2029/2",
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                disciplinas.add(nova("ESW802", "Estágio Supervisionado", 4, 900.0, "2029/2",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                disciplinas.add(nova("ESW803", "Tópicos Especiais em Engenharia de Software", 4, 860.0, "2029/2",
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                disciplinas.add(nova("ESW804", "Arquitetura de Microsserviços", 4, 900.0, "2029/2",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                disciplinas.add(nova("ESW805", "Gestão de Produtos Digitais", 2, 680.0, "2029/2",
                        TipoMatricula.OPTATIVA, professor1, curso));
                disciplinas.add(nova("ESW806", "Experiência do Usuário (UX)", 2, 680.0, "2029/2",
                        TipoMatricula.OPTATIVA, professor2, curso));

                disciplinas = disciplinaRepository.saveAll(disciplinas);

                // Vincula disciplinas ao curso e aos professores.
                curso.setDisciplinasIds(disciplinas.stream().map(Disciplina::getId).toList());
                cursoRepository.save(curso);

                List<String> doProf1 = new ArrayList<>();
                List<String> doProf2 = new ArrayList<>();
                for (Disciplina d : disciplinas) {
                        if (d.getProfessor() != null && d.getProfessor().getId().equals(professor1.getId())) {
                        doProf1.add(d.getId());
                        } else if (d.getProfessor() != null && d.getProfessor().getId().equals(professor2.getId())) {
                        doProf2.add(d.getId());
                        }
                }
                professor1.setDisciplinasIds(doProf1);
                professor2.setDisciplinasIds(doProf2);
                professorRepository.save(professor1);
                professorRepository.save(professor2);

                // ----- Alunos -----
                for (int i = 1; i <= 4; i++) {
                        Aluno aluno = new Aluno();
                        aluno.setNome("Aluno " + i);
                        aluno.setLogin("aluno" + i);
                        aluno.setSenha(encoder.encode(SENHA_PADRAO));
                        aluno.setMatricula("2026000" + i);
                        aluno.setCurso(curso);
                        alunoRepository.save(aluno);
                }

                // ----- Período de matrícula aberto (semestre atual) -----
                PeriodoMatricula periodo = new PeriodoMatricula(
                        SEMESTRE_ATUAL,
                        LocalDate.now().minusDays(1),
                        LocalDate.now().plusMonths(1));
                periodoRepository.save(periodo);

                log.info("Seed concluído: 1 secretaria, 2 professores, 4 alunos, 1 curso, "
                        + "{} disciplinas e 1 período de matrícula aberto ({}).",
                        disciplinas.size(), SEMESTRE_ATUAL);
                };
        }

        /**
         * Lista padrão do 1º e 2º período, usada quando o Canvas não está
         * configurado ou não responde. Os nomes foram tirados do Canvas da PUC Minas.
         */
        private List<Disciplina> disciplinasPadrao(Professor professor1, Professor professor2, Curso curso) {
                List<Disciplina> padrao = new ArrayList<>();

                // ===== 1º período — nomes do Canvas da PUC Minas (2026/1) =====
                padrao.add(nova("ESW101", "Introdução à Computação", 4, 820.0, "2026/1",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                padrao.add(nova("ESW102", "Introdução à Algoritmos", 4, 850.0, "2026/1",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                padrao.add(nova("ESW103", "Fundamentos de Engenharia de Software", 4, 820.0, "2026/1",
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                padrao.add(nova("ESW104", "Desenvolvimento de Interfaces Web", 4, 800.0, "2026/1",
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                padrao.add(nova("ESW105", "Computabilidade", 4, 780.0, "2026/1",
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                padrao.add(nova("ESW106", "Filosofia: Lógica e Pensamento Crítico", 2, 520.0, "2026/1",
                        TipoMatricula.OPTATIVA, professor2, curso));
                padrao.add(nova("ESW107", "Trabalho Interdisciplinar: Desenvolvimento de Aplicações Web",
                        2, 560.0, "2026/1", TipoMatricula.OPTATIVA, professor1, curso));

                // ===== 2º período — nomes do Canvas da PUC Minas (2026/2) = semestre atual =====
                padrao.add(nova("ESW201", "Programação Modular", 4, 900.0, SEMESTRE_ATUAL,
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                padrao.add(nova("ESW202", "Arquitetura de Computadores", 4, 880.0, SEMESTRE_ATUAL,
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                padrao.add(nova("ESW203", "Computabilidade", 4, 860.0, SEMESTRE_ATUAL,
                        TipoMatricula.OBRIGATORIA, professor1, curso));
                padrao.add(nova("ESW204", "Interação Humano-Computador", 4, 840.0, SEMESTRE_ATUAL,
                        TipoMatricula.OBRIGATORIA, professor2, curso));
                padrao.add(nova("ESW205", "Desenvolvimento e Integração de Aplicações Web", 4, 950.0,
                        SEMESTRE_ATUAL, TipoMatricula.OBRIGATORIA, professor1, curso));
                padrao.add(nova("ESW206", "Introdução à Pesquisa em Informática", 2, 550.0,
                        SEMESTRE_ATUAL, TipoMatricula.OPTATIVA, professor2, curso));
                padrao.add(nova("ESW207", "Metodologias de Extensão Universitária", 2, 520.0,
                        SEMESTRE_ATUAL, TipoMatricula.OPTATIVA, professor2, curso));
                padrao.add(nova("ESW208", "Trabalho Interdisciplinar: Desenvolvimento Centrado no Usuário",
                        2, 560.0, SEMESTRE_ATUAL, TipoMatricula.OPTATIVA, professor1, curso));

                return padrao;
        }

        private Disciplina nova(String codigo, String nome, int creditos, double valor,
                                String semestre, TipoMatricula tipo,
                                Professor professor, Curso curso) {
                Disciplina d = new Disciplina(codigo, nome, creditos, valor, semestre, tipo);
                d.setProfessor(professor);
                d.setCurso(curso);
                return d;
        }
        }
