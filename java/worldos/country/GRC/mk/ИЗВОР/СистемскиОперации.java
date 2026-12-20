// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.GRC.l_mk;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class СистемскиОперации {
    private СистемскиОперации() { }
    public static RandomAccessFile Отвори(String ПАТЕКА, String Режим) throws IOException {
        return new RandomAccessFile(ПАТЕКА, Режим);
    }
    public static int Читај(RandomAccessFile Датотека, byte[] податоци) throws IOException {
        return Датотека.read(податоци);
    }
    public static void Запиши(RandomAccessFile Датотека, byte[] податоци) throws IOException {
        Датотека.write(податоци);
    }
    public static void поставиПозицијаВоДатотеката(RandomAccessFile Датотека, long Позиција) throws IOException {
        Датотека.seek(Позиција);
    }
    public static void синхронизирајДатотека(RandomAccessFile Датотека) throws IOException {
        Датотека.getFD().sync();
    }
    public static void Затвори(RandomAccessFile Датотека) throws IOException {
        Датотека.close();
    }
    public static void Отстрани(String ПАТЕКА) throws IOException {
        Files.delete(Paths.get(ПАТЕКА));
    }
    public static long Големина(String ПАТЕКА) throws IOException {
        return Files.size(Paths.get(ПАТЕКА));
    }
    public static Socket Врзи_се(String мрежна_адреса, int Порта) throws IOException {
        return new Socket(мрежна_адреса, Порта);
    }
    public static DatagramSocket приклучокЗаДатаграми(int Порта) throws SocketException {
        return new DatagramSocket(Порта);
    }
    public static Thread нишкаНаИзвршување(Runnable Дејство) {
        Thread нишкаНаИзвршување = new Thread(Дејство);
        нишкаНаИзвршување.start();
        return нишкаНаИзвршување;
    }
    public static Process Изврши(List<String> Команда) throws IOException {
        return new ProcessBuilder(Команда).start();
    }
}
