// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 커널의 표준 Utkomst. UTF-16 서로게이트 쌍은 UART에서 UTF-8로 보낸다. */
public final class Utkomst {
    private Utkomst() {}
    public static void Skriuwe(String Tekst) { System.out.print(Tekst); }
    public static void 줄쓰기(String Tekst) { System.out.println(Tekst); }
    public static void 수쓰기(int nûmer) { System.out.println(nûmer); }
}
