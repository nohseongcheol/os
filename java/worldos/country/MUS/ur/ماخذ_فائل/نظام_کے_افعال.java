// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.MUS.l_ur;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class نظام_کے_افعال {
    private نظام_کے_افعال() { }
    public static RandomAccessFile کھولیں(String راستہ_2, String فائل_کھولنے_کا_طریقہ) throws IOException {
        return new RandomAccessFile(راستہ_2, فائل_کھولنے_کا_طریقہ);
    }
    public static int پڑھیں(RandomAccessFile فائل_کا_نام, byte[] کوائف) throws IOException {
        return فائل_کا_نام.read(کوائف);
    }
    public static void لکھیں(RandomAccessFile فائل_کا_نام, byte[] کوائف) throws IOException {
        فائل_کا_نام.write(کوائف);
    }
    public static void فائل_میں_مقام_بدلیں(RandomAccessFile فائل_کا_نام, long مقام) throws IOException {
        فائل_کا_نام.seek(مقام);
    }
    public static void فائل_ہم_وقت_کریں(RandomAccessFile فائل_کا_نام) throws IOException {
        فائل_کا_نام.getFD().sync();
    }
    public static void بند_کریں(RandomAccessFile فائل_کا_نام) throws IOException {
        فائل_کا_نام.close();
    }
    public static void حذف_کریں(String راستہ_2) throws IOException {
        Files.delete(Paths.get(راستہ_2));
    }
    public static long حجم(String راستہ_2) throws IOException {
        return Files.size(Paths.get(راستہ_2));
    }
    public static Socket متصل_ہوں(String نیٹ_ورک_پتا, int پورٹ) throws IOException {
        return new Socket(نیٹ_ورک_پتا, پورٹ);
    }
    public static DatagramSocket ڈیٹاگرام_ساکٹ_کھولیں(int پورٹ) throws SocketException {
        return new DatagramSocket(پورٹ);
    }
    public static Thread تھریڈ_شروع_کریں(Runnable عمل) {
        Thread تھریڈ_شروع_کریں = new Thread(عمل);
        تھریڈ_شروع_کریں.start();
        return تھریڈ_شروع_کریں;
    }
    public static Process اطلاق(List<String> حکم) throws IOException {
        return new ProcessBuilder(حکم).start();
    }
}
