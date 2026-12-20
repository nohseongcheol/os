// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 인사 {
    public static int 시작() {
        Wužiwar.Pisać("Hello from a separate Java ELF!\n");
        Wužiwar.Pisać(Wužiwar.실행권한() == 3 ? "USER MODE ring 3\n" : "WRONG PRIVILEGE\n");
        for (int 번호 = 0; 번호 < Wužiwar.인수개수(); 번호++) {
            Wužiwar.Pisać("arg: "); Wužiwar.Pisać(Wužiwar.인수(번호)); Wužiwar.Pisać("\n");
        }
        return Wužiwar.실행권한() == 3 ? 0 : 1;
    }
}
