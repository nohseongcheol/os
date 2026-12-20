// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.FIN.l_et;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class Süsteemitoimingud {
    private Süsteemitoimingud() { }
    public static RandomAccessFile Ava(String RADA, String Režiim) throws IOException {
        return new RandomAccessFile(RADA, Režiim);
    }
    public static int Lugemine(RandomAccessFile Fail, byte[] andmed) throws IOException {
        return Fail.read(andmed);
    }
    public static void Kirjutamine(RandomAccessFile Fail, byte[] andmed) throws IOException {
        Fail.write(andmed);
    }
    public static void määraFailiasukoht(RandomAccessFile Fail, long Asukoht) throws IOException {
        Fail.seek(Asukoht);
    }
    public static void sünkrooniFail(RandomAccessFile Fail) throws IOException {
        Fail.getFD().sync();
    }
    public static void Suletud(RandomAccessFile Fail) throws IOException {
        Fail.close();
    }
    public static void Eemalda(String RADA) throws IOException {
        Files.delete(Paths.get(RADA));
    }
    public static long Suurus(String RADA) throws IOException {
        return Files.size(Paths.get(RADA));
    }
    public static Socket Ühendu(String võrguaadress, int pordiNumber) throws IOException {
        return new Socket(võrguaadress, pordiNumber);
    }
    public static DatagramSocket avaDatagrammipesa(int pordiNumber) throws SocketException {
        return new DatagramSocket(pordiNumber);
    }
    public static Thread käivitaLõim(Runnable Nimi) {
        Thread käivitaLõim = new Thread(Nimi);
        käivitaLõim.start();
        return käivitaLõim;
    }
    public static Process Käivita(List<String> Käsk) throws IOException {
        return new ProcessBuilder(Käsk).start();
    }
}
