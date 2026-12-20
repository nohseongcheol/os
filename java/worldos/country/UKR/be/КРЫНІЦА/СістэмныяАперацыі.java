// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.UKR.l_be;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class СістэмныяАперацыі {
    private СістэмныяАперацыі() { }
    public static RandomAccessFile Адкрыць(String ШЛЯХ, String Рэжым) throws IOException {
        return new RandomAccessFile(ШЛЯХ, Рэжым);
    }
    public static int Чытанне(RandomAccessFile Файл, byte[] дадзеныя) throws IOException {
        return Файл.read(дадзеныя);
    }
    public static void Запіс(RandomAccessFile Файл, byte[] дадзеныя) throws IOException {
        Файл.write(дадзеныя);
    }
    public static void задацьПазіцыюЎФайле(RandomAccessFile Файл, long Пазіцыя) throws IOException {
        Файл.seek(Пазіцыя);
    }
    public static void сінхранізавацьФайл(RandomAccessFile Файл) throws IOException {
        Файл.getFD().sync();
    }
    public static void Закрыць(RandomAccessFile Файл) throws IOException {
        Файл.close();
    }
    public static void Выдаліць(String ШЛЯХ) throws IOException {
        Files.delete(Paths.get(ШЛЯХ));
    }
    public static long Памер(String ШЛЯХ) throws IOException {
        return Files.size(Paths.get(ШЛЯХ));
    }
    public static Socket Злучыцца(String сеткавыАдрас, int Порт) throws IOException {
        return new Socket(сеткавыАдрас, Порт);
    }
    public static DatagramSocket адкрыцьСокетДатаграм(int Порт) throws SocketException {
        return new DatagramSocket(Порт);
    }
    public static Thread запусціцьПаток(Runnable Дзеянне) {
        Thread запусціцьПаток = new Thread(Дзеянне);
        запусціцьПаток.start();
        return запусціцьПаток;
    }
    public static Process Выкананне(List<String> Загад) throws IOException {
        return new ProcessBuilder(Загад).start();
    }
}
