// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.KHM.l_km;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class ប្រតិបត្តិការប្រព័ន្ធ {
    private ប្រតិបត្តិការប្រព័ន្ធ() { }
    public static RandomAccessFile បើក(String ផ្លូវ, String របៀប) throws IOException {
        return new RandomAccessFile(ផ្លូវ, របៀប);
    }
    public static int អាន(RandomAccessFile ឯកសារ, byte[] ទិន្នន័យ) throws IOException {
        return ឯកសារ.read(ទិន្នន័យ);
    }
    public static void សរសេរ(RandomAccessFile ឯកសារ, byte[] ទិន្នន័យ) throws IOException {
        ឯកសារ.write(ទិន្នន័យ);
    }
    public static void ផ្លាស់ទីក្នុងឯកសារ(RandomAccessFile ឯកសារ, long ទីតាំងក្នុងឯកសារ) throws IOException {
        ឯកសារ.seek(ទីតាំងក្នុងឯកសារ);
    }
    public static void ធ្វើសមកាលកម្មឯកសារ(RandomAccessFile ឯកសារ) throws IOException {
        ឯកសារ.getFD().sync();
    }
    public static void បិទ(RandomAccessFile ឯកសារ) throws IOException {
        ឯកសារ.close();
    }
    public static void យកចេញ(String ផ្លូវ) throws IOException {
        Files.delete(Paths.get(ផ្លូវ));
    }
    public static long ទំហំ(String ផ្លូវ) throws IOException {
        return Files.size(Paths.get(ផ្លូវ));
    }
    public static Socket ភ្ជាប់(String អាសយដ្ឋានបណ្ដាញ, int ច្រក) throws IOException {
        return new Socket(អាសយដ្ឋានបណ្ដាញ, ច្រក);
    }
    public static DatagramSocket បើកសុកខិតដាតាក្រាម(int ច្រក) throws SocketException {
        return new DatagramSocket(ច្រក);
    }
    public static Thread ចាប់ផ្តើមខ្សែស្រឡាយ(Runnable អំពើ) {
        Thread ចាប់ផ្តើមខ្សែស្រឡាយ = new Thread(អំពើ);
        ចាប់ផ្តើមខ្សែស្រឡាយ.start();
        return ចាប់ផ្តើមខ្សែស្រឡាយ;
    }
    public static Process ប្រតិបត្តិ(List<String> ពាក្យ_បញ្ជា) throws IOException {
        return new ProcessBuilder(ពាក្យ_បញ្ជា).start();
    }
}
