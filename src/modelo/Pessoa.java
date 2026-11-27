package modelo;

import java.io.Serializable;

import excecao.DadosInvalidosException;

public abstract class Pessoa implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String nome;
    private final String cpf;
    private final String telefone;

    protected Pessoa(String nome, String cpf, String telefone) throws DadosInvalidosException {
        this.nome = Validador.obrigatorio("nome", nome);
        this.cpf = Validador.digitos("CPF", cpf, 11, 11);
        this.telefone = Validador.digitos("telefone", telefone, 8, 11);
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getCpfFormatado() {
        return Validador.formatarCpf(cpf);
    }

    public String getTelefone() {
        return telefone;
    }

    public boolean nomeContem(String trecho) {
        return Validador.contemTexto(nome, trecho);
    }

    @Override
    public String toString() {
        return nome + " (CPF " + getCpfFormatado() + ")";
    }
}
