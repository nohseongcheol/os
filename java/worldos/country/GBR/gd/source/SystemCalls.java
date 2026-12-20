// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.GBR.l_gd;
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
    public static RandomAccessFile Fosgail(String Slighe, String mode) throws IOException {
        return new RandomAccessFile(Slighe, mode);
    }
    public static int read(RandomAccessFile faidhle, byte[] dàta) throws IOException {
        return faidhle.read(dàta);
    }
    public static void sgrìobh(RandomAccessFile faidhle, byte[] dàta) throws IOException {
        faidhle.write(dàta);
    }
    public static void seek(RandomAccessFile faidhle, long position) throws IOException {
        faidhle.seek(position);
    }
    public static void sync(RandomAccessFile faidhle) throws IOException {
        faidhle.getFD().sync();
    }
    public static void close(RandomAccessFile faidhle) throws IOException {
        faidhle.close();
    }
    public static void Thoir_air_falbh(String Slighe) throws IOException {
        Files.delete(Paths.get(Slighe));
    }
    public static long Meud(String Slighe) throws IOException {
        return Files.size(Paths.get(Slighe));
    }
    public static Socket connect(String address, int port) throws IOException {
        return new Socket(address, port);
    }
    public static DatagramSocket datagram(int port) throws SocketException {
        return new DatagramSocket(port);
    }
    public static Thread thread(Runnable Gnìomh) {
        Thread thread = new Thread(Gnìomh);
        thread.start();
        return thread;
    }
    public static Process Ruith(List<String> àithne) throws IOException {
        return new ProcessBuilder(àithne).start();
    }
}
