package dados;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;

import excecoes.DadosInvalidosException;

public class Localidade implements Serializable {

    private static final long serialVersionUID = 1L;

    private String cep;
    private String nome;
    private long qtdEleitores;
    private TipoLocalidade tipo;
    private ArrayList<Candidato> candidatos;

    public Localidade(String cep, String nome, long qtdEleitores, TipoLocalidade tipo) throws DadosInvalidosException {
        if (cep == null || cep.trim().isEmpty()) {
            throw new DadosInvalidosException("O CEP da localidade deve ser informado.");
        }

        if (nome == null || nome.trim().isEmpty()) {
            throw new DadosInvalidosException("O nome da localidade deve ser informado.");
        }

        if (qtdEleitores <= 0) {
            throw new DadosInvalidosException("A quantidade de eleitores deve ser maior que zero.");
        }

        if (tipo == null) {
            throw new DadosInvalidosException("O tipo da localidade deve ser informado.");
        }

        this.cep = cep.trim();
        this.nome = nome.trim();
        this.qtdEleitores = qtdEleitores;
        this.tipo = tipo;
        this.candidatos = new ArrayList<>();
    }

    public String getCep() {
        return cep;
    }

    public String getNome() {
        return nome;
    }

    public long getQtdEleitores() {
        return qtdEleitores;
    }

    public TipoLocalidade getTipo() {
        return tipo;
    }

    public ArrayList<Candidato> getCandidatos() {
        return new ArrayList<>(candidatos);
    }

    public void adicionarCandidato(Candidato candidato) {
        if (candidato == null) {
            return;
        }

        for (Candidato existente : candidatos) {
            if (existente.getNumero() == candidato.getNumero()) {
                return;
            }
        }

        candidatos.add(candidato);
        candidatos.sort(Comparator.comparingInt(Candidato::getNumero).reversed());
    }

    public String getDescricao() {
        return cep + " - " + nome + " - " + qtdEleitores + " - " + tipo.getDescricao();
    }

    @Override
    public String toString() {
        return getDescricao();
    }
}
