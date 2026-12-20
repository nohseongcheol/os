// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 호스트 Java Алати. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String ИЗВОР; int Положај;
        자료해석기(String Текст) { ИЗВОР = Текст; }
        void 빈칸() { while (Положај < ИЗВОР.length() && Character.isWhitespace(ИЗВОР.charAt(Положај))) Положај++; }
        Object Чита() {
            빈칸(); char Знак = ИЗВОР.charAt(Положај++);
            if (Знак == '{') {
                Map<String,Object> ИСХОД = new LinkedHashMap<>(); 빈칸();
                if (ИЗВОР.charAt(Положај) == '}') { Положај++; return ИСХОД; }
                while (true) {
                    String Назив = (String)Чита(); 빈칸(); if (ИЗВОР.charAt(Положај++) != ':') throw new IllegalArgumentException("податак 구분 ГРЕШКА");
                    ИСХОД.put(Назив, Чита()); 빈칸(); char 구분 = ИЗВОР.charAt(Положај++);
                    if (구분 == '}') return ИСХОД; if (구분 != ',') throw new IllegalArgumentException("податак 구분 ГРЕШКА");
                }
            }
            if (Знак == '[') {
                List<Object> ИСХОД = new ArrayList<>(); 빈칸();
                if (ИЗВОР.charAt(Положај) == ']') { Положај++; return ИСХОД; }
                while (true) {
                    ИСХОД.add(Чита()); 빈칸(); char 구분 = ИЗВОР.charAt(Положај++);
                    if (구분 == ']') return ИСХОД; if (구분 != ',') throw new IllegalArgumentException("податак 구분 ГРЕШКА");
                }
            }
            if (Знак == '"') {
                StringBuilder ИСХОД = new StringBuilder();
                while (true) {
                    char Даље = ИЗВОР.charAt(Положај++); if (Даље == '"') return ИСХОД.toString();
                    if (Даље == '\\') {
                        Даље = ИЗВОР.charAt(Положај++);
                        if (Даље == 'u') { ИСХОД.append((char)Integer.parseInt(ИЗВОР.substring(Положај, Положај + 4),16)); Положај += 4; continue; }
                        if (Даље == 'n') Даље = '\n'; else if (Даље == 'r') Даље = '\r'; else if (Даље == 't') Даље = '\t';
                        else if (Даље == 'b') Даље = '\b'; else if (Даље == 'f') Даље = '\f';
                        else if (Даље != '"' && Даље != '\\' && Даље != '/') throw new IllegalArgumentException("문자 이스케이프 ГРЕШКА");
                    }
                    ИСХОД.append(Даље);
                }
            }
            int Покрени = Положај - 1;
            while (Положај < ИЗВОР.length() && ",]} \t\r\n".indexOf(ИЗВОР.charAt(Положај)) < 0) Положај++;
            String Вредност = ИЗВОР.substring(Покрени, Положај);
            if (Вредност.equals("true")) return Boolean.TRUE; if (Вредност.equals("false")) return Boolean.FALSE; if (Вредност.equals("null")) return null;
            return Double.valueOf(Вредност);
        }
    }
    static String 해시(Path ПУТАЊА) throws Exception {
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); byte[] податак = new byte[1024 * 1024];
        try (InputStream Унос = Files.newInputStream(ПУТАЊА)) { for (int дужина; (дужина = Унос.read(податак)) >= 0;) 계산.update(податак,0,дужина); }
        return 해시글(계산.digest());
    }
    static String 해시글(byte[] податак) {
        StringBuilder Текст = new StringBuilder(); for (byte Вредност : податак) Текст.append(String.format(Locale.ROOT,"%02x",Вредност & 255)); return Текст.toString();
    }
    static Path 내부경로(Path 기준, String Назив) {
        Path ИСХОД = 기준.resolve(Назив).normalize();
        if (Назив.isEmpty() || Paths.get(Назив).isAbsolute() || !ИСХОД.startsWith(기준) || Назив.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 ПУТАЊА: " + Назив);
        for (Path 부분 : Paths.get(Назив)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 ПУТАЊА 금지: " + Назив);
        for (Path 현재 = ИСХОД; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + Назив);
        return ИСХОД;
    }
    static String 명령출력(List<String> Наредба) throws Exception {
        Process 과정 = new ProcessBuilder(Наредба).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String ИСХОД = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("Наредба 실패: " + Наредба.get(0)); return ИСХОД;
    }
    static void Распакуј(Path Архива, Path 목적) throws Exception {
        for (String Назив : 명령출력(Arrays.asList("tar","-tzf",Архива.toString())).split("\n")) 내부경로(목적, Назив);
        for (String Ред : 명령출력(Arrays.asList("tar","-tvzf",Архива.toString())).split("\n"))
            if (!Ред.isEmpty() && Ред.charAt(0) != '-' && Ред.charAt(0) != 'd') throw new IOException("외부 링크 또는 특수 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int 상태 = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",Архива.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (상태 != 0) throw new IOException("의존성 Архива 해제 실패");
    }
    static void 호출(Path 작업경로, Path Алати, List<String> Аргументи, Map<String,String> Окружење) throws Exception {
        List<String> Наредба = new ArrayList<>(Arrays.asList("python3", Алати.toString())); Наредба.addAll(Аргументи);
        ProcessBuilder 실행 = new ProcessBuilder(Наредба).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(Окружење);
        int 상태 = 실행.start().waitFor(); if (상태 != 0) throw new IOException("Алати 실패: " + Алати + " (" + 상태 + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] Аргументи) throws Exception {
        if (Аргументи.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String радња = Аргументи[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(радња)) throw new IllegalArgumentException("알 број 없는 радња");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Поставке = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).Чита();
        Path 소스 = 내부경로(기준,(String)Поставке.get("source")), 커널 = 내부경로(소스,(String)Поставке.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Поставке.get("owned_files");
        for (String Назив : 소유파일들) if (!Files.isRegularFile(내부경로(소스,Назив))) throw new IOException("소스 없음: " + Назив);
        if (радња.equals("check")) { System.out.println(Поставке.get("country") + " " + Поставке.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Поставке.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 ПУТАЊА ГРЕШКА");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path Архива = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Поставке.get("vendor_sha256");
        if (!해시(Архива).equals(기대해시)) throw new IOException("의존성 SHA-256 불일치");
        Path 표식 = 소스.resolve(".vendor-sha256");
        if (!Files.isRegularFile(표식) || !Files.readString(표식).trim().equals(기대해시)) { Распакуј(Архива, 소스); Files.writeString(표식,기대해시 + "\n"); }
        Map<String,String> Окружење = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (Окружење.containsKey("IP_CONFIG")) ipConfig = Paths.get(Окружење.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = 기준; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = 소스.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        Окружење.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(радња) && !Окружење.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Поставке.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                Распакуј(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            Окружење.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String Назив : 소유파일들) { 계산.update(Назив.getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(내부경로(소스,Назив))); }
        계산.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(계산.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (радња.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Поставке.get("builder")),Collections.emptyList(),Окружење);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(Аргументи).subList(1,Аргументи.length));
        if (радња.equals("run") || радња.equals("desktop")) {
            if (радња.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Поставке.get("runner")),추가인수,Окружење);
        } else if (радња.equals("image")) 호출(커널,내부경로(커널,(String)Поставке.get("image_builder")),추가인수,Окружење);
        else if (радња.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Поставке.get("system_tester")),추가인수,Окружење);
        }
    }
}
