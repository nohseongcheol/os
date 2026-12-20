// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0 Javataal hulpmiddelen 전용 SVC Verbinden. 기존 x86 hulpmiddelen 원문을 함께 빌드한다. */
public final class gebruikersruimte {
    public static native int openBestandsdescriptor(int[] Naam, int Instellingen);
    public static native int leesEénBestandsbyte(int descriptorvermelding);
    public static native int schrijfEénBestandsbyte(int descriptorvermelding, int WAARDE);
    public static native int sluitBestandsdescriptor(int descriptorvermelding);
    public static native int leesBestand(int[] Naam, int[] gegevens);
    public static native int schrijven_Bestand(int[] Naam, int[] gegevens, int tijdsduur_WAARDE);
    public static native int Schrijven(String tekst);
    public static native int schrijven_teken_WAARDE(int WAARDE);
    public static native int argumentaantal();
    public static native String argumenten(int INDEX);
    public static native int hulpmiddel_nummer();
    public static native int scherm_verbinding(int Actie, int INDEX, int eersteOperand, int SECONDE_operand, int derdeOperand, int vierdeOperand);
    public static native int scherm_sms(int INDEX, int[] tekst, int tijdsduur_WAARDE);
    public static native int schermbreedte();
    public static native int scherm_hoogte();
    public static native int Stream_controle(int Actie, int descriptorvermelding, int WAARDE);
    public static native int VERBINDEN_Stream(int descriptorvermelding, int ADRES, int poort_WAARDE);
    public static native int open_net(int poort_WAARDE);
    public static native int e_mailen_net(int descriptorvermelding, int ADRES, int poort_WAARDE, int[] gegevens, int tijdsduur_WAARDE);
    public static native int ontvangen_net(int descriptorvermelding, int[] gegevens, int tijdsduur_WAARDE);
    public static native int net_poort(int descriptorvermelding);
    public static native int milliseconde();
    public static native int wachtOpBeeld();
    public static native int rechthoek(int horizontalePositie, int Verticaal_functie, int breedtebereik, int hoogte_WAARDE, int kleur);
}
