// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.SOM.l_so;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class HawlahaNidaamka {
    private HawlahaNidaamka() { }
    public static RandomAccessFile furFaylka(String jidkaFaylka, String habkaFurista) throws IOException {
        return new RandomAccessFile(jidkaFaylka, habkaFurista);
    }
    public static int akhriBaytyada(RandomAccessFile Fayl, byte[] xogBaytyoAh) throws IOException {
        return Fayl.read(xogBaytyoAh);
    }
    public static void qorBaytyada(RandomAccessFile Fayl, byte[] xogBaytyoAh) throws IOException {
        Fayl.write(xogBaytyoAh);
    }
    public static void rarBooskaFaylka(RandomAccessFile Fayl, long booskaFaylka) throws IOException {
        Fayl.seek(booskaFaylka);
    }
    public static void kuQorKaydkaJoogtadaAh(RandomAccessFile Fayl) throws IOException {
        Fayl.getFD().sync();
    }
    public static void xirFaylka(RandomAccessFile Fayl) throws IOException {
        Fayl.close();
    }
    public static void Tirtir_fayl(String jidkaFaylka) throws IOException {
        Files.delete(Paths.get(jidkaFaylka));
    }
    public static long cabbirkaFaylka(String jidkaFaylka) throws IOException {
        return Files.size(Paths.get(jidkaFaylka));
    }
    public static Socket kuXidhMartigeliyaha(String cinwaankaShabakadda, int lambarkaDekedda) throws IOException {
        return new Socket(cinwaankaShabakadda, lambarkaDekedda);
    }
    public static DatagramSocket furGodkaXirmooyinkaXogta(int lambarkaDekedda) throws SocketException {
        return new DatagramSocket(lambarkaDekedda);
    }
    public static Thread bilowDuntaFulinta(Runnable fal) {
        Thread bilowDuntaFulinta = new Thread(fal);
        bilowDuntaFulinta.start();
        return bilowDuntaFulinta;
    }
    public static Process fuliAmar(List<String> amar) throws IOException {
        return new ProcessBuilder(amar).start();
    }
}
