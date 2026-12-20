// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.PYF.l_ty;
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
    public static int read(RandomAccessFile Hōho_a, byte[] data) throws IOException {
        return Hōho_a.read(data);
    }
    public static void write(RandomAccessFile Hōho_a, byte[] data) throws IOException {
        Hōho_a.write(data);
    }
    public static void seek(RandomAccessFile Hōho_a, long position) throws IOException {
        Hōho_a.seek(position);
    }
    public static void sync(RandomAccessFile Hōho_a) throws IOException {
        Hōho_a.getFD().sync();
    }
    public static void close(RandomAccessFile Hōho_a) throws IOException {
        Hōho_a.close();
    }
    public static void remove(String path) throws IOException {
        Files.delete(Paths.get(path));
    }
    public static long size(String path) throws IOException {
        return Files.size(Paths.get(path));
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
    public static Process execute(List<String> command) throws IOException {
        return new ProcessBuilder(command).start();
    }
}
