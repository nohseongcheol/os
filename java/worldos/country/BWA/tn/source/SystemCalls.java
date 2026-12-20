// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.BWA.l_tn;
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
    public static RandomAccessFile open(String tsela, String mode) throws IOException {
        return new RandomAccessFile(tsela, mode);
    }
    public static int read(RandomAccessFile faele, byte[] tshedimosetso) throws IOException {
        return faele.read(tshedimosetso);
    }
    public static void kwala(RandomAccessFile faele, byte[] tshedimosetso) throws IOException {
        faele.write(tshedimosetso);
    }
    public static void seek(RandomAccessFile faele, long position) throws IOException {
        faele.seek(position);
    }
    public static void sync(RandomAccessFile faele) throws IOException {
        faele.getFD().sync();
    }
    public static void tswala(RandomAccessFile faele) throws IOException {
        faele.close();
    }
    public static void remove(String tsela) throws IOException {
        Files.delete(Paths.get(tsela));
    }
    public static long size(String tsela) throws IOException {
        return Files.size(Paths.get(tsela));
    }
    public static Socket connect(String address, int port) throws IOException {
        return new Socket(address, port);
    }
    public static DatagramSocket datagram(int port) throws SocketException {
        return new DatagramSocket(port);
    }
    public static Thread thread(Runnable action) {
        Thread thread = new Thread(action);
        thread.start();
        return thread;
    }
    public static Process execute(List<String> Taelo) throws IOException {
        return new ProcessBuilder(Taelo).start();
    }
}
