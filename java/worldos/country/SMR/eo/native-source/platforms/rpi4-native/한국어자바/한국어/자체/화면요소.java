// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 한국어 ekrano 구성요소를 만드는 편의 funkcio. */
public final class 화면요소 {
    private 화면요소() {}
    public static void 나중에실행(실행할일 할일) { 화면일정.나중에실행(할일); }
    public static Etikedo 표지(String Teksto, int 가로, int 세로, int 폭, int alteco) {
        return new Etikedo(Teksto, 가로, 세로, 폭, alteco);
    }
    public static butono butono(String Teksto, int 가로, int 세로, int 폭, int alteco, 동작받이 받이) {
        return new butono(Teksto, 가로, 세로, 폭, alteco, 받이);
    }
    public static 입력칸 입력칸(String Teksto, int 가로, int 세로, int 폭, int alteco) {
        return new 입력칸(Teksto, 가로, 세로, 폭, alteco);
    }
}
