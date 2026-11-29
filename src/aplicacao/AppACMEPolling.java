package aplicacao;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Scanner;

import dados.CadastroLocalidades;
import dados.CadastroPartidos;
import dados.CadastroVotos;
import dados.Candidato;
import dados.Localidade;
import dados.Partido;

public class AppACMEPolling {

    private CadastroPartidos cp;
    private CadastroLocalidades cl;
    private CadastroVotos cv;

    private Scanner entrada = new Scanner(System.in);
    private final String nomeArquivoEntrada = "pollingin.txt";
    private final String nomeArquivoSaida = "pollingout.txt";

    public AppACMEPolling() {
        cp = new CadastroPartidos();
        cl = new CadastroLocalidades();
        cv = new CadastroVotos();

        redirecionaEntrada();
        redirecionaSaida();
    }

    private void imprimir(String texto) {
        System.out.print(texto + "\n");
    }

    private void redirecionaEntrada() {
        try {
            BufferedReader streamEntrada = new BufferedReader(new FileReader(nomeArquivoEntrada));
            entrada = new Scanner(streamEntrada);
        } catch (Exception e) {
            System.out.println(e);
        }
        Locale.setDefault(Locale.ENGLISH);
        entrada.useLocale(Locale.ENGLISH);
    }

    private void redirecionaSaida() {
        try {
            PrintStream streamSaida = new PrintStream(new File(nomeArquivoSaida), Charset.forName("UTF-8"));
            System.setOut(streamSaida);
        } catch (Exception e) {
            System.out.println(e);
        }
        Locale.setDefault(Locale.ENGLISH);
    }

    public void executar() {
        passo1(entrada);
        passo2(entrada);
        passo3(entrada);
        passo4(entrada);
        passo5(entrada);
        passo6(entrada);
        passo7(entrada);
        passo8(entrada);
        passo9();
        passo10();

        entrada.close();
    }

    private void passo1(Scanner in) {
        int codigo = in.nextInt();
        in.nextLine();
        while (codigo != -1) {
            String nome = in.nextLine();
            imprimir(cp.cadastrarPartidos(codigo, nome));
            codigo = in.nextInt();
            in.nextLine();
        }
    }

    private void passo2(Scanner in) {
        String cep = in.nextLine();
        while (!cep.equals("-1")) {
            String nome = in.nextLine();
            long qtdEleitores = in.nextLong();
            in.nextLine();
            String tipo = in.nextLine();
            imprimir(cl.cadastrarLocalidades(cep, nome, qtdEleitores, tipo));
            cep = in.nextLine();
        }
    }

    private void passo3(Scanner in) {
        int numero = in.nextInt();
        in.nextLine();
        while (numero != -1) {
            String nome = in.nextLine();
            int codPartido = in.nextInt();
            in.nextLine();
            String cep = in.nextLine();
            double patrimonio = in.nextDouble();
            in.nextLine();

            Localidade loc = cl.consultarLocalidade(cep);
            imprimir(cp.cadastrarPresidente(numero, nome, patrimonio, codPartido, loc));
            numero = in.nextInt();
            in.nextLine();
        }
    }

    private void passo4(Scanner in) {
        int numero = in.nextInt();
        in.nextLine();
        while (numero != -1) {
            String nome = in.nextLine();
            int codPartido = in.nextInt();
            in.nextLine();
            String cep = in.nextLine();
            String escolaridade = in.nextLine();

            Localidade loc = cl.consultarLocalidade(cep);
            imprimir(cp.cadastrarGovernador(numero, nome, escolaridade, codPartido, loc));
            numero = in.nextInt();
            in.nextLine();
        }
    }

    private void passo5(Scanner in) {
        int id = in.nextInt();
        in.nextLine();
        while (id != -1) {
            int hora = in.nextInt();
            in.nextLine();
            int numeroCandidato = in.nextInt();
            in.nextLine();
            String cep = in.nextLine();
            Candidato c = cp.buscarCandidato(numeroCandidato);
            Localidade loc = cl.consultarLocalidade(cep);
            imprimir(cv.cadastrarVoto(id, hora, c, loc));
            id = in.nextInt();
            in.nextLine();
        }
    }

    private void passo6(Scanner in) {
        int numero = in.nextInt();
        in.nextLine();
        Candidato c = cp.buscarCandidato(numero);
        if (c == null) {
            imprimir("6: ERRO - candidato inexistente.");
            return;
        }
        imprimir("6: " + numero + " - " + c.getDescricao());
    }

    private void passo7(Scanner in) {
        int codigo = in.nextInt();
        in.nextLine();
        Partido partido = cp.consultarPartido(codigo);
        if (partido == null) {
            imprimir("7: ERRO - partido inexistente.");
            return;
        }
        if (partido.totalCandidatos() == 0) {
            imprimir("7: nenhum candidato cadastrado.");
            return;
        }
        for (Candidato c : partido.getCandidatos()) {
            imprimir("7: " + c.getNumero() + " - " + c.getDescricao());
        }
    }

    private void passo8(Scanner in) {
        String cep = in.nextLine();
        Localidade loc = cl.consultarLocalidade(cep);
        if (loc == null) {
            imprimir("8: ERRO - localidade inexistente.");
            return;
        }
        if (loc.totalCandidatos() == 0) {
            imprimir("8: nenhum candidato cadastrado.");
            return;
        }
        Candidato eleito = cv.eleito(loc);
        if (eleito == null) {
            imprimir("8: nenhum candidato eleito.");
            return;
        }
        imprimir("8: " + eleito.getNumero() + " - " + eleito.getNome()
                + " - " + cv.contarVotos(eleito));
    }

    private void passo9() {
        if (cp.totalPartidos() == 0) {
            imprimir("9: ERRO - nenhum partido cadastrado.");
            return;
        }
        Partido p = cp.partidoMaisVotos(cv);
        if (p == null) {
            imprimir("9: nenhum partido com votos.");
            return;
        }
        imprimir("9: " + p.getCodigo() + " - " + p.getNome()
                + " - " + cv.contarVotosPartido(p));
    }

    private void passo10() {
        if (cp.totalPartidos() == 0) {
            imprimir("10: ERRO - nenhum partido cadastrado.");
            return;
        }
        Partido p = cp.partidoMaisEleitos(cl, cv);
        if (p == null) {
            imprimir("10: nenhum partido com eleitos.");
            return;
        }
        imprimir("10: " + p.getCodigo() + " - " + p.getNome()
                + " - " + cl.contarEleitos(p, cv));
    }
}
