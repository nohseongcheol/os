// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 인사 {
    public static int Ruli() {
        Uzanto.Skribo("Hello from a separate Java ELF!\n");
        Uzanto.Skribo(Uzanto.실행권한() == 3 ? "USER MODE ring 3\n" : "WRONG PRIVILEGE\n");
        for (int indekso = 0; indekso < Uzanto.인수개수(); indekso++) {
            Uzanto.Skribo("arg: "); Uzanto.Skribo(Uzanto.Argumentoj(indekso)); Uzanto.Skribo("\n");
        }
        return Uzanto.실행권한() == 3 ? 0 : 1;
    }
}
