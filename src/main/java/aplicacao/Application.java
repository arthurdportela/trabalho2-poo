package aplicacao;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.theme.lumo.Lumo;

/**
 * Configuração da aplicação Spring Boot + Vaadin.
 * Os componentes Spring e as telas (@Route) ficam neste pacote (aplicacao).
 * O pacote dados não depende do Spring.
 */
@SpringBootApplication
@StyleSheet(Lumo.STYLESHEET)
@StyleSheet("styles.css")
public class Application implements AppShellConfigurator {
}
