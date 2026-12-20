// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.DNK.l_fo;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class Kervisaðgerðir {
    private Kervisaðgerðir() { }
    public static RandomAccessFile open(String path, String mode) throws IOException {
        return new RandomAccessFile(path, mode);
    }
    public static int lesBýti(RandomAccessFile Fíla, byte[] data) throws IOException {
        return Fíla.read(data);
    }
    public static void skrivaBýti(RandomAccessFile Fíla, byte[] data) throws IOException {
        Fíla.write(data);
    }
    public static void setStøðuÍFílu(RandomAccessFile Fíla, long position) throws IOException {
        Fíla.seek(position);
    }
    public static void samstillaFílu(RandomAccessFile Fíla) throws IOException {
        Fíla.getFD().sync();
    }
    public static void close(RandomAccessFile Fíla) throws IOException {
        Fíla.close();
    }
    public static void Tak_burtur(String path) throws IOException {
        Files.delete(Paths.get(path));
    }
    public static long Stødd(String path) throws IOException {
        return Files.size(Paths.get(path));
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
    public static Process execute(List<String> Stýriboð) throws IOException {
        return new ProcessBuilder(Stýriboð).start();
    }
}
