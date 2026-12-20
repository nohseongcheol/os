// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** jkoros gebruikersruimte ELF 전용 API. Linux/JVM용 JNI 또는 java.net API가 아니다. */
public final class gebruikersruimte {
    public static native int openBestandsdescriptor(int[] Bestand_invoer_naam, int open_Instellingen);
    public static native int leesEénBestandsbyte(int bestandsdescriptor);
    public static native int schrijfEénBestandsbyte(int bestandsdescriptor, int byte_WAARDE);
    public static native int sluitBestandsdescriptor(int bestandsdescriptor);
    public static native int doorvoeren_Files(int bestandsdescriptor);
    public static native int leesBestand(int[] Naam, int[] gegevens);
    public static native int schrijven_teken_WAARDE(int Tekens);
    public static native int schrijven_Bestand(int[] Naam, int[] gegevens, int tijdsduur_WAARDE);
    public static native int Schrijven(String Inhoud_WAARDE);
    public static native int argumentaantal();
    public static native String argumenten(int INDEX);
    public static native int uitvoerbewerking_machtiging();
    public static native int open_net(int lokaal_poort);
    public static native int e_mailen_gegevens(int greep_WAARDE, int ADRES, int doel_poort, int[] gegevens, int tijdsduur_WAARDE);
    public static native int ontvangen_gegevens(int greep_WAARDE, int[] gegevens, int maximaleDuurInMilliseconden);
    public static native int Sluiten_net(int greep_WAARDE);
    public static native int eigenAdres();
    public static native int bestemmingsadresVanZending(int greep_WAARDE);
    public static native int bestemmingspoortVanZending(int greep_WAARDE);
}
