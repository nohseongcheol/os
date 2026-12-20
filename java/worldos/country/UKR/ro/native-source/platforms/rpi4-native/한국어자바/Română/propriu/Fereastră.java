// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Română.propriu;
/** propriu JVM과 커널의 Fereastră 관리 기능에 직접 연결되는 Fereastră. */
public final class Fereastră extends 화면구성요소 {
    public Fereastră(String fereastră_Titlu, int 폭, int înălțime) {
        throw new Stare_excepție("propriu JVM의 Română Fereastră genera 기능이 필요합니다.");
    }
    public native void adăuga_element(화면구성요소 element_VALUE);
    public native void afișa_fereastră();
    public native void Închide();
    public native boolean 보이는가();
}
