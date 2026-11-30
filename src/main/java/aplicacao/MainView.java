package aplicacao;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.confirmdialog.ConfirmDialog;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;

import dados.BaseDados;
import dados.Candidato;
import dados.Localidade;
import dados.Partido;
import dados.SituacaoCandidato;

/**
 * Tela principal: menu com as 14 opções do enunciado.
 * Usa somente os métodos do contrato combinado no grupo.
 * Erros de validação chegam como IllegalArgumentException e viram Notification.
 */
@Route("")
public class MainView extends HorizontalLayout {

    private final BaseDados base;
    private final VerticalLayout conteudo = new VerticalLayout();

    public MainView(BaseDados base) {
        this.base = base;

        Map<String, Supplier<Component>> opcoes = new LinkedHashMap<>();
        opcoes.put("1. Cadastrar partido", this::telaPartido);
        opcoes.put("2. Cadastrar localidade", this::telaLocalidade);
        opcoes.put("3. Cadastrar candidato", this::telaCandidato);
        opcoes.put("4. Cadastrar voto", this::telaVoto);
        opcoes.put("5. Relatório de partidos", () -> telaRelatorio("Relatório de partidos",
                () -> new Relatorios().relatorioPartidos(base)));
        opcoes.put("6. Relatório de localidades", () -> telaRelatorio("Relatório de localidades",
                () -> new Relatorios().relatorioLocalidades(base)));
        opcoes.put("7. Relatório de candidatos", () -> telaRelatorio("Relatório de candidatos",
                () -> new Relatorios().relatorioCandidatos(base)));
        opcoes.put("8. Eleito de uma localidade", this::telaEleito);
        opcoes.put("9. Partido com mais votos", () -> telaRelatorio("Partido com mais votos válidos",
                this::textoPartidoMaisVotos));
        opcoes.put("10. Alterar candidato", this::telaAlterar);
        opcoes.put("11. Remover candidato", this::telaRemover);
        opcoes.put("12. Salvar dados", this::telaSalvar);
        opcoes.put("13. Carregar dados", this::telaCarregar);
        opcoes.put("14. Finalizar sistema", this::telaFinalizar);

        VerticalLayout menu = new VerticalLayout();
        menu.setWidth("280px");
        opcoes.forEach((nome, tela) -> {
            Button botao = new Button(nome, e -> mostrar(tela.get()));
            botao.setWidthFull();
            menu.add(botao);
        });

        conteudo.setWidthFull();
        add(menu, conteudo);
        setSizeFull();
        mostrar(new H2("ACMEPolling: escolha uma opção no menu"));
    }

    // ---------- utilitários ----------

    private void mostrar(Component tela) {
        conteudo.removeAll();
        conteudo.add(tela);
    }

    private VerticalLayout tela(String titulo, Component... itens) {
        VerticalLayout layout = new VerticalLayout(new H2(titulo));
        layout.add(itens);
        return layout;
    }

    private void aviso(String mensagem) {
        Notification.show(mensagem, 4000, Notification.Position.MIDDLE);
    }

    /** Executa a ação e transforma qualquer erro em mensagem na tela (sem erro da JVM). */
    private void executar(Runnable acao) {
        try {
            acao.run();
        } catch (IllegalArgumentException e) {
            aviso(e.getMessage());
        } catch (Exception e) {
            aviso("Erro inesperado: " + e.getMessage());
        }
    }

    private <T> T req(T valor) {
        if (valor == null) {
            throw new IllegalArgumentException("Preencha todos os campos.");
        }
        return valor;
    }

    private ComboBox<Partido> comboPartidos() {
        ComboBox<Partido> combo = new ComboBox<>("Partido");
        combo.setItems(base.getPartidos().listar());
        combo.setItemLabelGenerator(p -> p.getCodigo() + " - " + p.getNome());
        return combo;
    }

    private ComboBox<Localidade> comboLocalidades() {
        ComboBox<Localidade> combo = new ComboBox<>("Localidade");
        combo.setItems(base.getLocalidades().listar());
        combo.setItemLabelGenerator(l -> l.getCep() + " - " + l.getNome());
        return combo;
    }

