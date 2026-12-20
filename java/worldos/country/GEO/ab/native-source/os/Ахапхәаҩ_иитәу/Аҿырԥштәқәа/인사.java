// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 인사 {
    public static int 시작() {
        Ахапхәаҩ_иитәу.쓰기("Hello from a separate Java ELF!\n");
        Ахапхәаҩ_иитәу.쓰기(Ахапхәаҩ_иитәу.실행권한() == 3 ? "USER MODE ring 3\n" : "WRONG PRIVILEGE\n");
        for (int аиндекс = 0; аиндекс < Ахапхәаҩ_иитәу.인수개수(); аиндекс++) {
            Ахапхәаҩ_иитәу.쓰기("arg: "); Ахапхәаҩ_иитәу.쓰기(Ахапхәаҩ_иитәу.인수(аиндекс)); Ахапхәаҩ_иитәу.쓰기("\n");
        }
        return Ахапхәаҩ_иитәу.실행권한() == 3 ? 0 : 1;
    }
}
