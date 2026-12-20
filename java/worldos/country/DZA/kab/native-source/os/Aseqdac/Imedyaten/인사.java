// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 인사 {
    public static int 시작() {
        Aseqdac.쓰기("Hello from a separate Java ELF!\n");
        Aseqdac.쓰기(Aseqdac.실행권한() == 3 ? "USER MODE ring 3\n" : "WRONG PRIVILEGE\n");
        for (int 번호 = 0; 번호 < Aseqdac.인수개수(); 번호++) {
            Aseqdac.쓰기("arg: "); Aseqdac.쓰기(Aseqdac.Ifukal(번호)); Aseqdac.쓰기("\n");
        }
        return Aseqdac.실행권한() == 3 ? 0 : 1;
    }
}
