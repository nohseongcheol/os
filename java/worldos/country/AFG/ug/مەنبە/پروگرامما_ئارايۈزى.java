// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.AFG.l_ug;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class پروگرامما_ئارايۈزى {
    private پروگرامما_ئارايۈزى() { }
    public static RandomAccessFile ئاچ(String يول, String ھالىتى) throws IOException {
        return new RandomAccessFile(يول, ھالىتى);
    }
    public static int ئوقۇ(RandomAccessFile ھۆججەت, byte[] مەلۇمات) throws IOException {
        return ھۆججەت.read(مەلۇمات);
    }
    public static void ياز(RandomAccessFile ھۆججەت, byte[] مەلۇمات) throws IOException {
        ھۆججەت.write(مەلۇمات);
    }
    public static void ھۆججەتتىكى_ئورۇننى_يۆتكە(RandomAccessFile ھۆججەت, long ئورۇن) throws IOException {
        ھۆججەت.seek(ئورۇن);
    }
    public static void يېزىشنى_دىسكىغا_مۇقىملاشتۇر(RandomAccessFile ھۆججەت) throws IOException {
        ھۆججەت.getFD().sync();
    }
    public static void ياپ(RandomAccessFile ھۆججەت) throws IOException {
        ھۆججەت.close();
    }
    public static void چىقىرىۋەت(String يول) throws IOException {
        Files.delete(Paths.get(يول));
    }
    public static long چوڭلۇقى(String يول) throws IOException {
        return Files.size(Paths.get(يول));
    }
    public static Socket ئۇلا(String تور_ئادرېسى, int ئېغىز) throws IOException {
        return new Socket(تور_ئادرېسى, ئېغىز);
    }
    public static DatagramSocket سانلىق_مەلۇمات_بوغچىسى_ئېغىزى(int ئېغىز) throws SocketException {
        return new DatagramSocket(ئېغىز);
    }
    public static Thread ئىجرا_تارماق_جەريانى(Runnable مەشغۇلات) {
        Thread ئىجرا_تارماق_جەريانى = new Thread(مەشغۇلات);
        ئىجرا_تارماق_جەريانى.start();
        return ئىجرا_تارماق_جەريانى;
    }
    public static Process ئىجرا_قىل(List<String> بۇيرۇق) throws IOException {
        return new ProcessBuilder(بۇيرۇق).start();
    }
}
