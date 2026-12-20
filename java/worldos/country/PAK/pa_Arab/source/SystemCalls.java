// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.PAK.l_pa_Arab;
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
    public static RandomAccessFile open(String راہ, String mode) throws IOException {
        return new RandomAccessFile(راہ, mode);
    }
    public static int read(RandomAccessFile فائل, byte[] کوائف) throws IOException {
        return فائل.read(کوائف);
    }
    public static void لکھو(RandomAccessFile فائل, byte[] کوائف) throws IOException {
        فائل.write(کوائف);
    }
    public static void seek(RandomAccessFile فائل, long position) throws IOException {
        فائل.seek(position);
    }
    public static void sync(RandomAccessFile فائل) throws IOException {
        فائل.getFD().sync();
    }
    public static void بند_کرو(RandomAccessFile فائل) throws IOException {
        فائل.close();
    }
    public static void remove(String راہ) throws IOException {
        Files.delete(Paths.get(راہ));
    }
    public static long size(String راہ) throws IOException {
        return Files.size(Paths.get(راہ));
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
    public static Process execute(List<String> حکم) throws IOException {
        return new ProcessBuilder(حکم).start();
    }
}
