// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class strumento_voce {
    public static int avvia() {
        return spazio_utente.strumento_numero() == 0 ? CompilatoreJava.avvia() : MacchinaVirtualeJava.avvia();
    }
}
