// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.ARE.l_ps;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class د_پروګرام_برسېر {
    private د_پروګرام_برسېر() { }
    public static RandomAccessFile پرانيستل(String يونلور, String اکر) throws IOException {
        return new RandomAccessFile(يونلور, اکر);
    }
    public static int لوستل(RandomAccessFile دوتنه, byte[] اومتوک) throws IOException {
        return دوتنه.read(اومتوک);
    }
    public static void لوستل_2(RandomAccessFile دوتنه, byte[] اومتوک) throws IOException {
        دوتنه.write(اومتوک);
    }
    public static void په_دوتنه_کې_ځای_بدل_کړه(RandomAccessFile دوتنه, long ځای) throws IOException {
        دوتنه.seek(ځای);
    }
    public static void لیکنه_په_ډیسک_کې_خوندي_کړه(RandomAccessFile دوتنه) throws IOException {
        دوتنه.getFD().sync();
    }
    public static void بندول(RandomAccessFile دوتنه) throws IOException {
        دوتنه.close();
    }
    public static void ړنګول(String يونلور) throws IOException {
        Files.delete(Paths.get(يونلور));
    }
    public static long کچ(String يونلور) throws IOException {
        return Files.size(Paths.get(يونلور));
    }
    public static Socket نښلېدل(String د_شبکې_پته, int درشل) throws IOException {
        return new Socket(د_شبکې_پته, درشل);
    }
    public static DatagramSocket د_ډاټاګرام_ساکټ(int درشل) throws SocketException {
        return new DatagramSocket(درشل);
    }
    public static Thread د_اجرا_تار(Runnable چار) {
        Thread د_اجرا_تار = new Thread(چار);
        د_اجرا_تار.start();
        return د_اجرا_تار;
    }
    public static Process چلول(List<String> بولۍ) throws IOException {
        return new ProcessBuilder(بولۍ).start();
    }
}
