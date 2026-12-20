// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.GBR.l_cy;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class GweithrediadauSystem {
    private GweithrediadauSystem() { }
    public static RandomAccessFile Agor(String LLWYBR, String Modd) throws IOException {
        return new RandomAccessFile(LLWYBR, Modd);
    }
    public static int Darllen(RandomAccessFile Ffeil, byte[] dataBeit) throws IOException {
        return Ffeil.read(dataBeit);
    }
    public static void Ysgrifennu(RandomAccessFile Ffeil, byte[] dataBeit) throws IOException {
        Ffeil.write(dataBeit);
    }
    public static void gosodSafleFfeil(RandomAccessFile Ffeil, long safleFfeil) throws IOException {
        Ffeil.seek(safleFfeil);
    }
    public static void cydamseruFfeil(RandomAccessFile Ffeil) throws IOException {
        Ffeil.getFD().sync();
    }
    public static void Cau(RandomAccessFile Ffeil) throws IOException {
        Ffeil.close();
    }
    public static void Tynnu(String LLWYBR) throws IOException {
        Files.delete(Paths.get(LLWYBR));
    }
    public static long Maint(String LLWYBR) throws IOException {
        return Files.size(Paths.get(LLWYBR));
    }
    public static Socket cysylltu(String cyfeiriadRhwydwaith, int Porth) throws IOException {
        return new Socket(cyfeiriadRhwydwaith, Porth);
    }
    public static DatagramSocket agorSocedDatagram(int Porth) throws SocketException {
        return new DatagramSocket(Porth);
    }
    public static Thread cychwynEdefyn(Runnable Gweithrediad) {
        Thread cychwynEdefyn = new Thread(Gweithrediad);
        cychwynEdefyn.start();
        return cychwynEdefyn;
    }
    public static Process Gweithredu(List<String> Gorchymyn) throws IOException {
        return new ProcessBuilder(Gorchymyn).start();
    }
}
