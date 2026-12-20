// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 호스트 Java Tól. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String 원문; int støða;
        자료해석기(String 글) { 원문 = 글; }
        void 빈칸() { while (støða < 원문.length() && Character.isWhitespace(원문.charAt(støða))) støða++; }
        Object 읽기() {
            빈칸(); char 글자 = 원문.charAt(støða++);
            if (글자 == '{') {
                Map<String,Object> úrslit = new LinkedHashMap<>(); 빈칸();
                if (원문.charAt(støða) == '}') { støða++; return úrslit; }
                while (true) {
                    String Navn = (String)읽기(); 빈칸(); if (원문.charAt(støða++) != ':') throw new IllegalArgumentException("dáta 구분 Brek");
                    úrslit.put(Navn, 읽기()); 빈칸(); char 구분 = 원문.charAt(støða++);
                    if (구분 == '}') return úrslit; if (구분 != ',') throw new IllegalArgumentException("dáta 구분 Brek");
                }
            }
            if (글자 == '[') {
                List<Object> úrslit = new ArrayList<>(); 빈칸();
                if (원문.charAt(støða) == ']') { støða++; return úrslit; }
                while (true) {
                    úrslit.add(읽기()); 빈칸(); char 구분 = 원문.charAt(støða++);
                    if (구분 == ']') return úrslit; if (구분 != ',') throw new IllegalArgumentException("dáta 구분 Brek");
                }
            }
            if (글자 == '"') {
                StringBuilder úrslit = new StringBuilder();
                while (true) {
                    char 다음 = 원문.charAt(støða++); if (다음 == '"') return úrslit.toString();
                    if (다음 == '\\') {
                        다음 = 원문.charAt(støða++);
                        if (다음 == 'u') { úrslit.append((char)Integer.parseInt(원문.substring(støða, støða + 4),16)); støða += 4; continue; }
                        if (다음 == 'n') 다음 = '\n'; else if (다음 == 'r') 다음 = '\r'; else if (다음 == 't') 다음 = '\t';
                        else if (다음 == 'b') 다음 = '\b'; else if (다음 == 'f') 다음 = '\f';
                        else if (다음 != '"' && 다음 != '\\' && 다음 != '/') throw new IllegalArgumentException("문자 이스케이프 Brek");
                    }
                    úrslit.append(다음);
                }
            }
            int Koyr = støða - 1;
            while (støða < 원문.length() && ",]} \t\r\n".indexOf(원문.charAt(støða)) < 0) støða++;
            String Virði = 원문.substring(Koyr, støða);
            if (Virði.equals("true")) return Boolean.TRUE; if (Virði.equals("false")) return Boolean.FALSE; if (Virði.equals("null")) return null;
            return Double.valueOf(Virði);
        }
    }
    static String 해시(Path 경로) throws Exception {
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); byte[] dáta = new byte[1024 * 1024];
        try (InputStream 입력 = Files.newInputStream(경로)) { for (int longd; (longd = 입력.read(dáta)) >= 0;) 계산.update(dáta,0,longd); }
        return 해시글(계산.digest());
    }
    static String 해시글(byte[] dáta) {
        StringBuilder 글 = new StringBuilder(); for (byte Virði : dáta) 글.append(String.format(Locale.ROOT,"%02x",Virði & 255)); return 글.toString();
    }
    static Path 내부경로(Path 기준, String Navn) {
        Path úrslit = 기준.resolve(Navn).normalize();
        if (Navn.isEmpty() || Paths.get(Navn).isAbsolute() || !úrslit.startsWith(기준) || Navn.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 경로: " + Navn);
        for (Path 부분 : Paths.get(Navn)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 경로 금지: " + Navn);
        for (Path 현재 = úrslit; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + Navn);
        return úrslit;
    }
    static String 명령출력(List<String> Stýriboð) throws Exception {
        Process 과정 = new ProcessBuilder(Stýriboð).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String úrslit = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("Stýriboð 실패: " + Stýriboð.get(0)); return úrslit;
    }
    static void Avstúgva(Path Skjalasavn, Path 목적) throws Exception {
        for (String Navn : 명령출력(Arrays.asList("tar","-tzf",Skjalasavn.toString())).split("\n")) 내부경로(목적, Navn);
        for (String 줄 : 명령출력(Arrays.asList("tar","-tvzf",Skjalasavn.toString())).split("\n"))
            if (!줄.isEmpty() && 줄.charAt(0) != '-' && 줄.charAt(0) != 'd') throw new IOException("외부 링크 또는 특수 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int 상태 = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",Skjalasavn.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (상태 != 0) throw new IOException("의존성 Skjalasavn 해제 실패");
    }
    static void 호출(Path 작업경로, Path Tól, List<String> 인수, Map<String,String> umhvørvi) throws Exception {
        List<String> Stýriboð = new ArrayList<>(Arrays.asList("python3", Tól.toString())); Stýriboð.addAll(인수);
        ProcessBuilder 실행 = new ProcessBuilder(Stýriboð).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(umhvørvi);
        int 상태 = 실행.start().waitFor(); if (상태 != 0) throw new IOException("Tól 실패: " + Tól + " (" + 상태 + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] 인수) throws Exception {
        if (인수.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String 동작 = 인수[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(동작)) throw new IllegalArgumentException("알 tal 없는 동작");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Stillingar = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).읽기();
        Path 소스 = 내부경로(기준,(String)Stillingar.get("source")), 커널 = 내부경로(소스,(String)Stillingar.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Stillingar.get("owned_files");
        for (String Navn : 소유파일들) if (!Files.isRegularFile(내부경로(소스,Navn))) throw new IOException("소스 없음: " + Navn);
        if (동작.equals("check")) { System.out.println(Stillingar.get("country") + " " + Stillingar.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Stillingar.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 경로 Brek");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path Skjalasavn = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Stillingar.get("vendor_sha256");
        if (!해시(Skjalasavn).equals(기대해시)) throw new IOException("의존성 SHA-256 불일치");
        Path 표식 = 소스.resolve(".vendor-sha256");
        if (!Files.isRegularFile(표식) || !Files.readString(표식).trim().equals(기대해시)) { Avstúgva(Skjalasavn, 소스); Files.writeString(표식,기대해시 + "\n"); }
        Map<String,String> umhvørvi = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (umhvørvi.containsKey("IP_CONFIG")) ipConfig = Paths.get(umhvørvi.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = 기준; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = 소스.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        umhvørvi.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(동작) && !umhvørvi.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Stillingar.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                Avstúgva(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            umhvørvi.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String Navn : 소유파일들) { 계산.update(Navn.getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(내부경로(소스,Navn))); }
        계산.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(계산.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (동작.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Stillingar.get("builder")),Collections.emptyList(),umhvørvi);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(인수).subList(1,인수.length));
        if (동작.equals("run") || 동작.equals("desktop")) {
            if (동작.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Stillingar.get("runner")),추가인수,umhvørvi);
        } else if (동작.equals("image")) 호출(커널,내부경로(커널,(String)Stillingar.get("image_builder")),추가인수,umhvørvi);
        else if (동작.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Stillingar.get("system_tester")),추가인수,umhvørvi);
        }
    }
}
