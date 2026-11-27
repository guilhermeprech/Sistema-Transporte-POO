package modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import excecao.DadosInvalidosException;

public class Passageiro extends Pessoa {
    private static final long serialVersionUID = 1L;

    private final List<Corrida> corridas = new ArrayList<>();

    public Passageiro(String nome, String cpf, String telefone) throws DadosInvalidosException {
        super(nome, cpf, telefone);
    }

    void adicionarCorrida(Corrida corrida) {
        corridas.add(corrida);
    }

    public List<Corrida> getCorridas() {
        return Collections.unmodifiableList(corridas);
    }
}
