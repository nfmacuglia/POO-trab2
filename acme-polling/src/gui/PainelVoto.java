package gui;

import java.awt.GridLayout;
import javax.swing.*;
import cadastro.CadastroCandidatos;
import cadastro.CadastroLocalidades;
import cadastro.CadastroVotos;
import dados.Candidato;
import dados.Localidade;
import dados.Voto;
import excecoes.CadastroException;

public class PainelVoto extends JPanel {

    private JTextField campoId;
    private JTextField campoHora;
    private JComboBox<Candidato> caixaCandidato;
    private JComboBox<Localidade> caixaLocalidade;

    public PainelVoto(CadastroCandidatos candidatos, CadastroLocalidades localidades)
            throws CadastroException {

        if (candidatos.estaVazio() || localidades.estaVazio()) {
            throw new CadastroException("Não há candidatos ou localidades cadastrados.");
        }

        setLayout(new GridLayout(4, 2, 8, 8));

        campoId = new JTextField(20);
        campoHora = new JTextField(20);
        caixaCandidato = new JComboBox<>();
        caixaLocalidade = new JComboBox<>();

        for (Candidato candidato : candidatos.listar()) {
            caixaCandidato.addItem(candidato);
        }

        for (Localidade localidade : localidades.listar()) {
            caixaLocalidade.addItem(localidade);
        }

        add(new JLabel("Identificador do voto:"));
        add(campoId);
        add(new JLabel("Hora (8 a 17):"));
        add(campoHora);
        add(new JLabel("Candidato:"));
        add(caixaCandidato);
        add(new JLabel("Localidade:"));
        add(caixaLocalidade);
    }

    public void cadastrar(CadastroVotos votos) throws CadastroException {
        int resposta = JOptionPane.showConfirmDialog(null, this,
                "Cadastrar voto", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (resposta == JOptionPane.OK_OPTION) {
            int id = Integer.parseInt(campoId.getText().trim());
            int hora = Integer.parseInt(campoHora.getText().trim());
            Candidato candidato = (Candidato) caixaCandidato.getSelectedItem();
            Localidade localidade = (Localidade) caixaLocalidade.getSelectedItem();

            Voto voto = new Voto(id, hora, candidato, localidade);
            votos.cadastrar(voto);

            JOptionPane.showMessageDialog(null, "Voto cadastrado com sucesso!");
        }
    }
}