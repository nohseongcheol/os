// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 인사 {
    public static int 시작() {
        Wužywaŕ.쓰기("Hello from a separate Java ELF!\n");
        Wužywaŕ.쓰기(Wužywaŕ.실행권한() == 3 ? "USER MODE ring 3\n" : "WRONG PRIVILEGE\n");
        for (int 번호 = 0; 번호 < Wužywaŕ.인수개수(); 번호++) {
            Wužywaŕ.쓰기("arg: "); Wužywaŕ.쓰기(Wužywaŕ.인수(번호)); Wužywaŕ.쓰기("\n");
        }
        return Wužywaŕ.실행권한() == 3 ? 0 : 1;
    }
}
