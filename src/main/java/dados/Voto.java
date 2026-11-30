package dados;

import java.io.Serializable;

public class Voto implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private int hora;
    private Candidato candidato;
    private Localidade localidade;

    public Voto(int id, int hora, Candidato candidato, Localidade localidade) {
        this.id = id;
        this.hora = hora;
        this.candidato = candidato;
        this.localidade = localidade;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getHora() { return hora; }
    public void setHora(int hora) { this.hora = hora; }

    public Candidato getCandidato() { return candidato; }
    public void setCandidato(Candidato candidato) { this.candidato = candidato; }

    public Localidade getLocalidade() { return localidade; }
    public void setLocalidade(Localidade localidade) { this.localidade = localidade; }

    public String getDescricao() {
        return id + " - " + hora + " - " + candidato.getNome() + " - " + localidade.getNome();
    }
}
