// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package worldos.CHN.l_yue;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;
import java.nio.file.attribute.*;
import java.net.*;
import java.util.*;

/** Local-language Java entry points into the real JDK/Linux implementation. */
public final class 系統操作介面 {
    private 系統操作介面() { }
    public static RandomAccessFile 開檔案(String 檔案路徑, String 開檔模式) throws IOException {
        return new RandomAccessFile(檔案路徑, 開檔模式);
    }
    public static int 讀取位元組(RandomAccessFile 檔案, byte[] 位元組資料) throws IOException {
        return 檔案.read(位元組資料);
    }
    public static void 寫入位元組(RandomAccessFile 檔案, byte[] 位元組資料) throws IOException {
        檔案.write(位元組資料);
    }
    public static void 移動檔案位置(RandomAccessFile 檔案, long 檔案位置) throws IOException {
        檔案.seek(檔案位置);
    }
    public static void 同步檔案(RandomAccessFile 檔案) throws IOException {
        檔案.getFD().sync();
    }
    public static void 閂檔案(RandomAccessFile 檔案) throws IOException {
        檔案.close();
    }
    public static void 刪除檔案(String 檔案路徑) throws IOException {
        Files.delete(Paths.get(檔案路徑));
    }
    public static long 檔案大小(String 檔案路徑) throws IOException {
        return Files.size(Paths.get(檔案路徑));
    }
    public static Socket 連線到主機(String 網絡位址, int 連接埠號碼) throws IOException {
        return new Socket(網絡位址, 連接埠號碼);
    }
    public static DatagramSocket 開數據報通訊端(int 連接埠號碼) throws SocketException {
        return new DatagramSocket(連接埠號碼);
    }
    public static Thread 啟動執行緒(Runnable 操作) {
        Thread 啟動執行緒 = new Thread(操作);
        啟動執行緒.start();
        return 啟動執行緒;
    }
    public static Process 執行指令(List<String> 指令) throws IOException {
        return new ProcessBuilder(指令).start();
    }
}
