// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class hulpmiddel_invoer {
    public static int starten() {
        return gebruikersruimte.hulpmiddel_nummer() == 0 ? JavaCompiler.starten() : JavaMachine.starten();
    }
}
