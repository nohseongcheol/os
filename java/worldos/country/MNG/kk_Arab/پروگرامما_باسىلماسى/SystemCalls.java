// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.MNG.l_kk_Arab;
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
    public static int read(RandomAccessFile فايل_بەتى, byte[] data) throws IOException {
        return فايل_بەتى.read(data);
    }
    public static void write(RandomAccessFile فايل_بەتى, byte[] data) throws IOException {
        فايل_بەتى.write(data);
    }
    public static void seek(RandomAccessFile فايل_بەتى, long position) throws IOException {
        فايل_بەتى.seek(position);
    }
    public static void sync(RandomAccessFile فايل_بەتى) throws IOException {
        فايل_بەتى.getFD().sync();
    }
    public static void close(RandomAccessFile فايل_بەتى) throws IOException {
        فايل_بەتى.close();
    }
    public static void فايلدى_جويۋ(String path) throws IOException {
        Files.delete(Paths.get(path));
    }
    public static long مولشەرى(String path) throws IOException {
        return Files.size(Paths.get(path));
    }
    public static Socket connect(String address, int كومپيۋتەر_پورتى) throws IOException {
        return new Socket(address, كومپيۋتەر_پورتى);
    }
    public static DatagramSocket datagram(int كومپيۋتەر_پورتى) throws SocketException {
        return new DatagramSocket(كومپيۋتەر_پورتى);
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
