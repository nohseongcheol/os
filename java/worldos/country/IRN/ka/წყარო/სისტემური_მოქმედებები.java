// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.IRN.l_ka;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class სისტემური_მოქმედებები {
    private სისტემური_მოქმედებები() { }
    public static RandomAccessFile გახსნა(String გეზი, String რეჟიმი) throws IOException {
        return new RandomAccessFile(გეზი, რეჟიმი);
    }
    public static int კითხვა(RandomAccessFile ფაილი, byte[] მონაცემები) throws IOException {
        return ფაილი.read(მონაცემები);
    }
    public static void ჩაწერა(RandomAccessFile ფაილი, byte[] მონაცემები) throws IOException {
        ფაილი.write(მონაცემები);
    }
    public static void ფაილში_პოზიციის_დაყენება(RandomAccessFile ფაილი, long პოზიციაფაილში) throws IOException {
        ფაილი.seek(პოზიციაფაილში);
    }
    public static void ფაილის_სინქრონიზაცია(RandomAccessFile ფაილი) throws IOException {
        ფაილი.getFD().sync();
    }
    public static void დახურვა(RandomAccessFile ფაილი) throws IOException {
        ფაილი.close();
    }
    public static void წაშლა(String გეზი) throws IOException {
        Files.delete(Paths.get(გეზი));
    }
    public static long ზომა(String გეზი) throws IOException {
        return Files.size(Paths.get(გეზი));
    }
    public static Socket დაკავშირება(String ქსელისმისამართი, int პორტი) throws IOException {
        return new Socket(ქსელისმისამართი, პორტი);
    }
    public static DatagramSocket დათაგრამისსოკეტისგახსნა(int პორტი) throws SocketException {
        return new DatagramSocket(პორტი);
    }
    public static Thread ნაკადისგაშვება(Runnable ქმედება) {
        Thread ნაკადისგაშვება = new Thread(ქმედება);
        ნაკადისგაშვება.start();
        return ნაკადისგაშვება;
    }
    public static Process შესრულება(List<String> ბრძანება) throws IOException {
        return new ProcessBuilder(ბრძანება).start();
    }
}
