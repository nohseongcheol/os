// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 호스트 Java imprescj. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String 원문; int Posizion;
        자료해석기(String Test) { 원문 = Test; }
        void 빈칸() { while (Posizion < 원문.length() && Character.isWhitespace(원문.charAt(Posizion))) Posizion++; }
        Object Lei() {
            빈칸(); char 글자 = 원문.charAt(Posizion++);
            if (글자 == '{') {
                Map<String,Object> ôfrin = new LinkedHashMap<>(); 빈칸();
                if (원문.charAt(Posizion) == '}') { Posizion++; return ôfrin; }
                while (true) {
                    String Nom = (String)Lei(); 빈칸(); if (원문.charAt(Posizion++) != ':') throw new IllegalArgumentException("자료 구분 Erôr");
                    ôfrin.put(Nom, Lei()); 빈칸(); char 구분 = 원문.charAt(Posizion++);
                    if (구분 == '}') return ôfrin; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Erôr");
                }
            }
            if (글자 == '[') {
                List<Object> ôfrin = new ArrayList<>(); 빈칸();
                if (원문.charAt(Posizion) == ']') { Posizion++; return ôfrin; }
                while (true) {
                    ôfrin.add(Lei()); 빈칸(); char 구분 = 원문.charAt(Posizion++);
                    if (구분 == ']') return ôfrin; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Erôr");
                }
            }
            if (글자 == '"') {
                StringBuilder ôfrin = new StringBuilder();
                while (true) {
                    char 다음 = 원문.charAt(Posizion++); if (다음 == '"') return ôfrin.toString();
                    if (다음 == '\\') {
                        다음 = 원문.charAt(Posizion++);
                        if (다음 == 'u') { ôfrin.append((char)Integer.parseInt(원문.substring(Posizion, Posizion + 4),16)); Posizion += 4; continue; }
                        if (다음 == 'n') 다음 = '\n'; else if (다음 == 'r') 다음 = '\r'; else if (다음 == 't') 다음 = '\t';
                        else if (다음 == 'b') 다음 = '\b'; else if (다음 == 'f') 다음 = '\f';
                        else if (다음 != '"' && 다음 != '\\' && 다음 != '/') throw new IllegalArgumentException("문자 이스케이프 Erôr");
                    }
                    ôfrin.append(다음);
                }
            }
            int Eseguis = Posizion - 1;
            while (Posizion < 원문.length() && ",]} \t\r\n".indexOf(원문.charAt(Posizion)) < 0) Posizion++;
            String Valôr = 원문.substring(Eseguis, Posizion);
            if (Valôr.equals("true")) return Boolean.TRUE; if (Valôr.equals("false")) return Boolean.FALSE; if (Valôr.equals("null")) return null;
            return Double.valueOf(Valôr);
        }
    }
    static String 해시(Path Percors) throws Exception {
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); byte[] 자료 = new byte[1024 * 1024];
        try (InputStream 입력 = Files.newInputStream(Percors)) { for (int 길이; (길이 = 입력.read(자료)) >= 0;) 계산.update(자료,0,길이); }
        return 해시글(계산.digest());
    }
    static String 해시글(byte[] 자료) {
        StringBuilder Test = new StringBuilder(); for (byte Valôr : 자료) Test.append(String.format(Locale.ROOT,"%02x",Valôr & 255)); return Test.toString();
    }
    static Path 내부경로(Path 기준, String Nom) {
        Path ôfrin = 기준.resolve(Nom).normalize();
        if (Nom.isEmpty() || Paths.get(Nom).isAbsolute() || !ôfrin.startsWith(기준) || Nom.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 Percors: " + Nom);
        for (Path 부분 : Paths.get(Nom)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 Percors 금지: " + Nom);
        for (Path 현재 = ôfrin; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + Nom);
        return ôfrin;
    }
    static String 명령출력(List<String> Comant) throws Exception {
        Process 과정 = new ProcessBuilder(Comant).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String ôfrin = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("Comant 실패: " + Comant.get(0)); return ôfrin;
    }
    static void Tire_fûr(Path Archivi, Path 목적) throws Exception {
        for (String Nom : 명령출력(Arrays.asList("tar","-tzf",Archivi.toString())).split("\n")) 내부경로(목적, Nom);
        for (String Rie : 명령출력(Arrays.asList("tar","-tvzf",Archivi.toString())).split("\n"))
            if (!Rie.isEmpty() && Rie.charAt(0) != '-' && Rie.charAt(0) != 'd') throw new IOException("외부 링크 또는 특수 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int Stât = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",Archivi.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (Stât != 0) throw new IOException("의존성 Archivi 해제 실패");
    }
    static void 호출(Path 작업경로, Path imprescj, List<String> Argoments, Map<String,String> Ambient) throws Exception {
        List<String> Comant = new ArrayList<>(Arrays.asList("python3", imprescj.toString())); Comant.addAll(Argoments);
        ProcessBuilder 실행 = new ProcessBuilder(Comant).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(Ambient);
        int Stât = 실행.start().waitFor(); if (Stât != 0) throw new IOException("imprescj 실패: " + imprescj + " (" + Stât + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] Argoments) throws Exception {
        if (Argoments.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String Azion = Argoments[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(Azion)) throw new IllegalArgumentException("알 numar 없는 Azion");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Impostazions = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).Lei();
        Path 소스 = 내부경로(기준,(String)Impostazions.get("source")), 커널 = 내부경로(소스,(String)Impostazions.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Impostazions.get("owned_files");
        for (String Nom : 소유파일들) if (!Files.isRegularFile(내부경로(소스,Nom))) throw new IOException("소스 없음: " + Nom);
        if (Azion.equals("check")) { System.out.println(Impostazions.get("country") + " " + Impostazions.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Impostazions.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 Percors Erôr");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path Archivi = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Impostazions.get("vendor_sha256");
        if (!해시(Archivi).equals(기대해시)) throw new IOException("의존성 SHA-256 불일치");
        Path 표식 = 소스.resolve(".vendor-sha256");
        if (!Files.isRegularFile(표식) || !Files.readString(표식).trim().equals(기대해시)) { Tire_fûr(Archivi, 소스); Files.writeString(표식,기대해시 + "\n"); }
        Map<String,String> Ambient = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (Ambient.containsKey("IP_CONFIG")) ipConfig = Paths.get(Ambient.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = 기준; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = 소스.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        Ambient.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(Azion) && !Ambient.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Impostazions.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                Tire_fûr(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            Ambient.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String Nom : 소유파일들) { 계산.update(Nom.getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(내부경로(소스,Nom))); }
        계산.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(계산.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (Azion.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Impostazions.get("builder")),Collections.emptyList(),Ambient);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(Argoments).subList(1,Argoments.length));
        if (Azion.equals("run") || Azion.equals("desktop")) {
            if (Azion.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Impostazions.get("runner")),추가인수,Ambient);
        } else if (Azion.equals("image")) 호출(커널,내부경로(커널,(String)Impostazions.get("image_builder")),추가인수,Ambient);
        else if (Azion.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Impostazions.get("system_tester")),추가인수,Ambient);
        }
    }
}
