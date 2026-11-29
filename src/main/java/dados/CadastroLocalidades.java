package dados;

import java.util.ArrayList;

public class CadastroLocalidades {

    private ArrayList<Localidade> localidades;

    public CadastroLocalidades() {
        localidades = new ArrayList<>();
    }

    public String cadastrarLocalidades(String cep, String nome, long qtdEleitores, String tipoTexto) {
        for (Localidade l : localidades) {
            if (cep.equals(l.getCep())) {
                return "2: ERRO - localidade repetida.";
            }
        }
        TipoLocalidade tipoLocal;

        try {
            tipoLocal = TipoLocalidade.valueOf(tipoTexto);
            
        } catch (IllegalArgumentException e) {
            return "2: ERRO - tipo de localidade incorreto.";
        }

        localidades.add(new Localidade(cep, nome, qtdEleitores, tipoLocal));
        return "2: " + cep + " - " + nome + " - " + qtdEleitores + " - " + tipoLocal;
    }

    public Localidade consultarLocalidade(String cep) {
        for (Localidade l : localidades) {
            if (cep.equals(l.getCep())) {
                return l;
            }
        }
        return null;
    }

    public ArrayList<Localidade> getLocalidades() {
        return localidades;
    }

    public int contarEleitos(Partido p, CadastroVotos cv) {
        int total = 0;
        for (Localidade l : localidades) {
            Candidato e = cv.eleito(l);
            if (e != null && e.getPartido() == p) {
                total++;
            }
        }
        return total;
    }
}
