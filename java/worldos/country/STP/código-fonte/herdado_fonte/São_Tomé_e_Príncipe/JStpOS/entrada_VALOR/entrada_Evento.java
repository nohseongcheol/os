// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package São_Tomé_e_Príncipe.JStpOS.entrada_VALOR;

public final class entrada_Evento {
    public enum Tipo_VALOR {
        Chave_inoperante,
        teclaLibertada,
        movimentoDoRato,
        botãoDoRatoPremido,
        botãoDoRatoLibertado
    }

    private final Tipo_VALOR tipo_de_evento;
    private final int primeiroValor;
    private final int SEGUNDO_VALOR;

    public entrada_Evento(Tipo_VALOR tipo_de_evento, int primeiroValor, int SEGUNDO_VALOR) {
        this.tipo_de_evento = tipo_de_evento;
        this.primeiroValor = primeiroValor;
        this.SEGUNDO_VALOR = SEGUNDO_VALOR;
    }

    public Tipo_VALOR tipo_de_evento() {
        return tipo_de_evento;
    }

    public int primeiroValor() {
        return primeiroValor;
    }

    public int SEGUNDO_VALOR() {
        return SEGUNDO_VALOR;
    }
}

