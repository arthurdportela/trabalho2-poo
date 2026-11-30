package dados;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CadastroPartidos implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Partido> partidos = new ArrayList<>();
    private CadastroVotos votos;

    void inicializarVotos(CadastroVotos votos) {
        this.votos = votos;
    }

    public void cadastrarPartido(int codigo, String nome) {
        if (consultarPartido(codigo) != null) {
            throw new IllegalArgumentException("Partido já cadastrado: " + codigo);
        }
        partidos.add(new Partido(codigo, nome));
    }

    public Partido consultarPartido(int codigo) {
        for (Partido p : partidos) {
            if (p.getCodigo() == codigo) return p;
        }
        return null;
    }

    public List<Partido> listar() {
        List<Partido> lista = new ArrayList<>(partidos);
        lista.sort(Comparator.comparingInt(Partido::getCodigo));
        return lista;
    }

    public int contarVotosValidos(Partido p) {
        if (votos == null) return 0;
        int total = 0;
        for (Candidato c : p.getCandidatos()) {
            total += votos.contarVotos(c);
        }
        return total;
    }

    public Partido partidoMaisVotos() {
        Partido melhor = null;
        int max = 0;
        for (Partido p : partidos) {
            int v = contarVotosValidos(p);
            if (v > max) {
                melhor = p;
                max = v;
            }
        }
        return melhor;
    }
}
