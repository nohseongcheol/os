// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.CAN.l_hu;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class Rendszerműveletek {
    private Rendszerműveletek() { }
    public static RandomAccessFile Megnyitás(String ÚTVONAL, String Mód) throws IOException {
        return new RandomAccessFile(ÚTVONAL, Mód);
    }
    public static int Olvasás(RandomAccessFile Fájl, byte[] adat) throws IOException {
        return Fájl.read(adat);
    }
    public static void Írás(RandomAccessFile Fájl, byte[] adat) throws IOException {
        Fájl.write(adat);
    }
    public static void fájlpozícióBeállítása(RandomAccessFile Fájl, long Pozíció) throws IOException {
        Fájl.seek(Pozíció);
    }
    public static void fájlSzinkronizálása(RandomAccessFile Fájl) throws IOException {
        Fájl.getFD().sync();
    }
    public static void Bezárás(RandomAccessFile Fájl) throws IOException {
        Fájl.close();
    }
    public static void Eltávolítás(String ÚTVONAL) throws IOException {
        Files.delete(Paths.get(ÚTVONAL));
    }
    public static long Méret(String ÚTVONAL) throws IOException {
        return Files.size(Paths.get(ÚTVONAL));
    }
    public static Socket Kapcsolódás(String hálózatiCím, int hálózatiPortszám) throws IOException {
        return new Socket(hálózatiCím, hálózatiPortszám);
    }
    public static DatagramSocket datagramAljzatNyitása(int hálózatiPortszám) throws SocketException {
        return new DatagramSocket(hálózatiPortszám);
    }
    public static Thread szálIndítása(Runnable Művelet) {
        Thread szálIndítása = new Thread(Művelet);
        szálIndítása.start();
        return szálIndítása;
    }
    public static Process Végrehajtás(List<String> Parancs) throws IOException {
        return new ProcessBuilder(Parancs).start();
    }
}
