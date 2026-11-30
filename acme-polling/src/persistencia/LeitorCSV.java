package persistencia;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import excecoes.DadosInvalidosException;

public class LeitorCSV {

    public ArrayList<String> lerRegistros(String caminho) throws IOException {
        if (caminho == null || caminho.isBlank()) {
            throw new IllegalArgumentException("O caminho do arquivo deve ser informado.");
        }

        ArrayList<String> registros = new ArrayList<>();

        try (BufferedReader leitor = Files.newBufferedReader(Path.of(caminho), StandardCharsets.UTF_8)) {
            String cabecalho = leitor.readLine();

            if (cabecalho == null) {
                throw new IOException("O arquivo está vazio: " + caminho);
            }

            String linha;

            while ((linha = leitor.readLine()) != null) {
                if (!linha.isBlank()) {
                    registros.add(linha.trim());
                }
            }
        }

        return registros;
    }

    public Queue<String> lerFilaDeVotos(String caminho) throws IOException {
        ArrayList<String> registros = lerRegistros(caminho);
        Queue<String> fila = new LinkedList<>();

        for (String registro : registros) {
            fila.offer(registro);
        }

        return fila;
    }

    public ArrayList<String> separarCampos(String linha, int quantidadeEsperada) throws DadosInvalidosException {
        if (linha == null || linha.isBlank()) {
            throw new DadosInvalidosException("O registro está vazio.");
        }

        if (quantidadeEsperada <= 0) {
            throw new DadosInvalidosException("A quantidade esperada de campos deve ser positiva.");
        }

        ArrayList<String> campos = new ArrayList<>();
        StringBuilder campoAtual = new StringBuilder();

        for (int i = 0; i < linha.length(); i++) {
            char caractere = linha.charAt(i);

            if (caractere == ';') {
                campos.add(campoAtual.toString().trim());
                campoAtual.setLength(0);
            } else {
                campoAtual.append(caractere);
            }
        }

        campos.add(campoAtual.toString().trim());

        if (campos.size() != quantidadeEsperada) {
            throw new DadosInvalidosException("Quantidade de campos inválida. Esperado: " + quantidadeEsperada + ". Encontrado: " + campos.size() + ".");
        }

        for (String campo : campos) {
            if (campo.isEmpty()) {
                throw new DadosInvalidosException("O registro possui um campo obrigatório vazio.");
            }
        }

        return campos;
    }
}