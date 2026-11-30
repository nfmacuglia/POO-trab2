package gui;

import java.awt.GridLayout;
import javax.swing.*;
import cadastro.CadastroPartidos;
import dados.Partido;
import excecoes.CadastroException;

public class PainelPartido extends JPanel {

    private JTextField campoCodigo;
    private JTextField campoNome;

    public PainelPartido() {
        setLayout(new GridLayout(2, 2, 8, 8));

        campoCodigo = new JTextField(20);
        campoNome = new JTextField(20);

        add(new JLabel("Código:"));
        add(campoCodigo);
        add(new JLabel("Nome:"));
        add(campoNome);
    }

    public void cadastrar(CadastroPartidos partidos) throws CadastroException {
        int resposta = JOptionPane.showConfirmDialog(null, this,
                "Cadastrar partido", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (resposta == JOptionPane.OK_OPTION) {
            int codigo = Integer.parseInt(campoCodigo.getText().trim());
            String nome = campoNome.getText();

            Partido partido = new Partido(codigo, nome);
            partidos.cadastrar(partido);

            JOptionPane.showMessageDialog(null, "Partido cadastrado com sucesso!");
        }
    }
}