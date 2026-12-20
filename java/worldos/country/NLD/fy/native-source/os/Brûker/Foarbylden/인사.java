// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 인사 {
    public static int Start() {
        Brûker.Skriuwe("Hello from a separate Java ELF!\n");
        Brûker.Skriuwe(Brûker.실행권한() == 3 ? "USER MODE ring 3\n" : "WRONG PRIVILEGE\n");
        for (int 번호 = 0; 번호 < Brûker.인수개수(); 번호++) {
            Brûker.Skriuwe("arg: "); Brûker.Skriuwe(Brûker.Arguminten(번호)); Brûker.Skriuwe("\n");
        }
        return Brûker.실행권한() == 3 ? 0 : 1;
    }
}
