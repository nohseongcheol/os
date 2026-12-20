// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.CAN.l_iu;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class SystemCalls {
    private SystemCalls() { }
    public static RandomAccessFile open(String aqqut, String mode) throws IOException {
        return new RandomAccessFile(aqqut, mode);
    }
    public static int read(RandomAccessFile ini, byte[] titiqqat) throws IOException {
        return ini.read(titiqqat);
    }
    public static void titiraq(RandomAccessFile ini, byte[] titiqqat) throws IOException {
        ini.write(titiqqat);
    }
    public static void seek(RandomAccessFile ini, long position) throws IOException {
        ini.seek(position);
    }
    public static void sync(RandomAccessFile ini) throws IOException {
        ini.getFD().sync();
    }
    public static void matuli(RandomAccessFile ini) throws IOException {
        ini.close();
    }
    public static void remove(String aqqut) throws IOException {
        Files.delete(Paths.get(aqqut));
    }
    public static long size(String aqqut) throws IOException {
        return Files.size(Paths.get(aqqut));
    }
    public static Socket kasurli(String address, int port) throws IOException {
        return new Socket(address, port);
    }
    public static DatagramSocket datagram(int port) throws SocketException {
        return new DatagramSocket(port);
    }
    public static Thread thread(Runnable sugiarut) {
        Thread thread = new Thread(sugiarut);
        thread.start();
        return thread;
    }
    public static Process execute(List<String> piqujijjut) throws IOException {
        return new ProcessBuilder(piqujijjut).start();
    }
}
