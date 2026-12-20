// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 호스트 Java ၶိူင်ႈၵမ်ႉၵႅမ်. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String 원문; int 위치;
        자료해석기(String 글) { 원문 = 글; }
        void 빈칸() { while (위치 < 원문.length() && Character.isWhitespace(원문.charAt(위치))) 위치++; }
        Object 읽기() {
            빈칸(); char 글자 = 원문.charAt(위치++);
            if (글자 == '{') {
                Map<String,Object> 결과 = new LinkedHashMap<>(); 빈칸();
                if (원문.charAt(위치) == '}') { 위치++; return 결과; }
                while (true) {
                    String ၸိုဝ်ႈ = (String)읽기(); 빈칸(); if (원문.charAt(위치++) != ':') throw new IllegalArgumentException("자료 구분 ၽိတ်းပိူင်ႈ");
                    결과.put(ၸိုဝ်ႈ, 읽기()); 빈칸(); char 구분 = 원문.charAt(위치++);
                    if (구분 == '}') return 결과; if (구분 != ',') throw new IllegalArgumentException("자료 구분 ၽိတ်းပိူင်ႈ");
                }
            }
            if (글자 == '[') {
                List<Object> 결과 = new ArrayList<>(); 빈칸();
                if (원문.charAt(위치) == ']') { 위치++; return 결과; }
                while (true) {
                    결과.add(읽기()); 빈칸(); char 구분 = 원문.charAt(위치++);
                    if (구분 == ']') return 결과; if (구분 != ',') throw new IllegalArgumentException("자료 구분 ၽိတ်းပိူင်ႈ");
                }
            }
            if (글자 == '"') {
                StringBuilder 결과 = new StringBuilder();
                while (true) {
                    char သိုပ်ႇၵႂႃႇ = 원문.charAt(위치++); if (သိုပ်ႇၵႂႃႇ == '"') return 결과.toString();
                    if (သိုပ်ႇၵႂႃႇ == '\\') {
                        သိုပ်ႇၵႂႃႇ = 원문.charAt(위치++);
                        if (သိုပ်ႇၵႂႃႇ == 'u') { 결과.append((char)Integer.parseInt(원문.substring(위치, 위치 + 4),16)); 위치 += 4; continue; }
                        if (သိုပ်ႇၵႂႃႇ == 'n') သိုပ်ႇၵႂႃႇ = '\n'; else if (သိုပ်ႇၵႂႃႇ == 'r') သိုပ်ႇၵႂႃႇ = '\r'; else if (သိုပ်ႇၵႂႃႇ == 't') သိုပ်ႇၵႂႃႇ = '\t';
                        else if (သိုပ်ႇၵႂႃႇ == 'b') သိုပ်ႇၵႂႃႇ = '\b'; else if (သိုပ်ႇၵႂႃႇ == 'f') သိုပ်ႇၵႂႃႇ = '\f';
                        else if (သိုပ်ႇၵႂႃႇ != '"' && သိုပ်ႇၵႂႃႇ != '\\' && သိုပ်ႇၵႂႃႇ != '/') throw new IllegalArgumentException("문자 이스케이프 ၽိတ်းပိူင်ႈ");
                    }
                    결과.append(သိုပ်ႇၵႂႃႇ);
                }
            }
            int 시작 = 위치 - 1;
            while (위치 < 원문.length() && ",]} \t\r\n".indexOf(원문.charAt(위치)) < 0) 위치++;
            String ၶေႃႈၶၼ် = 원문.substring(시작, 위치);
            if (ၶေႃႈၶၼ်.equals("true")) return Boolean.TRUE; if (ၶေႃႈၶၼ်.equals("false")) return Boolean.FALSE; if (ၶေႃႈၶၼ်.equals("null")) return null;
            return Double.valueOf(ၶေႃႈၶၼ်);
        }
    }
    static String 해시(Path 경로) throws Exception {
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); byte[] 자료 = new byte[1024 * 1024];
        try (InputStream 입력 = Files.newInputStream(경로)) { for (int တၢင်းယၢဝ်း; (တၢင်းယၢဝ်း = 입력.read(자료)) >= 0;) 계산.update(자료,0,တၢင်းယၢဝ်း); }
        return 해시글(계산.digest());
    }
    static String 해시글(byte[] 자료) {
        StringBuilder 글 = new StringBuilder(); for (byte ၶေႃႈၶၼ် : 자료) 글.append(String.format(Locale.ROOT,"%02x",ၶေႃႈၶၼ် & 255)); return 글.toString();
    }
    static Path 내부경로(Path 기준, String ၸိုဝ်ႈ) {
        Path 결과 = 기준.resolve(ၸိုဝ်ႈ).normalize();
        if (ၸိုဝ်ႈ.isEmpty() || Paths.get(ၸိုဝ်ႈ).isAbsolute() || !결과.startsWith(기준) || ၸိုဝ်ႈ.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 경로: " + ၸိုဝ်ႈ);
        for (Path 부분 : Paths.get(ၸိုဝ်ႈ)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 경로 금지: " + ၸိုဝ်ႈ);
        for (Path 현재 = 결과; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + ၸိုဝ်ႈ);
        return 결과;
    }
    static String 명령출력(List<String> 명령) throws Exception {
        Process 과정 = new ProcessBuilder(명령).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String 결과 = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("명령 실패: " + 명령.get(0)); return 결과;
    }
    static void 풀기(Path 압축, Path 목적) throws Exception {
        for (String ၸိုဝ်ႈ : 명령출력(Arrays.asList("tar","-tzf",압축.toString())).split("\n")) 내부경로(목적, ၸိုဝ်ႈ);
        for (String 줄 : 명령출력(Arrays.asList("tar","-tvzf",압축.toString())).split("\n"))
            if (!줄.isEmpty() && 줄.charAt(0) != '-' && 줄.charAt(0) != 'd') throw new IOException("외부 링크 또는 특수 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int 상태 = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",압축.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (상태 != 0) throw new IOException("의존성 압축 해제 실패");
    }
    static void 호출(Path 작업경로, Path ၶိူင်ႈၵမ်ႉၵႅမ်, List<String> 인수, Map<String,String> 환경) throws Exception {
        List<String> 명령 = new ArrayList<>(Arrays.asList("python3", ၶိူင်ႈၵမ်ႉၵႅမ်.toString())); 명령.addAll(인수);
        ProcessBuilder 실행 = new ProcessBuilder(명령).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(환경);
        int 상태 = 실행.start().waitFor(); if (상태 != 0) throw new IOException("ၶိူင်ႈၵမ်ႉၵႅမ် 실패: " + ၶိူင်ႈၵမ်ႉၵႅမ် + " (" + 상태 + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] 인수) throws Exception {
        if (인수.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String 동작 = 인수[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(동작)) throw new IllegalArgumentException("알 수 없는 동작");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> ၵၢၼ်လိူၵ်ႈၶၼ် = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).읽기();
        Path 소스 = 내부경로(기준,(String)ၵၢၼ်လိူၵ်ႈၶၼ်.get("source")), 커널 = 내부경로(소스,(String)ၵၢၼ်လိူၵ်ႈၶၼ်.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)ၵၢၼ်လိူၵ်ႈၶၼ်.get("owned_files");
        for (String ၸိုဝ်ႈ : 소유파일들) if (!Files.isRegularFile(내부경로(소스,ၸိုဝ်ႈ))) throw new IOException("소스 없음: " + ၸိုဝ်ႈ);
        if (동작.equals("check")) { System.out.println(ၵၢၼ်လိူၵ်ႈၶၼ်.get("country") + " " + ၵၢၼ်လိူၵ်ႈၶၼ်.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)ၵၢၼ်လိူၵ်ႈၶၼ်.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 경로 ၽိတ်းပိူင်ႈ");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path 압축 = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)ၵၢၼ်လိူၵ်ႈၶၼ်.get("vendor_sha256");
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
            String 실행기해시 = (String)ၵၢၼ်လိူၵ်ႈၶၼ်.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                풀기(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            환경.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String ၸိုဝ်ႈ : 소유파일들) { 계산.update(ၸိုဝ်ႈ.getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(내부경로(소스,ၸိုဝ်ႈ))); }
        계산.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(계산.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (동작.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)ၵၢၼ်လိူၵ်ႈၶၼ်.get("builder")),Collections.emptyList(),환경);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(인수).subList(1,인수.length));
        if (동작.equals("run") || 동작.equals("desktop")) {
            if (동작.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)ၵၢၼ်လိူၵ်ႈၶၼ်.get("runner")),추가인수,환경);
        } else if (동작.equals("image")) 호출(커널,내부경로(커널,(String)ၵၢၼ်လိူၵ်ႈၶၼ်.get("image_builder")),추가인수,환경);
        else if (동작.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)ၵၢၼ်လိူၵ်ႈၶၼ်.get("system_tester")),추가인수,환경);
        }
    }
}
