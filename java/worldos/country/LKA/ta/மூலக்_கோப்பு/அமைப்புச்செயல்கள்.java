// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.LKA.l_ta;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class அமைப்புச்செயல்கள் {
    private அமைப்புச்செயல்கள்() { }
    public static RandomAccessFile திற(String பாதை_2, String முறைமை) throws IOException {
        return new RandomAccessFile(பாதை_2, முறைமை);
    }
    public static int படி(RandomAccessFile கோப்பின்_பெயர், byte[] தரவு) throws IOException {
        return கோப்பின்_பெயர்.read(தரவு);
    }
    public static void எழுது(RandomAccessFile கோப்பின்_பெயர், byte[] தரவு) throws IOException {
        கோப்பின்_பெயர்.write(தரவு);
    }
    public static void கோப்புநிலையைமாற்று(RandomAccessFile கோப்பின்_பெயர், long இடம்) throws IOException {
        கோப்பின்_பெயர்.seek(இடம்);
    }
    public static void கோப்பைஒத்திசை(RandomAccessFile கோப்பின்_பெயர்) throws IOException {
        கோப்பின்_பெயர்.getFD().sync();
    }
    public static void மூடு(RandomAccessFile கோப்பின்_பெயர்) throws IOException {
        கோப்பின்_பெயர்.close();
    }
    public static void நீக்கு(String பாதை_2) throws IOException {
        Files.delete(Paths.get(பாதை_2));
    }
    public static long அளவு(String பாதை_2) throws IOException {
        return Files.size(Paths.get(பாதை_2));
    }
    public static Socket இணைக்க(String பிணையமுகவரி, int துறை) throws IOException {
        return new Socket(பிணையமுகவரி, துறை);
    }
    public static DatagramSocket தரவுத்தொகுதிக்கானசாக்கெட்டைத்திற(int துறை) throws SocketException {
        return new DatagramSocket(துறை);
    }
    public static Thread செயலிழையைத்தொடங்கு(Runnable செயல்) {
        Thread செயலிழையைத்தொடங்கு = new Thread(செயல்);
        செயலிழையைத்தொடங்கு.start();
        return செயலிழையைத்தொடங்கு;
    }
    public static Process செயற்படுத்துக(List<String> கட்டளை) throws IOException {
        return new ProcessBuilder(கட்டளை).start();
    }
}
