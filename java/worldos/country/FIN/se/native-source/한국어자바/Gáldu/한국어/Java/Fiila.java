// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** 표준 Path와 IOException을 그대로 사용하는 UTF-8 Fiila 도우미. */
public final class Fiila {
    private Fiila() {}
    public static Path 경로(String Namma) { return Path.of(Namma); }
    public static String Loga(Path 경로) throws IOException {
        return Files.readString(경로, StandardCharsets.UTF_8);
    }
    public static Path Čále(Path 경로, String sisdoallu) throws IOException {
        return Files.writeString(경로, sisdoallu, StandardCharsets.UTF_8);
    }
    public static byte[] 바이트읽기(Path 경로) throws IOException { return Files.readAllBytes(경로); }
    public static Path 바이트쓰기(Path 경로, byte[] sisdoallu) throws IOException { return Files.write(경로, sisdoallu); }
    public static Path 폴더만들기(Path 경로) throws IOException { return Files.createDirectories(경로); }
    public static boolean 있는가(Path 경로) { return Files.exists(경로); }
    public static boolean 지우기(Path 경로) throws IOException { return Files.deleteIfExists(경로); }
    public static List<Path> 목록(Path 경로) throws IOException {
        try (Stream<Path> 항목 = Files.list(경로)) { return 항목.sorted().collect(Collectors.toList()); }
    }
}
