// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.DEU.l_ksh;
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
    public static int read(RandomAccessFile Dattei, byte[] data) throws IOException {
        return Dattei.read(data);
    }
    public static void write(RandomAccessFile Dattei, byte[] data) throws IOException {
        Dattei.write(data);
    }
    public static void seek(RandomAccessFile Dattei, long position) throws IOException {
        Dattei.seek(position);
    }
    public static void sync(RandomAccessFile Dattei) throws IOException {
        Dattei.getFD().sync();
    }
    public static void close(RandomAccessFile Dattei) throws IOException {
        Dattei.close();
    }
    public static void Schmieß_de_Dattei_fott(String path) throws IOException {
        Files.delete(Paths.get(path));
    }
    public static long Byte(String path) throws IOException {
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
