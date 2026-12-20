// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ZWE.l_sn;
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
    public static int read(RandomAccessFile Fayera, byte[] data) throws IOException {
        return Fayera.read(data);
    }
    public static void write(RandomAccessFile Fayera, byte[] data) throws IOException {
        Fayera.write(data);
    }
    public static void seek(RandomAccessFile Fayera, long position) throws IOException {
        Fayera.seek(position);
    }
    public static void sync(RandomAccessFile Fayera) throws IOException {
        Fayera.getFD().sync();
    }
    public static void close(RandomAccessFile Fayera) throws IOException {
        Fayera.close();
    }
    public static void Bharanura_fayera(String path) throws IOException {
        Files.delete(Paths.get(path));
    }
    public static long Makuriro(String path) throws IOException {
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
