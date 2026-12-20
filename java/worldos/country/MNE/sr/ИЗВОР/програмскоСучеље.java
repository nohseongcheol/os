// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.MNE.l_sr;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class програмскоСучеље {
    private програмскоСучеље() { }
    public static RandomAccessFile Отвори(String ПУТАЊА, String Начин_рада) throws IOException {
        return new RandomAccessFile(ПУТАЊА, Начин_рада);
    }
    public static int Чита(RandomAccessFile Датотека, byte[] бајтовиДатотеке) throws IOException {
        return Датотека.read(бајтовиДатотеке);
    }
    public static void Пише(RandomAccessFile Датотека, byte[] бајтовиДатотеке) throws IOException {
        Датотека.write(бајтовиДатотеке);
    }
    public static void помериПоложајУДатотеци(RandomAccessFile Датотека, long Положај) throws IOException {
        Датотека.seek(Положај);
    }
    public static void потврдиУписНаДиск(RandomAccessFile Датотека) throws IOException {
        Датотека.getFD().sync();
    }
    public static void Затворен(RandomAccessFile Датотека) throws IOException {
        Датотека.close();
    }
    public static void Уклони(String ПУТАЊА) throws IOException {
        Files.delete(Paths.get(ПУТАЊА));
    }
    public static long Величина(String ПУТАЊА) throws IOException {
        return Files.size(Paths.get(ПУТАЊА));
    }
    public static Socket Повежи_се(String мрежнаАдреса, int Порт) throws IOException {
        return new Socket(мрежнаАдреса, Порт);
    }
    public static DatagramSocket прикључакЗаДатаграме(int Порт) throws SocketException {
        return new DatagramSocket(Порт);
    }
    public static Thread Нит(Runnable радња) {
        Thread Нит = new Thread(радња);
        Нит.start();
        return Нит;
    }
    public static Process Изврши(List<String> Наредба) throws IOException {
        return new ProcessBuilder(Наредба).start();
    }
}
