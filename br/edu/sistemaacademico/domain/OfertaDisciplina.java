package br.edu.sistemaacademico.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OfertaDisciplina {

    private final Turma turma;
    private final Disciplina disciplina;
    private final List<Matricula> matriculas = new ArrayList<>();

    OfertaDisciplina(Turma turma, Disciplina disciplina) {
        this.turma = turma;
        this.disciplina = disciplina;
    }

    public Matricula matricular(String codigoMatricula, Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno da matrícula é obrigatório.");
        }
        if (jaMatriculado(aluno)) {
            throw new IllegalStateException(
                    "Aluno " + aluno.getNome() + " já está matriculado nesta oferta de "
                            + disciplina.getNome() + ".");
        }
        if (aluno.foiAprovadoEm(disciplina)) {
            throw new IllegalStateException(
                    "Aluno " + aluno.getNome() + " já foi aprovado em "
                            + disciplina.getNome() + " e não pode se matricular novamente.");
        }

        Matricula matricula = new Matricula(codigoMatricula, aluno, this);
        matriculas.add(matricula);
        aluno.registrarMatricula(matricula);
        return matricula;
    }

    private boolean jaMatriculado(Aluno aluno) {
        return matriculas.stream()
                .anyMatch(matricula -> matricula.getAluno().equals(aluno));
    }

    public List<Matricula> getMatriculas() {
        return Collections.unmodifiableList(matriculas);
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public Turma getTurma() {
        return turma;
    }

    @Override
    public String toString() {
        return disciplina.getNome() + " na turma " + turma.getCodigo();
    }
}