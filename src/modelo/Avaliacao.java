package modelo;

import java.io.Serializable;

import excecao.AvaliacaoInvalidaException;

public class Avaliacao implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int nota;
    private final String comentario;

    public Avaliacao(int nota, String comentario) throws AvaliacaoInvalidaException {
        if (nota < 1 || nota > 5) {
            throw new AvaliacaoInvalidaException("A nota deve estar entre 1 e 5.");
        }
        this.nota = nota;
        this.comentario = (comentario == null) ? "" : comentario.trim();
    }

    public int getNota() {
        return nota;
    }

    public String getComentario() {
        return comentario;
    }

    public boolean temComentario() {
        return !comentario.isEmpty();
    }

    @Override
    public String toString() {
        String texto = "Nota " + nota + "/5";
        if (temComentario()) {
            texto = texto + " - " + comentario;
        }
        return texto;
    }
}
