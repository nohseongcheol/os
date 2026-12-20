// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ETH.l_ti;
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
    public static RandomAccessFile open(String መገዲ, String mode) throws IOException {
        return new RandomAccessFile(መገዲ, mode);
    }
    public static int read(RandomAccessFile ፋይል, byte[] ሓበሬታ) throws IOException {
        return ፋይል.read(ሓበሬታ);
    }
    public static void ጸሓፍ(RandomAccessFile ፋይል, byte[] ሓበሬታ) throws IOException {
        ፋይል.write(ሓበሬታ);
    }
    public static void seek(RandomAccessFile ፋይል, long position) throws IOException {
        ፋይል.seek(position);
    }
    public static void sync(RandomAccessFile ፋይል) throws IOException {
        ፋይል.getFD().sync();
    }
    public static void ዕጸው(RandomAccessFile ፋይል) throws IOException {
        ፋይል.close();
    }
    public static void ፋይል_ሰርዝ(String መገዲ) throws IOException {
        Files.delete(Paths.get(መገዲ));
    }
    public static long መጠን(String መገዲ) throws IOException {
        return Files.size(Paths.get(መገዲ));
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
    public static Process execute(List<String> ትእዛዝ) throws IOException {
        return new ProcessBuilder(ትእዛዝ).start();
    }
}
