// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.MYT.l_sw;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class ShughuliZaMfumo {
    private ShughuliZaMfumo() { }
    public static RandomAccessFile funguaFaili(String njia, String haliYaKufungua) throws IOException {
        return new RandomAccessFile(njia, haliYaKufungua);
    }
    public static int somaBaiti(RandomAccessFile faili, byte[] dataZaBaiti) throws IOException {
        return faili.read(dataZaBaiti);
    }
    public static void andikaBaiti(RandomAccessFile faili, byte[] dataZaBaiti) throws IOException {
        faili.write(dataZaBaiti);
    }
    public static void wekaNafasiYaFaili(RandomAccessFile faili, long nafasiKatikaFaili) throws IOException {
        faili.seek(nafasiKatikaFaili);
    }
    public static void landanishaFaili(RandomAccessFile faili) throws IOException {
        faili.getFD().sync();
    }
    public static void funga(RandomAccessFile faili) throws IOException {
        faili.close();
    }
    public static void Futa_faili(String njia) throws IOException {
        Files.delete(Paths.get(njia));
    }
    public static long Ukubwa(String njia) throws IOException {
        return Files.size(Paths.get(njia));
    }
    public static Socket unganisha(String anwani, int nambaYaMlango) throws IOException {
        return new Socket(anwani, nambaYaMlango);
    }
    public static DatagramSocket funguaSoketiYaDatagramu(int nambaYaMlango) throws SocketException {
        return new DatagramSocket(nambaYaMlango);
    }
    public static Thread anzishaUzi(Runnable kitendo) {
        Thread anzishaUzi = new Thread(kitendo);
        anzishaUzi.start();
        return anzishaUzi;
    }
    public static Process tekelezaAmri(List<String> amri) throws IOException {
        return new ProcessBuilder(amri).start();
    }
}
