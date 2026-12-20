// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 호스트 Java Meeshaalee. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String Lakkadda_maddaa; int Qubannoo;
        자료해석기(String 글) { Lakkadda_maddaa = 글; }
        void 빈칸() { while (Qubannoo < Lakkadda_maddaa.length() && Character.isWhitespace(Lakkadda_maddaa.charAt(Qubannoo))) Qubannoo++; }
        Object 읽기() {
            빈칸(); char 글자 = Lakkadda_maddaa.charAt(Qubannoo++);
            if (글자 == '{') {
                Map<String,Object> Bu_aa = new LinkedHashMap<>(); 빈칸();
                if (Lakkadda_maddaa.charAt(Qubannoo) == '}') { Qubannoo++; return Bu_aa; }
                while (true) {
                    String maqaa = (String)읽기(); 빈칸(); if (Lakkadda_maddaa.charAt(Qubannoo++) != ':') throw new IllegalArgumentException("자료 구분 Dogoggora");
                    Bu_aa.put(maqaa, 읽기()); 빈칸(); char 구분 = Lakkadda_maddaa.charAt(Qubannoo++);
                    if (구분 == '}') return Bu_aa; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Dogoggora");
                }
            }
            if (글자 == '[') {
                List<Object> Bu_aa = new ArrayList<>(); 빈칸();
                if (Lakkadda_maddaa.charAt(Qubannoo) == ']') { Qubannoo++; return Bu_aa; }
                while (true) {
                    Bu_aa.add(읽기()); 빈칸(); char 구분 = Lakkadda_maddaa.charAt(Qubannoo++);
                    if (구분 == ']') return Bu_aa; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Dogoggora");
                }
            }
            if (글자 == '"') {
                StringBuilder Bu_aa = new StringBuilder();
                while (true) {
                    char Kan_itti_aanu = Lakkadda_maddaa.charAt(Qubannoo++); if (Kan_itti_aanu == '"') return Bu_aa.toString();
                    if (Kan_itti_aanu == '\\') {
                        Kan_itti_aanu = Lakkadda_maddaa.charAt(Qubannoo++);
                        if (Kan_itti_aanu == 'u') { Bu_aa.append((char)Integer.parseInt(Lakkadda_maddaa.substring(Qubannoo, Qubannoo + 4),16)); Qubannoo += 4; continue; }
                        if (Kan_itti_aanu == 'n') Kan_itti_aanu = '\n'; else if (Kan_itti_aanu == 'r') Kan_itti_aanu = '\r'; else if (Kan_itti_aanu == 't') Kan_itti_aanu = '\t';
                        else if (Kan_itti_aanu == 'b') Kan_itti_aanu = '\b'; else if (Kan_itti_aanu == 'f') Kan_itti_aanu = '\f';
                        else if (Kan_itti_aanu != '"' && Kan_itti_aanu != '\\' && Kan_itti_aanu != '/') throw new IllegalArgumentException("문자 이스케이프 Dogoggora");
                    }
                    Bu_aa.append(Kan_itti_aanu);
                }
            }
            int 시작 = Qubannoo - 1;
            while (Qubannoo < Lakkadda_maddaa.length() && ",]} \t\r\n".indexOf(Lakkadda_maddaa.charAt(Qubannoo)) < 0) Qubannoo++;
            String Duudhaa = Lakkadda_maddaa.substring(시작, Qubannoo);
            if (Duudhaa.equals("true")) return Boolean.TRUE; if (Duudhaa.equals("false")) return Boolean.FALSE; if (Duudhaa.equals("null")) return null;
            return Double.valueOf(Duudhaa);
        }
    }
    static String 해시(Path 경로) throws Exception {
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); byte[] 자료 = new byte[1024 * 1024];
        try (InputStream Naqa = Files.newInputStream(경로)) { for (int dheerina; (dheerina = Naqa.read(자료)) >= 0;) 계산.update(자료,0,dheerina); }
        return 해시글(계산.digest());
    }
    static String 해시글(byte[] 자료) {
        StringBuilder 글 = new StringBuilder(); for (byte Duudhaa : 자료) 글.append(String.format(Locale.ROOT,"%02x",Duudhaa & 255)); return 글.toString();
    }
    static Path 내부경로(Path 기준, String maqaa) {
        Path Bu_aa = 기준.resolve(maqaa).normalize();
        if (maqaa.isEmpty() || Paths.get(maqaa).isAbsolute() || !Bu_aa.startsWith(기준) || maqaa.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 경로: " + maqaa);
        for (Path 부분 : Paths.get(maqaa)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 경로 금지: " + maqaa);
        for (Path 현재 = Bu_aa; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + maqaa);
        return Bu_aa;
    }
    static String 명령출력(List<String> 명령) throws Exception {
        Process 과정 = new ProcessBuilder(명령).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String Bu_aa = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("명령 실패: " + 명령.get(0)); return Bu_aa;
    }
    static void 풀기(Path 압축, Path 목적) throws Exception {
        for (String maqaa : 명령출력(Arrays.asList("tar","-tzf",압축.toString())).split("\n")) 내부경로(목적, maqaa);
        for (String 줄 : 명령출력(Arrays.asList("tar","-tvzf",압축.toString())).split("\n"))
            if (!줄.isEmpty() && 줄.charAt(0) != '-' && 줄.charAt(0) != 'd') throw new IOException("외부 링크 또는 Addayyaa 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int 상태 = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",압축.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (상태 != 0) throw new IOException("의존성 압축 해제 실패");
    }
    static void 호출(Path 작업경로, Path Meeshaalee, List<String> 인수, Map<String,String> 환경) throws Exception {
        List<String> 명령 = new ArrayList<>(Arrays.asList("python3", Meeshaalee.toString())); 명령.addAll(인수);
        ProcessBuilder 실행 = new ProcessBuilder(명령).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(환경);
        int 상태 = 실행.start().waitFor(); if (상태 != 0) throw new IOException("Meeshaalee 실패: " + Meeshaalee + " (" + 상태 + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] 인수) throws Exception {
        if (인수.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String 동작 = 인수[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(동작)) throw new IllegalArgumentException("알 수 없는 동작");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Qindaa_inoota = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).읽기();
        Path 소스 = 내부경로(기준,(String)Qindaa_inoota.get("source")), 커널 = 내부경로(소스,(String)Qindaa_inoota.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Qindaa_inoota.get("owned_files");
        for (String maqaa : 소유파일들) if (!Files.isRegularFile(내부경로(소스,maqaa))) throw new IOException("소스 없음: " + maqaa);
        if (동작.equals("check")) { System.out.println(Qindaa_inoota.get("country") + " " + Qindaa_inoota.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Qindaa_inoota.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 경로 Dogoggora");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path 압축 = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Qindaa_inoota.get("vendor_sha256");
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
            String 실행기해시 = (String)Qindaa_inoota.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                풀기(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            환경.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String maqaa : 소유파일들) { 계산.update(maqaa.getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(내부경로(소스,maqaa))); }
        계산.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(계산.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (동작.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Qindaa_inoota.get("builder")),Collections.emptyList(),환경);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(인수).subList(1,인수.length));
        if (동작.equals("run") || 동작.equals("desktop")) {
            if (동작.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Qindaa_inoota.get("runner")),추가인수,환경);
        } else if (동작.equals("image")) 호출(커널,내부경로(커널,(String)Qindaa_inoota.get("image_builder")),추가인수,환경);
        else if (동작.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Qindaa_inoota.get("system_tester")),추가인수,환경);
        }
    }
}
