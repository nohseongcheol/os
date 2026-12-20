// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.COL.l_guc;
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
    public static RandomAccessFile open(String wopu_a_ttaaleemüin, String mode) throws IOException {
        return new RandomAccessFile(wopu_a_ttaaleemüin, mode);
    }
    public static int read(RandomAccessFile anaajaalaa, byte[] atijaaya) throws IOException {
        return anaajaalaa.read(atijaaya);
    }
    public static void ashajaa(RandomAccessFile anaajaalaa, byte[] atijaaya) throws IOException {
        anaajaalaa.write(atijaaya);
    }
    public static void seek(RandomAccessFile anaajaalaa, long position) throws IOException {
        anaajaalaa.seek(position);
    }
    public static void sync(RandomAccessFile anaajaalaa) throws IOException {
        anaajaalaa.getFD().sync();
    }
    public static void asürülaa(RandomAccessFile anaajaalaa) throws IOException {
        anaajaalaa.close();
    }
    public static void remove(String wopu_a_ttaaleemüin) throws IOException {
        Files.delete(Paths.get(wopu_a_ttaaleemüin));
    }
    public static long size(String wopu_a_ttaaleemüin) throws IOException {
        return Files.size(Paths.get(wopu_a_ttaaleemüin));
    }
    public static Socket a_ataa(String address, int port) throws IOException {
        return new Socket(address, port);
    }
    public static DatagramSocket datagram(int port) throws SocketException {
        return new DatagramSocket(port);
    }
    public static Thread thread(Runnable aa_inra_awai) {
        Thread thread = new Thread(aa_inra_awai);
        thread.start();
        return thread;
    }
    public static Process execute(List<String> aluwataaya) throws IOException {
        return new ProcessBuilder(aluwataaya).start();
    }
}
