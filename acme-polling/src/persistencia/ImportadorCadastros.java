package persistencia;

import java.io.IOException;
import java.util.ArrayList;

import cadastro.CadastroCandidatos;
import cadastro.CadastroLocalidades;
import cadastro.CadastroPartidos;
import dados.Candidato;
import dados.Governador;
import dados.Localidade;
import dados.Partido;
import dados.Presidente;
import dados.SituacaoCandidato;
import dados.TipoLocalidade;
import excecoes.CadastroException;
import excecoes.DadosInvalidosException;

public class ImportadorCadastros {

    private LeitorCSV leitor;

    public ImportadorCadastros() {
        this.leitor = new LeitorCSV();
    }

    public ArrayList<String> importarPartidos(String caminho, CadastroPartidos partidos) throws IOException {
        if (partidos == null) {
            throw new IllegalArgumentException("O catálogo de partidos deve ser informado.");
        }

        ArrayList<String> registros = leitor.lerRegistros(caminho);
        ArrayList<String> erros = new ArrayList<>();
        int numeroRegistro = 0;

        for (String registro : registros) {
            numeroRegistro++;

            try {
                ArrayList<String> campos = leitor.separarCampos(registro, 2);

                int codigo = Integer.parseInt(campos.get(0));
                String nome = campos.get(1);

                Partido partido = new Partido(codigo, nome);
                partidos.cadastrar(partido);

            } catch (CadastroException | IllegalArgumentException e) {
                erros.add("Partidos, registro " + numeroRegistro + ": " + e.getMessage());
            }
        }

        return erros;
    }

    public ArrayList<String> importarLocalidades(String caminho, CadastroLocalidades localidades) throws IOException {
        if (localidades == null) {
            throw new IllegalArgumentException("O catálogo de localidades deve ser informado.");
        }

        ArrayList<String> registros = leitor.lerRegistros(caminho);
        ArrayList<String> erros = new ArrayList<>();
        int numeroRegistro = 0;

        for (String registro : registros) {
            numeroRegistro++;

            try {
                ArrayList<String> campos = leitor.separarCampos(registro, 4);

                String cep = campos.get(0);
                String nome = campos.get(1);
                long quantidadeEleitores = Long.parseLong(campos.get(2));
                TipoLocalidade tipo = TipoLocalidade.valueOf(campos.get(3));

                Localidade localidade = new Localidade(cep, nome, quantidadeEleitores, tipo);
                localidades.cadastrar(localidade);

            } catch (CadastroException | IllegalArgumentException e) {
                erros.add("Localidades, registro " + numeroRegistro + ": " + e.getMessage());
            }
        }

        return erros;
    }

    public ArrayList<String> importarCandidatos(String caminho, CadastroPartidos partidos, CadastroLocalidades localidades, CadastroCandidatos candidatos) throws IOException {
        if (partidos == null || localidades == null || candidatos == null) {
            throw new IllegalArgumentException("Os catálogos devem ser informados.");
        }

        ArrayList<String> registros = leitor.lerRegistros(caminho);
        ArrayList<String> erros = new ArrayList<>();
        int numeroRegistro = 0;

        for (String registro : registros) {
            numeroRegistro++;

            try {
                ArrayList<String> campos = leitor.separarCampos(registro, 6);

                int numero = Integer.parseInt(campos.get(0));
                String nome = campos.get(1);
                int codigoPartido = Integer.parseInt(campos.get(2));
                String cep = campos.get(3);
                int tipo = Integer.parseInt(campos.get(4));

                Partido partido = partidos.buscarPorCodigo(codigoPartido);

                if (partido == null) {
                    throw new DadosInvalidosException("Partido não cadastrado: " + codigoPartido + ".");
                }

                Localidade localidade = localidades.buscarPorCep(cep);

                if (localidade == null) {
                    throw new DadosInvalidosException("Localidade não cadastrada: " + cep + ".");
                }

                Candidato candidato;

                if (tipo == 1) {
                    double patrimonio = Double.parseDouble(campos.get(5));
                    candidato = new Presidente(numero, nome, partido, localidade, patrimonio);

                } else if (tipo == 2) {
                    String escolaridade = campos.get(5);
                    candidato = new Governador(numero, nome, partido, localidade, escolaridade);

                } else {
                    throw new DadosInvalidosException("Tipo de candidato inválido: " + tipo + ".");
                }

                candidato.alterarSituacao(SituacaoCandidato.ELEGIVEL);
                candidatos.cadastrar(candidato);

            } catch (CadastroException | IllegalArgumentException e) {
                erros.add("Candidatos, registro " + numeroRegistro + ": " + e.getMessage());
            }
        }

        return erros;
    }
}