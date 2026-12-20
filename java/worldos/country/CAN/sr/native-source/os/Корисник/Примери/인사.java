// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 인사 {
    public static int Покрени() {
        Корисник.Пише("Hello from a separate Java ELF!\n");
        Корисник.Пише(Корисник.실행권한() == 3 ? "USER MODE ring 3\n" : "WRONG PRIVILEGE\n");
        for (int 번호 = 0; 번호 < Корисник.인수개수(); 번호++) {
            Корисник.Пише("arg: "); Корисник.Пише(Корисник.Аргументи(번호)); Корисник.Пише("\n");
        }
        return Корисник.실행권한() == 3 ? 0 : 1;
    }
}
