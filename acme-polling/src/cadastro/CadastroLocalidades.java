package cadastro;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;

import dados.Localidade;
import excecoes.CadastroException;
import excecoes.DadosInvalidosException;

public class CadastroLocalidades implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Localidade> localidades;

    public CadastroLocalidades() {
        this.localidades = new ArrayList<>();
    }

    public Localidade buscarPorCep(String cep) {
        if (cep == null) {
            return null;
        }

        String cepNormalizado = cep.trim();

        for (Localidade localidade : localidades) {
            if (localidade.getCep().equals(cepNormalizado)) {
                return localidade;
            }
        }

        return null;
    }

    public void cadastrar(Localidade localidade) throws CadastroException {
        if (localidade == null) {
            throw new DadosInvalidosException("A localidade não pode ser nula.");
        }

        if (buscarPorCep(localidade.getCep()) != null) {
            throw new CadastroException("Já existe uma localidade cadastrada com o CEP " + localidade.getCep() + ".");
        }

        localidades.add(localidade);
        localidades.sort(Comparator.comparing(Localidade::getCep));
    }

    public ArrayList<Localidade> listar() {
        return new ArrayList<>(localidades);
    }

    public int quantidade() {
        return localidades.size();
    }

    public boolean estaVazio() {
        return localidades.isEmpty();
    }
}
