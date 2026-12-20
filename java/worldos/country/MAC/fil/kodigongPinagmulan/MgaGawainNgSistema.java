// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.MAC.l_fil;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class MgaGawainNgSistema {
    private MgaGawainNgSistema() { }
    public static RandomAccessFile buksanAngTalaksan(String landas, String paraanNgPagbukas) throws IOException {
        return new RandomAccessFile(landas, paraanNgPagbukas);
    }
    public static int bumasaNgMgaByte(RandomAccessFile talaksan, byte[] datos) throws IOException {
        return talaksan.read(datos);
    }
    public static void sumulatNgMgaByte(RandomAccessFile talaksan, byte[] datos) throws IOException {
        talaksan.write(datos);
    }
    public static void itakdaAngPosisyonSaFile(RandomAccessFile talaksan, long puwestoSaTalaksan) throws IOException {
        talaksan.seek(puwestoSaTalaksan);
    }
    public static void isabayAngFileSaImbakan(RandomAccessFile talaksan) throws IOException {
        talaksan.getFD().sync();
    }
    public static void isaraAngFile(RandomAccessFile talaksan) throws IOException {
        talaksan.close();
    }
    public static void burahinAngTalaksan(String landas) throws IOException {
        Files.delete(Paths.get(landas));
    }
    public static long lakiNgTalaksan(String landas) throws IOException {
        return Files.size(Paths.get(landas));
    }
    public static Socket kumonekta(String adresNgNetwork, int numeroNgPort) throws IOException {
        return new Socket(adresNgNetwork, numeroNgPort);
    }
    public static DatagramSocket magbukasNgDatagramSocket(int numeroNgPort) throws SocketException {
        return new DatagramSocket(numeroNgPort);
    }
    public static Thread simulanAngThread(Runnable gawain) {
        Thread simulanAngThread = new Thread(gawain);
        simulanAngThread.start();
        return simulanAngThread;
    }
    public static Process isagawaAngUtos(List<String> utos) throws IOException {
        return new ProcessBuilder(utos).start();
    }
}
