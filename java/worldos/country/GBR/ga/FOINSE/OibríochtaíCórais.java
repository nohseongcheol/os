// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.GBR.l_ga;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class OibríochtaíCórais {
    private OibríochtaíCórais() { }
    public static RandomAccessFile Oscail(String CONAIR, String Mód) throws IOException {
        return new RandomAccessFile(CONAIR, Mód);
    }
    public static int Léigh(RandomAccessFile Comhad, byte[] sonraí) throws IOException {
        return Comhad.read(sonraí);
    }
    public static void Scríobh(RandomAccessFile Comhad, byte[] sonraí) throws IOException {
        Comhad.write(sonraí);
    }
    public static void socraighSuíomhSaChomhad(RandomAccessFile Comhad, long suíomhSaChomhad) throws IOException {
        Comhad.seek(suíomhSaChomhad);
    }
    public static void sioncrónaighComhad(RandomAccessFile Comhad) throws IOException {
        Comhad.getFD().sync();
    }
    public static void Dún(RandomAccessFile Comhad) throws IOException {
        Comhad.close();
    }
    public static void Bain(String CONAIR) throws IOException {
        Files.delete(Paths.get(CONAIR));
    }
    public static long Méid(String CONAIR) throws IOException {
        return Files.size(Paths.get(CONAIR));
    }
    public static Socket Nasc(String seoladhLíonra, int uimhirPhoirt) throws IOException {
        return new Socket(seoladhLíonra, uimhirPhoirt);
    }
    public static DatagramSocket oscailSoicéadDatagraim(int uimhirPhoirt) throws SocketException {
        return new DatagramSocket(uimhirPhoirt);
    }
    public static Thread tosaighSnáithe(Runnable Gníomh) {
        Thread tosaighSnáithe = new Thread(Gníomh);
        tosaighSnáithe.start();
        return tosaighSnáithe;
    }
    public static Process Rith(List<String> Ordú) throws IOException {
        return new ProcessBuilder(Ordú).start();
    }
}
