// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.BGD.l_my;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class စနစ်လုပ်ဆောင်ချက်များ {
    private စနစ်လုပ်ဆောင်ချက်များ() { }
    public static RandomAccessFile ဖိုင်ဖွင့်ရန်(String ဖိုင်လမ်းကြောင်း, String M_သုံမည့်ပုံစံ) throws IOException {
        return new RandomAccessFile(ဖိုင်လမ်းကြောင်း, M_သုံမည့်ပုံစံ);
    }
    public static int ဘိုက်များဖတ်ရန်(RandomAccessFile ဖိုင်, byte[] ဘိုက်ဒေတာ) throws IOException {
        return ဖိုင်.read(ဘိုက်ဒေတာ);
    }
    public static void ဘိုက်များရေးရန်(RandomAccessFile ဖိုင်, byte[] ဘိုက်ဒေတာ) throws IOException {
        ဖိုင်.write(ဘိုက်ဒေတာ);
    }
    public static void ဖိုင်တွင်းနေရာရွှေ့ရန်(RandomAccessFile ဖိုင်, long ဖိုင်တွင်းနေရာ) throws IOException {
        ဖိုင်.seek(ဖိုင်တွင်းနေရာ);
    }
    public static void ဖိုင်ဒေတာကိုစက်တွင်သိမ်းရန်(RandomAccessFile ဖိုင်) throws IOException {
        ဖိုင်.getFD().sync();
    }
    public static void ဖိုင်ပိတ်ရန်(RandomAccessFile ဖိုင်) throws IOException {
        ဖိုင်.close();
    }
    public static void ဖိုင်ကိုဖျက်ပါ(String ဖိုင်လမ်းကြောင်း) throws IOException {
        Files.delete(Paths.get(ဖိုင်လမ်းကြောင်း));
    }
    public static long အရွယ်အစား(String ဖိုင်လမ်းကြောင်း) throws IOException {
        return Files.size(Paths.get(ဖိုင်လမ်းကြောင်း));
    }
    public static Socket ကွန်ရက်ချိတ်ဆက်ရန်(String ကွန်ရက်လိပ်စာ, int ပေါက်နံပါတ်) throws IOException {
        return new Socket(ကွန်ရက်လိပ်စာ, ပေါက်နံပါတ်);
    }
    public static DatagramSocket ဒေတာဂရမ်ဆော့ကက်ဖွင့်ရန်(int ပေါက်နံပါတ်) throws SocketException {
        return new DatagramSocket(ပေါက်နံပါတ်);
    }
    public static Thread သရက်ဒ်စတင်ရန်(Runnable လုပ်ဆောင်ချက်) {
        Thread သရက်ဒ်စတင်ရန် = new Thread(လုပ်ဆောင်ချက်);
        သရက်ဒ်စတင်ရန်.start();
        return သရက်ဒ်စတင်ရန်;
    }
    public static Process အမိန့်ပေးလုပ်ဆောင်ရန်(List<String> အမိန့်) throws IOException {
        return new ProcessBuilder(အမိန့်).start();
    }
}
