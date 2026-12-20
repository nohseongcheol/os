// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.OMN.l_fa;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class عملیات_سامانه {
    private عملیات_سامانه() { }
    public static RandomAccessFile باز_کردن(String مسیر, String حالت) throws IOException {
        return new RandomAccessFile(مسیر, حالت);
    }
    public static int خواندن(RandomAccessFile پرونده, byte[] داده_ها) throws IOException {
        return پرونده.read(داده_ها);
    }
    public static void نوشتن(RandomAccessFile پرونده, byte[] داده_ها) throws IOException {
        پرونده.write(داده_ها);
    }
    public static void تنظیم_موقعیت_پرونده(RandomAccessFile پرونده, long موقعیت_در_پرونده) throws IOException {
        پرونده.seek(موقعیت_در_پرونده);
    }
    public static void همگام_سازی_پرونده(RandomAccessFile پرونده) throws IOException {
        پرونده.getFD().sync();
    }
    public static void بستن(RandomAccessFile پرونده) throws IOException {
        پرونده.close();
    }
    public static void حذف(String مسیر) throws IOException {
        Files.delete(Paths.get(مسیر));
    }
    public static long اندازه(String مسیر) throws IOException {
        return Files.size(Paths.get(مسیر));
    }
    public static Socket اتصال(String نشانی_شبکه, int درگاه) throws IOException {
        return new Socket(نشانی_شبکه, درگاه);
    }
    public static DatagramSocket فرایند_جاری(int درگاه) throws SocketException {
        return new DatagramSocket(درگاه);
    }
    public static Thread آغاز_ریسمان(Runnable کنش) {
        Thread آغاز_ریسمان = new Thread(کنش);
        آغاز_ریسمان.start();
        return آغاز_ریسمان;
    }
    public static Process اجرا(List<String> فرمان) throws IOException {
        return new ProcessBuilder(فرمان).start();
    }
}
