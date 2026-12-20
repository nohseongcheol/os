// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.IND.l_kok;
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
    public static RandomAccessFile open(String पाथ, String mode) throws IOException {
        return new RandomAccessFile(पाथ, mode);
    }
    public static int read(RandomAccessFile फायल, byte[] डेटा) throws IOException {
        return फायल.read(डेटा);
    }
    public static void बरोवचें(RandomAccessFile फायल, byte[] डेटा) throws IOException {
        फायल.write(डेटा);
    }
    public static void seek(RandomAccessFile फायल, long position) throws IOException {
        फायल.seek(position);
    }
    public static void sync(RandomAccessFile फायल) throws IOException {
        फायल.getFD().sync();
    }
    public static void close(RandomAccessFile फायल) throws IOException {
        फायल.close();
    }
    public static void remove(String पाथ) throws IOException {
        Files.delete(Paths.get(पाथ));
    }
    public static long size(String पाथ) throws IOException {
        return Files.size(Paths.get(पाथ));
    }
    public static Socket connect(String address, int port) throws IOException {
        return new Socket(address, port);
    }
    public static DatagramSocket datagram(int port) throws SocketException {
        return new DatagramSocket(port);
    }
    public static Thread thread(Runnable कृती) {
        Thread thread = new Thread(कृती);
        thread.start();
        return thread;
    }
    public static Process execute(List<String> आदेश) throws IOException {
        return new ProcessBuilder(आदेश).start();
    }
}
