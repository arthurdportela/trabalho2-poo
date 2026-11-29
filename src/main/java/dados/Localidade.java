package dados;

import java.util.ArrayList;

public class Localidade {
    
    private String cep;
    private String nome;
    private long qtdEleitores;
    private TipoLocalidade tipoLocal;
    private ArrayList<Candidato> candidatos = new ArrayList<>();
    
    public Localidade(String cep, String nome, long qtdEleitores, TipoLocalidade tipoLocal) {
        this.cep = cep;
        this.nome = nome;
        this.qtdEleitores = qtdEleitores;
        this.tipoLocal = tipoLocal;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public long getQtdEleitores() {
        return qtdEleitores;
    }

    public void setQtdEleitores(long qtdEleitores) {
        this.qtdEleitores = qtdEleitores;
    }

    public TipoLocalidade getTipoLocal() {
        return tipoLocal;
    }

    public void setTipoLocal(TipoLocalidade tipoLocal) {
        this.tipoLocal = tipoLocal;
    }

    public void addCandidato(Candidato c) {
        candidatos.add(c);
    }

    public ArrayList<Candidato> getCandidatos() {
        return candidatos;
    }

    public int totalCandidatos() {
        return candidatos.size();
    }
        
}
