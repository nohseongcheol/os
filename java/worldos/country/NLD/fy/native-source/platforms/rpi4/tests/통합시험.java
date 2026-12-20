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
    interface Wearde { long Lêze(); }
    static class 부모 { protected long Wearde = 42; }
    static class 자식 extends 부모 implements Wearde { public long Lêze() { return Wearde; } }
    private static void 확인(boolean Betingst, String Namme) {
        if (!Betingst) throw new AssertionError(Namme);
        System.out.println("PASS " + Namme);
    }
    public static void main(String[] Arguminten) throws Exception {
        String Tekst = "한글 日本語 العربية हिन्दी 😀";
        Path 저장 = Path.of(System.getProperty("user.home"), "검증자료.txt");
        Bestân.Skriuwe(저장, Tekst);
        확인(Bestân.Lêze(저장).equals(Tekst), "UTF8_FILE");
        확인(문자.코드포인트수("한😀") == 2, "UNICODE");
        확인(문자.정규화("\u1100\u1161").equals("가"), "NORMALIZATION");
        Wearde Objekt = new 자식();
        확인(Objekt.Lêze() == 42 && (long)자식.class.getMethod("Lêze").invoke(Objekt) == 42, "OBJECT_INHERITANCE_REFLECTION");
        확인(Arrays.asList(1, 2, 3).stream().mapToInt(x -> x * x).sum() == 14, "LAMBDA_STREAM");
        try { throw new IOException("검증"); }
        catch (IOException 예외) { 확인(예외.getMessage().equals("검증"), "EXCEPTION"); }
        AtomicInteger Som = new AtomicInteger();
        Thread 가닥 = 작업.Start("한글 가닥", () -> Som.set(123));
        작업.기다리기(가닥);
        확인(Som.get() == 123, "THREAD");
        ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
        try (ServerSocket Tsjinner = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) {
            Future<?> 응답 = 일꾼.submit(() -> {
                try (Socket Socket = Tsjinner.accept()) {
                    BufferedReader Lêze = new BufferedReader(new InputStreamReader(Socket.getInputStream()));
                    String 줄;
                    while ((줄 = Lêze.readLine()) != null && !줄.isEmpty()) {}
                    byte[] 본문 = 문자.부호화(Tekst);
                    Socket.getOutputStream().write(("HTTP/1.1 200 OK\r\nContent-Type: text/plain; charset=utf-8\r\nContent-Length: " + 본문.length + "\r\nConnection: close\r\n\r\n").getBytes("US-ASCII"));
                    Socket.getOutputStream().write(본문);
                } catch (IOException Flater) { throw new UncheckedIOException(Flater); }
            });
            확인(Kommunikaasje.가져오기(URI.create("http://127.0.0.1:" + Tsjinner.getLocalPort()), Duration.ofSeconds(30)).body().equals(Tekst), "HTTP_TCP");
            응답.get(30, TimeUnit.SECONDS);
        } finally { 일꾼.shutdownNow(); }
        확인(new ProcessBuilder("/bin/echo", "과정").start().waitFor() == 0, "PROCESS");
        if (Arguminten.length > 0 && Arguminten[0].equals("gui")) {
            SwingUtilities.invokeAndWait(() -> {
                Font Lettertype = new Font("Dialog", Font.PLAIN, 18);
                확인(Lettertype.canDisplayUpTo("한글日本語") == -1, "CJK_FONT");
                확인(Lettertype.canDisplayUpTo("العربيةहिन्दी") == -1, "ARABIC_DEVANAGARI_FONT");
                JTextArea 글상자 = new JTextArea(Tekst);
                글상자.setFont(Lettertype);
                JFrame Finster = 화면.Finster("그래픽 검증", 글상자, 800, 240);
                BufferedImage Tekening = new BufferedImage(800, 240, BufferedImage.TYPE_INT_RGB);
                Graphics2D 붓 = Tekening.createGraphics();
                Finster.paint(붓); 붓.dispose();
                try { javax.imageio.ImageIO.write(Tekening, "png", Path.of(System.getProperty("user.home"), "그래픽시험.png").toFile()); }
                catch (IOException Flater) { throw new UncheckedIOException(Flater); }
                Finster.dispose();
                확인(글상자.getText().equals(Tekst), "SWING");
            });
        }
        System.out.println("JKOROS_JAVA_TEST_PASS");
    }
}
