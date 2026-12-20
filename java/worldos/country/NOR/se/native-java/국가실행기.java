// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 호스트 Java Reaiddut. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String Gáldu; int 위치;
        자료해석기(String teaksta) { Gáldu = teaksta; }
        void 빈칸() { while (위치 < Gáldu.length() && Character.isWhitespace(Gáldu.charAt(위치))) 위치++; }
        Object Loga() {
            빈칸(); char 글자 = Gáldu.charAt(위치++);
            if (글자 == '{') {
                Map<String,Object> boađus = new LinkedHashMap<>(); 빈칸();
                if (Gáldu.charAt(위치) == '}') { 위치++; return boađus; }
                while (true) {
                    String Namma = (String)Loga(); 빈칸(); if (Gáldu.charAt(위치++) != ':') throw new IllegalArgumentException("자료 구분 Meattáhus");
                    boađus.put(Namma, Loga()); 빈칸(); char 구분 = Gáldu.charAt(위치++);
                    if (구분 == '}') return boađus; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Meattáhus");
                }
            }
            if (글자 == '[') {
                List<Object> boađus = new ArrayList<>(); 빈칸();
                if (Gáldu.charAt(위치) == ']') { 위치++; return boađus; }
                while (true) {
                    boađus.add(Loga()); 빈칸(); char 구분 = Gáldu.charAt(위치++);
                    if (구분 == ']') return boađus; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Meattáhus");
                }
            }
            if (글자 == '"') {
                StringBuilder boađus = new StringBuilder();
                while (true) {
                    char 다음 = Gáldu.charAt(위치++); if (다음 == '"') return boađus.toString();
                    if (다음 == '\\') {
                        다음 = Gáldu.charAt(위치++);
                        if (다음 == 'u') { boađus.append((char)Integer.parseInt(Gáldu.substring(위치, 위치 + 4),16)); 위치 += 4; continue; }
                        if (다음 == 'n') 다음 = '\n'; else if (다음 == 'r') 다음 = '\r'; else if (다음 == 't') 다음 = '\t';
                        else if (다음 == 'b') 다음 = '\b'; else if (다음 == 'f') 다음 = '\f';
                        else if (다음 != '"' && 다음 != '\\' && 다음 != '/') throw new IllegalArgumentException("čálamearka 이스케이프 Meattáhus");
                    }
                    boađus.append(다음);
                }
            }
            int 시작 = 위치 - 1;
            while (위치 < Gáldu.length() && ",]} \t\r\n".indexOf(Gáldu.charAt(위치)) < 0) 위치++;
            String Árvu = Gáldu.substring(시작, 위치);
            if (Árvu.equals("true")) return Boolean.TRUE; if (Árvu.equals("false")) return Boolean.FALSE; if (Árvu.equals("null")) return null;
            return Double.valueOf(Árvu);
        }
    }
    static String 해시(Path 경로) throws Exception {
        MessageDigest luoitu = MessageDigest.getInstance("SHA-256"); byte[] 자료 = new byte[1024 * 1024];
        try (InputStream biebman = Files.newInputStream(경로)) { for (int guhkkodat; (guhkkodat = biebman.read(자료)) >= 0;) luoitu.update(자료,0,guhkkodat); }
        return 해시글(luoitu.digest());
    }
    static String 해시글(byte[] 자료) {
        StringBuilder teaksta = new StringBuilder(); for (byte Árvu : 자료) teaksta.append(String.format(Locale.ROOT,"%02x",Árvu & 255)); return teaksta.toString();
    }
    static Path 내부경로(Path 기준, String Namma) {
        Path boađus = 기준.resolve(Namma).normalize();
        if (Namma.isEmpty() || Paths.get(Namma).isAbsolute() || !boađus.startsWith(기준) || Namma.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 경로: " + Namma);
        for (Path 부분 : Paths.get(Namma)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 경로 금지: " + Namma);
        for (Path 현재 = boađus; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + Namma);
        return boađus;
    }
    static String 명령출력(List<String> Gohččun) throws Exception {
        Process 과정 = new ProcessBuilder(Gohččun).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String boađus = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("Gohččun 실패: " + Gohččun.get(0)); return boađus;
    }
    static void 풀기(Path 압축, Path 목적) throws Exception {
        for (String Namma : 명령출력(Arrays.asList("tar","-tzf",압축.toString())).split("\n")) 내부경로(목적, Namma);
        for (String 줄 : 명령출력(Arrays.asList("tar","-tvzf",압축.toString())).split("\n"))
            if (!줄.isEmpty() && 줄.charAt(0) != '-' && 줄.charAt(0) != 'd') throw new IOException("외부 링크 또는 특수 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int 상태 = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",압축.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (상태 != 0) throw new IOException("의존성 압축 해제 실패");
    }
    static void 호출(Path 작업경로, Path Reaiddut, List<String> Argumeanttat, Map<String,String> luondu) throws Exception {
        List<String> Gohččun = new ArrayList<>(Arrays.asList("python3", Reaiddut.toString())); Gohččun.addAll(Argumeanttat);
        ProcessBuilder 실행 = new ProcessBuilder(Gohččun).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(luondu);
        int 상태 = 실행.start().waitFor(); if (상태 != 0) throw new IOException("Reaiddut 실패: " + Reaiddut + " (" + 상태 + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] Argumeanttat) throws Exception {
        if (Argumeanttat.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String Doaibma = Argumeanttat[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(Doaibma)) throw new IllegalArgumentException("알 nummar 없는 Doaibma");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Ásahusat = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).Loga();
        Path 소스 = 내부경로(기준,(String)Ásahusat.get("source")), 커널 = 내부경로(소스,(String)Ásahusat.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Ásahusat.get("owned_files");
        for (String Namma : 소유파일들) if (!Files.isRegularFile(내부경로(소스,Namma))) throw new IOException("소스 없음: " + Namma);
        if (Doaibma.equals("check")) { System.out.println(Ásahusat.get("country") + " " + Ásahusat.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Ásahusat.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 경로 Meattáhus");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path 압축 = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Ásahusat.get("vendor_sha256");
        if (!해시(압축).equals(기대해시)) throw new IOException("의존성 SHA-256 불일치");
        Path 표식 = 소스.resolve(".vendor-sha256");
        if (!Files.isRegularFile(표식) || !Files.readString(표식).trim().equals(기대해시)) { 풀기(압축, 소스); Files.writeString(표식,기대해시 + "\n"); }
        Map<String,String> luondu = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (luondu.containsKey("IP_CONFIG")) ipConfig = Paths.get(luondu.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = 기준; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = 소스.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        luondu.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(Doaibma) && !luondu.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Ásahusat.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                풀기(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            luondu.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest luoitu = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String Namma : 소유파일들) { luoitu.update(Namma.getBytes(StandardCharsets.UTF_8)); luoitu.update(Files.readAllBytes(내부경로(소스,Namma))); }
        luoitu.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); luoitu.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(luoitu.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (Doaibma.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Ásahusat.get("builder")),Collections.emptyList(),luondu);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(Argumeanttat).subList(1,Argumeanttat.length));
        if (Doaibma.equals("run") || Doaibma.equals("desktop")) {
            if (Doaibma.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Ásahusat.get("runner")),추가인수,luondu);
        } else if (Doaibma.equals("image")) 호출(커널,내부경로(커널,(String)Ásahusat.get("image_builder")),추가인수,luondu);
        else if (Doaibma.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Ásahusat.get("system_tester")),추가인수,luondu);
        }
    }
}
