package dados;

import java.util.ArrayList;

public class CadastroVotos {

    private ArrayList<Voto> votos;

    public CadastroVotos() {
        votos = new ArrayList<>();
    }

    public String cadastrarVoto(int id, int hora, Candidato c, Localidade loc) {
        if (buscarVoto(id) != null) {
            return "5: ERRO - id repetido.";
        }
        if (hora < 8 || hora > 17) {
            return "5: ERRO - hora incorreta.";
        }
        if (c == null) {
            return "5: ERRO - candidato incorreto.";
        }
        if (loc == null) {
            return "5: ERRO - localidade incorreta.";
        }
        if (c.getLocalidade() != loc) {
            return "5: ERRO - localidade do candidato incorreta.";
        }

        votos.add(new Voto(id, hora, c, loc));
        return "5: " + id + " - " + hora + " - " + c.getNome() + " - " + loc.getNome();

    }

    public Voto buscarVoto(int id) {
        for (Voto v : votos) {
            if (v.getId() == id) {
                return v;
            }
        }
        return null;
    }

    public int contarVotos(Candidato c) {
        int total = 0;
        for (Voto v : votos) {
            if (v.getCandidato() == c) {
                total++;
            }
        }
        return total;
    }

    public int ultimaHora(Candidato c) {
        int ultima = -1;
        for (Voto v : votos) {
            if (v.getCandidato() == c && v.getHora() > ultima) {
                ultima = v.getHora();
            }
        }
        return ultima;
    }

    public Candidato eleito(Localidade loc) {
        Candidato eleito = null;
        int maxVotos = 0;
        int ultimaDoEleito = 0;

        for (Candidato c : loc.getCandidatos()) {
            int votosC = contarVotos(c);
            if (votosC == 0) {
                continue;
            }
            int ultimaC = ultimaHora(c);
            if (votosC > maxVotos || (votosC == maxVotos && ultimaC < ultimaDoEleito)) {
                eleito = c;
                maxVotos = votosC;
                ultimaDoEleito = ultimaC;
            }
        }
        return eleito;
    }


    public int contarVotosPartido(Partido p) {
        int total = 0;
        for (Voto v : votos) {
            if (v.getCandidato().getPartido() == p) {
                total++;
            }
        }
        return total;
    }

}
