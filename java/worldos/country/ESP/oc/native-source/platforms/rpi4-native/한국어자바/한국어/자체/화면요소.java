// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 한국어 ecran 구성요소를 만드는 편의 Foncion. */
public final class 화면요소 {
    private 화면요소() {}
    public static void 나중에실행(실행할일 할일) { 화면일정.나중에실행(할일); }
    public static Etiqueta 표지(String Tèxte, int 가로, int 세로, int 폭, int auçada) {
        return new Etiqueta(Tèxte, 가로, 세로, 폭, auçada);
    }
    public static Boton Boton(String Tèxte, int 가로, int 세로, int 폭, int auçada, 동작받이 받이) {
        return new Boton(Tèxte, 가로, 세로, 폭, auçada, 받이);
    }
    public static 입력칸 입력칸(String Tèxte, int 가로, int 세로, int 폭, int auçada) {
        return new 입력칸(Tèxte, 가로, 세로, 폭, auçada);
    }
}
