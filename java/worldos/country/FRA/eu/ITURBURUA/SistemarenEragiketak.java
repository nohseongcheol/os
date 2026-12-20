// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.FRA.l_eu;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class SistemarenEragiketak {
    private SistemarenEragiketak() { }
    public static RandomAccessFile Ireki(String Bide_izena, String Modua) throws IOException {
        return new RandomAccessFile(Bide_izena, Modua);
    }
    public static int Irakurri(RandomAccessFile Fitxategia, byte[] datuak) throws IOException {
        return Fitxategia.read(datuak);
    }
    public static void Idatzi(RandomAccessFile Fitxategia, byte[] datuak) throws IOException {
        Fitxategia.write(datuak);
    }
    public static void fitxategiarenKokapenaEzarri(RandomAccessFile Fitxategia, long Posizioa) throws IOException {
        Fitxategia.seek(Posizioa);
    }
    public static void fitxategiaSinkronizatu(RandomAccessFile Fitxategia) throws IOException {
        Fitxategia.getFD().sync();
    }
    public static void Itxi(RandomAccessFile Fitxategia) throws IOException {
        Fitxategia.close();
    }
    public static void Kendu(String Bide_izena) throws IOException {
        Files.delete(Paths.get(Bide_izena));
    }
    public static long Tamaina(String Bide_izena) throws IOException {
        return Files.size(Paths.get(Bide_izena));
    }
    public static Socket Konektatu(String sareHelbidea, int Ataka) throws IOException {
        return new Socket(sareHelbidea, Ataka);
    }
    public static DatagramSocket datagramaSocketaIreki(int Ataka) throws SocketException {
        return new DatagramSocket(Ataka);
    }
    public static Thread hariaAbiatu(Runnable Ekintza) {
        Thread hariaAbiatu = new Thread(Ekintza);
        hariaAbiatu.start();
        return hariaAbiatu;
    }
    public static Process Exekutatu(List<String> Komandoa) throws IOException {
        return new ProcessBuilder(Komandoa).start();
    }
}
