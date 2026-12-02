package br.pucminas.matriculas.config;

import br.pucminas.matriculas.model.*;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import br.pucminas.matriculas.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Popula o banco com dados iniciais na primeira execução (se estiver vazio):
 * 1 secretaria, 2 professores, 4 alunos, 1 curso, 8 disciplinas e 1 período
 * de matrícula aberto. Todas as senhas são "123456" (hash BCrypt).
 */
@Configuration
public class DataSeeder {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private static final String SENHA_PADRAO = "123456";

    @Bean
    CommandLineRunner seed(UsuarioRepository usuarioRepository,
                           ProfessorRepository professorRepository,
                           AlunoRepository alunoRepository,
                           CursoRepository cursoRepository,
                           DisciplinaRepository disciplinaRepository,
                           PeriodoMatriculaRepository periodoRepository,
                           PasswordEncoder encoder) {
        return args -> {
            if (usuarioRepository.count() > 0) {
                log.info("Seed ignorado: o banco já contém dados.");
                return;
            }

            log.info("Executando seed inicial do Sistema de Matrículas...");

            String semestre = "2026/2";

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

            // ----- Disciplinas (6 obrigatórias + 2 optativas) -----
            List<Disciplina> disciplinas = new ArrayList<>();
            disciplinas.add(novaDisciplina("ESW001", "Programação Web", 4, 850.0, semestre,
                    TipoMatricula.OBRIGATORIA, professor1, curso));
            disciplinas.add(novaDisciplina("ESW002", "Banco de Dados", 4, 850.0, semestre,
                    TipoMatricula.OBRIGATORIA, professor1, curso));
            disciplinas.add(novaDisciplina("ESW003", "Engenharia de Requisitos", 4, 800.0, semestre,
                    TipoMatricula.OBRIGATORIA, professor2, curso));
            disciplinas.add(novaDisciplina("ESW004", "Arquitetura de Software", 4, 900.0, semestre,
                    TipoMatricula.OBRIGATORIA, professor2, curso));
            disciplinas.add(novaDisciplina("ESW005", "Testes de Software", 2, 600.0, semestre,
                    TipoMatricula.OBRIGATORIA, professor1, curso));
            disciplinas.add(novaDisciplina("ESW006", "Gerência de Projetos", 2, 600.0, semestre,
                    TipoMatricula.OBRIGATORIA, professor2, curso));
            disciplinas.add(novaDisciplina("OPT001", "Computação em Nuvem", 2, 500.0, semestre,
                    TipoMatricula.OPTATIVA, professor1, curso));
            disciplinas.add(novaDisciplina("OPT002", "Introdução à Inteligência Artificial", 2, 500.0, semestre,
                    TipoMatricula.OPTATIVA, professor2, curso));

            disciplinas = disciplinaRepository.saveAll(disciplinas);

            // Vincula disciplinas ao curso e aos professores.
            List<String> idsDisciplinas = disciplinas.stream().map(Disciplina::getId).toList();
            curso.setDisciplinasIds(idsDisciplinas);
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

            // ----- Período de matrícula aberto -----
            PeriodoMatricula periodo = new PeriodoMatricula(
                    semestre,
                    LocalDate.now().minusDays(1),
                    LocalDate.now().plusMonths(1));
            periodoRepository.save(periodo);

            log.info("Seed concluído: 1 secretaria, 2 professores, 4 alunos, 1 curso, "
                    + "{} disciplinas e 1 período de matrícula aberto ({}).",
                    disciplinas.size(), semestre);
        };
    }

    private Disciplina novaDisciplina(String codigo, String nome, int creditos, double valor,
                                      String semestre, TipoMatricula tipo,
                                      Professor professor, Curso curso) {
        Disciplina d = new Disciplina(codigo, nome, creditos, valor, semestre, tipo);
        d.setProfessor(professor);
        d.setCurso(curso);
        return d;
    }
}
