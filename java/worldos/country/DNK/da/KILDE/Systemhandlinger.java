// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.DNK.l_da;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class Systemhandlinger {
    private Systemhandlinger() { }
    public static RandomAccessFile Åbn(String Sti, String Tilstand) throws IOException {
        return new RandomAccessFile(Sti, Tilstand);
    }
    public static int Læse(RandomAccessFile Fil, byte[] bytedata) throws IOException {
        return Fil.read(bytedata);
    }
    public static void Skrive(RandomAccessFile Fil, byte[] bytedata) throws IOException {
        Fil.write(bytedata);
    }
    public static void sætFilposition(RandomAccessFile Fil, long Placering) throws IOException {
        Fil.seek(Placering);
    }
    public static void synkroniserFil(RandomAccessFile Fil) throws IOException {
        Fil.getFD().sync();
    }
    public static void Luk(RandomAccessFile Fil) throws IOException {
        Fil.close();
    }
    public static void Fjern(String Sti) throws IOException {
        Files.delete(Paths.get(Sti));
    }
    public static long Størrelse(String Sti) throws IOException {
        return Files.size(Paths.get(Sti));
    }
    public static Socket Tilslut(String netværksadresse, int portnummer) throws IOException {
        return new Socket(netværksadresse, portnummer);
    }
    public static DatagramSocket åbnDatagramsokkel(int portnummer) throws SocketException {
        return new DatagramSocket(portnummer);
    }
    public static Thread startTråd(Runnable Handling) {
        Thread startTråd = new Thread(Handling);
        startTråd.start();
        return startTråd;
    }
    public static Process Kør(List<String> Kommando) throws IOException {
        return new ProcessBuilder(Kommando).start();
    }
}
