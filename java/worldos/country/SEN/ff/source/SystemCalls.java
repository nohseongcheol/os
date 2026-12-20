// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.SEN.l_ff;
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
    public static RandomAccessFile open(String laawol, String mode) throws IOException {
        return new RandomAccessFile(laawol, mode);
    }
    public static int read(RandomAccessFile fiilde, byte[] keɓe) throws IOException {
        return fiilde.read(keɓe);
    }
    public static void winndude(RandomAccessFile fiilde, byte[] keɓe) throws IOException {
        fiilde.write(keɓe);
    }
    public static void seek(RandomAccessFile fiilde, long position) throws IOException {
        fiilde.seek(position);
    }
    public static void sync(RandomAccessFile fiilde) throws IOException {
        fiilde.getFD().sync();
    }
    public static void uddude(RandomAccessFile fiilde) throws IOException {
        fiilde.close();
    }
    public static void remove(String laawol) throws IOException {
        Files.delete(Paths.get(laawol));
    }
    public static long size(String laawol) throws IOException {
        return Files.size(Paths.get(laawol));
    }
    public static Socket connect(String address, int port) throws IOException {
        return new Socket(address, port);
    }
    public static DatagramSocket datagram(int port) throws SocketException {
        return new DatagramSocket(port);
    }
    public static Thread thread(Runnable gollal) {
        Thread thread = new Thread(gollal);
        thread.start();
        return thread;
    }
    public static Process execute(List<String> ginol) throws IOException {
        return new ProcessBuilder(ginol).start();
    }
}
