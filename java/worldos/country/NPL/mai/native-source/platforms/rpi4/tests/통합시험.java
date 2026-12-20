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
    interface मूल्य { long पढ़ू(); }
    static class 부모 { protected long मूल्य = 42; }
    static class 자식 extends 부모 implements मूल्य { public long पढ़ू() { return मूल्य; } }
    private static void 확인(boolean 조건, String नाम) {
        if (!조건) throw new AssertionError(नाम);
        System.out.println("PASS " + नाम);
    }
    public static void main(String[] आर्गुमेंट्स) throws Exception {
        String पाठ = "한글 日本語 العربية हिन्दी 😀";
        Path 저장 = Path.of(System.getProperty("user.home"), "검증자료.txt");
        फाइल.लिखू(저장, पाठ);
        확인(फाइल.पढ़ू(저장).equals(पाठ), "UTF8_FILE");
        확인(문자.코드포인트수("한😀") == 2, "UNICODE");
        확인(문자.정규화("\u1100\u1161").equals("가"), "NORMALIZATION");
        मूल्य 객체 = new 자식();
        확인(객체.पढ़ू() == 42 && (long)자식.class.getMethod("पढ़ू").invoke(객체) == 42, "OBJECT_INHERITANCE_REFLECTION");
        확인(Arrays.asList(1, 2, 3).stream().mapToInt(x -> x * x).sum() == 14, "LAMBDA_STREAM");
        try { throw new IOException("검증"); }
        catch (IOException 예외) { 확인(예외.getMessage().equals("검증"), "EXCEPTION"); }
        AtomicInteger जोड़ = new AtomicInteger();
        Thread 가닥 = 작업.चलाबू("한글 가닥", () -> जोड़.set(123));
        작업.기다리기(가닥);
        확인(जोड़.get() == 123, "THREAD");
        ExecutorService 일꾼 = Executors.newSingleThreadExecutor();
        try (ServerSocket 서버 = new ServerSocket(0, 1, InetAddress.getLoopbackAddress())) {
            Future<?> 응답 = 일꾼.submit(() -> {
                try (Socket 소켓 = 서버.accept()) {
                    BufferedReader पढ़ू = new BufferedReader(new InputStreamReader(소켓.getInputStream()));
                    String 줄;
                    while ((줄 = पढ़ू.readLine()) != null && !줄.isEmpty()) {}
                    byte[] 본문 = 문자.부호화(पाठ);
                    소켓.getOutputStream().write(("HTTP/1.1 200 OK\r\nContent-Type: text/plain; charset=utf-8\r\nContent-Length: " + 본문.length + "\r\nConnection: close\r\n\r\n").getBytes("US-ASCII"));
                    소켓.getOutputStream().write(본문);
                } catch (IOException त्रुटि) { throw new UncheckedIOException(त्रुटि); }
            });
            확인(सँचार.가져오기(URI.create("http://127.0.0.1:" + 서버.getLocalPort()), Duration.ofSeconds(30)).body().equals(पाठ), "HTTP_TCP");
            응답.get(30, TimeUnit.SECONDS);
        } finally { 일꾼.shutdownNow(); }
        확인(new ProcessBuilder("/bin/echo", "과정").start().waitFor() == 0, "PROCESS");
        if (आर्गुमेंट्स.length > 0 && आर्गुमेंट्स[0].equals("gui")) {
            SwingUtilities.invokeAndWait(() -> {
                Font फाँट = new Font("Dialog", Font.PLAIN, 18);
                확인(फाँट.canDisplayUpTo("한글日本語") == -1, "CJK_FONT");
                확인(फाँट.canDisplayUpTo("العربيةहिन्दी") == -1, "ARABIC_DEVANAGARI_FONT");
                JTextArea 글상자 = new JTextArea(पाठ);
                글상자.setFont(फाँट);
                JFrame विंडो = स्क्रीन.विंडो("그래픽 검증", 글상자, 800, 240);
                BufferedImage रेखाचित्र = new BufferedImage(800, 240, BufferedImage.TYPE_INT_RGB);
                Graphics2D 붓 = रेखाचित्र.createGraphics();
                विंडो.paint(붓); 붓.dispose();
                try { javax.imageio.ImageIO.write(रेखाचित्र, "png", Path.of(System.getProperty("user.home"), "그래픽시험.png").toFile()); }
                catch (IOException त्रुटि) { throw new UncheckedIOException(त्रुटि); }
                विंडो.dispose();
                확인(글상자.getText().equals(पाठ), "SWING");
            });
        }
        System.out.println("JKOROS_JAVA_TEST_PASS");
    }
}
