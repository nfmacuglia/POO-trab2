package cadastro;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;

import dados.Candidato;
import dados.Localidade;
import dados.Partido;
import dados.SituacaoCandidato;
import excecoes.CadastroException;
import excecoes.DadosInvalidosException;

public class CadastroCandidatos implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Candidato> candidatos;

    public CadastroCandidatos() {
        this.candidatos = new ArrayList<>();
    }

    public Candidato buscarPorNumero(int numero) {
        for (Candidato candidato : candidatos) {
            if (candidato.getNumero() == numero) {
                return candidato;
            }
        }

        return null;
    }

    public void cadastrar(Candidato candidato) throws CadastroException {
        if (candidato == null) {
            throw new DadosInvalidosException("O candidato não pode ser nulo.");
        }

        if (buscarPorNumero(candidato.getNumero()) != null) {
            throw new CadastroException("Já existe um candidato cadastrado com o número " + candidato.getNumero() + ".");
        }

        candidatos.add(candidato);
        candidatos.sort(Comparator.comparingInt(Candidato::getNumero).reversed());

        candidato.getPartido().adicionarCandidato(candidato);
        candidato.getLocalidade().adicionarCandidato(candidato);
    }

    public void alterarSituacao(int numeroCandidato, SituacaoCandidato novaSituacao) throws CadastroException {
        Candidato candidato = buscarPorNumero(numeroCandidato);

        if (candidato == null) {
            throw new CadastroException("Não existe candidato cadastrado com o número " + numeroCandidato + ".");
        }

        candidato.alterarSituacao(novaSituacao);
    }

    public void alterarSituacao(Candidato candidato, SituacaoCandidato novaSituacao) throws CadastroException {
        if (candidato == null) {
            throw new DadosInvalidosException("O candidato deve ser informado.");
        }

        alterarSituacao(candidato.getNumero(), novaSituacao);
    }

    public void remover(int numeroCandidato) throws CadastroException {
        Candidato candidato = buscarPorNumero(numeroCandidato);

        if (candidato == null) {
            throw new CadastroException("Não existe candidato cadastrado com o número " + numeroCandidato + ".");
        }

        candidato.remover();
    }

    public void remover(Candidato candidato) throws CadastroException {
        if (candidato == null) {
            throw new DadosInvalidosException("O candidato deve ser informado.");
        }

        remover(candidato.getNumero());
    }

    public ArrayList<Candidato> listar() {
        return new ArrayList<>(candidatos);
    }

    public ArrayList<Candidato> listarAtivos() {
        ArrayList<Candidato> ativos = new ArrayList<>();

        for (Candidato candidato : candidatos) {
            if (!candidato.isRemovido()) {
                ativos.add(candidato);
            }
        }

        return ativos;
    }

    public ArrayList<Candidato> listarElegiveis() {
        ArrayList<Candidato> elegiveis = new ArrayList<>();

        for (Candidato candidato : candidatos) {
            if (candidato.isElegivel()) {
                elegiveis.add(candidato);
            }
        }

        return elegiveis;
    }

    public ArrayList<Candidato> buscarPorPartido(Partido partido) {
        if (partido == null) {
            return new ArrayList<>();
        }

        return buscarPorPartido(partido.getCodigo());
    }

    public ArrayList<Candidato> buscarPorPartido(int codigoPartido) {
        ArrayList<Candidato> resultado = new ArrayList<>();

        for (Candidato candidato : candidatos) {
            if (candidato.getPartido().getCodigo() == codigoPartido) {
                resultado.add(candidato);
            }
        }

        return resultado;
    }

    public ArrayList<Candidato> buscarPorLocalidade(Localidade localidade) {
        if (localidade == null || localidade.getCep() == null) {
            return new ArrayList<>();
        }

        return buscarPorLocalidade(localidade.getCep());
    }

    public ArrayList<Candidato> buscarPorLocalidade(String cep) {
        ArrayList<Candidato> resultado = new ArrayList<>();

        if (cep == null) {
            return resultado;
        }

        String cepNormalizado = cep.trim();

        for (Candidato candidato : candidatos) {
            if (candidato.getLocalidade().getCep().equals(cepNormalizado)) {
                resultado.add(candidato);
            }
        }

        return resultado;
    }

    public int quantidade() {
        return candidatos.size();
    }

    public boolean estaVazio() {
        return candidatos.isEmpty();
    }
}
