// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.TUR.l_az;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class proqramİnterfeysi {
    private proqramİnterfeysi() { }
    public static RandomAccessFile Aç(String Cığır, String Mod) throws IOException {
        return new RandomAccessFile(Cığır, Mod);
    }
    public static int Oxuma(RandomAccessFile FAYL, byte[] verilənlər) throws IOException {
        return FAYL.read(verilənlər);
    }
    public static void Yazma(RandomAccessFile FAYL, byte[] verilənlər) throws IOException {
        FAYL.write(verilənlər);
    }
    public static void faylMövqeyiniDəyiş(RandomAccessFile FAYL, long fayldakıMövqe) throws IOException {
        FAYL.seek(fayldakıMövqe);
    }
    public static void yazınıDiskəKöçür(RandomAccessFile FAYL) throws IOException {
        FAYL.getFD().sync();
    }
    public static void Bağla(RandomAccessFile FAYL) throws IOException {
        FAYL.close();
    }
    public static void Çıxart(String Cığır) throws IOException {
        Files.delete(Paths.get(Cığır));
    }
    public static long Böyüklük(String Cığır) throws IOException {
        return Files.size(Paths.get(Cığır));
    }
    public static Socket Bağlan(String şəbəkəÜnvanı, int Qapı) throws IOException {
        return new Socket(şəbəkəÜnvanı, Qapı);
    }
    public static DatagramSocket dataqramSoketi(int Qapı) throws SocketException {
        return new DatagramSocket(Qapı);
    }
    public static Thread icraAxını(Runnable Gedişat) {
        Thread icraAxını = new Thread(Gedişat);
        icraAxını.start();
        return icraAxını;
    }
    public static Process prosesiİcraEt(List<String> Əmr) throws IOException {
        return new ProcessBuilder(Əmr).start();
    }
}
