package dados;

import java.util.ArrayList;

public class Partido {
    
    private int codigo;
    private String nome;
    private ArrayList<Candidato> candidatos = new ArrayList<>();
    
    public Partido(int codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void addCandidato(Candidato candidato) {
        candidatos.add(candidato);
    }

    public Candidato consultarCandidato(int numero) {
        for (Candidato c : candidatos) {
            if (c.getNumero() == numero) {
            return c;
            }
        }
        return null;
    }

    public int totalCandidatos() {
        return candidatos.size();
    }


    public ArrayList<Candidato> getCandidatos() {
        return candidatos;
    }
}
