package gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.ArrayList;
import javax.swing.*;
import aplicacao.AppACMEPolling;
import cadastro.Apuracao;
import dados.*;
import excecoes.CadastroException;

public class PainelRelatorio extends JPanel {

    private JTextArea areaTexto;
    private AppACMEPolling app;

    public PainelRelatorio(AppACMEPolling app) {
        this.app = app;
        setLayout(new BorderLayout());

        areaTexto = new JTextArea(18, 60);
        areaTexto.setEditable(false);
        areaTexto.setLineWrap(true);
        areaTexto.setWrapStyleWord(true);

        JScrollPane barra = new JScrollPane(areaTexto);
        barra.setPreferredSize(new Dimension(680, 360));

        add(barra, BorderLayout.CENTER);
    }

    private void mostrar(String titulo, String texto) {
        areaTexto.setText(texto);
        areaTexto.setCaretPosition(0);

        JOptionPane.showMessageDialog(null, this, titulo, JOptionPane.PLAIN_MESSAGE);
    }

    private String descreverCandidato(Candidato candidato) {
        String tipo;

        if (candidato instanceof Governador) {
            tipo = "Governador";
        } else {
            tipo = "Presidente";
        }

        return tipo + " - " + candidato.getDescricao();
    }

    public void mostrarPartidos() throws CadastroException {

        if (app.getPartidos().estaVazio()) {
            throw new CadastroException("Não há partidos cadastrados.");
        }

        String texto = "";

        for (Partido partido : app.getPartidos().listar()) {
            texto += partido.getDescricao() + "\nCandidatos:\n";

            if (partido.getCandidatos().isEmpty()) {
                texto += "Nenhum candidato cadastrado.\n";
            }

            for (Candidato candidato : partido.getCandidatos()) {
                texto += "  " + descreverCandidato(candidato) + "\n";
            }

            texto += "\n";
        }

        mostrar("Relatório de partidos", texto);
    }

    public void mostrarLocalidades() throws CadastroException {

        if (app.getLocalidades().estaVazio()) {
            throw new CadastroException("Não há localidades cadastradas.");
        }

        String texto = "";

        for (Localidade localidade : app.getLocalidades().listar()) {
            texto += localidade.getDescricao() + "\nCandidatos:\n";

            if (localidade.getCandidatos().isEmpty()) {
                texto += "Nenhum candidato cadastrado.\n";
            }

            for (Candidato candidato : localidade.getCandidatos()) {
                texto += "  " + descreverCandidato(candidato) + "\n";
            }

            texto += "\n";
        }

        mostrar("Relatório de localidades", texto);
    }

    public void mostrarCandidatos() throws CadastroException {

        if (app.getCandidatos().estaVazio()) {
            throw new CadastroException("Não há candidatos cadastrados.");
        }

        String texto = "";

        for (Candidato candidato : app.getCandidatos().listar()) {
            texto += descreverCandidato(candidato) + "\n\n";
        }

        mostrar("Relatório de candidatos", texto);
    }

    public void mostrarEleito() throws CadastroException {

        if (app.getLocalidades().estaVazio()) {
            throw new CadastroException("Não há localidades cadastradas.");
        }

        JComboBox<Localidade> caixaLocalidade = new JComboBox<>();

        for (Localidade localidade : app.getLocalidades().listar()) {
            caixaLocalidade.addItem(localidade);
        }

        int resposta = JOptionPane.showConfirmDialog(null, caixaLocalidade,
                "Selecione uma localidade", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (resposta != JOptionPane.OK_OPTION) {
            return;
        }

        Localidade localidade = (Localidade) caixaLocalidade.getSelectedItem();
        Apuracao apuracao = app.getApuracao();
        Candidato eleito = null;

        for (Candidato candidato : app.getCandidatos().buscarPorLocalidade(localidade)) {
            if (candidato.getSituacao() == SituacaoCandidato.ELEITO) {
                if (eleito != null) {
                    throw new CadastroException("Há mais de um candidato marcado como eleito nesta localidade.");
                }

                eleito = candidato;
            }
        }

        if (eleito == null) {
            eleito = apuracao.buscarEleito(localidade, app.getCandidatos().listar());
        }

        if (eleito == null) {
            throw new CadastroException("Não há eleito nesta localidade.");
        }

        String texto = "Localidade: " + localidade.getDescricao() + "\n\n";
        texto += "Eleito: " + descreverCandidato(eleito) + "\n";
        texto += "Votos válidos: " + apuracao.contarVotos(eleito);

        mostrar("Eleito da localidade", texto);
    }

    public void mostrarPartidoMaisVotado() throws CadastroException {

        if (app.getPartidos().estaVazio()) {
            throw new CadastroException("Não há partidos cadastrados.");
        }

        Apuracao apuracao = app.getApuracao();
        ArrayList<Partido> partidos = apuracao.buscarPartidosMaisVotados(app.getPartidos().listar());

        String texto = "";

        if (partidos.size() > 1) {
            texto += "Partidos empatados na maior quantidade de votos:\n\n";
        }

        for (Partido partido : partidos) {
            texto += partido.getDescricao() + "\n";
            texto += "Votos válidos: " + apuracao.contarVotosPartido(partido) + "\n";
            texto += "Candidatos com votos válidos:\n";

            ArrayList<Candidato> votados = apuracao.buscarCandidatosVotadosDoPartido(
                    partido, app.getCandidatos().listar());

            if (votados.isEmpty()) {
                texto += "Nenhum candidato recebeu votos válidos.\n";
            }

            for (Candidato candidato : votados) {
                texto += "  " + descreverCandidato(candidato) + "\n";
                texto += "  Votos válidos: " + apuracao.contarVotos(candidato) + "\n";
            }

            texto += "\n";
        }

        mostrar("Partido com mais votos válidos", texto);
    }
}