// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.SRB.l_hr;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class OperacijeSustava {
    private OperacijeSustava() { }
    public static RandomAccessFile Otvori(String PUTANJA, String Način_rada) throws IOException {
        return new RandomAccessFile(PUTANJA, Način_rada);
    }
    public static int Čitaj(RandomAccessFile Datoteka, byte[] podaci) throws IOException {
        return Datoteka.read(podaci);
    }
    public static void Zapisuj(RandomAccessFile Datoteka, byte[] podaci) throws IOException {
        Datoteka.write(podaci);
    }
    public static void postaviPoložajDatoteke(RandomAccessFile Datoteka, long Položaj) throws IOException {
        Datoteka.seek(Položaj);
    }
    public static void sinkronizirajDatoteku(RandomAccessFile Datoteka) throws IOException {
        Datoteka.getFD().sync();
    }
    public static void Zatvori(RandomAccessFile Datoteka) throws IOException {
        Datoteka.close();
    }
    public static void Ukloni(String PUTANJA) throws IOException {
        Files.delete(Paths.get(PUTANJA));
    }
    public static long Veličina(String PUTANJA) throws IOException {
        return Files.size(Paths.get(PUTANJA));
    }
    public static Socket Spoji_se(String mrežnaAdresa, int brojMrežnogPriključka) throws IOException {
        return new Socket(mrežnaAdresa, brojMrežnogPriključka);
    }
    public static DatagramSocket otvoriDatagramskuUtičnicu(int brojMrežnogPriključka) throws SocketException {
        return new DatagramSocket(brojMrežnogPriključka);
    }
    public static Thread pokreniDretvu(Runnable Aktivnost) {
        Thread pokreniDretvu = new Thread(Aktivnost);
        pokreniDretvu.start();
        return pokreniDretvu;
    }
    public static Process Izvrši(List<String> Naredba) throws IOException {
        return new ProcessBuilder(Naredba).start();
    }
}
