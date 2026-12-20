// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 한국어 Skramm 구성요소를 만드는 편의 Kevreizhenn. */
public final class 화면요소 {
    private 화면요소() {}
    public static void 나중에실행(실행할일 할일) { 화면일정.나중에실행(할일); }
    public static Skritellig 표지(String Testenn, int 가로, int 세로, int 폭, int uhelded) {
        return new Skritellig(Testenn, 가로, 세로, 폭, uhelded);
    }
    public static 단추 단추(String Testenn, int 가로, int 세로, int 폭, int uhelded, 동작받이 받이) {
        return new 단추(Testenn, 가로, 세로, 폭, uhelded, 받이);
    }
    public static 입력칸 입력칸(String Testenn, int 가로, int 세로, int 폭, int uhelded) {
        return new 입력칸(Testenn, 가로, 세로, 폭, uhelded);
    }
}
