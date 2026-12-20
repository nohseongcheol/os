// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.USA.l_pdc;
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
    public static int read(RandomAccessFile Feil, byte[] data) throws IOException {
        return Feil.read(data);
    }
    public static void write(RandomAccessFile Feil, byte[] data) throws IOException {
        Feil.write(data);
    }
    public static void seek(RandomAccessFile Feil, long position) throws IOException {
        Feil.seek(position);
    }
    public static void sync(RandomAccessFile Feil) throws IOException {
        Feil.getFD().sync();
    }
    public static void close(RandomAccessFile Feil) throws IOException {
        Feil.close();
    }
    public static void remove(String path) throws IOException {
        Files.delete(Paths.get(path));
    }
    public static long Grees(String path) throws IOException {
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
    public static Process execute(List<String> Befehl) throws IOException {
        return new ProcessBuilder(Befehl).start();
    }
}
