package gui;

import java.awt.GridLayout;
import javax.swing.*;
import cadastro.CadastroCandidatos;
import dados.Candidato;
import dados.SituacaoCandidato;
import excecoes.CadastroException;

public class PainelAlterarCandidato extends JPanel {

    private JComboBox<Candidato> caixaCandidato;
    private CadastroCandidatos candidatos;

    public PainelAlterarCandidato(CadastroCandidatos candidatos) throws CadastroException {

        if (candidatos.estaVazio()) {
            throw new CadastroException("Não há candidatos cadastrados.");
        }

        this.candidatos = candidatos;

        setLayout(new GridLayout(2, 1, 8, 8));
        caixaCandidato = new JComboBox<>();

        for (Candidato candidato : candidatos.listar()) {
            caixaCandidato.addItem(candidato);
        }

        add(new JLabel("Selecione o candidato:"));
        add(caixaCandidato);
    }

    public void alterar() throws CadastroException {
        int resposta = JOptionPane.showConfirmDialog(null, this,
                "Alterar candidato", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (resposta != JOptionPane.OK_OPTION) {
            return;
        }

        Candidato candidato = (Candidato) caixaCandidato.getSelectedItem();
        JComboBox<SituacaoCandidato> caixaSituacao = new JComboBox<>();

        for (SituacaoCandidato situacao : candidato.getSituacoesPossiveis()) {
            if (situacao != SituacaoCandidato.REMOVIDO) {
                caixaSituacao.addItem(situacao);
            }
        }

        if (caixaSituacao.getItemCount() == 0) {
            throw new CadastroException("Não há outra situação disponível. Para remoção, utilize a opção 11.");
        }

        JPanel painel = new JPanel(new GridLayout(3, 1, 8, 8));
        painel.add(new JLabel("Situação atual: " + candidato.getSituacao()));
        painel.add(new JLabel("Nova situação:"));
        painel.add(caixaSituacao);

        resposta = JOptionPane.showConfirmDialog(null, painel,
                "Alterar situação", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (resposta == JOptionPane.OK_OPTION) {
            SituacaoCandidato novaSituacao = (SituacaoCandidato) caixaSituacao.getSelectedItem();
            candidatos.alterarSituacao(candidato, novaSituacao);

            JOptionPane.showMessageDialog(null, "Situação alterada com sucesso!");
        }
    }

    public void remover() throws CadastroException {
        int resposta = JOptionPane.showConfirmDialog(null, this,
                "Remover candidato", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (resposta != JOptionPane.OK_OPTION) {
            return;
        }

        Candidato candidato = (Candidato) caixaCandidato.getSelectedItem();

        resposta = JOptionPane.showConfirmDialog(null,
                "Confirma a remoção de " + candidato.getNome() + "?",
                "Confirmar remoção", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (resposta == JOptionPane.YES_OPTION) {
            candidatos.remover(candidato);

            JOptionPane.showMessageDialog(null, "Candidato removido com sucesso!");
        }
    }
}