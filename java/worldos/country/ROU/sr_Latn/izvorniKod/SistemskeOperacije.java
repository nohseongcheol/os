// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ROU.l_sr_Latn;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class SistemskeOperacije {
    private SistemskeOperacije() { }
    public static RandomAccessFile Otvori(String putanja, String režimPristupa) throws IOException {
        return new RandomAccessFile(putanja, režimPristupa);
    }
    public static int pročitajBajtove(RandomAccessFile Datoteka, byte[] podaci) throws IOException {
        return Datoteka.read(podaci);
    }
    public static void upišiBajtove(RandomAccessFile Datoteka, byte[] podaci) throws IOException {
        Datoteka.write(podaci);
    }
    public static void postaviPoložajUDatoteci(RandomAccessFile Datoteka, long položajUDatoteci) throws IOException {
        Datoteka.seek(položajUDatoteci);
    }
    public static void sinhronizujDatoteku(RandomAccessFile Datoteka) throws IOException {
        Datoteka.getFD().sync();
    }
    public static void zatvoriDatoteku(RandomAccessFile Datoteka) throws IOException {
        Datoteka.close();
    }
    public static void obrišiDatoteku(String putanja) throws IOException {
        Files.delete(Paths.get(putanja));
    }
    public static long Veličina(String putanja) throws IOException {
        return Files.size(Paths.get(putanja));
    }
    public static Socket uspostaviVezu(String mrežnaAdresa, int mrežniPort) throws IOException {
        return new Socket(mrežnaAdresa, mrežniPort);
    }
    public static DatagramSocket priključakZaDatagrame(int mrežniPort) throws SocketException {
        return new DatagramSocket(mrežniPort);
    }
    public static Thread nitIzvršavanja(Runnable Radnja) {
        Thread nitIzvršavanja = new Thread(Radnja);
        nitIzvršavanja.start();
        return nitIzvršavanja;
    }
    public static Process izvršiProces(List<String> komanda) throws IOException {
        return new ProcessBuilder(komanda).start();
    }
}
