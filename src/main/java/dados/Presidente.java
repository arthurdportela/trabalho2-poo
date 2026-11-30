package dados;

public class Presidente extends Candidato {

    private static final long serialVersionUID = 1L;

    private double patrimonio;

    public Presidente(int numero, String nome, Partido partido, Localidade localidade, double patrimonio) {
        super(numero, nome, partido, localidade);
        this.patrimonio = patrimonio;
    }

    public double getPatrimonio() { return patrimonio; }
    public void setPatrimonio(double patrimonio) { this.patrimonio = patrimonio; }

    @Override
    public String getDescricao() {
        return getNumero() + " - " + getNome() + " - " + getSituacao()
                + " - " + getPartido().getNome() + " - " + getLocalidade().getNome()
                + " - " + patrimonio;
    }
}
