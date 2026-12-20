// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 호스트 Java Ferramientas. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String 원문; int Posición;
        자료해석기(String 글) { 원문 = 글; }
        void 빈칸() { while (Posición < 원문.length() && Character.isWhitespace(원문.charAt(Posición))) Posición++; }
        Object 읽기() {
            빈칸(); char 글자 = 원문.charAt(Posición++);
            if (글자 == '{') {
                Map<String,Object> consecuenzia = new LinkedHashMap<>(); 빈칸();
                if (원문.charAt(Posición) == '}') { Posición++; return consecuenzia; }
                while (true) {
                    String Nome = (String)읽기(); 빈칸(); if (원문.charAt(Posición++) != ':') throw new IllegalArgumentException("자료 구분 오류");
                    consecuenzia.put(Nome, 읽기()); 빈칸(); char 구분 = 원문.charAt(Posición++);
                    if (구분 == '}') return consecuenzia; if (구분 != ',') throw new IllegalArgumentException("자료 구분 오류");
                }
            }
            if (글자 == '[') {
                List<Object> consecuenzia = new ArrayList<>(); 빈칸();
                if (원문.charAt(Posición) == ']') { Posición++; return consecuenzia; }
                while (true) {
                    consecuenzia.add(읽기()); 빈칸(); char 구분 = 원문.charAt(Posición++);
                    if (구분 == ']') return consecuenzia; if (구분 != ',') throw new IllegalArgumentException("자료 구분 오류");
                }
            }
            if (글자 == '"') {
                StringBuilder consecuenzia = new StringBuilder();
                while (true) {
                    char Siguient = 원문.charAt(Posición++); if (Siguient == '"') return consecuenzia.toString();
                    if (Siguient == '\\') {
                        Siguient = 원문.charAt(Posición++);
                        if (Siguient == 'u') { consecuenzia.append((char)Integer.parseInt(원문.substring(Posición, Posición + 4),16)); Posición += 4; continue; }
                        if (Siguient == 'n') Siguient = '\n'; else if (Siguient == 'r') Siguient = '\r'; else if (Siguient == 't') Siguient = '\t';
                        else if (Siguient == 'b') Siguient = '\b'; else if (Siguient == 'f') Siguient = '\f';
                        else if (Siguient != '"' && Siguient != '\\' && Siguient != '/') throw new IllegalArgumentException("문자 이스케이프 오류");
                    }
                    consecuenzia.append(Siguient);
                }
            }
            int 시작 = Posición - 1;
            while (Posición < 원문.length() && ",]} \t\r\n".indexOf(원문.charAt(Posición)) < 0) Posición++;
            String Valor = 원문.substring(시작, Posición);
            if (Valor.equals("true")) return Boolean.TRUE; if (Valor.equals("false")) return Boolean.FALSE; if (Valor.equals("null")) return null;
            return Double.valueOf(Valor);
        }
    }
    static String 해시(Path 경로) throws Exception {
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); byte[] 자료 = new byte[1024 * 1024];
        try (InputStream Dentrada = Files.newInputStream(경로)) { for (int Longaria; (Longaria = Dentrada.read(자료)) >= 0;) 계산.update(자료,0,Longaria); }
        return 해시글(계산.digest());
    }
    static String 해시글(byte[] 자료) {
        StringBuilder 글 = new StringBuilder(); for (byte Valor : 자료) 글.append(String.format(Locale.ROOT,"%02x",Valor & 255)); return 글.toString();
    }
    static Path 내부경로(Path 기준, String Nome) {
        Path consecuenzia = 기준.resolve(Nome).normalize();
        if (Nome.isEmpty() || Paths.get(Nome).isAbsolute() || !consecuenzia.startsWith(기준) || Nome.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 경로: " + Nome);
        for (Path 부분 : Paths.get(Nome)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 경로 금지: " + Nome);
        for (Path 현재 = consecuenzia; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + Nome);
        return consecuenzia;
    }
    static String 명령출력(List<String> 명령) throws Exception {
        Process 과정 = new ProcessBuilder(명령).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String consecuenzia = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("명령 실패: " + 명령.get(0)); return consecuenzia;
    }
    static void 풀기(Path Archivador, Path 목적) throws Exception {
        for (String Nome : 명령출력(Arrays.asList("tar","-tzf",Archivador.toString())).split("\n")) 내부경로(목적, Nome);
        for (String 줄 : 명령출력(Arrays.asList("tar","-tvzf",Archivador.toString())).split("\n"))
            if (!줄.isEmpty() && 줄.charAt(0) != '-' && 줄.charAt(0) != 'd') throw new IOException("외부 링크 또는 특수 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int 상태 = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",Archivador.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (상태 != 0) throw new IOException("의존성 Archivador 해제 실패");
    }
    static void 호출(Path 작업경로, Path Ferramientas, List<String> Argumentos, Map<String,String> meyo_ambién) throws Exception {
        List<String> 명령 = new ArrayList<>(Arrays.asList("python3", Ferramientas.toString())); 명령.addAll(Argumentos);
        ProcessBuilder 실행 = new ProcessBuilder(명령).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(meyo_ambién);
        int 상태 = 실행.start().waitFor(); if (상태 != 0) throw new IOException("Ferramientas 실패: " + Ferramientas + " (" + 상태 + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] Argumentos) throws Exception {
        if (Argumentos.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String Acción = Argumentos[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(Acción)) throw new IllegalArgumentException("알 수 없는 Acción");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Opcions = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).읽기();
        Path 소스 = 내부경로(기준,(String)Opcions.get("source")), 커널 = 내부경로(소스,(String)Opcions.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Opcions.get("owned_files");
        for (String Nome : 소유파일들) if (!Files.isRegularFile(내부경로(소스,Nome))) throw new IOException("소스 없음: " + Nome);
        if (Acción.equals("check")) { System.out.println(Opcions.get("country") + " " + Opcions.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Opcions.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 경로 오류");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path Archivador = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Opcions.get("vendor_sha256");
        if (!해시(Archivador).equals(기대해시)) throw new IOException("의존성 SHA-256 불일치");
        Path 표식 = 소스.resolve(".vendor-sha256");
        if (!Files.isRegularFile(표식) || !Files.readString(표식).trim().equals(기대해시)) { 풀기(Archivador, 소스); Files.writeString(표식,기대해시 + "\n"); }
        Map<String,String> meyo_ambién = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (meyo_ambién.containsKey("IP_CONFIG")) ipConfig = Paths.get(meyo_ambién.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = 기준; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = 소스.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        meyo_ambién.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(Acción) && !meyo_ambién.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Opcions.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                풀기(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            meyo_ambién.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String Nome : 소유파일들) { 계산.update(Nome.getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(내부경로(소스,Nome))); }
        계산.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(계산.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (Acción.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Opcions.get("builder")),Collections.emptyList(),meyo_ambién);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(Argumentos).subList(1,Argumentos.length));
        if (Acción.equals("run") || Acción.equals("desktop")) {
            if (Acción.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Opcions.get("runner")),추가인수,meyo_ambién);
        } else if (Acción.equals("image")) 호출(커널,내부경로(커널,(String)Opcions.get("image_builder")),추가인수,meyo_ambién);
        else if (Acción.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Opcions.get("system_tester")),추가인수,meyo_ambién);
        }
    }
}
