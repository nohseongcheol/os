// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 커널의 표준 دەرخستە. UTF-16 서로게이트 쌍은 UART에서 UTF-8로 보낸다. */
public final class دەرخستە {
    private دەرخستە() {}
    public static void ڕایت_کردن(String دەق) { System.out.print(دەق); }
    public static void ڕایت_کردن_دێڕ(String دەق) { System.out.println(دەق); }
    public static void 수쓰기(int زمارە) { System.out.println(زمارە); }
}
