package dados;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CadastroCandidatos implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Candidato> candidatos = new ArrayList<>();

    public void cadastrarPresidente(int numero, String nome, double patrimonio, Partido p, Localidade l) {
        verificarNumeroUnico(numero);
        Presidente pres = new Presidente(numero, nome, p, l, patrimonio);
        candidatos.add(pres);
        p.addCandidato(pres);
        l.addCandidato(pres);
    }

    public void cadastrarGovernador(int numero, String nome, String escolaridade, Partido p, Localidade l) {
        verificarNumeroUnico(numero);
        Governador gov = new Governador(numero, nome, p, l, escolaridade);
        candidatos.add(gov);
        p.addCandidato(gov);
        l.addCandidato(gov);
    }

    public Candidato consultarCandidato(int numero) {
        for (Candidato c : candidatos) {
            if (c.getNumero() == numero) return c;
        }
        return null;
    }

    public List<Candidato> listar() {
        List<Candidato> lista = new ArrayList<>(candidatos);
        lista.sort(Comparator.comparingInt(Candidato::getNumero).reversed());
        return lista;
    }

    public void alterarSituacao(int numero, SituacaoCandidato nova) {
        Candidato c = consultarCandidato(numero);
        if (c == null) throw new IllegalArgumentException("Candidato não encontrado: " + numero);
        c.alterarSituacao(nova);
    }

    public void removerCandidato(int numero) {
        Candidato c = consultarCandidato(numero);
        if (c == null) throw new IllegalArgumentException("Candidato não encontrado: " + numero);
        c.alterarSituacao(SituacaoCandidato.REMOVIDO);
    }

    private void verificarNumeroUnico(int numero) {
        if (consultarCandidato(numero) != null) {
            throw new IllegalArgumentException("Candidato já cadastrado: " + numero);
        }
    }
}
