// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.MRT.l_wo;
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
    public static RandomAccessFile open(String Yoonu_jëmale, String mode) throws IOException {
        return new RandomAccessFile(Yoonu_jëmale, mode);
    }
    public static int read(RandomAccessFile bara_denc, byte[] mbir) throws IOException {
        return bara_denc.read(mbir);
    }
    public static void biir(RandomAccessFile bara_denc, byte[] mbir) throws IOException {
        bara_denc.write(mbir);
    }
    public static void seek(RandomAccessFile bara_denc, long position) throws IOException {
        bara_denc.seek(position);
    }
    public static void sync(RandomAccessFile bara_denc) throws IOException {
        bara_denc.getFD().sync();
    }
    public static void close(RandomAccessFile bara_denc) throws IOException {
        bara_denc.close();
    }
    public static void Far_bii_dencukaay(String Yoonu_jëmale) throws IOException {
        Files.delete(Paths.get(Yoonu_jëmale));
    }
    public static long Dayoo(String Yoonu_jëmale) throws IOException {
        return Files.size(Paths.get(Yoonu_jëmale));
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
    public static Process execute(List<String> ndigel) throws IOException {
        return new ProcessBuilder(ndigel).start();
    }
}
