// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Português.nativo;
/** Português tela 구성요소를 만드는 편의 FUNÇÃO_VALOR. */
public final class elemento_de_ecrã {
    private elemento_de_ecrã() {}
    public static void invocarMaisTarde(TarefaExecutável Tarefa_Ação) { Evento_Fila.invocarMaisTarde(Tarefa_Ação); }
    public static Etiqueta tag_VALOR(String texto, int posiçãoHorizontal, int Vertical_cargo, int extensãoEmLargura, int altura_VALOR) {
        return new Etiqueta(texto, posiçãoHorizontal, Vertical_cargo, extensãoEmLargura, altura_VALOR);
    }
    public static botão botão(String texto, int posiçãoHorizontal, int Vertical_cargo, int extensãoEmLargura, int altura_VALOR, ReceptorDeAções valorRecebido) {
        return new botão(texto, posiçãoHorizontal, Vertical_cargo, extensãoEmLargura, altura_VALOR, valorRecebido);
    }
    public static campo_de_texto campo_de_texto(String texto, int posiçãoHorizontal, int Vertical_cargo, int extensãoEmLargura, int altura_VALOR) {
        return new campo_de_texto(texto, posiçãoHorizontal, Vertical_cargo, extensãoEmLargura, altura_VALOR);
    }
}
