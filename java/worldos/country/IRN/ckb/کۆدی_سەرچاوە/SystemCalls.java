// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.IRN.l_ckb;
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
    public static RandomAccessFile ـبیکەرەوە(String گوزەر, String mode) throws IOException {
        return new RandomAccessFile(گوزەر, mode);
    }
    public static int read(RandomAccessFile فایل, byte[] دەیتا) throws IOException {
        return فایل.read(دەیتا);
    }
    public static void ڕایت_کردن(RandomAccessFile فایل, byte[] دەیتا) throws IOException {
        فایل.write(دەیتا);
    }
    public static void seek(RandomAccessFile فایل, long position) throws IOException {
        فایل.seek(position);
    }
    public static void sync(RandomAccessFile فایل) throws IOException {
        فایل.getFD().sync();
    }
    public static void داخستن(RandomAccessFile فایل) throws IOException {
        فایل.close();
    }
    public static void سڕینەوەی_پەڕگە(String گوزەر) throws IOException {
        Files.delete(Paths.get(گوزەر));
    }
    public static long قەبارە(String گوزەر) throws IOException {
        return Files.size(Paths.get(گوزەر));
    }
    public static Socket connect(String address, int port) throws IOException {
        return new Socket(address, port);
    }
    public static DatagramSocket datagram(int port) throws SocketException {
        return new DatagramSocket(port);
    }
    public static Thread thread(Runnable کردار) {
        Thread thread = new Thread(کردار);
        thread.start();
        return thread;
    }
    public static Process execute(List<String> فەرمان) throws IOException {
        return new ProcessBuilder(فەرمان).start();
    }
}
