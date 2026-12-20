// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.SYR.l_hy;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class ՀամակարգայինԳործողություններ {
    private ՀամակարգայինԳործողություններ() { }
    public static RandomAccessFile Բաց(String Ճանապարհ, String Ռեժիմ) throws IOException {
        return new RandomAccessFile(Ճանապարհ, Ռեժիմ);
    }
    public static int Ընթերցում(RandomAccessFile Ֆայլ, byte[] տվյալ) throws IOException {
        return Ֆայլ.read(տվյալ);
    }
    public static void Գրել(RandomAccessFile Ֆայլ, byte[] տվյալ) throws IOException {
        Ֆայլ.write(տվյալ);
    }
    public static void սահմանելՖայլիԴիրքը(RandomAccessFile Ֆայլ, long Դիրք) throws IOException {
        Ֆայլ.seek(Դիրք);
    }
    public static void համաժամացնելՖայլը(RandomAccessFile Ֆայլ) throws IOException {
        Ֆայլ.getFD().sync();
    }
    public static void Փակ(RandomAccessFile Ֆայլ) throws IOException {
        Ֆայլ.close();
    }
    public static void Հեռացնել(String Ճանապարհ) throws IOException {
        Files.delete(Paths.get(Ճանապարհ));
    }
    public static long Չափս(String Ճանապարհ) throws IOException {
        return Files.size(Paths.get(Ճանապարհ));
    }
    public static Socket Միացնել(String ցանցի_հասցե, int Պորտ) throws IOException {
        return new Socket(ցանցի_հասցե, Պորտ);
    }
    public static DatagramSocket բացել_տվյալագրամի_բնիկը(int Պորտ) throws SocketException {
        return new DatagramSocket(Պորտ);
    }
    public static Thread գործարկել_հոսքը(Runnable Գործողություն) {
        Thread գործարկել_հոսքը = new Thread(Գործողություն);
        գործարկել_հոսքը.start();
        return գործարկել_հոսքը;
    }
    public static Process Կատարել(List<String> Հրահանգ) throws IOException {
        return new ProcessBuilder(Հրահանգ).start();
    }
}
