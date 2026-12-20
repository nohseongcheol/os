// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 인사 {
    public static int Executar_2() {
        Usuariu.Escritura("Hello from a separate Java ELF!\n");
        Usuariu.Escritura(Usuariu.실행권한() == 3 ? "USER MODE ring 3\n" : "WRONG PRIVILEGE\n");
        for (int 번호 = 0; 번호 < Usuariu.인수개수(); 번호++) {
            Usuariu.Escritura("arg: "); Usuariu.Escritura(Usuariu.Argumentu(번호)); Usuariu.Escritura("\n");
        }
        return Usuariu.실행권한() == 3 ? 0 : 1;
    }
}
