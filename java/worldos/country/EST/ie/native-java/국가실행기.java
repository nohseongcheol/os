// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 호스트 Java Utensiles. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String 원문; int Position;
        자료해석기(String 글) { 원문 = 글; }
        void 빈칸() { while (Position < 원문.length() && Character.isWhitespace(원문.charAt(Position))) Position++; }
        Object 읽기() {
            빈칸(); char 글자 = 원문.charAt(Position++);
            if (글자 == '{') {
                Map<String,Object> 결과 = new LinkedHashMap<>(); 빈칸();
                if (원문.charAt(Position) == '}') { Position++; return 결과; }
                while (true) {
                    String Nómine = (String)읽기(); 빈칸(); if (원문.charAt(Position++) != ':') throw new IllegalArgumentException("자료 구분 Erra");
                    결과.put(Nómine, 읽기()); 빈칸(); char 구분 = 원문.charAt(Position++);
                    if (구분 == '}') return 결과; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Erra");
                }
            }
            if (글자 == '[') {
                List<Object> 결과 = new ArrayList<>(); 빈칸();
                if (원문.charAt(Position) == ']') { Position++; return 결과; }
                while (true) {
                    결과.add(읽기()); 빈칸(); char 구분 = 원문.charAt(Position++);
                    if (구분 == ']') return 결과; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Erra");
                }
            }
            if (글자 == '"') {
                StringBuilder 결과 = new StringBuilder();
                while (true) {
                    char 다음 = 원문.charAt(Position++); if (다음 == '"') return 결과.toString();
                    if (다음 == '\\') {
                        다음 = 원문.charAt(Position++);
                        if (다음 == 'u') { 결과.append((char)Integer.parseInt(원문.substring(Position, Position + 4),16)); Position += 4; continue; }
                        if (다음 == 'n') 다음 = '\n'; else if (다음 == 'r') 다음 = '\r'; else if (다음 == 't') 다음 = '\t';
                        else if (다음 == 'b') 다음 = '\b'; else if (다음 == 'f') 다음 = '\f';
                        else if (다음 != '"' && 다음 != '\\' && 다음 != '/') throw new IllegalArgumentException("문자 이스케이프 Erra");
                    }
                    결과.append(다음);
                }
            }
            int 시작 = Position - 1;
            while (Position < 원문.length() && ",]} \t\r\n".indexOf(원문.charAt(Position)) < 0) Position++;
            String Valore = 원문.substring(시작, Position);
            if (Valore.equals("true")) return Boolean.TRUE; if (Valore.equals("false")) return Boolean.FALSE; if (Valore.equals("null")) return null;
            return Double.valueOf(Valore);
        }
    }
    static String 해시(Path Rute) throws Exception {
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); byte[] 자료 = new byte[1024 * 1024];
        try (InputStream 입력 = Files.newInputStream(Rute)) { for (int 길이; (길이 = 입력.read(자료)) >= 0;) 계산.update(자료,0,길이); }
        return 해시글(계산.digest());
    }
    static String 해시글(byte[] 자료) {
        StringBuilder 글 = new StringBuilder(); for (byte Valore : 자료) 글.append(String.format(Locale.ROOT,"%02x",Valore & 255)); return 글.toString();
    }
    static Path 내부경로(Path 기준, String Nómine) {
        Path 결과 = 기준.resolve(Nómine).normalize();
        if (Nómine.isEmpty() || Paths.get(Nómine).isAbsolute() || !결과.startsWith(기준) || Nómine.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 Rute: " + Nómine);
        for (Path 부분 : Paths.get(Nómine)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 Rute 금지: " + Nómine);
        for (Path 현재 = 결과; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + Nómine);
        return 결과;
    }
    static String 명령출력(List<String> 명령) throws Exception {
        Process 과정 = new ProcessBuilder(명령).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String 결과 = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("명령 실패: " + 명령.get(0)); return 결과;
    }
    static void Extraer(Path Archive, Path 목적) throws Exception {
        for (String Nómine : 명령출력(Arrays.asList("tar","-tzf",Archive.toString())).split("\n")) 내부경로(목적, Nómine);
        for (String 줄 : 명령출력(Arrays.asList("tar","-tvzf",Archive.toString())).split("\n"))
            if (!줄.isEmpty() && 줄.charAt(0) != '-' && 줄.charAt(0) != 'd') throw new IOException("외부 링크 또는 특수 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int Statu = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",Archive.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (Statu != 0) throw new IOException("의존성 Archive 해제 실패");
    }
    static void 호출(Path 작업경로, Path Utensiles, List<String> 인수, Map<String,String> 환경) throws Exception {
        List<String> 명령 = new ArrayList<>(Arrays.asList("python3", Utensiles.toString())); 명령.addAll(인수);
        ProcessBuilder 실행 = new ProcessBuilder(명령).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(환경);
        int Statu = 실행.start().waitFor(); if (Statu != 0) throw new IOException("Utensiles 실패: " + Utensiles + " (" + Statu + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] 인수) throws Exception {
        if (인수.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String Action = 인수[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(Action)) throw new IllegalArgumentException("알 수 없는 Action");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Configurationes = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).읽기();
        Path 소스 = 내부경로(기준,(String)Configurationes.get("source")), 커널 = 내부경로(소스,(String)Configurationes.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Configurationes.get("owned_files");
        for (String Nómine : 소유파일들) if (!Files.isRegularFile(내부경로(소스,Nómine))) throw new IOException("소스 없음: " + Nómine);
        if (Action.equals("check")) { System.out.println(Configurationes.get("country") + " " + Configurationes.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Configurationes.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 Rute Erra");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path Archive = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Configurationes.get("vendor_sha256");
        if (!해시(Archive).equals(기대해시)) throw new IOException("의존성 SHA-256 불일치");
        Path 표식 = 소스.resolve(".vendor-sha256");
        if (!Files.isRegularFile(표식) || !Files.readString(표식).trim().equals(기대해시)) { Extraer(Archive, 소스); Files.writeString(표식,기대해시 + "\n"); }
        Map<String,String> 환경 = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (환경.containsKey("IP_CONFIG")) ipConfig = Paths.get(환경.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = 기준; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = 소스.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        환경.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(Action) && !환경.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Configurationes.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                Extraer(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            환경.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String Nómine : 소유파일들) { 계산.update(Nómine.getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(내부경로(소스,Nómine))); }
        계산.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(계산.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (Action.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Configurationes.get("builder")),Collections.emptyList(),환경);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(인수).subList(1,인수.length));
        if (Action.equals("run") || Action.equals("desktop")) {
            if (Action.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Configurationes.get("runner")),추가인수,환경);
        } else if (Action.equals("image")) 호출(커널,내부경로(커널,(String)Configurationes.get("image_builder")),추가인수,환경);
        else if (Action.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Configurationes.get("system_tester")),추가인수,환경);
        }
    }
}
