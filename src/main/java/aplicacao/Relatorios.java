package aplicacao;

import dados.*;

import java.util.List;

public class Relatorios {

    public String relatorioPartidos(BaseDados base) {
        List<Partido> lista = base.getPartidos().listar();
        if (lista.isEmpty()) {
            throw new IllegalArgumentException("Nenhum partido cadastrado.");
        }
        StringBuilder sb = new StringBuilder("=== Partidos ===\n");
        for (Partido p : lista) {
            int votos = base.getPartidos().contarVotosValidos(p);
            sb.append(p.getDescricao()).append(" | votos válidos: ").append(votos).append("\n");
        }
        Partido maisVotos = base.getPartidos().partidoMaisVotos();
        if (maisVotos != null) {
            sb.append("Partido com mais votos: ").append(maisVotos.getDescricao()).append("\n");
        }
        return sb.toString();
    }

    public String relatorioLocalidades(BaseDados base) {
        List<Localidade> lista = base.getLocalidades().listar();
        if (lista.isEmpty()) {
            throw new IllegalArgumentException("Nenhuma localidade cadastrada.");
        }
        StringBuilder sb = new StringBuilder("=== Localidades ===\n");
        for (Localidade l : lista) {
            sb.append(l.getDescricao()).append("\n");
            Candidato eleito = base.getVotos().eleito(l);
            sb.append("  Eleito: ").append(eleito != null ? eleito.getDescricao() : "Sem eleito").append("\n");
        }
        return sb.toString();
    }

    public String relatorioCandidatos(BaseDados base) {
        List<Candidato> lista = base.getCandidatos().listar();
        if (lista.isEmpty()) {
            throw new IllegalArgumentException("Nenhum candidato cadastrado.");
        }
        StringBuilder sb = new StringBuilder("=== Candidatos ===\n");
        for (Candidato c : lista) {
            int votos = base.getVotos().contarVotos(c);
            sb.append(c.getDescricao()).append(" | votos: ").append(votos).append("\n");
        }
        return sb.toString();
    }
}
