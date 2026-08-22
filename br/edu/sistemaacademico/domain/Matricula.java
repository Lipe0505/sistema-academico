package br.edu.sistemaacademico.domain;

public class Matricula {

    private final String codigo;
    private final Aluno aluno;
    private final OfertaDisciplina ofertaDisciplina;
    private ResultadoMatricula resultado;

    Matricula(String codigo, Aluno aluno, OfertaDisciplina ofertaDisciplina) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Código da matrícula é obrigatório.");
        }
        this.codigo = codigo;
        this.aluno = aluno;
        this.ofertaDisciplina = ofertaDisciplina;
    }

    public void registrarResultado(ResultadoMatricula resultado) {
        if (resultado == null) {
            throw new IllegalArgumentException("Resultado da matrícula é obrigatório.");
        }
        if (this.resultado != null) {
            throw new IllegalStateException(
                    "Matrícula " + codigo + " já possui resultado registrado: " + this.resultado + ".");
        }
        this.resultado = resultado;
    }

    public boolean estaEmAndamento() {
        return resultado == null;
    }

    public String getCodigo() {
        return codigo;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public OfertaDisciplina getOfertaDisciplina() {
        return ofertaDisciplina;
    }

    public ResultadoMatricula getResultado() {
        return resultado;
    }

    @Override
    public String toString() {
        return "Matrícula " + codigo + ": " + aluno.getNome() + " em " + ofertaDisciplina
                + " -> " + (resultado == null ? "EM ANDAMENTO" : resultado);
    }
}