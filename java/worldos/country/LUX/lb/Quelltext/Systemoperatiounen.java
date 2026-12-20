// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.LUX.l_lb;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class Systemoperatiounen {
    private Systemoperatiounen() { }
    public static RandomAccessFile open(String Wee, String mode) throws IOException {
        return new RandomAccessFile(Wee, mode);
    }
    public static int BytesLiesen(RandomAccessFile Fichier, byte[] Daten) throws IOException {
        return Fichier.read(Daten);
    }
    public static void BytesSchreiwen(RandomAccessFile Fichier, byte[] Daten) throws IOException {
        Fichier.write(Daten);
    }
    public static void DateipositiounSetzen(RandomAccessFile Fichier, long position) throws IOException {
        Fichier.seek(position);
    }
    public static void DateiSynchroniséieren(RandomAccessFile Fichier) throws IOException {
        Fichier.getFD().sync();
    }
    public static void close(RandomAccessFile Fichier) throws IOException {
        Fichier.close();
    }
    public static void Ewechmaachen(String Wee) throws IOException {
        Files.delete(Paths.get(Wee));
    }
    public static long Gréisst(String Wee) throws IOException {
        return Files.size(Paths.get(Wee));
    }
    public static Socket connect(String address, int port) throws IOException {
        return new Socket(address, port);
    }
    public static DatagramSocket datagram(int port) throws SocketException {
        return new DatagramSocket(port);
    }
    public static Thread thread(Runnable Aktioun) {
        Thread thread = new Thread(Aktioun);
        thread.start();
        return thread;
    }
    public static Process Ausféieren(List<String> Befeel) throws IOException {
        return new ProcessBuilder(Befeel).start();
    }
}
