// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 호스트 Java Toulys. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String 원문; int 위치;
        자료해석기(String 글) { 원문 = 글; }
        void 빈칸() { while (위치 < 원문.length() && Character.isWhitespace(원문.charAt(위치))) 위치++; }
        Object 읽기() {
            빈칸(); char 글자 = 원문.charAt(위치++);
            if (글자 == '{') {
                Map<String,Object> holyans = new LinkedHashMap<>(); 빈칸();
                if (원문.charAt(위치) == '}') { 위치++; return holyans; }
                while (true) {
                    String hanow = (String)읽기(); 빈칸(); if (원문.charAt(위치++) != ':') throw new IllegalArgumentException("자료 구분 Gwall");
                    holyans.put(hanow, 읽기()); 빈칸(); char 구분 = 원문.charAt(위치++);
                    if (구분 == '}') return holyans; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Gwall");
                }
            }
            if (글자 == '[') {
                List<Object> holyans = new ArrayList<>(); 빈칸();
                if (원문.charAt(위치) == ']') { 위치++; return holyans; }
                while (true) {
                    holyans.add(읽기()); 빈칸(); char 구분 = 원문.charAt(위치++);
                    if (구분 == ']') return holyans; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Gwall");
                }
            }
            if (글자 == '"') {
                StringBuilder holyans = new StringBuilder();
                while (true) {
                    char Nessa = 원문.charAt(위치++); if (Nessa == '"') return holyans.toString();
                    if (Nessa == '\\') {
                        Nessa = 원문.charAt(위치++);
                        if (Nessa == 'u') { holyans.append((char)Integer.parseInt(원문.substring(위치, 위치 + 4),16)); 위치 += 4; continue; }
                        if (Nessa == 'n') Nessa = '\n'; else if (Nessa == 'r') Nessa = '\r'; else if (Nessa == 't') Nessa = '\t';
                        else if (Nessa == 'b') Nessa = '\b'; else if (Nessa == 'f') Nessa = '\f';
                        else if (Nessa != '"' && Nessa != '\\' && Nessa != '/') throw new IllegalArgumentException("문자 이스케이프 Gwall");
                    }
                    holyans.append(Nessa);
                }
            }
            int 시작 = 위치 - 1;
            while (위치 < 원문.length() && ",]} \t\r\n".indexOf(원문.charAt(위치)) < 0) 위치++;
            String 값 = 원문.substring(시작, 위치);
            if (값.equals("true")) return Boolean.TRUE; if (값.equals("false")) return Boolean.FALSE; if (값.equals("null")) return null;
            return Double.valueOf(값);
        }
    }
    static String 해시(Path 경로) throws Exception {
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); byte[] 자료 = new byte[1024 * 1024];
        try (InputStream 입력 = Files.newInputStream(경로)) { for (int hys; (hys = 입력.read(자료)) >= 0;) 계산.update(자료,0,hys); }
        return 해시글(계산.digest());
    }
    static String 해시글(byte[] 자료) {
        StringBuilder 글 = new StringBuilder(); for (byte 값 : 자료) 글.append(String.format(Locale.ROOT,"%02x",값 & 255)); return 글.toString();
    }
    static Path 내부경로(Path 기준, String hanow) {
        Path holyans = 기준.resolve(hanow).normalize();
        if (hanow.isEmpty() || Paths.get(hanow).isAbsolute() || !holyans.startsWith(기준) || hanow.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 경로: " + hanow);
        for (Path 부분 : Paths.get(hanow)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 경로 금지: " + hanow);
        for (Path 현재 = holyans; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + hanow);
        return holyans;
    }
    static String 명령출력(List<String> 명령) throws Exception {
        Process 과정 = new ProcessBuilder(명령).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String holyans = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("명령 falladow: " + 명령.get(0)); return holyans;
    }
    static void 풀기(Path 압축, Path 목적) throws Exception {
        for (String hanow : 명령출력(Arrays.asList("tar","-tzf",압축.toString())).split("\n")) 내부경로(목적, hanow);
        for (String 줄 : 명령출력(Arrays.asList("tar","-tvzf",압축.toString())).split("\n"))
            if (!줄.isEmpty() && 줄.charAt(0) != '-' && 줄.charAt(0) != 'd') throw new IOException("외부 링크 또는 특수 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int 상태 = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",압축.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (상태 != 0) throw new IOException("의존성 압축 해제 falladow");
    }
    static void 호출(Path 작업경로, Path Toulys, List<String> oberadow, Map<String,String> 환경) throws Exception {
        List<String> 명령 = new ArrayList<>(Arrays.asList("python3", Toulys.toString())); 명령.addAll(oberadow);
        ProcessBuilder 실행 = new ProcessBuilder(명령).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(환경);
        int 상태 = 실행.start().waitFor(); if (상태 != 0) throw new IOException("Toulys falladow: " + Toulys + " (" + 상태 + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] oberadow) throws Exception {
        if (oberadow.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String 동작 = oberadow[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(동작)) throw new IllegalArgumentException("알 niver 없는 동작");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Settyansow = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).읽기();
        Path 소스 = 내부경로(기준,(String)Settyansow.get("source")), 커널 = 내부경로(소스,(String)Settyansow.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Settyansow.get("owned_files");
        for (String hanow : 소유파일들) if (!Files.isRegularFile(내부경로(소스,hanow))) throw new IOException("소스 없음: " + hanow);
        if (동작.equals("check")) { System.out.println(Settyansow.get("country") + " " + Settyansow.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Settyansow.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 경로 Gwall");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path 압축 = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Settyansow.get("vendor_sha256");
        if (!해시(압축).equals(기대해시)) throw new IOException("의존성 SHA-256 불일치");
        Path 표식 = 소스.resolve(".vendor-sha256");
        if (!Files.isRegularFile(표식) || !Files.readString(표식).trim().equals(기대해시)) { 풀기(압축, 소스); Files.writeString(표식,기대해시 + "\n"); }
        Map<String,String> 환경 = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (환경.containsKey("IP_CONFIG")) ipConfig = Paths.get(환경.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = 기준; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = 소스.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        환경.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(동작) && !환경.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Settyansow.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                풀기(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            환경.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String hanow : 소유파일들) { 계산.update(hanow.getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(내부경로(소스,hanow))); }
        계산.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(계산.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (동작.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Settyansow.get("builder")),Collections.emptyList(),환경);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(oberadow).subList(1,oberadow.length));
        if (동작.equals("run") || 동작.equals("desktop")) {
            if (동작.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Settyansow.get("runner")),추가인수,환경);
        } else if (동작.equals("image")) 호출(커널,내부경로(커널,(String)Settyansow.get("image_builder")),추가인수,환경);
        else if (동작.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Settyansow.get("system_tester")),추가인수,환경);
        }
    }
}
