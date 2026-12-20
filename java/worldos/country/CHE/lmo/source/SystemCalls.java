// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.CHE.l_lmo;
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
    public static RandomAccessFile open(String percors, String mode) throws IOException {
        return new RandomAccessFile(percors, mode);
    }
    public static int read(RandomAccessFile Fail, byte[] data) throws IOException {
        return Fail.read(data);
    }
    public static void write(RandomAccessFile Fail, byte[] data) throws IOException {
        Fail.write(data);
    }
    public static void seek(RandomAccessFile Fail, long position) throws IOException {
        Fail.seek(position);
    }
    public static void sync(RandomAccessFile Fail) throws IOException {
        Fail.getFD().sync();
    }
    public static void close(RandomAccessFile Fail) throws IOException {
        Fail.close();
    }
    public static void Scancella_l_archivi(String percors) throws IOException {
        Files.delete(Paths.get(percors));
    }
    public static long Grandezza_in_bait(String percors) throws IOException {
        return Files.size(Paths.get(percors));
    }
    public static Socket connect(String address, int porta) throws IOException {
        return new Socket(address, porta);
    }
    public static DatagramSocket datagram(int porta) throws SocketException {
        return new DatagramSocket(porta);
    }
    public static Thread thread(Runnable action) {
        Thread thread = new Thread(action);
        thread.start();
        return thread;
    }
    public static Process execute(List<String> command) throws IOException {
        return new ProcessBuilder(command).start();
    }
}
