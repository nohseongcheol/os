// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.BIH.l_bs_Cyrl;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class СистемскеОперације {
    private СистемскеОперације() { }
    public static RandomAccessFile open(String пут, String mode) throws IOException {
        return new RandomAccessFile(пут, mode);
    }
    public static int прочитајБајтове(RandomAccessFile фајл, byte[] подаци) throws IOException {
        return фајл.read(подаци);
    }
    public static void упишиБајтове(RandomAccessFile фајл, byte[] подаци) throws IOException {
        фајл.write(подаци);
    }
    public static void поставиПоложајУДатотеци(RandomAccessFile фајл, long position) throws IOException {
        фајл.seek(position);
    }
    public static void синхронизирајДатотеку(RandomAccessFile фајл) throws IOException {
        фајл.getFD().sync();
    }
    public static void затворити(RandomAccessFile фајл) throws IOException {
        фајл.close();
    }
    public static void remove(String пут) throws IOException {
        Files.delete(Paths.get(пут));
    }
    public static long size(String пут) throws IOException {
        return Files.size(Paths.get(пут));
    }
    public static Socket повезати(String address, int port) throws IOException {
        return new Socket(address, port);
    }
    public static DatagramSocket datagram(int port) throws SocketException {
        return new DatagramSocket(port);
    }
    public static Thread thread(Runnable радња) {
        Thread thread = new Thread(радња);
        thread.start();
        return thread;
    }
    public static Process execute(List<String> команда) throws IOException {
        return new ProcessBuilder(команда).start();
    }
}
