package aplicacao;

import dados.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;

public class CarregadorCSV {

    public void carregar(BaseDados base) {
        carregarPartidos(base);
        carregarLocalidades(base);
        carregarCandidatos(base);
        carregarVotos(base);
    }

    private void carregarPartidos(BaseDados base) {
        try (BufferedReader br = new BufferedReader(new FileReader("partidos.csv"))) {
            String linha = br.readLine(); // cabeçalho
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty()) continue;
                String[] campos = linha.split(",", -1);
                try {
                    int codigo = Integer.parseInt(campos[0].trim());
                    String nome = campos[1].trim();
                    base.getPartidos().cadastrarPartido(codigo, nome);
                } catch (Exception e) {
                    // linha inválida, ignorar
                }
            }
        } catch (IOException e) {
            // arquivo ausente, ignorar
        }
    }

    private void carregarLocalidades(BaseDados base) {
        try (BufferedReader br = new BufferedReader(new FileReader("localidades.csv"))) {
            String linha = br.readLine(); // cabeçalho
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty()) continue;
                String[] campos = linha.split(",", -1);
                try {
                    String cep = campos[0].trim();
                    String nome = campos[1].trim();
                    long qtd = Long.parseLong(campos[2].trim());
                    String tipo = campos[3].trim();
                    base.getLocalidades().cadastrarLocalidade(cep, nome, qtd, tipo);
                } catch (Exception e) {
                    // linha inválida, ignorar
                }
            }
        } catch (IOException e) {
            // arquivo ausente, ignorar
        }
    }

    private void carregarCandidatos(BaseDados base) {
        try (BufferedReader br = new BufferedReader(new FileReader("candidatos.csv"))) {
            String linha = br.readLine(); // cabeçalho
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (linha.isEmpty()) continue;
                String[] campos = linha.split(",", -1);
                try {
                    String tipo = campos[0].trim();
                    int numero = Integer.parseInt(campos[1].trim());
                    String nome = campos[2].trim();
                    String extra = campos[3].trim();
                    int codigoPartido = Integer.parseInt(campos[4].trim());
                    String cep = campos[5].trim();

                    Partido p = base.getPartidos().consultarPartido(codigoPartido);
                    Localidade l = base.getLocalidades().consultarLocalidade(cep);

                    if (tipo.equalsIgnoreCase("PRESIDENTE")) {
                        double patrimonio = Double.parseDouble(extra);
                        base.getCandidatos().cadastrarPresidente(numero, nome, patrimonio, p, l);
                    } else if (tipo.equalsIgnoreCase("GOVERNADOR")) {
                        base.getCandidatos().cadastrarGovernador(numero, nome, extra, p, l);
                    }
                    // candidatos do CSV entram como ELEGIVEL
                    base.getCandidatos().alterarSituacao(numero, SituacaoCandidato.ELEGIVEL);
                } catch (Exception e) {
                    // linha inválida, ignorar
                }
            }
        } catch (IOException e) {
            // arquivo ausente, ignorar
        }
    }

    private void carregarVotos(BaseDados base) {
        Queue<String[]> fila = new LinkedList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("votos.csv"))) {
            String linha = br.readLine(); // cabeçalho
            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (!linha.isEmpty()) {
                    fila.add(linha.split(",", -1));
                }
            }
        } catch (IOException e) {
            // arquivo ausente, ignorar
        }

        while (!fila.isEmpty()) {
            String[] campos = fila.poll();
            try {
                int id = Integer.parseInt(campos[0].trim());
                int hora = Integer.parseInt(campos[1].trim());
                int numeroCandidato = Integer.parseInt(campos[2].trim());
                String cep = campos[3].trim();

                Candidato c = base.getCandidatos().consultarCandidato(numeroCandidato);
                Localidade l = base.getLocalidades().consultarLocalidade(cep);
                base.getVotos().cadastrarVoto(id, hora, c, l);
            } catch (IllegalArgumentException e) {
                // voto inválido, ignorar
            }
        }
    }
}
