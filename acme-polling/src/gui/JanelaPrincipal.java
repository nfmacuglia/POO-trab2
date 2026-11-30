package gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import javax.swing.*;
import aplicacao.AppACMEPolling;

public class JanelaPrincipal extends JFrame {

    private AppACMEPolling app;

    public JanelaPrincipal(AppACMEPolling app) {
        this.app = app;

        setTitle("ACMEPolling - Sistema de Eleições");
        setSize(760, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("ACMEPolling - Sistema de Eleições", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));
        add(titulo, BorderLayout.NORTH);

        JPanel painel = new JPanel(new GridLayout(7, 2, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        adicionarBotao(painel, "1. Cadastrar partido", 1);
        adicionarBotao(painel, "2. Cadastrar localidade", 2);
        adicionarBotao(painel, "3. Cadastrar candidato", 3);
        adicionarBotao(painel, "4. Cadastrar voto", 4);
        adicionarBotao(painel, "5. Relatório de partidos", 5);
        adicionarBotao(painel, "6. Relatório de localidades", 6);
        adicionarBotao(painel, "7. Relatório de candidatos", 7);
        adicionarBotao(painel, "8. Eleito de uma localidade", 8);
        adicionarBotao(painel, "9. Partido com mais votos válidos", 9);
        adicionarBotao(painel, "10. Alterar candidato", 10);
        adicionarBotao(painel, "11. Remover candidato", 11);
        adicionarBotao(painel, "12. Salvar dados", 12);
        adicionarBotao(painel, "13. Carregar dados", 13);
        adicionarBotao(painel, "14. Finalizar sistema", 14);

        add(painel, BorderLayout.CENTER);
    }

    private void adicionarBotao(JPanel painel, String texto, int opcao) {
        JButton botao = new JButton(texto);
        botao.addActionListener(e -> executarOpcao(opcao));
        painel.add(botao);
    }

    private void executarOpcao(int opcao) {
        try {
            switch (opcao) {
                case 1:
                    new PainelPartido().cadastrar(app.getPartidos());
                    break;
                case 2:
                    new PainelLocalidade().cadastrar(app.getLocalidades());
                    break;
                case 3:
                    new PainelCandidato(app.getPartidos(), app.getLocalidades())
                            .cadastrar(app.getCandidatos());
                    break;
                case 4:
                    new PainelVoto(app.getCandidatos(), app.getLocalidades())
                            .cadastrar(app.getVotos());
                    break;
                case 5:
                    new PainelRelatorio(app).mostrarPartidos();
                    break;
                case 6:
                    new PainelRelatorio(app).mostrarLocalidades();
                    break;
                case 7:
                    new PainelRelatorio(app).mostrarCandidatos();
                    break;
                case 8:
                    new PainelRelatorio(app).mostrarEleito();
                    break;
                case 9:
                    new PainelRelatorio(app).mostrarPartidoMaisVotado();
                    break;
                case 10:
                    new PainelAlterarCandidato(app.getCandidatos()).alterar();
                    break;
                case 11:
                    new PainelAlterarCandidato(app.getCandidatos()).remover();
                    break;
                case 12:
                    salvarDados();
                    break;
                case 13:
                    carregarDados();
                    break;
                case 14:
                    finalizar();
                    break;
                default:
                    break;
            }
        } catch (NumberFormatException e) {
            mostrarErro("Preencha os campos numéricos com números válidos.");
        } catch (Exception e) {
            String mensagem = e.getMessage();

            if (mensagem == null || mensagem.isBlank()) {
                mensagem = "Não foi possível realizar a operação.";
            }

            mostrarErro(mensagem);
        }
    }

    private void salvarDados() throws IOException {
        String nome = JOptionPane.showInputDialog(this, "Nome do arquivo (sem extensão):");

        if (nome != null) {
            app.salvar(nome);
            JOptionPane.showMessageDialog(this, "Dados salvos com sucesso!");
        }
    }

    private void carregarDados() throws IOException, ClassNotFoundException {
        String nome = JOptionPane.showInputDialog(this, "Nome do arquivo (sem extensão):");

        if (nome != null) {
            app.carregar(nome);
            JOptionPane.showMessageDialog(this, "Dados carregados com sucesso!");
        }
    }

    private void finalizar() {
        int resposta = JOptionPane.showConfirmDialog(this,
                "Deseja finalizar o sistema?", "Finalizar",
                JOptionPane.YES_NO_OPTION);

        if (resposta == JOptionPane.YES_OPTION) {
            dispose();
        }
    }

    private void mostrarErro(String mensagem) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
    }
}