    private ComboBox<Candidato> comboCandidatos() {
        ComboBox<Candidato> combo = new ComboBox<>("Candidato");
        combo.setItems(base.getCandidatos().listar());
        combo.setItemLabelGenerator(c -> c.getNumero() + " - " + c.getNome());
        return combo;
    }

    private Component telaRelatorio(String titulo, Supplier<String> texto) {
        TextArea area = new TextArea();
        area.setReadOnly(true);
        area.setWidthFull();
        area.setMinHeight("400px");
        executar(() -> area.setValue(texto.get()));
        return tela(titulo, area);
    }

    // ---------- opções 1 a 4: cadastros ----------

    private Component telaPartido() {
        IntegerField codigo = new IntegerField("Código");
        TextField nome = new TextField("Nome");
        Button ok = new Button("Cadastrar", e -> executar(() -> {
            base.getPartidos().cadastrarPartido(req(codigo.getValue()), req(nome.getValue()));
            aviso("Partido cadastrado.");
            codigo.clear();
            nome.clear();
        }));
        return tela("Cadastrar partido", codigo, nome, ok);
    }

    private Component telaLocalidade() {
        TextField cep = new TextField("CEP");
        TextField nome = new TextField("Nome");
        NumberField qtd = new NumberField("Quantidade de eleitores");
        Select<String> tipo = new Select<>();
        tipo.setLabel("Tipo");
        tipo.setItems("NACIONAL", "ESTADUAL", "MUNICIPAL");
        Button ok = new Button("Cadastrar", e -> executar(() -> {
            base.getLocalidades().cadastrarLocalidade(req(cep.getValue()), req(nome.getValue()),
                    req(qtd.getValue()).longValue(), req(tipo.getValue()));
            aviso("Localidade cadastrada.");
            cep.clear();
            nome.clear();
            qtd.clear();
        }));
        return tela("Cadastrar localidade", cep, nome, qtd, tipo, ok);
    }

    private Component telaCandidato() {
        Select<String> tipo = new Select<>();
        tipo.setLabel("Tipo");
        tipo.setItems("Presidente", "Governador");
        tipo.setValue("Presidente");
        IntegerField numero = new IntegerField("Número");
        TextField nome = new TextField("Nome");
        ComboBox<Partido> partido = comboPartidos();
        ComboBox<Localidade> localidade = comboLocalidades();
        NumberField patrimonio = new NumberField("Patrimônio");
        TextField escolaridade = new TextField("Escolaridade");
        escolaridade.setVisible(false);
        tipo.addValueChangeListener(e -> {
            boolean presidente = "Presidente".equals(e.getValue());
            patrimonio.setVisible(presidente);
            escolaridade.setVisible(!presidente);
        });
        Button ok = new Button("Cadastrar", e -> executar(() -> {
            if ("Presidente".equals(tipo.getValue())) {
                base.getCandidatos().cadastrarPresidente(req(numero.getValue()), req(nome.getValue()),
                        req(patrimonio.getValue()), req(partido.getValue()), req(localidade.getValue()));
            } else {
                base.getCandidatos().cadastrarGovernador(req(numero.getValue()), req(nome.getValue()),
                        req(escolaridade.getValue()), req(partido.getValue()), req(localidade.getValue()));
            }
            aviso("Candidato cadastrado.");
            numero.clear();
            nome.clear();
        }));
        return tela("Cadastrar candidato", tipo, numero, nome, partido, localidade,
                patrimonio, escolaridade, ok);
    }

    private Component telaVoto() {
        IntegerField id = new IntegerField("Id");
        IntegerField hora = new IntegerField("Hora");
        ComboBox<Candidato> candidato = comboCandidatos();
        ComboBox<Localidade> localidade = comboLocalidades();
        Button ok = new Button("Cadastrar", e -> executar(() -> {
            base.getVotos().cadastrarVoto(req(id.getValue()), req(hora.getValue()),
                    req(candidato.getValue()), req(localidade.getValue()));
            aviso("Voto cadastrado.");
            id.clear();
            hora.clear();
        }));
        return tela("Cadastrar voto", id, hora, candidato, localidade, ok);
    }

