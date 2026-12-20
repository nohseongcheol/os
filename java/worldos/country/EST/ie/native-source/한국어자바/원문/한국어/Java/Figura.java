// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** 표준 Path와 IOException을 그대로 사용하는 UTF-8 Figura 도우미. */
public final class Figura {
    private Figura() {}
    public static Path Rute(String Nómine) { return Path.of(Nómine); }
    public static String 읽기(Path Rute) throws IOException {
        return Files.readString(Rute, StandardCharsets.UTF_8);
    }
    public static Path 쓰기(Path Rute, String 내용) throws IOException {
        return Files.writeString(Rute, 내용, StandardCharsets.UTF_8);
    }
    public static byte[] 바이트읽기(Path Rute) throws IOException { return Files.readAllBytes(Rute); }
    public static Path 바이트쓰기(Path Rute, byte[] 내용) throws IOException { return Files.write(Rute, 내용); }
    public static Path 폴더만들기(Path Rute) throws IOException { return Files.createDirectories(Rute); }
    public static boolean 있는가(Path Rute) { return Files.exists(Rute); }
    public static boolean 지우기(Path Rute) throws IOException { return Files.deleteIfExists(Rute); }
    public static List<Path> 목록(Path Rute) throws IOException {
        try (Stream<Path> 항목 = Files.list(Rute)) { return 항목.sorted().collect(Collectors.toList()); }
    }
}
