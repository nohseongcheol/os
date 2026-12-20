// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 호스트 Java Usteyes. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String Sourdant; int Eplaeçmint;
        자료해석기(String Tecse) { Sourdant = Tecse; }
        void 빈칸() { while (Eplaeçmint < Sourdant.length() && Character.isWhitespace(Sourdant.charAt(Eplaeçmint))) Eplaeçmint++; }
        Object Lére() {
            빈칸(); char 글자 = Sourdant.charAt(Eplaeçmint++);
            if (글자 == '{') {
                Map<String,Object> rizultat = new LinkedHashMap<>(); 빈칸();
                if (Sourdant.charAt(Eplaeçmint) == '}') { Eplaeçmint++; return rizultat; }
                while (true) {
                    String No = (String)Lére(); 빈칸(); if (Sourdant.charAt(Eplaeçmint++) != ':') throw new IllegalArgumentException("자료 구분 AROKE");
                    rizultat.put(No, Lére()); 빈칸(); char 구분 = Sourdant.charAt(Eplaeçmint++);
                    if (구분 == '}') return rizultat; if (구분 != ',') throw new IllegalArgumentException("자료 구분 AROKE");
                }
            }
            if (글자 == '[') {
                List<Object> rizultat = new ArrayList<>(); 빈칸();
                if (Sourdant.charAt(Eplaeçmint) == ']') { Eplaeçmint++; return rizultat; }
                while (true) {
                    rizultat.add(Lére()); 빈칸(); char 구분 = Sourdant.charAt(Eplaeçmint++);
                    if (구분 == ']') return rizultat; if (구분 != ',') throw new IllegalArgumentException("자료 구분 AROKE");
                }
            }
            if (글자 == '"') {
                StringBuilder rizultat = new StringBuilder();
                while (true) {
                    char 다음 = Sourdant.charAt(Eplaeçmint++); if (다음 == '"') return rizultat.toString();
                    if (다음 == '\\') {
                        다음 = Sourdant.charAt(Eplaeçmint++);
                        if (다음 == 'u') { rizultat.append((char)Integer.parseInt(Sourdant.substring(Eplaeçmint, Eplaeçmint + 4),16)); Eplaeçmint += 4; continue; }
                        if (다음 == 'n') 다음 = '\n'; else if (다음 == 'r') 다음 = '\r'; else if (다음 == 't') 다음 = '\t';
                        else if (다음 == 'b') 다음 = '\b'; else if (다음 == 'f') 다음 = '\f';
                        else if (다음 != '"' && 다음 != '\\' && 다음 != '/') throw new IllegalArgumentException("문자 이스케이프 AROKE");
                    }
                    rizultat.append(다음);
                }
            }
            int Enonder_2 = Eplaeçmint - 1;
            while (Eplaeçmint < Sourdant.length() && ",]} \t\r\n".indexOf(Sourdant.charAt(Eplaeçmint)) < 0) Eplaeçmint++;
            String Valixhance = Sourdant.substring(Enonder_2, Eplaeçmint);
            if (Valixhance.equals("true")) return Boolean.TRUE; if (Valixhance.equals("false")) return Boolean.FALSE; if (Valixhance.equals("null")) return null;
            return Double.valueOf(Valixhance);
        }
    }
    static String 해시(Path Tchimin) throws Exception {
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); byte[] 자료 = new byte[1024 * 1024];
        try (InputStream 입력 = Files.newInputStream(Tchimin)) { for (int 길이; (길이 = 입력.read(자료)) >= 0;) 계산.update(자료,0,길이); }
        return 해시글(계산.digest());
    }
    static String 해시글(byte[] 자료) {
        StringBuilder Tecse = new StringBuilder(); for (byte Valixhance : 자료) Tecse.append(String.format(Locale.ROOT,"%02x",Valixhance & 255)); return Tecse.toString();
    }
    static Path 내부경로(Path 기준, String No) {
        Path rizultat = 기준.resolve(No).normalize();
        if (No.isEmpty() || Paths.get(No).isAbsolute() || !rizultat.startsWith(기준) || No.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 Tchimin: " + No);
        for (Path 부분 : Paths.get(No)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 Tchimin 금지: " + No);
        for (Path 현재 = rizultat; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + No);
        return rizultat;
    }
    static String 명령출력(List<String> Comande) throws Exception {
        Process 과정 = new ProcessBuilder(Comande).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String rizultat = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("Comande 실패: " + Comande.get(0)); return rizultat;
    }
    static void 풀기(Path 압축, Path 목적) throws Exception {
        for (String No : 명령출력(Arrays.asList("tar","-tzf",압축.toString())).split("\n")) 내부경로(목적, No);
        for (String 줄 : 명령출력(Arrays.asList("tar","-tvzf",압축.toString())).split("\n"))
            if (!줄.isEmpty() && 줄.charAt(0) != '-' && 줄.charAt(0) != 'd') throw new IOException("외부 링크 또는 특수 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int 상태 = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",압축.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (상태 != 0) throw new IOException("의존성 압축 해제 실패");
    }
    static void 호출(Path 작업경로, Path Usteyes, List<String> Årgumints, Map<String,String> 환경) throws Exception {
        List<String> Comande = new ArrayList<>(Arrays.asList("python3", Usteyes.toString())); Comande.addAll(Årgumints);
        ProcessBuilder 실행 = new ProcessBuilder(Comande).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(환경);
        int 상태 = 실행.start().waitFor(); if (상태 != 0) throw new IOException("Usteyes 실패: " + Usteyes + " (" + 상태 + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] Årgumints) throws Exception {
        if (Årgumints.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String Accion = Årgumints[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(Accion)) throw new IllegalArgumentException("알 limero 없는 Accion");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Apontiaedjes = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).Lére();
        Path 소스 = 내부경로(기준,(String)Apontiaedjes.get("source")), 커널 = 내부경로(소스,(String)Apontiaedjes.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Apontiaedjes.get("owned_files");
        for (String No : 소유파일들) if (!Files.isRegularFile(내부경로(소스,No))) throw new IOException("소스 없음: " + No);
        if (Accion.equals("check")) { System.out.println(Apontiaedjes.get("country") + " " + Apontiaedjes.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Apontiaedjes.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 Tchimin AROKE");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path 압축 = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Apontiaedjes.get("vendor_sha256");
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
        if (Arrays.asList("run","desktop","test-system").contains(Accion) && !환경.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Apontiaedjes.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                풀기(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            환경.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String No : 소유파일들) { 계산.update(No.getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(내부경로(소스,No))); }
        계산.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(계산.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (Accion.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Apontiaedjes.get("builder")),Collections.emptyList(),환경);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(Årgumints).subList(1,Årgumints.length));
        if (Accion.equals("run") || Accion.equals("desktop")) {
            if (Accion.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Apontiaedjes.get("runner")),추가인수,환경);
        } else if (Accion.equals("image")) 호출(커널,내부경로(커널,(String)Apontiaedjes.get("image_builder")),추가인수,환경);
        else if (Accion.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Apontiaedjes.get("system_tester")),추가인수,환경);
        }
    }
}
