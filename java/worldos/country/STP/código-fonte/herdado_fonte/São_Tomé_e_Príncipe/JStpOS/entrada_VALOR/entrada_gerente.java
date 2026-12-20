// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package São_Tomé_e_Príncipe.JStpOS.entrada_VALOR;

import java.util.ArrayDeque;
import java.util.Queue;

/** 인터럽트와 관리 valor_do_código 사이에서 entrada_VALOR 사건을 안전하게 넘긴다. */
public final class entrada_gerente {
    private final Queue<entrada_Evento> Eventos_Lista = new ArrayDeque<entrada_Evento>();
    private final int númeroMáximoDeEventos;
    private int eventosDescartados;

    public entrada_gerente(int númeroMáximoDeEventos) {
        if (númeroMáximoDeEventos <= 0) {
            throw new IllegalArgumentException("Evento 수가 올바르지 않습니다.");
        }
        this.númeroMáximoDeEventos = númeroMáximoDeEventos;
    }

    public synchronized void Chave_inoperante(int Chave_dados) {
        inserirValor(new entrada_Evento(entrada_Evento.Tipo_VALOR.Chave_inoperante, Chave_dados & 0xff, 0));
    }

    public synchronized void teclaLibertada(int Chave_dados) {
        inserirValor(new entrada_Evento(entrada_Evento.Tipo_VALOR.teclaLibertada, Chave_dados & 0xff, 0));
    }

    public synchronized void movimentoDoRato(int posiçãoHorizontal, int Vertical_cargo) {
        inserirValor(new entrada_Evento(entrada_Evento.Tipo_VALOR.movimentoDoRato, posiçãoHorizontal, Vertical_cargo));
    }

    public synchronized entrada_Evento Avançar_Evento() {
        return Eventos_Lista.poll();
    }

    public synchronized int eventosDescartados() {
        return eventosDescartados;
    }

    private void inserirValor(entrada_Evento Evento) {
        if (Eventos_Lista.size() == númeroMáximoDeEventos) {
            Eventos_Lista.poll();
            eventosDescartados++;
        }
        Eventos_Lista.offer(Evento);
    }
}

