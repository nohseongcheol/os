// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.BOL.l_qu;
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
    public static int read(RandomAccessFile Rikcha, byte[] data) throws IOException {
        return Rikcha.read(data);
    }
    public static void write(RandomAccessFile Rikcha, byte[] data) throws IOException {
        Rikcha.write(data);
    }
    public static void seek(RandomAccessFile Rikcha, long position) throws IOException {
        Rikcha.seek(position);
    }
    public static void sync(RandomAccessFile Rikcha) throws IOException {
        Rikcha.getFD().sync();
    }
    public static void close(RandomAccessFile Rikcha) throws IOException {
        Rikcha.close();
    }
    public static void Willañiqita_qulluy(String path) throws IOException {
        Files.delete(Paths.get(path));
    }
    public static long Hatun_kay(String path) throws IOException {
        return Files.size(Paths.get(path));
    }
    public static Socket connect(String address, int yaykuna) throws IOException {
        return new Socket(address, yaykuna);
    }
    public static DatagramSocket datagram(int yaykuna) throws SocketException {
        return new DatagramSocket(yaykuna);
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
