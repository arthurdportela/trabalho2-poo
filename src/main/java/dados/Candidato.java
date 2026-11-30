package dados;

import java.io.Serializable;

public class Candidato implements Serializable {

    private static final long serialVersionUID = 1L;

    private int numero;
    private String nome;
    private Partido partido;
    private Localidade localidade;
    private SituacaoCandidato situacao = SituacaoCandidato.PRE_CANDIDATO;

    public Candidato(int numero, String nome, Partido partido, Localidade localidade) {
        this.numero = numero;
        this.nome = nome;
        this.partido = partido;
        this.localidade = localidade;
    }

    public Candidato() {}

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Partido getPartido() { return partido; }
    public void setPartido(Partido partido) { this.partido = partido; }

    public Localidade getLocalidade() { return localidade; }
    public void setLocalidade(Localidade localidade) { this.localidade = localidade; }

    public SituacaoCandidato getSituacao() { return situacao; }

    public void alterarSituacao(SituacaoCandidato nova) {
        if (!situacao.podeTransitarPara(nova)) {
            throw new IllegalArgumentException(
                "Transição inválida: " + situacao + " -> " + nova);
        }
        this.situacao = nova;
    }

    public String getDescricao() {
        return numero + " - " + nome + " - " + situacao
                + " - " + partido.getNome() + " - " + localidade.getNome();
    }
}
