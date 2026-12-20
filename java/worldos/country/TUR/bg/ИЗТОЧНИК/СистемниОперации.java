// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.TUR.l_bg;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class СистемниОперации {
    private СистемниОперации() { }
    public static RandomAccessFile Отваряне(String ПЪТ, String Режим) throws IOException {
        return new RandomAccessFile(ПЪТ, Режим);
    }
    public static int Четене(RandomAccessFile Файл, byte[] данни) throws IOException {
        return Файл.read(данни);
    }
    public static void Писане(RandomAccessFile Файл, byte[] данни) throws IOException {
        Файл.write(данни);
    }
    public static void задайПозицияВъвФайла(RandomAccessFile Файл, long Позиция) throws IOException {
        Файл.seek(Позиция);
    }
    public static void синхронизирайФайла(RandomAccessFile Файл) throws IOException {
        Файл.getFD().sync();
    }
    public static void Затворен(RandomAccessFile Файл) throws IOException {
        Файл.close();
    }
    public static void Премахване(String ПЪТ) throws IOException {
        Files.delete(Paths.get(ПЪТ));
    }
    public static long Размер(String ПЪТ) throws IOException {
        return Files.size(Paths.get(ПЪТ));
    }
    public static Socket Свързване(String мрежовАдрес, int Порт) throws IOException {
        return new Socket(мрежовАдрес, Порт);
    }
    public static DatagramSocket отвориСокетЗаДейтаграми(int Порт) throws SocketException {
        return new DatagramSocket(Порт);
    }
    public static Thread стартирайНишка(Runnable Операция) {
        Thread стартирайНишка = new Thread(Операция);
        стартирайНишка.start();
        return стартирайНишка;
    }
    public static Process Изпълнение(List<String> Команда) throws IOException {
        return new ProcessBuilder(Команда).start();
    }
}
