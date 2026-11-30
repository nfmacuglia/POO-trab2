package persistencia;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import cadastro.CadastroCandidatos;
import cadastro.CadastroLocalidades;
import cadastro.CadastroPartidos;
import cadastro.CadastroVotos;

public class InicializadorDados {

    private ImportadorCadastros importadorCadastros;
    private ImportadorVotos importadorVotos;

    public InicializadorDados() {
        this.importadorCadastros = new ImportadorCadastros();
        this.importadorVotos = new ImportadorVotos();
    }

    public ArrayList<String> inicializar(String pasta, CadastroPartidos partidos, CadastroLocalidades localidades, CadastroCandidatos candidatos, CadastroVotos votos) throws IOException {
        if (pasta == null || pasta.isBlank()) {
            throw new IllegalArgumentException("A pasta dos arquivos deve ser informada.");
        }

        if (partidos == null || localidades == null || candidatos == null || votos == null) {
            throw new IllegalArgumentException("Todos os catálogos devem ser informados.");
        }

        Path diretorio = Path.of(pasta);
        ArrayList<String> erros = new ArrayList<>();

        String arquivoPartidos = diretorio.resolve("PARTIDOS.CSV").toString();
        String arquivoLocalidades = diretorio.resolve("LOCALIDADES.CSV").toString();
        String arquivoCandidatos = diretorio.resolve("CANDIDATOS.CSV").toString();
        String arquivoVotos = diretorio.resolve("VOTOS.CSV").toString();

        erros.addAll(importadorCadastros.importarPartidos(arquivoPartidos, partidos));
        erros.addAll(importadorCadastros.importarLocalidades(arquivoLocalidades, localidades));
        erros.addAll(importadorCadastros.importarCandidatos(arquivoCandidatos, partidos, localidades, candidatos));
        erros.addAll(importadorVotos.importar(arquivoVotos, candidatos, localidades, votos));

        return erros;
    }
}