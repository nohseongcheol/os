// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 커널의 표준 Afvoer. UTF-16 서로게이트 쌍은 UART에서 UTF-8로 보낸다. */
public final class Afvoer {
    private Afvoer() {}
    public static void Skryf(String Teks) { System.out.print(Teks); }
    public static void skryf_lyn(String Teks) { System.out.println(Teks); }
    public static void 수쓰기(int aantal) { System.out.println(aantal); }
}
