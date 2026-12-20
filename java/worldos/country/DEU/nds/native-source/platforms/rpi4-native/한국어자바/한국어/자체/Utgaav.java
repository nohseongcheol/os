// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 커널의 표준 Utgaav. UTF-16 서로게이트 쌍은 UART에서 UTF-8로 보낸다. */
public final class Utgaav {
    private Utgaav() {}
    public static void Schrieven(String Text) { System.out.print(Text); }
    public static void 줄쓰기(String Text) { System.out.println(Text); }
    public static void 수쓰기(int Nummer) { System.out.println(Nummer); }
}
