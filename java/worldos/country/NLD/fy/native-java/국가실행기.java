// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 host Java Ark. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String Boarne_koade; int plak;
        자료해석기(String Tekst) { Boarne_koade = Tekst; }
        void 빈칸() { while (plak < Boarne_koade.length() && Character.isWhitespace(Boarne_koade.charAt(plak))) plak++; }
        Object Lêze() {
            빈칸(); char Teken = Boarne_koade.charAt(plak++);
            if (Teken == '{') {
                Map<String,Object> ôfrin = new LinkedHashMap<>(); 빈칸();
                if (Boarne_koade.charAt(plak) == '}') { plak++; return ôfrin; }
                while (true) {
                    String Namme = (String)Lêze(); 빈칸(); if (Boarne_koade.charAt(plak++) != ':') throw new IllegalArgumentException("자료 구분 Flater");
                    ôfrin.put(Namme, Lêze()); 빈칸(); char 구분 = Boarne_koade.charAt(plak++);
                    if (구분 == '}') return ôfrin; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Flater");
                }
            }
            if (Teken == '[') {
                List<Object> ôfrin = new ArrayList<>(); 빈칸();
                if (Boarne_koade.charAt(plak) == ']') { plak++; return ôfrin; }
                while (true) {
                    ôfrin.add(Lêze()); 빈칸(); char 구분 = Boarne_koade.charAt(plak++);
                    if (구분 == ']') return ôfrin; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Flater");
                }
            }
            if (Teken == '"') {
                StringBuilder ôfrin = new StringBuilder();
                while (true) {
                    char 다음 = Boarne_koade.charAt(plak++); if (다음 == '"') return ôfrin.toString();
                    if (다음 == '\\') {
                        다음 = Boarne_koade.charAt(plak++);
                        if (다음 == 'u') { ôfrin.append((char)Integer.parseInt(Boarne_koade.substring(plak, plak + 4),16)); plak += 4; continue; }
                        if (다음 == 'n') 다음 = '\n'; else if (다음 == 'r') 다음 = '\r'; else if (다음 == 't') 다음 = '\t';
                        else if (다음 == 'b') 다음 = '\b'; else if (다음 == 'f') 다음 = '\f';
                        else if (다음 != '"' && 다음 != '\\' && 다음 != '/') throw new IllegalArgumentException("문자 이스케이프 Flater");
                    }
                    ôfrin.append(다음);
                }
            }
            int Start = plak - 1;
            while (plak < Boarne_koade.length() && ",]} \t\r\n".indexOf(Boarne_koade.charAt(plak)) < 0) plak++;
            String Wearde = Boarne_koade.substring(Start, plak);
            if (Wearde.equals("true")) return Boolean.TRUE; if (Wearde.equals("false")) return Boolean.FALSE; if (Wearde.equals("null")) return null;
            return Double.valueOf(Wearde);
        }
    }
    static String 해시(Path 경로) throws Exception {
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); byte[] 자료 = new byte[1024 * 1024];
        try (InputStream Ynfier = Files.newInputStream(경로)) { for (int lingtemaat; (lingtemaat = Ynfier.read(자료)) >= 0;) 계산.update(자료,0,lingtemaat); }
        return 해시글(계산.digest());
    }
    static String 해시글(byte[] 자료) {
        StringBuilder Tekst = new StringBuilder(); for (byte Wearde : 자료) Tekst.append(String.format(Locale.ROOT,"%02x",Wearde & 255)); return Tekst.toString();
    }
    static Path 내부경로(Path 기준, String Namme) {
        Path ôfrin = 기준.resolve(Namme).normalize();
        if (Namme.isEmpty() || Paths.get(Namme).isAbsolute() || !ôfrin.startsWith(기준) || Namme.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 경로: " + Namme);
        for (Path 부분 : Paths.get(Namme)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 경로 금지: " + Namme);
        for (Path 현재 = ôfrin; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + Namme);
        return ôfrin;
    }
    static String 명령출력(List<String> Kommando) throws Exception {
        Process 과정 = new ProcessBuilder(Kommando).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String ôfrin = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("Kommando 실패: " + Kommando.get(0)); return ôfrin;
    }
    static void 풀기(Path 압축, Path 목적) throws Exception {
        for (String Namme : 명령출력(Arrays.asList("tar","-tzf",압축.toString())).split("\n")) 내부경로(목적, Namme);
        for (String 줄 : 명령출력(Arrays.asList("tar","-tvzf",압축.toString())).split("\n"))
            if (!줄.isEmpty() && 줄.charAt(0) != '-' && 줄.charAt(0) != 'd') throw new IOException("외부 링크 또는 Spesjaal 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int 상태 = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",압축.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (상태 != 0) throw new IOException("의존성 압축 해제 실패");
    }
    static void 호출(Path 작업경로, Path Ark, List<String> Arguminten, Map<String,String> fermidden) throws Exception {
        List<String> Kommando = new ArrayList<>(Arrays.asList("python3", Ark.toString())); Kommando.addAll(Arguminten);
        ProcessBuilder 실행 = new ProcessBuilder(Kommando).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(fermidden);
        int 상태 = 실행.start().waitFor(); if (상태 != 0) throw new IOException("Ark 실패: " + Ark + " (" + 상태 + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] Arguminten) throws Exception {
        if (Arguminten.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String Aksje = Arguminten[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(Aksje)) throw new IllegalArgumentException("알 nûmer 없는 Aksje");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Ynstellings = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).Lêze();
        Path 소스 = 내부경로(기준,(String)Ynstellings.get("source")), 커널 = 내부경로(소스,(String)Ynstellings.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Ynstellings.get("owned_files");
        for (String Namme : 소유파일들) if (!Files.isRegularFile(내부경로(소스,Namme))) throw new IOException("소스 없음: " + Namme);
        if (Aksje.equals("check")) { System.out.println(Ynstellings.get("country") + " " + Ynstellings.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Ynstellings.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 경로 Flater");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path 압축 = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Ynstellings.get("vendor_sha256");
        if (!해시(압축).equals(기대해시)) throw new IOException("의존성 SHA-256 불일치");
        Path 표식 = 소스.resolve(".vendor-sha256");
        if (!Files.isRegularFile(표식) || !Files.readString(표식).trim().equals(기대해시)) { 풀기(압축, 소스); Files.writeString(표식,기대해시 + "\n"); }
        Map<String,String> fermidden = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (fermidden.containsKey("IP_CONFIG")) ipConfig = Paths.get(fermidden.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = 기준; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = 소스.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        fermidden.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(Aksje) && !fermidden.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Ynstellings.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                풀기(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            fermidden.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String Namme : 소유파일들) { 계산.update(Namme.getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(내부경로(소스,Namme))); }
        계산.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(계산.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (Aksje.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Ynstellings.get("builder")),Collections.emptyList(),fermidden);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(Arguminten).subList(1,Arguminten.length));
        if (Aksje.equals("run") || Aksje.equals("desktop")) {
            if (Aksje.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Ynstellings.get("runner")),추가인수,fermidden);
        } else if (Aksje.equals("image")) 호출(커널,내부경로(커널,(String)Ynstellings.get("image_builder")),추가인수,fermidden);
        else if (Aksje.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Ynstellings.get("system_tester")),추가인수,fermidden);
        }
    }
}
