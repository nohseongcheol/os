// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.NAM.l_af;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class Stelselbewerkings {
    private Stelselbewerkings() { }
    public static RandomAccessFile maakLêerOop(String Pad, String Modus) throws IOException {
        return new RandomAccessFile(Pad, Modus);
    }
    public static int Lees(RandomAccessFile Lêer, byte[] greepdata) throws IOException {
        return Lêer.read(greepdata);
    }
    public static void Skryf(RandomAccessFile Lêer, byte[] greepdata) throws IOException {
        Lêer.write(greepdata);
    }
    public static void stelLêerposisie(RandomAccessFile Lêer, long Posisie) throws IOException {
        Lêer.seek(Posisie);
    }
    public static void sinchroniseerLêer(RandomAccessFile Lêer) throws IOException {
        Lêer.getFD().sync();
    }
    public static void Sluit(RandomAccessFile Lêer) throws IOException {
        Lêer.close();
    }
    public static void Verwyder(String Pad) throws IOException {
        Files.delete(Paths.get(Pad));
    }
    public static long Grootte(String Pad) throws IOException {
        return Files.size(Paths.get(Pad));
    }
    public static Socket Koppel(String netwerkadres, int Poort) throws IOException {
        return new Socket(netwerkadres, Poort);
    }
    public static DatagramSocket openDatagramsok(int Poort) throws SocketException {
        return new DatagramSocket(Poort);
    }
    public static Thread beginDraad(Runnable Aksie) {
        Thread beginDraad = new Thread(Aksie);
        beginDraad.start();
        return beginDraad;
    }
    public static Process Voer_uit(List<String> Opdrag) throws IOException {
        return new ProcessBuilder(Opdrag).start();
    }
}
