package dados;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CadastroLocalidades implements Serializable {

    private static final long serialVersionUID = 1L;

    private ArrayList<Localidade> localidades = new ArrayList<>();

    public void cadastrarLocalidade(String cep, String nome, long qtdEleitores, String tipo) {
        if (consultarLocalidade(cep) != null) {
            throw new IllegalArgumentException("Localidade já cadastrada: " + cep);
        }
        TipoLocalidade tipoLocal;
        try {
            tipoLocal = TipoLocalidade.valueOf(tipo);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tipo de localidade inválido: " + tipo);
        }
        localidades.add(new Localidade(cep, nome, qtdEleitores, tipoLocal));
    }

    public Localidade consultarLocalidade(String cep) {
        for (Localidade l : localidades) {
            if (l.getCep().equals(cep)) return l;
        }
        return null;
    }

    public List<Localidade> listar() {
        List<Localidade> lista = new ArrayList<>(localidades);
        lista.sort(Comparator.comparing(Localidade::getCep));
        return lista;
    }
}
