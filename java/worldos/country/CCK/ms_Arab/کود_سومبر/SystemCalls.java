// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.CCK.l_ms_Arab;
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
    public static RandomAccessFile open(String path, String mode) throws IOException {
        return new RandomAccessFile(path, mode);
    }
    public static int read(RandomAccessFile فاءيل, byte[] data) throws IOException {
        return فاءيل.read(data);
    }
    public static void write(RandomAccessFile فاءيل, byte[] data) throws IOException {
        فاءيل.write(data);
    }
    public static void seek(RandomAccessFile فاءيل, long position) throws IOException {
        فاءيل.seek(position);
    }
    public static void sync(RandomAccessFile فاءيل) throws IOException {
        فاءيل.getFD().sync();
    }
    public static void close(RandomAccessFile فاءيل) throws IOException {
        فاءيل.close();
    }
    public static void remove(String path) throws IOException {
        Files.delete(Paths.get(path));
    }
    public static long ساءيز(String path) throws IOException {
        return Files.size(Paths.get(path));
    }
    public static Socket connect(String address, int ڤورت) throws IOException {
        return new Socket(address, ڤورت);
    }
    public static DatagramSocket datagram(int ڤورت) throws SocketException {
        return new DatagramSocket(ڤورت);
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
