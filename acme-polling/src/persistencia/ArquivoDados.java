package persistencia;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;

import cadastro.CadastroCandidatos;
import cadastro.CadastroLocalidades;
import cadastro.CadastroPartidos;
import cadastro.CadastroVotos;

public class ArquivoDados {

    public void salvar(String nomeArquivo, CadastroPartidos partidos, CadastroLocalidades localidades, CadastroCandidatos candidatos, CadastroVotos votos) throws IOException {
        if (partidos == null || localidades == null || candidatos == null || votos == null) {
            throw new IllegalArgumentException("Todos os catálogos devem ser informados.");
        }

        Path caminho = montarCaminho(nomeArquivo);
        DadosSalvos dados = new DadosSalvos(partidos, localidades, candidatos, votos);

        try (ObjectOutputStream saida = new ObjectOutputStream(Files.newOutputStream(caminho))) {
            saida.writeObject(dados);
        }
    }

    public DadosSalvos carregar(String nomeArquivo) throws IOException, ClassNotFoundException {
        Path caminho = montarCaminho(nomeArquivo);

        try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(caminho))) {
            Object objeto = entrada.readObject();

            if (!(objeto instanceof DadosSalvos)) {
                throw new IOException("O arquivo não contém dados deste sistema.");
            }

            DadosSalvos dados = (DadosSalvos) objeto;

            if (dados.getPartidos() == null || dados.getLocalidades() == null || dados.getCandidatos() == null || dados.getVotos() == null) {
                throw new IOException("O arquivo contém catálogos incompletos.");
            }

            return dados;
        }
    }

    private Path montarCaminho(String nomeArquivo) {
        if (nomeArquivo == null || nomeArquivo.isBlank()) {
            throw new IllegalArgumentException("O nome do arquivo deve ser informado.");
        }

        return Path.of(nomeArquivo.trim() + ".dat");
    }

    public static class DadosSalvos implements Serializable {

        private static final long serialVersionUID = 1L;

        private CadastroPartidos partidos;
        private CadastroLocalidades localidades;
        private CadastroCandidatos candidatos;
        private CadastroVotos votos;

        public DadosSalvos(CadastroPartidos partidos, CadastroLocalidades localidades, CadastroCandidatos candidatos, CadastroVotos votos) {
            this.partidos = partidos;
            this.localidades = localidades;
            this.candidatos = candidatos;
            this.votos = votos;
        }

        public CadastroPartidos getPartidos() {
            return partidos;
        }

        public CadastroLocalidades getLocalidades() {
            return localidades;
        }

        public CadastroCandidatos getCandidatos() {
            return candidatos;
        }

        public CadastroVotos getVotos() {
            return votos;
        }
    }
}