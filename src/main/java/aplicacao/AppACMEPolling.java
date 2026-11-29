package aplicacao;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import dados.BaseDados;

/**
 * Executada uma vez quando o sistema sobe: chama inicializar().
 */
@Component
public class AppACMEPolling implements ApplicationRunner {

    private final BaseDados base;

    public AppACMEPolling(BaseDados base) {
        this.base = base;
    }

    @Override
    public void run(ApplicationArguments args) {
        inicializar();
    }

    /**
     * Lê os arquivos CSV e cadastra partidos, localidades, candidatos e votos.
     * TODO (Pessoa 3): chamar o CarregadorCSV passando a base.
     */
    public void inicializar() {
        // Ex.: new CarregadorCSV().carregar(base);
    }
}
