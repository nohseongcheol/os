// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.CAN.l_pa;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class ਪ੍ਰੋਗਰਾਮ_ਇੰਟਰਫੇਸ {
    private ਪ੍ਰੋਗਰਾਮ_ਇੰਟਰਫੇਸ() { }
    public static RandomAccessFile ਖੋਲ੍ਹੋ(String ਮਾਰਗ, String ਮੋਡ) throws IOException {
        return new RandomAccessFile(ਮਾਰਗ, ਮੋਡ);
    }
    public static int ਪੜ੍ਹਨ(RandomAccessFile ਫਾਇਲ, byte[] ਸਮੱਗਰੀ) throws IOException {
        return ਫਾਇਲ.read(ਸਮੱਗਰੀ);
    }
    public static void ਲਿਖਣ(RandomAccessFile ਫਾਇਲ, byte[] ਸਮੱਗਰੀ) throws IOException {
        ਫਾਇਲ.write(ਸਮੱਗਰੀ);
    }
    public static void ਫਾਈਲ_ਦੀ_ਸਥਿਤੀ_ਬਦਲੋ(RandomAccessFile ਫਾਇਲ, long ਸਥਿਤੀ) throws IOException {
        ਫਾਇਲ.seek(ਸਥਿਤੀ);
    }
    public static void ਲਿਖਤ_ਡਿਸਕ_ਉੱਤੇ_ਸੰਭਾਲੋ(RandomAccessFile ਫਾਇਲ) throws IOException {
        ਫਾਇਲ.getFD().sync();
    }
    public static void ਬੰਦ_ਕਰੋ(RandomAccessFile ਫਾਇਲ) throws IOException {
        ਫਾਇਲ.close();
    }
    public static void ਹਟਾਓ(String ਮਾਰਗ) throws IOException {
        Files.delete(Paths.get(ਮਾਰਗ));
    }
    public static long ਆਕਾਰ(String ਮਾਰਗ) throws IOException {
        return Files.size(Paths.get(ਮਾਰਗ));
    }
    public static Socket ਕੁਨੈਕਸ਼ਨ_ਕਰੋ(String ਨੈੱਟਵਰਕ_ਪਤਾ, int ਪੋਰਟ) throws IOException {
        return new Socket(ਨੈੱਟਵਰਕ_ਪਤਾ, ਪੋਰਟ);
    }
    public static DatagramSocket ਡਾਟਾਗ੍ਰਾਮ_ਸਾਕਟ(int ਪੋਰਟ) throws SocketException {
        return new DatagramSocket(ਪੋਰਟ);
    }
    public static Thread ਚੱਲਣ_ਦਾ_ਥਰਿੱਡ(Runnable ਐਕਸ਼ਨ) {
        Thread ਚੱਲਣ_ਦਾ_ਥਰਿੱਡ = new Thread(ਐਕਸ਼ਨ);
        ਚੱਲਣ_ਦਾ_ਥਰਿੱਡ.start();
        return ਚੱਲਣ_ਦਾ_ਥਰਿੱਡ;
    }
    public static Process ਚਲਾਓ(List<String> ਕਮਾਂਡ) throws IOException {
        return new ProcessBuilder(ਕਮਾਂਡ).start();
    }
}
