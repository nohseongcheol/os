// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.DZA.l_kab;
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
    public static RandomAccessFile Ldi(String Abrid, String mode) throws IOException {
        return new RandomAccessFile(Abrid, mode);
    }
    public static int read(RandomAccessFile Afaylu, byte[] data) throws IOException {
        return Afaylu.read(data);
    }
    public static void write(RandomAccessFile Afaylu, byte[] data) throws IOException {
        Afaylu.write(data);
    }
    public static void seek(RandomAccessFile Afaylu, long position) throws IOException {
        Afaylu.seek(position);
    }
    public static void sync(RandomAccessFile Afaylu) throws IOException {
        Afaylu.getFD().sync();
    }
    public static void close(RandomAccessFile Afaylu) throws IOException {
        Afaylu.close();
    }
    public static void Kkes_asebter(String Abrid) throws IOException {
        Files.delete(Paths.get(Abrid));
    }
    public static long Tiddi_bytes_octets(String Abrid) throws IOException {
        return Files.size(Paths.get(Abrid));
    }
    public static Socket connect(String address, int port) throws IOException {
        return new Socket(address, port);
    }
    public static DatagramSocket datagram(int port) throws SocketException {
        return new DatagramSocket(port);
    }
    public static Thread thread(Runnable Tigawt) {
        Thread thread = new Thread(Tigawt);
        thread.start();
        return thread;
    }
    public static Process execute(List<String> command) throws IOException {
        return new ProcessBuilder(command).start();
    }
}
