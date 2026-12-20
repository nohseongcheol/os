// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;
/** Eigen JVM이 starten()에 제공하는 명령행 argumenten. les_WAARDE 이름은 제외한다. */
public final class Argumenten {
    private Argumenten() {}
    public static native int item_AANTAL();
    public static native String tekst(int rangindex) throws BuitenBereikUitzondering;
}
