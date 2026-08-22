package br.edu.sistemaacademico.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Turma {

    private final String codigo;
    private final PeriodoLetivo periodoLetivo;
    private final List<OfertaDisciplina> ofertas = new ArrayList<>();

    public Turma(String codigo, PeriodoLetivo periodoLetivo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Código da turma é obrigatório.");
        }
        if (periodoLetivo == null) {
            throw new IllegalArgumentException("Período letivo da turma é obrigatório.");
        }

        this.codigo = codigo;
        this.periodoLetivo = periodoLetivo;
    }

    public OfertaDisciplina ofertarDisciplina(Disciplina disciplina) {
        if (disciplina == null) {
            throw new IllegalArgumentException("Disciplina a ser ofertada é obrigatória.");
        }
        if (possuiOfertaPara(disciplina)) {
            throw new IllegalArgumentException(
                    "Disciplina " + disciplina.getNome() + " já ofertada na turma " + codigo + ".");
        }

        OfertaDisciplina oferta = new OfertaDisciplina(this, disciplina);
        ofertas.add(oferta);
        return oferta;
    }

    private boolean possuiOfertaPara(Disciplina disciplina) {
        return ofertas.stream()
                .anyMatch(oferta -> oferta.getDisciplina().equals(disciplina));
    }

    public List<OfertaDisciplina> getOfertas() {
        return Collections.unmodifiableList(ofertas);
    }

    public String getCodigo() {
        return codigo;
    }

    public PeriodoLetivo getPeriodoLetivo() {
        return periodoLetivo;
    }

    @Override
    public String toString() {
        return "Turma " + codigo + " (" + periodoLetivo + ")";
    }
}