package dados;

public enum SituacaoCandidato {

    PRE_CANDIDATO {
        @Override public boolean podeTransitarPara(SituacaoCandidato nova) {
            return nova == ELEGIVEL || nova == INELEGIVEL || nova == REMOVIDO;
        }
    },
    ELEGIVEL {
        @Override public boolean podeTransitarPara(SituacaoCandidato nova) {
            return nova == INELEGIVEL || nova == REMOVIDO || nova == ELEITO || nova == NAO_ELEITO;
        }
    },
    INELEGIVEL {
        @Override public boolean podeTransitarPara(SituacaoCandidato nova) {
            return nova == ELEGIVEL || nova == REMOVIDO;
        }
    },
    REMOVIDO {
        @Override public boolean podeTransitarPara(SituacaoCandidato nova) { return false; }
    },
    ELEITO {
        @Override public boolean podeTransitarPara(SituacaoCandidato nova) { return false; }
    },
    NAO_ELEITO {
        @Override public boolean podeTransitarPara(SituacaoCandidato nova) { return false; }
    };

    public abstract boolean podeTransitarPara(SituacaoCandidato nova);
}
