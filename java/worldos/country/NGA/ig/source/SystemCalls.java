// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.NGA.l_ig;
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
    public static RandomAccessFile Mepee(String ụzọ_ozi, String mode) throws IOException {
        return new RandomAccessFile(ụzọ_ozi, mode);
    }
    public static int Wepụta_ọzi(RandomAccessFile Faịlụ, byte[] datà) throws IOException {
        return Faịlụ.read(datà);
    }
    public static void Chekwaa_ozi(RandomAccessFile Faịlụ, byte[] datà) throws IOException {
        Faịlụ.write(datà);
    }
    public static void seek(RandomAccessFile Faịlụ, long position) throws IOException {
        Faịlụ.seek(position);
    }
    public static void sync(RandomAccessFile Faịlụ) throws IOException {
        Faịlụ.getFD().sync();
    }
    public static void Mechie(RandomAccessFile Faịlụ) throws IOException {
        Faịlụ.close();
    }
    public static void Wepụ(String ụzọ_ozi) throws IOException {
        Files.delete(Paths.get(ụzọ_ozi));
    }
    public static long Ụhara(String ụzọ_ozi) throws IOException {
        return Files.size(Paths.get(ụzọ_ozi));
    }
    public static Socket Banye(String address, int port) throws IOException {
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
    public static Process execute(List<String> Ntiiwu) throws IOException {
        return new ProcessBuilder(Ntiiwu).start();
    }
}
