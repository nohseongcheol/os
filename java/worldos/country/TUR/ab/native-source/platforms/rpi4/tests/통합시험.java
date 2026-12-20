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
    interface Аҵакы { long 읽기(); }
    static class 부모 { protected long Аҵакы = 42; }
    static class 자식 extends 부모 implements Аҵакы { public long 읽기() { return Аҵакы; } }
    private static void 확인(boolean 조건, String Ахьӡ) {
        if (!조건) throw new AssertionError(Ахьӡ);
        System.out.println("PASS " + Ахьӡ);
    }
    public static void main(String[] 인수) throws Exception {
        String 글 = "한글 日本語 العربية हिन्दी 😀";
        Path Аиқәырхара = Path.of(System.getProperty("user.home"), "검증자료.txt");
        Афаил.쓰기(Аиқәырхара, 글);
        확인(Афаил.읽기(Аиқәырхара).equals(글), "UTF8_FILE");
        확인(문자.코드포인트수("한😀") == 2, "UNICODE");
        확인(문자.정규화("\u1100\u1161").equals("가"), "NORMALIZATION");
        Аҵакы Аобиект = new 자식();
        확인(Аобиект.읽기() == 42 && (long)자식.class.getMethod("읽기").invoke(Аобиект) == 42, "OBJECT_INHERITANCE_REFLECTION");
        확인(Arrays.asList(1, 2, 3).stream().mapToInt(x -> x * x).sum() == 14, "LAMBDA_STREAM");
        try { throw new IOException("검증"); }
        catch (IOException 예외) { 확인(예외.getMessage().equals("검증"), "EXCEPTION"); }
        AtomicInteger Аицҵалыҵ = new AtomicInteger();
        Thread 가닥 = 작업.시작("한글 가닥", () -> Аицҵалыҵ.set(123));
        작업.기다리기(가닥);
        확인(Аицҵалыҵ.get() == 123, "THREAD");
        ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
        try (ServerSocket Асервер = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) {
            Future<?> 응답 = 일꾼.submit(() -> {
                try (Socket Асокет = Асервер.accept()) {
                    BufferedReader 읽기 = new BufferedReader(new InputStreamReader(Асокет.getInputStream()));
                    String 줄;
                    while ((줄 = 읽기.readLine()) != null && !줄.isEmpty()) {}
                    byte[] 본문 = 문자.부호화(글);
                    Асокет.getOutputStream().write(("HTTP/1.1 200 OK\r\nContent-Type: text/plain; charset=utf-8\r\nContent-Length: " + 본문.length + "\r\nConnection: close\r\n\r\n").getBytes("US-ASCII"));
                    Асокет.getOutputStream().write(본문);
                } catch (IOException Агха) { throw new UncheckedIOException(Агха); }
            });
            확인(Аимадара.가져오기(URI.create("http://127.0.0.1:" + Асервер.getLocalPort()), Duration.ofSeconds(30)).body().equals(글), "HTTP_TCP");
            응답.get(30, TimeUnit.SECONDS);
        } finally { 일꾼.shutdownNow(); }
        확인(new ProcessBuilder("/bin/echo", "과정").start().waitFor() == 0, "PROCESS");
        if (인수.length > 0 && 인수[0].equals("gui")) {
            SwingUtilities.invokeAndWait(() -> {
                Font ашрифт = new Font("Dialog", Font.PLAIN, 18);
                확인(ашрифт.canDisplayUpTo("한글日本語") == -1, "CJK_FONT");
                확인(ашрифт.canDisplayUpTo("العربيةहिन्दी") == -1, "ARABIC_DEVANAGARI_FONT");
                JTextArea 글상자 = new JTextArea(글);
                글상자.setFont(ашрифт);
                JFrame Аԥенџьыр = 화면.Аԥенџьыр("그래픽 검증", 글상자, 800, 240);
                BufferedImage Асахьа = new BufferedImage(800, 240, BufferedImage.TYPE_INT_RGB);
                Graphics2D 붓 = Асахьа.createGraphics();
                Аԥенџьыр.paint(붓); 붓.dispose();
                try { javax.imageio.ImageIO.write(Асахьа, "png", Path.of(System.getProperty("user.home"), "그래픽시험.png").toFile()); }
                catch (IOException Агха) { throw new UncheckedIOException(Агха); }
                Аԥенџьыр.dispose();
                확인(글상자.getText().equals(글), "SWING");
            });
        }
        System.out.println("JKOROS_JAVA_TEST_PASS");
    }
}
