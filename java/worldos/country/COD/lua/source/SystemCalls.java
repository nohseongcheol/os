// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.COD.l_lua;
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
    public static int read(RandomAccessFile Kasheta_ka_mfishii, byte[] data) throws IOException {
        return Kasheta_ka_mfishii.read(data);
    }
    public static void write(RandomAccessFile Kasheta_ka_mfishii, byte[] data) throws IOException {
        Kasheta_ka_mfishii.write(data);
    }
    public static void seek(RandomAccessFile Kasheta_ka_mfishii, long position) throws IOException {
        Kasheta_ka_mfishii.seek(position);
    }
    public static void sync(RandomAccessFile Kasheta_ka_mfishii) throws IOException {
        Kasheta_ka_mfishii.getFD().sync();
    }
    public static void close(RandomAccessFile Kasheta_ka_mfishii) throws IOException {
        Kasheta_ka_mfishii.close();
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
