package dados;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CadastroVotos implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Voto> votos = new ArrayList<>();

    public void cadastrarVoto(int id, int hora, Candidato c, Localidade l) {
        if (buscarVoto(id) != null) {
            throw new IllegalArgumentException("Voto já cadastrado: " + id);
        }
        if (hora < 8 || hora > 17) {
            throw new IllegalArgumentException("Hora fora do período de votação (8-17): " + hora);
        }
        if (c == null || c.getSituacao() != SituacaoCandidato.ELEGIVEL) {
            throw new IllegalArgumentException("Candidato inexistente ou não elegível.");
        }
        if (l == null) {
            throw new IllegalArgumentException("Localidade não encontrada.");
        }
        if (c.getLocalidade() != l) {
            throw new IllegalArgumentException("Candidato pertence a outra localidade.");
        }
        long votosLocalidade = 0;
        for (Voto v : votos) {
            if (v.getLocalidade() == l) votosLocalidade++;
        }
        if (votosLocalidade >= l.getQtdEleitores()) {
            throw new IllegalArgumentException("Localidade atingiu o limite de eleitores.");
        }
        votos.add(new Voto(id, hora, c, l));
    }

    public List<Voto> listar() {
        List<Voto> lista = new ArrayList<>(votos);
        lista.sort(Comparator.comparingInt(Voto::getId).reversed());
        return lista;
    }

    public int contarVotos(Candidato c) {
        int total = 0;
        for (Voto v : votos) {
            if (v.getCandidato() == c) total++;
        }
        return total;
    }

    public Candidato eleito(Localidade l) {
        for (Candidato c : l.getCandidatos()) {
            if (c.getSituacao() == SituacaoCandidato.ELEITO) return c;
        }
        return computarEleito(l);
    }

    public void encerrarApuracao(Localidade l) {
        Candidato vencedor = computarEleito(l);
        for (Candidato c : l.getCandidatos()) {
            if (c.getSituacao() != SituacaoCandidato.ELEGIVEL) continue;
            if (c == vencedor) {
                c.alterarSituacao(SituacaoCandidato.ELEITO);
            } else {
                c.alterarSituacao(SituacaoCandidato.NAO_ELEITO);
            }
        }
    }

    private Candidato computarEleito(Localidade l) {
        Candidato eleito = null;
        int maxVotos = 0;
        int ultimaDoEleito = Integer.MAX_VALUE;

        for (Candidato c : l.getCandidatos()) {
            if (c.getSituacao() != SituacaoCandidato.ELEGIVEL) continue;
            int votosC = contarVotos(c);
            if (votosC == 0) continue;
            int ultimaC = ultimaHora(c);
            if (votosC > maxVotos || (votosC == maxVotos && ultimaC < ultimaDoEleito)) {
                eleito = c;
                maxVotos = votosC;
                ultimaDoEleito = ultimaC;
            }
        }
        return eleito;
    }

    private Voto buscarVoto(int id) {
        for (Voto v : votos) {
            if (v.getId() == id) return v;
        }
        return null;
    }

    private int ultimaHora(Candidato c) {
        int ultima = -1;
        for (Voto v : votos) {
            if (v.getCandidato() == c && v.getHora() > ultima) ultima = v.getHora();
        }
        return ultima;
    }
}
