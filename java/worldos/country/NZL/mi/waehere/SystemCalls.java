// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.NZL.l_mi;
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
    public static RandomAccessFile Huaki(String ara, String mode) throws IOException {
        return new RandomAccessFile(ara, mode);
    }
    public static int Pānuitia(RandomAccessFile Kōnae, byte[] raraunga) throws IOException {
        return Kōnae.read(raraunga);
    }
    public static void Tuhia(RandomAccessFile Kōnae, byte[] raraunga) throws IOException {
        Kōnae.write(raraunga);
    }
    public static void seek(RandomAccessFile Kōnae, long position) throws IOException {
        Kōnae.seek(position);
    }
    public static void sync(RandomAccessFile Kōnae) throws IOException {
        Kōnae.getFD().sync();
    }
    public static void Kati(RandomAccessFile Kōnae) throws IOException {
        Kōnae.close();
    }
    public static void Tangohia(String ara) throws IOException {
        Files.delete(Paths.get(ara));
    }
    public static long Rahi(String ara) throws IOException {
        return Files.size(Paths.get(ara));
    }
    public static Socket connect(String address, int port) throws IOException {
        return new Socket(address, port);
    }
    public static DatagramSocket datagram(int port) throws SocketException {
        return new DatagramSocket(port);
    }
    public static Thread thread(Runnable hohenga) {
        Thread thread = new Thread(hohenga);
        thread.start();
        return thread;
    }
    public static Process execute(List<String> tono) throws IOException {
        return new ProcessBuilder(tono).start();
    }
}