    // ---------- opções 8 e 9: apuração ----------

    private Component telaEleito() {
        ComboBox<Localidade> localidade = comboLocalidades();
        TextArea resultado = new TextArea("Eleito");
        resultado.setReadOnly(true);
        resultado.setWidthFull();
        Button ok = new Button("Mostrar eleito", e -> executar(() -> {
            resultado.clear();
            Candidato eleito = base.getVotos().eleito(req(localidade.getValue()));
            if (eleito == null) {
                throw new IllegalArgumentException("Não há eleito nesta localidade.");
            }
            resultado.setValue(eleito.getDescricao());
        }));
        return tela("Eleito de uma localidade", localidade, ok, resultado);
    }

    private String textoPartidoMaisVotos() {
        Partido partido = base.getPartidos().partidoMaisVotos();
        if (partido == null) {
            throw new IllegalArgumentException("Não existe partido com votos cadastrado.");
        }
        StringBuilder texto = new StringBuilder(partido.getDescricao());
        for (Candidato c : partido.getCandidatos()) {
            int votos = base.getVotos().contarVotos(c);
            if (votos > 0) {
                texto.append("\n").append(c.getDescricao()).append(" - ").append(votos).append(" votos");
            }
        }
        return texto.toString();
    }

    // ---------- opções 10 e 11: alterar e remover candidato ----------

    private Component telaAlterar() {
        ComboBox<Candidato> candidato = comboCandidatos();
        Select<SituacaoCandidato> situacao = new Select<>();
        situacao.setLabel("Nova situação");
        situacao.setItems(SituacaoCandidato.values());
        Button ok = new Button("Alterar", e -> executar(() -> {
            base.getCandidatos().alterarSituacao(req(candidato.getValue()).getNumero(), req(situacao.getValue()));
            aviso("Situação alterada.");
        }));
        return tela("Alterar candidato", candidato, situacao, ok);
    }

    private Component telaRemover() {
        ComboBox<Candidato> candidato = comboCandidatos();
        Button ok = new Button("Remover", e -> executar(() -> {
            Candidato escolhido = req(candidato.getValue());
            ConfirmDialog dialogo = new ConfirmDialog();
            dialogo.setHeader("Remover candidato");
            dialogo.setText("Confirma a remoção de " + escolhido.getNome() + "?");
            dialogo.setCancelable(true);
            dialogo.setConfirmText("Remover");
            dialogo.addConfirmListener(ev -> executar(() -> {
                base.getCandidatos().removerCandidato(escolhido.getNumero());
                aviso("Candidato removido.");
                candidato.setItems(base.getCandidatos().listar());
                candidato.clear();
            }));
            dialogo.open();
        }));
        return tela("Remover candidato", candidato, ok);
    }

    // ---------- opções 12 a 14: arquivos e saída ----------

    private Component telaSalvar() {
        TextField nome = new TextField("Nome do arquivo (sem extensão)");
        Button ok = new Button("Salvar", e -> executar(() -> {
            new Persistencia().salvar(req(nome.getValue()), base);
            aviso("Dados salvos.");
        }));
        return tela("Salvar dados", nome, ok);
    }

    private Component telaCarregar() {
        TextField nome = new TextField("Nome do arquivo (sem extensão)");
        Button ok = new Button("Carregar", e -> executar(() -> {
            base.substituirPor(new Persistencia().carregar(req(nome.getValue())));
            aviso("Dados carregados.");
        }));
        return tela("Carregar dados", nome, ok);
    }

    private Component telaFinalizar() {
        Button ok = new Button("Finalizar sistema", e -> {
            aviso("Sistema finalizado.");
            System.exit(0);
        });
        return tela("Finalizar sistema", ok);
    }
}
