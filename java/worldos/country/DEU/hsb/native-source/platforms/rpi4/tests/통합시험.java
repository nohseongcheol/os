// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.Java.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;
import java.net.*;
import java.io.*;
import java.nio.file.*;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class 통합시험 {
    interface Hódnota { long Čitać(); }
    static class 부모 { protected long Hódnota = 42; }
    static class 자식 extends 부모 implements Hódnota { public long Čitać() { return Hódnota; } }
    private static void 확인(boolean Wuměnjenje, String Mjeno) {
        if (!Wuměnjenje) throw new AssertionError(Mjeno);
        System.out.println("PASS " + Mjeno);
    }
    public static void main(String[] 인수) throws Exception {
        String 글 = "한글 日本語 العربية हिन्दी 😀";
        Path Składować = Path.of(System.getProperty("user.home"), "검증자료.txt");
        Dataja.Pisać(Składować, 글);
        확인(Dataja.Čitać(Składować).equals(글), "UTF8_FILE");
        확인(문자.코드포인트수("한😀") == 2, "UNICODE");
        확인(문자.정규화("\u1100\u1161").equals("가"), "NORMALIZATION");
        Hódnota Objekt = new 자식();
        확인(Objekt.Čitać() == 42 && (long)자식.class.getMethod("Čitać").invoke(Objekt) == 42, "OBJECT_INHERITANCE_REFLECTION");
        확인(Arrays.asList(1, 2, 3).stream().mapToInt(x -> x * x).sum() == 14, "LAMBDA_STREAM");
        try { throw new IOException("검증"); }
        catch (IOException 예외) { 확인(예외.getMessage().equals("검증"), "EXCEPTION"); }
        AtomicInteger Suma = new AtomicInteger();
        Thread 가닥 = 작업.시작("한글 가닥", () -> Suma.set(123));
        작업.기다리기(가닥);
        확인(Suma.get() == 123, "THREAD");
        ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
        try (ServerSocket Serwer = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) {
            Future<?> 응답 = 일꾼.submit(() -> {
                try (Socket Soket = Serwer.accept()) {
                    BufferedReader Čitać = new BufferedReader(new InputStreamReader(Soket.getInputStream()));
                    String 줄;
                    while ((줄 = Čitać.readLine()) != null && !줄.isEmpty()) {}
                    byte[] 본문 = 문자.부호화(글);
                    Soket.getOutputStream().write(("HTTP/1.1 200 OK\r\nContent-Type: text/plain; charset=utf-8\r\nContent-Length: " + 본문.length + "\r\nConnection: close\r\n\r\n").getBytes("US-ASCII"));
                    Soket.getOutputStream().write(본문);
                } catch (IOException Zmylk) { throw new UncheckedIOException(Zmylk); }
            });
            확인(Komunikacija.가져오기(URI.create("http://127.0.0.1:" + Serwer.getLocalPort()), Duration.ofSeconds(30)).body().equals(글), "HTTP_TCP");
            응답.get(30, TimeUnit.SECONDS);
        } finally { 일꾼.shutdownNow(); }
        확인(new ProcessBuilder("/bin/echo", "과정").start().waitFor() == 0, "PROCESS");
        if (인수.length > 0 && 인수[0].equals("gui")) {
            SwingUtilities.invokeAndWait(() -> {
                Font Pismo = new Font("Dialog", Font.PLAIN, 18);
                확인(Pismo.canDisplayUpTo("한글日本語") == -1, "CJK_FONT");
                확인(Pismo.canDisplayUpTo("العربيةहिन्दी") == -1, "ARABIC_DEVANAGARI_FONT");
                JTextArea 글상자 = new JTextArea(글);
                글상자.setFont(Pismo);
                JFrame Wokno = 화면.Wokno("그래픽 검증", 글상자, 800, 240);
                BufferedImage Rysowanka = new BufferedImage(800, 240, BufferedImage.TYPE_INT_RGB);
                Graphics2D 붓 = Rysowanka.createGraphics();
                Wokno.paint(붓); 붓.dispose();
                try { javax.imageio.ImageIO.write(Rysowanka, "png", Path.of(System.getProperty("user.home"), "그래픽시험.png").toFile()); }
                catch (IOException Zmylk) { throw new UncheckedIOException(Zmylk); }
                Wokno.dispose();
                확인(글상자.getText().equals(글), "SWING");
            });
        }
        System.out.println("JKOROS_JAVA_TEST_PASS");
    }
}
