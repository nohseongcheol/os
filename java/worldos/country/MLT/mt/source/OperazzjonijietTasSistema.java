// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.MLT.l_mt;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class OperazzjonijietTasSistema {
    private OperazzjonijietTasSistema() { }
    public static RandomAccessFile open(String mogħdija, String mode) throws IOException {
        return new RandomAccessFile(mogħdija, mode);
    }
    public static int aqraBytes(RandomAccessFile fajl, byte[] data) throws IOException {
        return fajl.read(data);
    }
    public static void iktebBytes(RandomAccessFile fajl, byte[] data) throws IOException {
        fajl.write(data);
    }
    public static void issettjaPożizzjoniFilFajl(RandomAccessFile fajl, long position) throws IOException {
        fajl.seek(position);
    }
    public static void issinkronizzaFajl(RandomAccessFile fajl) throws IOException {
        fajl.getFD().sync();
    }
    public static void close(RandomAccessFile fajl) throws IOException {
        fajl.close();
    }
    public static void Ħassar_il_fajl(String mogħdija) throws IOException {
        Files.delete(Paths.get(mogħdija));
    }
    public static long Daqs(String mogħdija) throws IOException {
        return Files.size(Paths.get(mogħdija));
    }
    public static Socket connect(String address, int port) throws IOException {
        return new Socket(address, port);
    }
    public static DatagramSocket datagram(int port) throws SocketException {
        return new DatagramSocket(port);
    }
    public static Thread thread(Runnable azzjoni) {
        Thread thread = new Thread(azzjoni);
        thread.start();
        return thread;
    }
    public static Process execute(List<String> kmand) throws IOException {
        return new ProcessBuilder(kmand).start();
    }
}
