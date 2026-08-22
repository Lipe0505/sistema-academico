package br.edu.sistemaacademico;

import br.edu.sistemaacademico.domain.Aluno;
import br.edu.sistemaacademico.domain.Disciplina;
import br.edu.sistemaacademico.domain.OfertaDisciplina;
import br.edu.sistemaacademico.domain.PeriodoLetivo;
import br.edu.sistemaacademico.domain.ResultadoMatricula;
import br.edu.sistemaacademico.domain.Semestre;
import br.edu.sistemaacademico.domain.Turma;

public class SistemaAcademicoDemoLocal {

    public static void main(String[] args) {
        var disciplinaPoo = new Disciplina("POO", "Programação Orientada a Objetos", 80);
        var disciplinaBd = new Disciplina("BD", "Banco de Dados", 60);

        var periodo2026_2 = new PeriodoLetivo(2026, Semestre.SEGUNDO);
        var turma = new Turma("ESOFT4S-NA", periodo2026_2);

        var ofertaPoo = turma.ofertarDisciplina(disciplinaPoo);
        turma.ofertarDisciplina(disciplinaBd);
        System.out.println("Ofertas da turma: " + turma.getOfertas().size());

        try {
            turma.ofertarDisciplina(disciplinaPoo);
        } catch (IllegalArgumentException e) {
            System.out.println("Esperado (oferta duplicada): " + e.getMessage());
        }

        var paola = new Aluno("RA2026001", "Paola Oliveira", "paola.oliveira@email.com");
        var matriculaPaola = ofertaPoo.matricular("MAT-001", paola);
        System.out.println(matriculaPaola);

        try {
            ofertaPoo.matricular("MAT-002", paola);
        } catch (IllegalStateException e) {
            System.out.println("Esperado (matrícula duplicada): " + e.getMessage());
        }

        matriculaPaola.registrarResultado(ResultadoMatricula.REPROVADO);
        System.out.println("Após reprovação: " + matriculaPaola);

        var periodo2027_1 = new PeriodoLetivo(2027, Semestre.PRIMEIRO);
        var turmaSeguinte = new Turma("ESOFT5S-NA", periodo2027_1);
        var novaOfertaPoo = turmaSeguinte.ofertarDisciplina(disciplinaPoo);
        var novaMatricula = novaOfertaPoo.matricular("MAT-010", paola);
        System.out.println("Nova tentativa após reprovação: " + novaMatricula);

        novaMatricula.registrarResultado(ResultadoMatricula.APROVADO);
        System.out.println("Após aprovação: " + novaMatricula);

        try {
            var outraTurma = new Turma("ESOFT6S-NA", new PeriodoLetivo(2027, Semestre.SEGUNDO));
            var outraOfertaPoo = outraTurma.ofertarDisciplina(disciplinaPoo);
            outraOfertaPoo.matricular("MAT-020", paola);
        } catch (IllegalStateException e) {
            System.out.println("Esperado (já aprovado, não pode matricular de novo): " + e.getMessage());
        }

        System.out.println("Histórico de " + paola.getNome() + ": " + paola.getHistorico().size() + " matrículas");
    }
}