// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.Јава.*;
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
    interface Вредност { long Чита(); }
    static class 부모 { protected long Вредност = 42; }
    static class 자식 extends 부모 implements Вредност { public long Чита() { return Вредност; } }
    private static void 확인(boolean Услов, String Назив) {
        if (!Услов) throw new AssertionError(Назив);
        System.out.println("PASS " + Назив);
    }
    public static void main(String[] Аргументи) throws Exception {
        String Текст = "한글 日本語 العربية हिन्दी 😀";
        Path 저장 = Path.of(System.getProperty("user.home"), "검증자료.txt");
        Датотека.Пише(저장, Текст);
        확인(Датотека.Чита(저장).equals(Текст), "UTF8_FILE");
        확인(문자.코드포인트수("한😀") == 2, "UNICODE");
        확인(문자.정규화("\u1100\u1161").equals("가"), "NORMALIZATION");
        Вредност Објекат = new 자식();
        확인(Објекат.Чита() == 42 && (long)자식.class.getMethod("Чита").invoke(Објекат) == 42, "OBJECT_INHERITANCE_REFLECTION");
        확인(Arrays.asList(1, 2, 3).stream().mapToInt(x -> x * x).sum() == 14, "LAMBDA_STREAM");
        try { throw new IOException("검증"); }
        catch (IOException 예외) { 확인(예외.getMessage().equals("검증"), "EXCEPTION"); }
        AtomicInteger Збир = new AtomicInteger();
        Thread 가닥 = 작업.Покрени("한글 가닥", () -> Збир.set(123));
        작업.기다리기(가닥);
        확인(Збир.get() == 123, "THREAD");
        ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
        try (ServerSocket Сервер = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) {
            Future<?> 응답 = 일꾼.submit(() -> {
                try (Socket 소켓 = Сервер.accept()) {
                    BufferedReader Чита = new BufferedReader(new InputStreamReader(소켓.getInputStream()));
                    String Ред;
                    while ((Ред = Чита.readLine()) != null && !Ред.isEmpty()) {}
                    byte[] 본문 = 문자.부호화(Текст);
                    소켓.getOutputStream().write(("HTTP/1.1 200 OK\r\nContent-Type: text/plain; charset=utf-8\r\nContent-Length: " + 본문.length + "\r\nConnection: close\r\n\r\n").getBytes("US-ASCII"));
                    소켓.getOutputStream().write(본문);
                } catch (IOException ГРЕШКА) { throw new UncheckedIOException(ГРЕШКА); }
            });
            확인(комуникација.가져오기(URI.create("http://127.0.0.1:" + Сервер.getLocalPort()), Duration.ofSeconds(30)).body().equals(Текст), "HTTP_TCP");
            응답.get(30, TimeUnit.SECONDS);
        } finally { 일꾼.shutdownNow(); }
        확인(new ProcessBuilder("/bin/echo", "과정").start().waitFor() == 0, "PROCESS");
        if (Аргументи.length > 0 && Аргументи[0].equals("gui")) {
            SwingUtilities.invokeAndWait(() -> {
                Font Слова = new Font("Dialog", Font.PLAIN, 18);
                확인(Слова.canDisplayUpTo("한글日本語") == -1, "CJK_FONT");
                확인(Слова.canDisplayUpTo("العربيةहिन्दी") == -1, "ARABIC_DEVANAGARI_FONT");
                JTextArea 글상자 = new JTextArea(Текст);
                글상자.setFont(Слова);
                JFrame Прозор = Екран.Прозор("그래픽 검증", 글상자, 800, 240);
                BufferedImage Цртеж = new BufferedImage(800, 240, BufferedImage.TYPE_INT_RGB);
                Graphics2D 붓 = Цртеж.createGraphics();
                Прозор.paint(붓); 붓.dispose();
                try { javax.imageio.ImageIO.write(Цртеж, "png", Path.of(System.getProperty("user.home"), "그래픽시험.png").toFile()); }
                catch (IOException ГРЕШКА) { throw new UncheckedIOException(ГРЕШКА); }
                Прозор.dispose();
                확인(글상자.getText().equals(Текст), "SWING");
            });
        }
        System.out.println("JKOROS_JAVA_TEST_PASS");
    }
}
