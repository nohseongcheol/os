// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 인사 {
    public static int Executar_2() {
        Utilizaire.Escritura("Hello from a separate Java ELF!\n");
        Utilizaire.Escritura(Utilizaire.실행권한() == 3 ? "USER MODE ring 3\n" : "WRONG PRIVILEGE\n");
        for (int 번호 = 0; 번호 < Utilizaire.인수개수(); 번호++) {
            Utilizaire.Escritura("arg: "); Utilizaire.Escritura(Utilizaire.인수(번호)); Utilizaire.Escritura("\n");
        }
        return Utilizaire.실행권한() == 3 ? 0 : 1;
    }
}
