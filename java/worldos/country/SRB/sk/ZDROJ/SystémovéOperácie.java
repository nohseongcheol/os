// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.SRB.l_sk;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class SystémovéOperácie {
    private SystémovéOperácie() { }
    public static RandomAccessFile Otvoriť(String Cesta, String Mód) throws IOException {
        return new RandomAccessFile(Cesta, Mód);
    }
    public static int Čítanie(RandomAccessFile Súbor, byte[] údaje) throws IOException {
        return Súbor.read(údaje);
    }
    public static void Zápis(RandomAccessFile Súbor, byte[] údaje) throws IOException {
        Súbor.write(údaje);
    }
    public static void nastavPozíciuSúboru(RandomAccessFile Súbor, long Pozícia) throws IOException {
        Súbor.seek(Pozícia);
    }
    public static void synchronizujSúbor(RandomAccessFile Súbor) throws IOException {
        Súbor.getFD().sync();
    }
    public static void Zatvoriť(RandomAccessFile Súbor) throws IOException {
        Súbor.close();
    }
    public static void Odstrániť(String Cesta) throws IOException {
        Files.delete(Paths.get(Cesta));
    }
    public static long Veľkosť(String Cesta) throws IOException {
        return Files.size(Paths.get(Cesta));
    }
    public static Socket Pripojiť(String sieťováAdresa, int čísloPortu) throws IOException {
        return new Socket(sieťováAdresa, čísloPortu);
    }
    public static DatagramSocket otvorDatagramovýSoket(int čísloPortu) throws SocketException {
        return new DatagramSocket(čísloPortu);
    }
    public static Thread spusťVlákno(Runnable Akcia) {
        Thread spusťVlákno = new Thread(Akcia);
        spusťVlákno.start();
        return spusťVlákno;
    }
    public static Process Spustiť(List<String> Príkaz) throws IOException {
        return new ProcessBuilder(Príkaz).start();
    }
}
