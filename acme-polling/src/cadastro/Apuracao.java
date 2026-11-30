package cadastro;

import java.util.ArrayList;

import dados.Candidato;
import dados.Localidade;
import dados.Partido;
import dados.SituacaoCandidato;
import dados.Voto;

public class Apuracao {

    private CadastroVotos cadastroVotos;

    public Apuracao(CadastroVotos cadastroVotos) {
        if (cadastroVotos == null) {
            throw new IllegalArgumentException("O cadastro de votos deve ser informado.");
        }

        this.cadastroVotos = cadastroVotos;
    }

    public int contarVotos(Candidato candidato) {
        if (candidato == null) {
            throw new IllegalArgumentException("O candidato deve ser informado.");
        }

        int quantidade = 0;

        for (Voto voto : cadastroVotos.listar()) {
            if (voto.getCandidato().getNumero() == candidato.getNumero()) {
                quantidade++;
            }
        }

        return quantidade;
    }

    public int buscarHoraUltimoVoto(Candidato candidato) {
        if (candidato == null) {
            throw new IllegalArgumentException("O candidato deve ser informado.");
        }

        int ultimaHora = -1;

        for (Voto voto : cadastroVotos.listar()) {
            if (voto.getCandidato().getNumero() == candidato.getNumero()) {
                if (voto.getHora() > ultimaHora) {
                    ultimaHora = voto.getHora();
                }
            }
        }

        return ultimaHora;
    }

    public Candidato buscarEleito(Localidade localidade, ArrayList<Candidato> candidatos) {
        if (localidade == null || candidatos == null) {
            throw new IllegalArgumentException("A localidade e a lista de candidatos devem ser informadas.");
        }

        Candidato vencedor = null;
        int maiorQuantidade = 0;
        int horaUltimoVotoVencedor = Integer.MAX_VALUE;
        boolean empate = false;

        for (Candidato candidato : candidatos) {
            boolean mesmaLocalidade = candidato.getLocalidade().getCep().equals(localidade.getCep());
            boolean elegivel = candidato.getSituacao() == SituacaoCandidato.ELEGIVEL;

            if (mesmaLocalidade && elegivel) {
                int quantidade = contarVotos(candidato);

                if (quantidade > 0) {
                    int ultimaHora = buscarHoraUltimoVoto(candidato);

                    if (quantidade > maiorQuantidade || (quantidade == maiorQuantidade && ultimaHora < horaUltimoVotoVencedor)) {
                        vencedor = candidato;
                        maiorQuantidade = quantidade;
                        horaUltimoVotoVencedor = ultimaHora;
                        empate = false;

                    } else if (quantidade == maiorQuantidade && ultimaHora == horaUltimoVotoVencedor) {
                        empate = true;
                    }
                }
            }
        }

        if (empate) {
            throw new IllegalStateException("O empate permanece: os últimos votos ocorreram na mesma hora.");
        }

        return vencedor;
    }

    public int contarVotosPartido(Partido partido) {
        if (partido == null) {
            throw new IllegalArgumentException("O partido deve ser informado.");
        }

        int quantidade = 0;

        for (Voto voto : cadastroVotos.listar()) {
            if (voto.getCandidato().getPartido().getCodigo() == partido.getCodigo()) {
                quantidade++;
            }
        }

        return quantidade;
    }

    public ArrayList<Partido> buscarPartidosMaisVotados(ArrayList<Partido> partidos) {
        if (partidos == null || partidos.isEmpty()) {
            throw new IllegalArgumentException("Não há partidos cadastrados.");
        }

        ArrayList<Partido> resultado = new ArrayList<>();
        int maiorQuantidade = -1;

        for (Partido partido : partidos) {
            int quantidade = contarVotosPartido(partido);

            if (quantidade > maiorQuantidade) {
                resultado.clear();
                resultado.add(partido);
                maiorQuantidade = quantidade;

            } else if (quantidade == maiorQuantidade) {
                resultado.add(partido);
            }
        }

        return resultado;
    }

    public ArrayList<Candidato> buscarCandidatosVotadosDoPartido(Partido partido, ArrayList<Candidato> candidatos) {
        if (partido == null || candidatos == null) {
            throw new IllegalArgumentException("O partido e a lista de candidatos devem ser informados.");
        }

        ArrayList<Candidato> resultado = new ArrayList<>();

        for (Candidato candidato : candidatos) {
            boolean mesmoPartido = candidato.getPartido().getCodigo() == partido.getCodigo();

            if (mesmoPartido && contarVotos(candidato) > 0) {
                resultado.add(candidato);
            }
        }

        return resultado;
    }
}