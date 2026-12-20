// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.POL.l_lt;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class SistemosVeiksmai {
    private SistemosVeiksmai() { }
    public static RandomAccessFile Atverti(String KELIAS, String Veiksena) throws IOException {
        return new RandomAccessFile(KELIAS, Veiksena);
    }
    public static int Skaitymas(RandomAccessFile Failas, byte[] duomenys) throws IOException {
        return Failas.read(duomenys);
    }
    public static void Rašymas(RandomAccessFile Failas, byte[] duomenys) throws IOException {
        Failas.write(duomenys);
    }
    public static void nustatytiFailoPoziciją(RandomAccessFile Failas, long Pozicija) throws IOException {
        Failas.seek(Pozicija);
    }
    public static void sinchronizuotiFailą(RandomAccessFile Failas) throws IOException {
        Failas.getFD().sync();
    }
    public static void Užverti(RandomAccessFile Failas) throws IOException {
        Failas.close();
    }
    public static void Šalinti(String KELIAS) throws IOException {
        Files.delete(Paths.get(KELIAS));
    }
    public static long Dydis(String KELIAS) throws IOException {
        return Files.size(Paths.get(KELIAS));
    }
    public static Socket Prisijungti(String tinkloAdresas, int Prievadas) throws IOException {
        return new Socket(tinkloAdresas, Prievadas);
    }
    public static DatagramSocket atvertiDatagramųLizdą(int Prievadas) throws SocketException {
        return new DatagramSocket(Prievadas);
    }
    public static Thread paleistiGiją(Runnable Veiksmas) {
        Thread paleistiGiją = new Thread(Veiksmas);
        paleistiGiją.start();
        return paleistiGiją;
    }
    public static Process Vykdyti(List<String> Komanda) throws IOException {
        return new ProcessBuilder(Komanda).start();
    }
}
