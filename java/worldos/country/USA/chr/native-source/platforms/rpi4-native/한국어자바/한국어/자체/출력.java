// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 커널의 표준 출력. UTF-16 서로게이트 쌍은 UART에서 UTF-8로 보낸다. */
public final class 출력 {
    private 출력() {}
    public static void ᎪᏪᎶᏗ(String ᎠᎪᎵᏰᏗ) { System.out.print(ᎠᎪᎵᏰᏗ); }
    public static void ᎪᏪᎶᏗ_ᏚᏓᏅᏅᎢ(String ᎠᎪᎵᏰᏗ) { System.out.println(ᎠᎪᎵᏰᏗ); }
    public static void 수쓰기(int ᏎᏍᏗ) { System.out.println(ᏎᏍᏗ); }
}
