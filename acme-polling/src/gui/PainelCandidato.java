package gui;

import java.awt.GridLayout;
import javax.swing.*;
import cadastro.CadastroCandidatos;
import cadastro.CadastroLocalidades;
import cadastro.CadastroPartidos;
import dados.*;
import excecoes.CadastroException;

public class PainelCandidato extends JPanel {

    private JTextField campoNumero;
    private JTextField campoNome;
    private JComboBox<Partido> caixaPartido;
    private JComboBox<Localidade> caixaLocalidade;
    private JComboBox<String> caixaTipo;
    private JLabel rotuloComplemento;
    private JTextField campoComplemento;

    public PainelCandidato(CadastroPartidos partidos, CadastroLocalidades localidades)
            throws CadastroException {

        if (partidos.estaVazio() || localidades.estaVazio()) {
            throw new CadastroException("Cadastre pelo menos um partido e uma localidade.");
        }

        setLayout(new GridLayout(6, 2, 8, 8));

        campoNumero = new JTextField(20);
        campoNome = new JTextField(20);
        caixaPartido = new JComboBox<>();
        caixaLocalidade = new JComboBox<>();
        caixaTipo = new JComboBox<>();
        rotuloComplemento = new JLabel("Patrimônio:");
        campoComplemento = new JTextField(20);

        for (Partido partido : partidos.listar()) {
            caixaPartido.addItem(partido);
        }

        for (Localidade localidade : localidades.listar()) {
            caixaLocalidade.addItem(localidade);
        }

        caixaTipo.addItem("Presidente");
        caixaTipo.addItem("Governador");
        caixaTipo.addActionListener(e -> atualizarRotulo());

        add(new JLabel("Número:"));
        add(campoNumero);
        add(new JLabel("Nome:"));
        add(campoNome);
        add(new JLabel("Partido:"));
        add(caixaPartido);
        add(new JLabel("Localidade:"));
        add(caixaLocalidade);
        add(new JLabel("Tipo de candidato:"));
        add(caixaTipo);
        add(rotuloComplemento);
        add(campoComplemento);
    }

    private void atualizarRotulo() {
        if (caixaTipo.getSelectedIndex() == 0) {
            rotuloComplemento.setText("Patrimônio:");
        } else {
            rotuloComplemento.setText("Escolaridade:");
        }

        campoComplemento.setText("");
    }

    public void cadastrar(CadastroCandidatos candidatos) throws CadastroException {
        int resposta = JOptionPane.showConfirmDialog(null, this,
                "Cadastrar candidato", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (resposta == JOptionPane.OK_OPTION) {
            int numero = Integer.parseInt(campoNumero.getText().trim());
            String nome = campoNome.getText();
            Partido partido = (Partido) caixaPartido.getSelectedItem();
            Localidade localidade = (Localidade) caixaLocalidade.getSelectedItem();

            Candidato candidato;

            if (caixaTipo.getSelectedIndex() == 0) {
                double patrimonio = Double.parseDouble(campoComplemento.getText().trim().replace(',', '.'));

                if (!Double.isFinite(patrimonio)) {
                    throw new CadastroException("Informe um patrimônio válido.");
                }

                candidato = new Presidente(numero, nome, partido, localidade, patrimonio);

            } else {
                String escolaridade = campoComplemento.getText();
                candidato = new Governador(numero, nome, partido, localidade, escolaridade);
            }

            candidatos.cadastrar(candidato);

            JOptionPane.showMessageDialog(null, "Pré-candidato cadastrado com sucesso!");
        }
    }
}