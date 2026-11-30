package dados;

import java.io.Serializable;

/**
 * Guarda os quatro catálogos do sistema. É o objeto salvo e carregado
 * nas opções 12 e 13. Não usa anotações do Spring.
 */
public class BaseDados implements Serializable {

    private static final long serialVersionUID = 1L;

    private CadastroPartidos partidos;
    private CadastroLocalidades localidades;
    private CadastroCandidatos candidatos;
    private CadastroVotos votos;

    public BaseDados() {
        partidos = new CadastroPartidos();
        localidades = new CadastroLocalidades();
        candidatos = new CadastroCandidatos();
        votos = new CadastroVotos();
        partidos.inicializarVotos(votos);
    }

    public CadastroPartidos getPartidos() { return partidos; }

    public CadastroLocalidades getLocalidades() { return localidades; }

    public CadastroCandidatos getCandidatos() { return candidatos; }

    public CadastroVotos getVotos() { return votos; }

    /**
     * Troca o conteúdo desta base pelo da outra (usado ao carregar arquivo,
     * já que o Spring mantém uma única instância de BaseDados).
     */
    public void substituirPor(BaseDados outra) {
        this.partidos = outra.partidos;
        this.localidades = outra.localidades;
        this.candidatos = outra.candidatos;
        this.votos = outra.votos;
        this.partidos.inicializarVotos(this.votos);
    }
}
