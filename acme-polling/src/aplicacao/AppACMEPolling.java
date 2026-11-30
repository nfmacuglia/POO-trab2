package aplicacao;

import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import cadastro.*;
import gui.JanelaPrincipal;
import persistencia.ArquivoDados;
import persistencia.InicializadorDados;

public class AppACMEPolling {

    private CadastroPartidos partidos;
    private CadastroLocalidades localidades;
    private CadastroCandidatos candidatos;
    private CadastroVotos votos;
    private Apuracao apuracao;
    private ArquivoDados arquivoDados;

    public AppACMEPolling() {
        partidos = new CadastroPartidos();
        localidades = new CadastroLocalidades();
        candidatos = new CadastroCandidatos();
        votos = new CadastroVotos();
        apuracao = new Apuracao(votos);
        arquivoDados = new ArquivoDados();
    }

    public void inicializar() {
        try {
            InicializadorDados inicializador = new InicializadorDados();

            ArrayList<String> erros = inicializador.inicializar(
                    "arquivos", partidos, localidades, candidatos, votos);

            if (!erros.isEmpty()) {
                String mensagem = "Alguns registros não foram importados:\n";

                for (String erro : erros) {
                    mensagem += erro + "\n";
                }

                JOptionPane.showMessageDialog(null, mensagem, "Importação",
                        JOptionPane.WARNING_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Não foi possível concluir a leitura inicial: " + e.getMessage(),
                    "Importação", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void executar() {
        inicializar();

        JanelaPrincipal janela = new JanelaPrincipal(this);
        janela.setVisible(true);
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

    public Apuracao getApuracao() {
        return apuracao;
    }

    public void salvar(String nome) throws IOException {
        arquivoDados.salvar(nome, partidos, localidades, candidatos, votos);
    }

    public void carregar(String nome) throws IOException, ClassNotFoundException {
        ArquivoDados.DadosSalvos dados = arquivoDados.carregar(nome);

        partidos = dados.getPartidos();
        localidades = dados.getLocalidades();
        candidatos = dados.getCandidatos();
        votos = dados.getVotos();

        apuracao = new Apuracao(votos);
    }
}