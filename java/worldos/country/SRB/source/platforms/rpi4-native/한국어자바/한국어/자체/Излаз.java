// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 커널의 표준 Излаз. UTF-16 서로게이트 쌍은 UART에서 UTF-8로 보낸다. */
public final class Излаз {
    private Излаз() {}
    public static void Пише(String Текст) { System.out.print(Текст); }
    public static void писати_редак(String Текст) { System.out.println(Текст); }
    public static void 수쓰기(int број) { System.out.println(број); }
}
