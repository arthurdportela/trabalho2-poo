package dados;

import java.util.ArrayList;

public class CadastroPartidos {
    
    private ArrayList<Partido> partidos;

    public CadastroPartidos() {
        partidos = new ArrayList<>();
    }


    public String cadastrarPartidos(int codigo, String nome) {
        for (Partido p : partidos) {
            if (codigo == p.getCodigo()) {
                return "1: ERRO - partido repetido.";
            }
        }
        
        partidos.add(new Partido(codigo, nome));
        return "1: " + codigo + " - " + nome;
    }


    public Partido consultarPartido(int codigo) {
        for (Partido p : partidos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        return null;
    }



    public String cadastrarPresidente(int numero, String nome, double patrimonio, int codigoPartido, Localidade localidade) {
        for (Partido p : partidos) {
            if (p.consultarCandidato(numero) != null) {
                return "3: ERRO - candidato repetido.";
            }
        }

        Partido partido = consultarPartido(codigoPartido);
        if (partido == null) {
            return "3: ERRO - partido incorreto.";
        }

        if (localidade == null) {
            return "3: ERRO - localidade incorreta.";
        }

        Presidente pres = new Presidente(numero, nome, partido, localidade, patrimonio);
        partido.addCandidato(pres);
        localidade.addCandidato(pres);
        return "3: " + numero + " - " + nome + " - " + partido.getNome() + " - " + patrimonio;
    }



    public String cadastrarGovernador(int numero, String nome, String escolaridade, int codigoPartido, Localidade localidade) {
        for (Partido p : partidos) {
            if (p.consultarCandidato(numero) != null) {
                return "4: ERRO - candidato repetido.";
            }
        }

        Partido partido = consultarPartido(codigoPartido);
        if (partido == null) {
            return "4: ERRO - partido incorreto.";
        }

        if (localidade == null) {
            return "4: ERRO - localidade incorreta.";
        }

        Governador gov = new Governador(numero, nome, partido, localidade, escolaridade);
        partido.addCandidato(gov);
        localidade.addCandidato(gov);
        return "4: " + numero + " - " + nome + " - " + partido.getNome() + " - " + escolaridade + " - " + localidade.getNome();
    }


    public Candidato buscarCandidato(int numero) {
        for (Partido p : partidos) {
            Candidato c = p.consultarCandidato(numero);
            if (c != null) {
                return c;
            }
        }
        return null;
    }

    public int totalPartidos() {
        return partidos.size();
    }

    
    public Partido partidoMaisVotos(CadastroVotos cv) {
        Partido melhor = null;
        int maxVotos = 0;
        for (Partido p : partidos) {
            int votosP = cv.contarVotosPartido(p);
            if (votosP > maxVotos || (votosP > 0 && votosP == maxVotos && p.getCodigo() > melhor.getCodigo())) {
                melhor = p;
                maxVotos = votosP;
            }
        }
        return melhor;
    }


    public Partido partidoMaisEleitos(CadastroLocalidades cl, CadastroVotos cv) {
        Partido melhor = null;
        int maxEleitos = 0;
        for (Partido p : partidos) {
            int eleitosP = cl.contarEleitos(p, cv);
            if (eleitosP > maxEleitos || (eleitosP > 0 && eleitosP == maxEleitos && p.getCodigo() > melhor.getCodigo())) {
                melhor = p;
                maxEleitos = eleitosP;
            }
        }
        return melhor;
    }

}
