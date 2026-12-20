// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 호스트 Java Instrumentos. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String Fonte; int 위치;
        자료해석기(String texto) { Fonte = texto; }
        void 빈칸() { while (위치 < Fonte.length() && Character.isWhitespace(Fonte.charAt(위치))) 위치++; }
        Object Lege() {
            빈칸(); char 글자 = Fonte.charAt(위치++);
            if (글자 == '{') {
                Map<String,Object> resultato = new LinkedHashMap<>(); 빈칸();
                if (Fonte.charAt(위치) == '}') { 위치++; return resultato; }
                while (true) {
                    String Nomine = (String)Lege(); 빈칸(); if (Fonte.charAt(위치++) != ':') throw new IllegalArgumentException("자료 구분 오류");
                    resultato.put(Nomine, Lege()); 빈칸(); char 구분 = Fonte.charAt(위치++);
                    if (구분 == '}') return resultato; if (구분 != ',') throw new IllegalArgumentException("자료 구분 오류");
                }
            }
            if (글자 == '[') {
                List<Object> resultato = new ArrayList<>(); 빈칸();
                if (Fonte.charAt(위치) == ']') { 위치++; return resultato; }
                while (true) {
                    resultato.add(Lege()); 빈칸(); char 구분 = Fonte.charAt(위치++);
                    if (구분 == ']') return resultato; if (구분 != ',') throw new IllegalArgumentException("자료 구분 오류");
                }
            }
            if (글자 == '"') {
                StringBuilder resultato = new StringBuilder();
                while (true) {
                    char Sequente = Fonte.charAt(위치++); if (Sequente == '"') return resultato.toString();
                    if (Sequente == '\\') {
                        Sequente = Fonte.charAt(위치++);
                        if (Sequente == 'u') { resultato.append((char)Integer.parseInt(Fonte.substring(위치, 위치 + 4),16)); 위치 += 4; continue; }
                        if (Sequente == 'n') Sequente = '\n'; else if (Sequente == 'r') Sequente = '\r'; else if (Sequente == 't') Sequente = '\t';
                        else if (Sequente == 'b') Sequente = '\b'; else if (Sequente == 'f') Sequente = '\f';
                        else if (Sequente != '"' && Sequente != '\\' && Sequente != '/') throw new IllegalArgumentException("문자 이스케이프 오류");
                    }
                    resultato.append(Sequente);
                }
            }
            int Exeque = 위치 - 1;
            while (위치 < Fonte.length() && ",]} \t\r\n".indexOf(Fonte.charAt(위치)) < 0) 위치++;
            String Valor = Fonte.substring(Exeque, 위치);
            if (Valor.equals("true")) return Boolean.TRUE; if (Valor.equals("false")) return Boolean.FALSE; if (Valor.equals("null")) return null;
            return Double.valueOf(Valor);
        }
    }
    static String 해시(Path Percurso) throws Exception {
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); byte[] 자료 = new byte[1024 * 1024];
        try (InputStream 입력 = Files.newInputStream(Percurso)) { for (int longitude; (longitude = 입력.read(자료)) >= 0;) 계산.update(자료,0,longitude); }
        return 해시글(계산.digest());
    }
    static String 해시글(byte[] 자료) {
        StringBuilder texto = new StringBuilder(); for (byte Valor : 자료) texto.append(String.format(Locale.ROOT,"%02x",Valor & 255)); return texto.toString();
    }
    static Path 내부경로(Path 기준, String Nomine) {
        Path resultato = 기준.resolve(Nomine).normalize();
        if (Nomine.isEmpty() || Paths.get(Nomine).isAbsolute() || !resultato.startsWith(기준) || Nomine.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 Percurso: " + Nomine);
        for (Path 부분 : Paths.get(Nomine)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 Percurso 금지: " + Nomine);
        for (Path 현재 = resultato; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + Nomine);
        return resultato;
    }
    static String 명령출력(List<String> Commando) throws Exception {
        Process 과정 = new ProcessBuilder(Commando).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String resultato = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("Commando 실패: " + Commando.get(0)); return resultato;
    }
    static void 풀기(Path 압축, Path 목적) throws Exception {
        for (String Nomine : 명령출력(Arrays.asList("tar","-tzf",압축.toString())).split("\n")) 내부경로(목적, Nomine);
        for (String rango : 명령출력(Arrays.asList("tar","-tvzf",압축.toString())).split("\n"))
            if (!rango.isEmpty() && rango.charAt(0) != '-' && rango.charAt(0) != 'd') throw new IOException("외부 링크 또는 특수 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int 상태 = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",압축.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (상태 != 0) throw new IOException("의존성 압축 해제 실패");
    }
    static void 호출(Path 작업경로, Path Instrumentos, List<String> Argumentos, Map<String,String> 환경) throws Exception {
        List<String> Commando = new ArrayList<>(Arrays.asList("python3", Instrumentos.toString())); Commando.addAll(Argumentos);
        ProcessBuilder 실행 = new ProcessBuilder(Commando).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(환경);
        int 상태 = 실행.start().waitFor(); if (상태 != 0) throw new IOException("Instrumentos 실패: " + Instrumentos + " (" + 상태 + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] Argumentos) throws Exception {
        if (Argumentos.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String action = Argumentos[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(action)) throw new IllegalArgumentException("알 numero 없는 action");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Configuration = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).Lege();
        Path 소스 = 내부경로(기준,(String)Configuration.get("source")), 커널 = 내부경로(소스,(String)Configuration.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Configuration.get("owned_files");
        for (String Nomine : 소유파일들) if (!Files.isRegularFile(내부경로(소스,Nomine))) throw new IOException("소스 없음: " + Nomine);
        if (action.equals("check")) { System.out.println(Configuration.get("country") + " " + Configuration.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Configuration.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 Percurso 오류");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path 압축 = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Configuration.get("vendor_sha256");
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
        if (Arrays.asList("run","desktop","test-system").contains(action) && !환경.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Configuration.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                풀기(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            환경.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String Nomine : 소유파일들) { 계산.update(Nomine.getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(내부경로(소스,Nomine))); }
        계산.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(계산.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (action.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Configuration.get("builder")),Collections.emptyList(),환경);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(Argumentos).subList(1,Argumentos.length));
        if (action.equals("run") || action.equals("desktop")) {
            if (action.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Configuration.get("runner")),추가인수,환경);
        } else if (action.equals("image")) 호출(커널,내부경로(커널,(String)Configuration.get("image_builder")),추가인수,환경);
        else if (action.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Configuration.get("system_tester")),추가인수,환경);
        }
    }
}
