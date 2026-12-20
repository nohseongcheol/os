// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.USA.l_chr;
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
    public static RandomAccessFile open(String ᎠᏍᏓᏩᏛᏍᏗ, String mode) throws IOException {
        return new RandomAccessFile(ᎠᏍᏓᏩᏛᏍᏗ, mode);
    }
    public static int read(RandomAccessFile ᎠᏍᏆᏂᎪᏙᏗ, byte[] ᎦᏟᏌᏅᎯ) throws IOException {
        return ᎠᏍᏆᏂᎪᏙᏗ.read(ᎦᏟᏌᏅᎯ);
    }
    public static void ᎪᏪᎶᏗ(RandomAccessFile ᎠᏍᏆᏂᎪᏙᏗ, byte[] ᎦᏟᏌᏅᎯ) throws IOException {
        ᎠᏍᏆᏂᎪᏙᏗ.write(ᎦᏟᏌᏅᎯ);
    }
    public static void seek(RandomAccessFile ᎠᏍᏆᏂᎪᏙᏗ, long position) throws IOException {
        ᎠᏍᏆᏂᎪᏙᏗ.seek(position);
    }
    public static void sync(RandomAccessFile ᎠᏍᏆᏂᎪᏙᏗ) throws IOException {
        ᎠᏍᏆᏂᎪᏙᏗ.getFD().sync();
    }
    public static void ᎯᏍᏚᎲᎦ(RandomAccessFile ᎠᏍᏆᏂᎪᏙᏗ) throws IOException {
        ᎠᏍᏆᏂᎪᏙᏗ.close();
    }
    public static void remove(String ᎠᏍᏓᏩᏛᏍᏗ) throws IOException {
        Files.delete(Paths.get(ᎠᏍᏓᏩᏛᏍᏗ));
    }
    public static long ᎢᎩᏓ(String ᎠᏍᏓᏩᏛᏍᏗ) throws IOException {
        return Files.size(Paths.get(ᎠᏍᏓᏩᏛᏍᏗ));
    }
    public static Socket connect(String address, int port) throws IOException {
        return new Socket(address, port);
    }
    public static DatagramSocket datagram(int port) throws SocketException {
        return new DatagramSocket(port);
    }
    public static Thread thread(Runnable ᎠᏛᏁᎵᏓ) {
        Thread thread = new Thread(ᎠᏛᏁᎵᏓ);
        thread.start();
        return thread;
    }
    public static Process execute(List<String> ᎤᏁᏤᎸᎩ) throws IOException {
        return new ProcessBuilder(ᎤᏁᏤᎸᎩ).start();
    }
}
