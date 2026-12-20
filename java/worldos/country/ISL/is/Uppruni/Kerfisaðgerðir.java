// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ISL.l_is;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class Kerfisaðgerðir {
    private Kerfisaðgerðir() { }
    public static RandomAccessFile Opna(String SLÓÐ, String Hamur) throws IOException {
        return new RandomAccessFile(SLÓÐ, Hamur);
    }
    public static int Lestur(RandomAccessFile Skrá, byte[] gögn) throws IOException {
        return Skrá.read(gögn);
    }
    public static void Skrift(RandomAccessFile Skrá, byte[] gögn) throws IOException {
        Skrá.write(gögn);
    }
    public static void stillaSkráarstöðu(RandomAccessFile Skrá, long Staðsetning) throws IOException {
        Skrá.seek(Staðsetning);
    }
    public static void samstillaSkrá(RandomAccessFile Skrá) throws IOException {
        Skrá.getFD().sync();
    }
    public static void Loka(RandomAccessFile Skrá) throws IOException {
        Skrá.close();
    }
    public static void Fjarlægja(String SLÓÐ) throws IOException {
        Files.delete(Paths.get(SLÓÐ));
    }
    public static long Stærð(String SLÓÐ) throws IOException {
        return Files.size(Paths.get(SLÓÐ));
    }
    public static Socket Tengjast(String netfangVélar, int gáttarnúmer) throws IOException {
        return new Socket(netfangVélar, gáttarnúmer);
    }
    public static DatagramSocket opnaGagnaskeytissökkul(int gáttarnúmer) throws SocketException {
        return new DatagramSocket(gáttarnúmer);
    }
    public static Thread ræsaÞráð(Runnable Aðgerð) {
        Thread ræsaÞráð = new Thread(Aðgerð);
        ræsaÞráð.start();
        return ræsaÞráð;
    }
    public static Process Keyra(List<String> Skipun) throws IOException {
        return new ProcessBuilder(Skipun).start();
    }
}
