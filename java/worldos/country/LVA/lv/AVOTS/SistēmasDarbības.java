// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.LVA.l_lv;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class SistēmasDarbības {
    private SistēmasDarbības() { }
    public static RandomAccessFile Atvērt(String CEĻŠ, String Režīms) throws IOException {
        return new RandomAccessFile(CEĻŠ, Režīms);
    }
    public static int Lasīt(RandomAccessFile Fails, byte[] dati) throws IOException {
        return Fails.read(dati);
    }
    public static void Rakstīt(RandomAccessFile Fails, byte[] dati) throws IOException {
        Fails.write(dati);
    }
    public static void iestatītPozīcijuDatnē(RandomAccessFile Fails, long Novietojums) throws IOException {
        Fails.seek(Novietojums);
    }
    public static void sinhronizētDatni(RandomAccessFile Fails) throws IOException {
        Fails.getFD().sync();
    }
    public static void Aizvērt(RandomAccessFile Fails) throws IOException {
        Fails.close();
    }
    public static void Aizvākt(String CEĻŠ) throws IOException {
        Files.delete(Paths.get(CEĻŠ));
    }
    public static long Izmērs(String CEĻŠ) throws IOException {
        return Files.size(Paths.get(CEĻŠ));
    }
    public static Socket Savienoties(String tīklaAdrese, int Ports) throws IOException {
        return new Socket(tīklaAdrese, Ports);
    }
    public static DatagramSocket atvērtDatagrammuLigzdu(int Ports) throws SocketException {
        return new DatagramSocket(Ports);
    }
    public static Thread palaistPavedienu(Runnable Darbība) {
        Thread palaistPavedienu = new Thread(Darbība);
        palaistPavedienu.start();
        return palaistPavedienu;
    }
    public static Process Izpildīt(List<String> Komanda) throws IOException {
        return new ProcessBuilder(Komanda).start();
    }
}
