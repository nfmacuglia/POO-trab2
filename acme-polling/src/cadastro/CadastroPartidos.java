package cadastro;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;

import dados.Partido;
import excecoes.CadastroException;
import excecoes.DadosInvalidosException;

public class CadastroPartidos implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Partido> partidos;

    public CadastroPartidos() {
        this.partidos = new ArrayList<>();
    }

    public Partido buscarPorCodigo(int codigo) {
        for (Partido partido : partidos) {
            if (partido.getCodigo() == codigo) {
                return partido;
            }
        }

        return null;
    }

    public void cadastrar(Partido partido) throws CadastroException {
        if (partido == null) {
            throw new DadosInvalidosException("O partido não pode ser nulo.");
        }

        if (buscarPorCodigo(partido.getCodigo()) != null) {
            throw new CadastroException("Já existe um partido cadastrado com o código " + partido.getCodigo() + ".");
        }

        partidos.add(partido);
        partidos.sort(Comparator.comparingInt(Partido::getCodigo));
    }

    public ArrayList<Partido> listar() {
        return new ArrayList<>(partidos);
    }

    public int quantidade() {
        return partidos.size();
    }

    public boolean estaVazio() {
        return partidos.isEmpty();
    }
}
