// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ITA.l_sl;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class SistemskaOpravila {
    private SistemskaOpravila() { }
    public static RandomAccessFile Odpri(String POT, String Način) throws IOException {
        return new RandomAccessFile(POT, Način);
    }
    public static int Branje(RandomAccessFile Datoteka, byte[] podatki) throws IOException {
        return Datoteka.read(podatki);
    }
    public static void Pisanje(RandomAccessFile Datoteka, byte[] podatki) throws IOException {
        Datoteka.write(podatki);
    }
    public static void nastaviPoložajDatoteke(RandomAccessFile Datoteka, long Položaj) throws IOException {
        Datoteka.seek(Položaj);
    }
    public static void uskladiDatoteko(RandomAccessFile Datoteka) throws IOException {
        Datoteka.getFD().sync();
    }
    public static void Zapri(RandomAccessFile Datoteka) throws IOException {
        Datoteka.close();
    }
    public static void Odstrani(String POT) throws IOException {
        Files.delete(Paths.get(POT));
    }
    public static long Velikost(String POT) throws IOException {
        return Files.size(Paths.get(POT));
    }
    public static Socket Poveži(String omrežniNaslov, int Vrata) throws IOException {
        return new Socket(omrežniNaslov, Vrata);
    }
    public static DatagramSocket odpriDatagramskoVtičnico(int Vrata) throws SocketException {
        return new DatagramSocket(Vrata);
    }
    public static Thread zaženiNit(Runnable Dejanje) {
        Thread zaženiNit = new Thread(Dejanje);
        zaženiNit.start();
        return zaženiNit;
    }
    public static Process Izvedi(List<String> Ukaz) throws IOException {
        return new ProcessBuilder(Ukaz).start();
    }
}
