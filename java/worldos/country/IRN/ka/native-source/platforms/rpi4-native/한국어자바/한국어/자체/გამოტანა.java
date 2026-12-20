// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 커널의 표준 გამოტანა. UTF-16 서로게이트 쌍은 UART에서 UTF-8로 보낸다. */
public final class გამოტანა {
    private გამოტანა() {}
    public static void ჩაწერა(String ტექსტი) { System.out.print(ტექსტი); }
    public static void ჩაწერა_ხაზი(String ტექსტი) { System.out.println(ტექსტი); }
    public static void 수쓰기(int 수) { System.out.println(수); }
}
