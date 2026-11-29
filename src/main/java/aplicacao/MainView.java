package aplicacao;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

import dados.BaseDados;

/**
 * Tela principal (provisória). O menu com as 14 opções será feito aqui.
 */
@Route("")
public class MainView extends VerticalLayout {

    public MainView(BaseDados base) {
        add(new H1("ACMEPolling"));
        add(new Paragraph("Sistema no ar. BaseDados injetada: " + (base != null)));
    }
}
