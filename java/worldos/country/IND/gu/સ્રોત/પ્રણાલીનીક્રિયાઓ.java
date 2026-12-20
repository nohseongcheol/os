// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.IND.l_gu;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class પ્રણાલીનીક્રિયાઓ {
    private પ્રણાલીનીક્રિયાઓ() { }
    public static RandomAccessFile ખોલો(String પથ, String સ્થિતિ) throws IOException {
        return new RandomAccessFile(પથ, સ્થિતિ);
    }
    public static int વાંચો(RandomAccessFile ફાઈલ, byte[] ડેટા) throws IOException {
        return ફાઈલ.read(ડેટા);
    }
    public static void લખો(RandomAccessFile ફાઈલ, byte[] ડેટા) throws IOException {
        ફાઈલ.write(ડેટા);
    }
    public static void ફાઇલનુંસ્થાનબદલો(RandomAccessFile ફાઈલ, long સ્થાન) throws IOException {
        ફાઈલ.seek(સ્થાન);
    }
    public static void ફાઇલસમન્વિતકરો(RandomAccessFile ફાઈલ) throws IOException {
        ફાઈલ.getFD().sync();
    }
    public static void બંધ_કરો(RandomAccessFile ફાઈલ) throws IOException {
        ફાઈલ.close();
    }
    public static void દૂર_કરો(String પથ) throws IOException {
        Files.delete(Paths.get(પથ));
    }
    public static long માપ(String પથ) throws IOException {
        return Files.size(Paths.get(પથ));
    }
    public static Socket સંપર્ક_કરો(String નેટવર્ક_સરનામું, int પોર્ટ) throws IOException {
        return new Socket(નેટવર્ક_સરનામું, પોર્ટ);
    }
    public static DatagramSocket ડેટાગ્રામ_સોકેટ_ખોલો(int પોર્ટ) throws SocketException {
        return new DatagramSocket(પોર્ટ);
    }
    public static Thread થ્રેડ_શરૂ_કરો(Runnable ક્રિયા) {
        Thread થ્રેડ_શરૂ_કરો = new Thread(ક્રિયા);
        થ્રેડ_શરૂ_કરો.start();
        return થ્રેડ_શરૂ_કરો;
    }
    public static Process ચલાવો(List<String> આદેશ) throws IOException {
        return new ProcessBuilder(આદેશ).start();
    }
}
