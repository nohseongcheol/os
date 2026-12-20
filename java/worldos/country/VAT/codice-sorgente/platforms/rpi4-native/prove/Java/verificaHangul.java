// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Italiano.nativo.Caratteri;
import Italiano.nativo.file;
import Italiano.nativo.voce_elenco;
import Italiano.nativo.dizionario;
import Italiano.nativo.uscitaTesto;
public class verificaHangul {
    public static void main(String[] a) throws Exception {
        String messaggio_di_saluto_ae353e94 = "안녕하세요 · 日本語 · العربية · 😀";
        uscitaTesto.scrivere_riga(Caratteri.decifrare_dati(Caratteri.codificare(messaggio_di_saluto_ae353e94))); uscitaTesto.scrivere_numero(Caratteri.punto_di_codice_CONTA_NUMERI("한글😀"));
        file.Scrittura("한글자료.txt", messaggio_di_saluto_ae353e94); uscitaTesto.scrivere_riga(file.Lettura("한글자료.txt"));
        voce_elenco elencoDeiNomi = new voce_elenco(); elencoDeiNomi.sommaOperandi("가람"); elencoDeiNomi.sommaOperandi("누리"); uscitaTesto.scrivere_riga(elencoDeiNomi.Lettura(1));
        dizionario significato = new dizionario(); significato.inserisciValore("가람", "강"); System.gc(); uscitaTesto.scrivere_riga(significato.TROVA_voce("가람"));
        try { Caratteri.decifrare_dati(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { uscitaTesto.scrivere_riga("UTF-8 errore rifiutare_VALORE"); }
        uscitaTesto.scrivere_riga("Italiano Catalogo èCompletato");
    }
}
