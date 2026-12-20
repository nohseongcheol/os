// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** 표준 Path와 IOException을 그대로 사용하는 UTF-8 Afaylu 도우미. */
public final class Afaylu {
    private Afaylu() {}
    public static Path Abrid(String Isem) { return Path.of(Isem); }
    public static String 읽기(Path Abrid) throws IOException {
        return Files.readString(Abrid, StandardCharsets.UTF_8);
    }
    public static Path 쓰기(Path Abrid, String Agbur) throws IOException {
        return Files.writeString(Abrid, Agbur, StandardCharsets.UTF_8);
    }
    public static byte[] 바이트읽기(Path Abrid) throws IOException { return Files.readAllBytes(Abrid); }
    public static Path 바이트쓰기(Path Abrid, byte[] Agbur) throws IOException { return Files.write(Abrid, Agbur); }
    public static Path 폴더만들기(Path Abrid) throws IOException { return Files.createDirectories(Abrid); }
    public static boolean 있는가(Path Abrid) { return Files.exists(Abrid); }
    public static boolean Kkes(Path Abrid) throws IOException { return Files.deleteIfExists(Abrid); }
    public static List<Path> Tabdart(Path Abrid) throws IOException {
        try (Stream<Path> 항목 = Files.list(Abrid)) { return 항목.sorted().collect(Collectors.toList()); }
    }
}
