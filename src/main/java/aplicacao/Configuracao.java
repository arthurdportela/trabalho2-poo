package aplicacao;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import dados.BaseDados;

/**
 * Cria a única instância de BaseDados do sistema (singleton do Spring).
 * As telas e as demais classes recebem a base por construtor, sem static.
 */
@Configuration
public class Configuracao {

    @Bean
    public BaseDados baseDados() {
        return new BaseDados();
    }
}
