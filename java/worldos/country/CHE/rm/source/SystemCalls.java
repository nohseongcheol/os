// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.CHE.l_rm;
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
    public static int read(RandomAccessFile Datoteca, byte[] data) throws IOException {
        return Datoteca.read(data);
    }
    public static void write(RandomAccessFile Datoteca, byte[] data) throws IOException {
        Datoteca.write(data);
    }
    public static void seek(RandomAccessFile Datoteca, long position) throws IOException {
        Datoteca.seek(position);
    }
    public static void sync(RandomAccessFile Datoteca) throws IOException {
        Datoteca.getFD().sync();
    }
    public static void close(RandomAccessFile Datoteca) throws IOException {
        Datoteca.close();
    }
    public static void Stizzar_la_datoteca(String path) throws IOException {
        Files.delete(Paths.get(path));
    }
    public static long Grondezza(String path) throws IOException {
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
