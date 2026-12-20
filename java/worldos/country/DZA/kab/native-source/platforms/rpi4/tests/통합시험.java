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
    interface Azal { long 읽기(); }
    static class 부모 { protected long Azal = 42; }
    static class 자식 extends 부모 implements Azal { public long 읽기() { return Azal; } }
    private static void 확인(boolean Tawtilt, String Isem) {
        if (!Tawtilt) throw new AssertionError(Isem);
        System.out.println("PASS " + Isem);
    }
    public static void main(String[] Ifukal) throws Exception {
        String 글 = "한글 日本語 العربية हिन्दी 😀";
        Path Sekles = Path.of(System.getProperty("user.home"), "검증자료.txt");
        Afaylu.쓰기(Sekles, 글);
        확인(Afaylu.읽기(Sekles).equals(글), "UTF8_FILE");
        확인(asekkil.코드포인트수("한😀") == 2, "UNICODE");
        확인(asekkil.정규화("\u1100\u1161").equals("가"), "NORMALIZATION");
        Azal 객체 = new 자식();
        확인(객체.읽기() == 42 && (long)자식.class.getMethod("읽기").invoke(객체) == 42, "OBJECT_INHERITANCE_REFLECTION");
        확인(Arrays.asList(1, 2, 3).stream().mapToInt(x -> x * x).sum() == 14, "LAMBDA_STREAM");
        try { throw new IOException("검증"); }
        catch (IOException 예외) { 확인(예외.getMessage().equals("검증"), "EXCEPTION"); }
        AtomicInteger Timernit = new AtomicInteger();
        Thread 가닥 = 작업.시작("한글 가닥", () -> Timernit.set(123));
        작업.기다리기(가닥);
        확인(Timernit.get() == 123, "THREAD");
        ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
        try (ServerSocket Aqeddac = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) {
            Future<?> 응답 = 일꾼.submit(() -> {
                try (Socket Socket = Aqeddac.accept()) {
                    BufferedReader 읽기 = new BufferedReader(new InputStreamReader(Socket.getInputStream()));
                    String Izirig;
                    while ((Izirig = 읽기.readLine()) != null && !Izirig.isEmpty()) {}
                    byte[] 본문 = asekkil.부호화(글);
                    Socket.getOutputStream().write(("HTTP/1.1 200 OK\r\nContent-Type: text/plain; charset=utf-8\r\nContent-Length: " + 본문.length + "\r\nConnection: close\r\n\r\n").getBytes("US-ASCII"));
                    Socket.getOutputStream().write(본문);
                } catch (IOException Agul) { throw new UncheckedIOException(Agul); }
            });
            확인(Taɣwalt.가져오기(URI.create("http://127.0.0.1:" + Aqeddac.getLocalPort()), Duration.ofSeconds(30)).body().equals(글), "HTTP_TCP");
            응답.get(30, TimeUnit.SECONDS);
        } finally { 일꾼.shutdownNow(); }
        확인(new ProcessBuilder("/bin/echo", "과정").start().waitFor() == 0, "PROCESS");
        if (Ifukal.length > 0 && Ifukal[0].equals("gui")) {
            SwingUtilities.invokeAndWait(() -> {
                Font Tasefsit = new Font("Dialog", Font.PLAIN, 18);
                확인(Tasefsit.canDisplayUpTo("한글日本語") == -1, "CJK_FONT");
                확인(Tasefsit.canDisplayUpTo("العربيةहिन्दी") == -1, "ARABIC_DEVANAGARI_FONT");
                JTextArea 글상자 = new JTextArea(글);
                글상자.setFont(Tasefsit);
                JFrame Asfaylu = Agdil.Asfaylu("그래픽 검증", 글상자, 800, 240);
                BufferedImage Unuɣ = new BufferedImage(800, 240, BufferedImage.TYPE_INT_RGB);
                Graphics2D 붓 = Unuɣ.createGraphics();
                Asfaylu.paint(붓); 붓.dispose();
                try { javax.imageio.ImageIO.write(Unuɣ, "png", Path.of(System.getProperty("user.home"), "그래픽시험.png").toFile()); }
                catch (IOException Agul) { throw new UncheckedIOException(Agul); }
                Asfaylu.dispose();
                확인(글상자.getText().equals(글), "SWING");
            });
        }
        System.out.println("JKOROS_JAVA_TEST_PASS");
    }
}
