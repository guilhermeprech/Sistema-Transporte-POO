package modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import excecao.CpfDuplicadoException;
import excecao.DadosInvalidosException;
import excecao.PlacaDuplicadaException;
import excecao.VeiculoIndisponivelException;

public class Empresa implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<Passageiro> passageiros = new ArrayList<>();
    private final List<Motorista> motoristas = new ArrayList<>();
    private final List<Veiculo> veiculos = new ArrayList<>();
    private final List<Corrida> corridas = new ArrayList<>();
    private final List<CategoriaCorrida> categorias = new ArrayList<>();
    private final List<FormaPagamento> formasPagamento = new ArrayList<>();

    public Empresa() {
        categorias.add(new Economica());
        categorias.add(new Conforto());
        categorias.add(new Premium());
        formasPagamento.add(new Pix());
        formasPagamento.add(new Cartao());
        formasPagamento.add(new Dinheiro());
    }

    public void cadastrarPassageiro(Passageiro p) throws CpfDuplicadoException, DadosInvalidosException {
        if (p == null) {
            throw new DadosInvalidosException("passageiro", "Passageiro não informado.");
        }
        exigirCpfNovo(p.getCpf());
        passageiros.add(p);
    }

    public void cadastrarVeiculo(Veiculo v) throws PlacaDuplicadaException, DadosInvalidosException {
        if (v == null) {
            throw new DadosInvalidosException("veículo", "Veículo não informado.");
        }
        for (Veiculo existente : veiculos) {
            if (existente.getPlaca().equals(v.getPlaca())) {
                throw new PlacaDuplicadaException(v.getPlaca());
            }
        }
        veiculos.add(v);
    }

    public void cadastrarMotorista(Motorista m)
            throws CpfDuplicadoException, VeiculoIndisponivelException, DadosInvalidosException {
        if (m == null) {
            throw new DadosInvalidosException("motorista", "Motorista não informado.");
        }
        exigirCpfNovo(m.getCpf());
        if (!veiculosLivres().contains(m.getVeiculo())) {
            throw new VeiculoIndisponivelException(m.getVeiculo().getPlaca());
        }
        motoristas.add(m);
    }

    public Corrida solicitarCorrida(Passageiro passageiro, String origem, String destino,
            double km, CategoriaCorrida categoria, FormaPagamento pagamento) throws DadosInvalidosException {
        Corrida c = new Corrida(proximoIdCorrida(), passageiro, origem, destino, km, categoria, pagamento);
        corridas.add(c);
        passageiro.adicionarCorrida(c);
        return c;
    }

    private int proximoIdCorrida() {
        int maior = 0;
        for (Corrida c : corridas) {
            maior = Math.max(maior, c.getId());
        }
        return maior + 1;
    }

    public List<Passageiro> buscarPassageiros(String trecho) {
        List<Passageiro> resultado = new ArrayList<>();
        for (Passageiro p : passageiros) {
            if (p.nomeContem(trecho)) {
                resultado.add(p);
            }
        }
        Collections.sort(resultado, new PessoaNomeComparator());
        return resultado;
    }

    public List<Motorista> buscarMotoristas(String trecho) {
        List<Motorista> resultado = new ArrayList<>();
        for (Motorista m : motoristas) {
            if (m.nomeContem(trecho)) {
                resultado.add(m);
            }
        }
        Collections.sort(resultado, new PessoaNomeComparator());
        return resultado;
    }

    public List<Motorista> buscarMotoristasDisponiveis(CategoriaCorrida categoria, String trecho) {
        List<Motorista> resultado = new ArrayList<>();
        for (Motorista m : buscarMotoristas(trecho)) {
            if (m.isDisponivel() && categoria.aceita(m.getVeiculo())) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    public List<Veiculo> veiculosLivres() {
        List<Veiculo> livres = new ArrayList<>(veiculos);
        for (Motorista m : motoristas) {
            livres.remove(m.getVeiculo());
        }
        return livres;
    }

    public List<Veiculo> buscarVeiculosLivres(String trecho) {
        List<Veiculo> resultado = new ArrayList<>();
        for (Veiculo v : veiculosLivres()) {
            if (v.contem(trecho)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    private void exigirCpfNovo(String cpf) throws CpfDuplicadoException {
        List<Pessoa> todos = new ArrayList<>(passageiros);
        todos.addAll(motoristas);
        for (Pessoa p : todos) {
            if (p.getCpf().equals(cpf)) {
                throw new CpfDuplicadoException(p.getCpfFormatado());
            }
        }
    }

    public List<Passageiro> getPassageiros() {
        return Collections.unmodifiableList(passageiros);
    }

    public List<Motorista> getMotoristas() {
        return Collections.unmodifiableList(motoristas);
    }

    public List<Veiculo> getVeiculos() {
        return Collections.unmodifiableList(veiculos);
    }

    public List<Corrida> getCorridas() {
        return Collections.unmodifiableList(corridas);
    }

    public List<CategoriaCorrida> getCategorias() {
        return Collections.unmodifiableList(categorias);
    }

    public List<FormaPagamento> getFormasPagamento() {
        return Collections.unmodifiableList(formasPagamento);
    }
}
