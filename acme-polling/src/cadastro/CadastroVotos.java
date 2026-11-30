package cadastro;

import java.io.Serializable;
import java.util.ArrayList;
import dados.Voto;
import java.util.Comparator;
import dados.Localidade;
import dados.SituacaoCandidato;
import excecoes.DadosInvalidosException;

public class CadastroVotos implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Voto> votos;

    public CadastroVotos() {
        this.votos = new ArrayList<>();
    }

    public Voto buscarPorId(int id) {
        for (Voto voto : votos) {
            if (voto.getId() == id) {
                return voto;
            }
        }

        return null;
    }

    public void cadastrar(Voto voto) throws DadosInvalidosException {
        if (voto == null) {
            throw new DadosInvalidosException("Seu voto não pode ser nulo.");
        }

        if (buscarPorId(voto.getId()) != null) {
            throw new DadosInvalidosException("Já existe um voto com esse identificador.");
        }

        if (voto.getHora() < 8 || voto.getHora() > 17) {
            throw new DadosInvalidosException("Seu voto deve ocorrer entre 8h e 17h.");
        }

        if (voto.getCandidato() == null) {
            throw new DadosInvalidosException("Seu voto deve estar associado a um candidato.");
        }

        if (voto.getLocalidade() == null) {
            throw new DadosInvalidosException("Seu voto deve estar associado a uma localidade.");
        }

        if (voto.getCandidato().getSituacao() != SituacaoCandidato.ELEGIVEL) {
            throw new DadosInvalidosException("Somente candidatos elegíveis podem receber votos.");
        }

        Localidade localidadeCandidato = voto.getCandidato().getLocalidade();
        Localidade localidadeVoto = voto.getLocalidade();

        if (localidadeCandidato == null) {
            throw new DadosInvalidosException("Seu candidato não possui uma localidade.");
        }

        if (localidadeCandidato.getCep() == null || localidadeVoto.getCep() == null) {
            throw new DadosInvalidosException("As localidades devem possuir CEP.");
        }

        if (!localidadeCandidato.getCep().equals(localidadeVoto.getCep())) {
            throw new DadosInvalidosException("Seu candidato pertence a outra localidade.");
        }

        if (contarVotosLocalidade(localidadeVoto) >= localidadeVoto.getQtdEleitores()) {
            throw new DadosInvalidosException("O limite de eleitores da localidade foi atingido.");
        }

        votos.add(voto);
        votos.sort(Comparator.comparingInt(Voto::getId).reversed());
    }

    public long contarVotosLocalidade(Localidade localidade) {
        if (localidade == null || localidade.getCep() == null) {
            throw new IllegalArgumentException("Informe uma localidade com CEP.");
        }

        long quantidade = 0;

        for (Voto voto : votos) {
            if (localidade.getCep().equals(voto.getLocalidade().getCep())) {
                quantidade++;
            }
        }

        return quantidade;
    }

    public ArrayList<Voto> listar() {
        return new ArrayList<>(votos);
    }

    public int quantidade() {
        return votos.size();
    }
}