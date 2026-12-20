// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.NPL.l_ne;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class प्रणालीकार्यहरू {
    private प्रणालीकार्यहरू() { }
    public static RandomAccessFile खोल्नुहोस्(String मार्ग, String मोड) throws IOException {
        return new RandomAccessFile(मार्ग, मोड);
    }
    public static int पढनुहोस्(RandomAccessFile फाइल, byte[] लगत) throws IOException {
        return फाइल.read(लगत);
    }
    public static void लेख्नुहोस्(RandomAccessFile फाइल, byte[] लगत) throws IOException {
        फाइल.write(लगत);
    }
    public static void फाइलकोस्थानबदल्नुहोस्(RandomAccessFile फाइल, long स्थिति) throws IOException {
        फाइल.seek(स्थिति);
    }
    public static void फाइलसमक्रमणगर्नुहोस्(RandomAccessFile फाइल) throws IOException {
        फाइल.getFD().sync();
    }
    public static void बन्दगर्नुहोस्(RandomAccessFile फाइल) throws IOException {
        फाइल.close();
    }
    public static void हटाउने(String मार्ग) throws IOException {
        Files.delete(Paths.get(मार्ग));
    }
    public static long आकार(String मार्ग) throws IOException {
        return Files.size(Paths.get(मार्ग));
    }
    public static Socket जडान(String सञ्जाल_ठेगाना, int पोर्ट) throws IOException {
        return new Socket(सञ्जाल_ठेगाना, पोर्ट);
    }
    public static DatagramSocket डेटाग्राम_सकेट_खोल्नुहोस्(int पोर्ट) throws SocketException {
        return new DatagramSocket(पोर्ट);
    }
    public static Thread थ्रेड_सुरु_गर्नुहोस्(Runnable कार्य) {
        Thread थ्रेड_सुरु_गर्नुहोस् = new Thread(कार्य);
        थ्रेड_सुरु_गर्नुहोस्.start();
        return थ्रेड_सुरु_गर्नुहोस्;
    }
    public static Process कार्यान्वयन_गर्नुहोस्(List<String> आदेश) throws IOException {
        return new ProcessBuilder(आदेश).start();
    }
}
