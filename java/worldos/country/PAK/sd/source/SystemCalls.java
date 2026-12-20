// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.PAK.l_sd;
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
    public static RandomAccessFile open(String راههه, String mode) throws IOException {
        return new RandomAccessFile(راههه, mode);
    }
    public static int read(RandomAccessFile فائل, byte[] ڪوائف) throws IOException {
        return فائل.read(ڪوائف);
    }
    public static void لکو(RandomAccessFile فائل, byte[] ڪوائف) throws IOException {
        فائل.write(ڪوائف);
    }
    public static void seek(RandomAccessFile فائل, long position) throws IOException {
        فائل.seek(position);
    }
    public static void sync(RandomAccessFile فائل) throws IOException {
        فائل.getFD().sync();
    }
    public static void close(RandomAccessFile فائل) throws IOException {
        فائل.close();
    }
    public static void فائيل_ڊاهيو(String راههه) throws IOException {
        Files.delete(Paths.get(راههه));
    }
    public static long ماپَ(String راههه) throws IOException {
        return Files.size(Paths.get(راههه));
    }
    public static Socket connect(String address, int port) throws IOException {
        return new Socket(address, port);
    }
    public static DatagramSocket datagram(int port) throws SocketException {
        return new DatagramSocket(port);
    }
    public static Thread thread(Runnable عمل) {
        Thread thread = new Thread(عمل);
        thread.start();
        return thread;
    }
    public static Process execute(List<String> حڪم) throws IOException {
        return new ProcessBuilder(حڪم).start();
    }
}
