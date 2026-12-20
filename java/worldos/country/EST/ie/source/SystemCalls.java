// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.EST.l_ie;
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
    public static RandomAccessFile Aperter(String Rute, String mode) throws IOException {
        return new RandomAccessFile(Rute, mode);
    }
    public static int read(RandomAccessFile Figura, byte[] data) throws IOException {
        return Figura.read(data);
    }
    public static void write(RandomAccessFile Figura, byte[] data) throws IOException {
        Figura.write(data);
    }
    public static void seek(RandomAccessFile Figura, long position) throws IOException {
        Figura.seek(position);
    }
    public static void sync(RandomAccessFile Figura) throws IOException {
        Figura.getFD().sync();
    }
    public static void close(RandomAccessFile Figura) throws IOException {
        Figura.close();
    }
    public static void Deleter_li_file(String Rute) throws IOException {
        Files.delete(Paths.get(Rute));
    }
    public static long Grandore(String Rute) throws IOException {
        return Files.size(Paths.get(Rute));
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
