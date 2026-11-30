package dados;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;

import excecoes.DadosInvalidosException;

public class Partido implements Serializable {

    private static final long serialVersionUID = 1L;

    private int codigo;
    private String nome;
    private ArrayList<Candidato> candidatos;

    public Partido(int codigo, String nome) throws DadosInvalidosException {
        if (codigo <= 0) {
            throw new DadosInvalidosException("O código do partido deve ser um número positivo.");
        }

        if (nome == null || nome.trim().isEmpty()) {
            throw new DadosInvalidosException("O nome do partido deve ser informado.");
        }

        this.codigo = codigo;
        this.nome = nome.trim();
        this.candidatos = new ArrayList<>();
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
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
        return codigo + " - " + nome;
    }

    @Override
    public String toString() {
        return getDescricao();
    }
}
