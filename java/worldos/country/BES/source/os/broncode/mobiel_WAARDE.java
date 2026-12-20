// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** x86 명령과 물리 ADRES 접근만 담당하는 컴파일러의 제한된 native grens_WAARDE. */
public final class mobiel_WAARDE {
    public static native int Bestand_Geheugen();
    public static native int bundelMetJavaBestanden();
    public static native int grootteVanJavaBestandsbundel();
    public static native int leesIOByte(int INDEX);
    public static native void schrijfIOByte(int INDEX, int WAARDE);
    public static native int leesGeheugen(int ADRES);
    public static native void schrijven_Geheugen(int ADRES, int WAARDE);
    public static native int opstartmarkering();
    public static native int opstartinformatie();
    public static native int MATRIX_gebruik();
    public static native void staTijdKortAf();
    public static native void stopUitvoering();
    public static native void Voltooien_test(int WAARDE);
    public static native int leesGeheelIOGetal(int INDEX);
    public static native void schrijfGeheelIOGetal(int INDEX, int WAARDE);
    public static native void schrijfKortIOGetal(int INDEX, int WAARDE);
    public static native int leesKortIOGetal(int INDEX);
    public static native void Bereid_voor_gebruiker_app();
    public static native void gebruiker_wissen_Inhoud();
    public static native int uitvoeren_gebruiker_app(int invoer_ADRES, int operand_stack_ADRES);
    public static native int milliseconde();
    public static native int resterendeGebruikersmilliseconden();
    public static native int uitvoerbaar_bundel();
    public static native int uitvoerbaar_bundel_formaat_wijzigen();
    public static native int net_Geheugen();
}
