// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.FRA.l_ca;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class OperacionsDelSistema {
    private OperacionsDelSistema() { }
    public static RandomAccessFile Obre(String Camí, String modeObertura) throws IOException {
        return new RandomAccessFile(Camí, modeObertura);
    }
    public static int Lectura(RandomAccessFile Fitxer, byte[] dades) throws IOException {
        return Fitxer.read(dades);
    }
    public static void Escriptura(RandomAccessFile Fitxer, byte[] dades) throws IOException {
        Fitxer.write(dades);
    }
    public static void establirPosicióDelFitxer(RandomAccessFile Fitxer, long Posició) throws IOException {
        Fitxer.seek(Posició);
    }
    public static void sincronitzarFitxer(RandomAccessFile Fitxer) throws IOException {
        Fitxer.getFD().sync();
    }
    public static void Tanca(RandomAccessFile Fitxer) throws IOException {
        Fitxer.close();
    }
    public static void Suprimeix(String Camí) throws IOException {
        Files.delete(Paths.get(Camí));
    }
    public static long Mida(String Camí) throws IOException {
        return Files.size(Paths.get(Camí));
    }
    public static Socket Connecta(String Adreça, int númeroDePort) throws IOException {
        return new Socket(Adreça, númeroDePort);
    }
    public static DatagramSocket obrirSòcolDeDatagrames(int númeroDePort) throws SocketException {
        return new DatagramSocket(númeroDePort);
    }
    public static Thread iniciarFil(Runnable Acció) {
        Thread iniciarFil = new Thread(Acció);
        iniciarFil.start();
        return iniciarFil;
    }
    public static Process Executa(List<String> Ordre) throws IOException {
        return new ProcessBuilder(Ordre).start();
    }
}
