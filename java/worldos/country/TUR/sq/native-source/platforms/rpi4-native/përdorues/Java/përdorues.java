// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0 Java Mjete 전용 SVC Lidhu. 기존 x86 Mjete 원문을 함께 빌드한다. */
public final class përdorues {
    public static native int 파일서술자열기(int[] Emër, int Rregullime);
    public static native int 파일한바이트읽기(int 서술자);
    public static native int 파일한바이트쓰기(int 서술자, int VALUE);
    public static native int 파일서술자닫기(int 서술자);
    public static native int 파일읽기(int[] Emër, int[] të_dhëna);
    public static native int shkruaj_skedar(int[] Emër, int[] të_dhëna, int gjatësi_VALUE);
    public static native int Shkrimi(String Teksti);
    public static native int shkruaj_karakter_VALUE(int VALUE);
    public static native int 인수개수();
    public static native String Argumente(int INDEX);
    public static native int 도구번호();
    public static native int 화면연결(int Veprim, int INDEX, int 가, int 나, int 다, int 라);
    public static native int 화면글(int INDEX, int[] Teksti, int gjatësi_VALUE);
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int Stream_kontroll(int Veprim, int 서술자, int VALUE);
    public static native int Lidh_Stream(int 서술자, int email, int portë_VALUE);
    public static native int hap_rrjet(int portë_VALUE);
    public static native int dërgoj_rrjet(int 서술자, int email, int portë_VALUE, int[] të_dhëna, int gjatësi_VALUE);
    public static native int 통신받기(int 서술자, int[] të_dhëna, int gjatësi_VALUE);
    public static native int rrjet_portë(int 서술자);
    public static native int milisekondë();
    public static native int 그림대기();
    public static native int drejtkëndësh(int 가로, int Vertikal_pozicioni, int 폭, int lartësia, int ngjyrë);
}
