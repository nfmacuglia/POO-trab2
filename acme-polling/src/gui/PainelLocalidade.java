package gui;

import java.awt.GridLayout;
import javax.swing.*;
import cadastro.CadastroLocalidades;
import dados.Localidade;
import dados.TipoLocalidade;
import excecoes.CadastroException;

public class PainelLocalidade extends JPanel {

    private JTextField campoCep;
    private JTextField campoNome;
    private JTextField campoEleitores;
    private JComboBox<TipoLocalidade> caixaTipo;

    public PainelLocalidade() {
        setLayout(new GridLayout(4, 2, 8, 8));

        campoCep = new JTextField(20);
        campoNome = new JTextField(20);
        campoEleitores = new JTextField(20);
        caixaTipo = new JComboBox<>();

        caixaTipo.addItem(TipoLocalidade.NACIONAL);
        caixaTipo.addItem(TipoLocalidade.ESTADUAL);
        caixaTipo.addItem(TipoLocalidade.MUNICIPAL);

        add(new JLabel("CEP:"));
        add(campoCep);
        add(new JLabel("Nome:"));
        add(campoNome);
        add(new JLabel("Quantidade de eleitores:"));
        add(campoEleitores);
        add(new JLabel("Tipo:"));
        add(caixaTipo);
    }

    public void cadastrar(CadastroLocalidades localidades) throws CadastroException {
        int resposta = JOptionPane.showConfirmDialog(null, this,
                "Cadastrar localidade", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (resposta == JOptionPane.OK_OPTION) {
            String cep = campoCep.getText();
            String nome = campoNome.getText();
            long eleitores = Long.parseLong(campoEleitores.getText().trim());
            TipoLocalidade tipo = (TipoLocalidade) caixaTipo.getSelectedItem();

            Localidade localidade = new Localidade(cep, nome, eleitores, tipo);
            localidades.cadastrar(localidade);

            JOptionPane.showMessageDialog(null, "Localidade cadastrada com sucesso!");
        }
    }
}