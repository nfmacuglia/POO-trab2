package persistencia;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import cadastro.CadastroCandidatos;
import cadastro.CadastroLocalidades;
import cadastro.CadastroVotos;
import dados.Candidato;
import dados.Localidade;
import dados.Voto;
import excecoes.DadosInvalidosException;

public class ImportadorVotos {

    private LeitorCSV leitor;

    public ImportadorVotos() {
        this.leitor = new LeitorCSV();
    }

    public ArrayList<String> importar(String caminho, CadastroCandidatos candidatos, CadastroLocalidades localidades, CadastroVotos votos) throws IOException {
        if (candidatos == null || localidades == null || votos == null) {
            throw new IllegalArgumentException("Os catálogos devem ser informados.");
        }

        ArrayList<String> registros = leitor.lerRegistros(caminho);
        ArrayList<String> erros = new ArrayList<>();
        Queue<Voto> fila = new LinkedList<>();

        int numeroRegistro = 0;

        for (String registro : registros) {
            numeroRegistro++;

            try {
                Voto voto = criarVoto(registro, candidatos, localidades);
                fila.offer(voto);
            } catch (DadosInvalidosException e) {
                erros.add("Registro " + numeroRegistro + ": " + e.getMessage());
            }
        }

        while (!fila.isEmpty()) {
            Voto voto = fila.poll();

            try {
                votos.cadastrar(voto);
            } catch (DadosInvalidosException e) {
                erros.add("Voto " + voto.getId() + ": " + e.getMessage());
            }
        }

        return erros;
    }

    private Voto criarVoto(String registro, CadastroCandidatos candidatos, CadastroLocalidades localidades) throws DadosInvalidosException {
        ArrayList<String> campos = leitor.separarCampos(registro, 4);

        int id;
        int hora;
        int numero;

        try {
            id = Integer.parseInt(campos.get(0));
            hora = Integer.parseInt(campos.get(1));
            numero = Integer.parseInt(campos.get(2));
        } catch (NumberFormatException e) {
            throw new DadosInvalidosException("O identificador, a hora e o número do candidato devem ser números inteiros.");
        }

        String cep = campos.get(3);

        Candidato candidato = candidatos.buscarPorNumero(numero);

        if (candidato == null) {
            throw new DadosInvalidosException("Candidato não cadastrado: " + numero + ".");
        }

        Localidade localidade = localidades.buscarPorCep(cep);

        if (localidade == null) {
            throw new DadosInvalidosException("Localidade não cadastrada: " + cep + ".");
        }

        return new Voto(id, hora, candidato, localidade);
    }
}