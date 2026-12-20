// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 agospiu Java Ferramientes. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String FONTE; int Posición;
        자료해석기(String Testu) { FONTE = Testu; }
        void 빈칸() { while (Posición < FONTE.length() && Character.isWhitespace(FONTE.charAt(Posición))) Posición++; }
        Object Llectura() {
            빈칸(); char 글자 = FONTE.charAt(Posición++);
            if (글자 == '{') {
                Map<String,Object> resultáu = new LinkedHashMap<>(); 빈칸();
                if (FONTE.charAt(Posición) == '}') { Posición++; return resultáu; }
                while (true) {
                    String Nome = (String)Llectura(); 빈칸(); if (FONTE.charAt(Posición++) != ':') throw new IllegalArgumentException("자료 구분 Fallu");
                    resultáu.put(Nome, Llectura()); 빈칸(); char 구분 = FONTE.charAt(Posición++);
                    if (구분 == '}') return resultáu; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Fallu");
                }
            }
            if (글자 == '[') {
                List<Object> resultáu = new ArrayList<>(); 빈칸();
                if (FONTE.charAt(Posición) == ']') { Posición++; return resultáu; }
                while (true) {
                    resultáu.add(Llectura()); 빈칸(); char 구분 = FONTE.charAt(Posición++);
                    if (구분 == ']') return resultáu; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Fallu");
                }
            }
            if (글자 == '"') {
                StringBuilder resultáu = new StringBuilder();
                while (true) {
                    char Siguiente = FONTE.charAt(Posición++); if (Siguiente == '"') return resultáu.toString();
                    if (Siguiente == '\\') {
                        Siguiente = FONTE.charAt(Posición++);
                        if (Siguiente == 'u') { resultáu.append((char)Integer.parseInt(FONTE.substring(Posición, Posición + 4),16)); Posición += 4; continue; }
                        if (Siguiente == 'n') Siguiente = '\n'; else if (Siguiente == 'r') Siguiente = '\r'; else if (Siguiente == 't') Siguiente = '\t';
                        else if (Siguiente == 'b') Siguiente = '\b'; else if (Siguiente == 'f') Siguiente = '\f';
                        else if (Siguiente != '"' && Siguiente != '\\' && Siguiente != '/') throw new IllegalArgumentException("문자 이스케이프 Fallu");
                    }
                    resultáu.append(Siguiente);
                }
            }
            int Executar_2 = Posición - 1;
            while (Posición < FONTE.length() && ",]} \t\r\n".indexOf(FONTE.charAt(Posición)) < 0) Posición++;
            String Valor = FONTE.substring(Executar_2, Posición);
            if (Valor.equals("true")) return Boolean.TRUE; if (Valor.equals("false")) return Boolean.FALSE; if (Valor.equals("null")) return null;
            return Double.valueOf(Valor);
        }
    }
    static String 해시(Path Camín) throws Exception {
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); byte[] 자료 = new byte[1024 * 1024];
        try (InputStream Entrada = Files.newInputStream(Camín)) { for (int llonxitú; (llonxitú = Entrada.read(자료)) >= 0;) 계산.update(자료,0,llonxitú); }
        return 해시글(계산.digest());
    }
    static String 해시글(byte[] 자료) {
        StringBuilder Testu = new StringBuilder(); for (byte Valor : 자료) Testu.append(String.format(Locale.ROOT,"%02x",Valor & 255)); return Testu.toString();
    }
    static Path 내부경로(Path 기준, String Nome) {
        Path resultáu = 기준.resolve(Nome).normalize();
        if (Nome.isEmpty() || Paths.get(Nome).isAbsolute() || !resultáu.startsWith(기준) || Nome.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 Camín: " + Nome);
        for (Path 부분 : Paths.get(Nome)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 Camín 금지: " + Nome);
        for (Path 현재 = resultáu; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + Nome);
        return resultáu;
    }
    static String 명령출력(List<String> Comandu) throws Exception {
        Process 과정 = new ProcessBuilder(Comandu).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String resultáu = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("Comandu fallu: " + Comandu.get(0)); return resultáu;
    }
    static void 풀기(Path 압축, Path 목적) throws Exception {
        for (String Nome : 명령출력(Arrays.asList("tar","-tzf",압축.toString())).split("\n")) 내부경로(목적, Nome);
        for (String Llinia : 명령출력(Arrays.asList("tar","-tvzf",압축.toString())).split("\n"))
            if (!Llinia.isEmpty() && Llinia.charAt(0) != '-' && Llinia.charAt(0) != 'd') throw new IOException("외부 링크 또는 Especial 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int 상태 = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",압축.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (상태 != 0) throw new IOException("의존성 압축 해제 fallu");
    }
    static void 호출(Path 작업경로, Path Ferramientes, List<String> Argumentu, Map<String,String> Entornu) throws Exception {
        List<String> Comandu = new ArrayList<>(Arrays.asList("python3", Ferramientes.toString())); Comandu.addAll(Argumentu);
        ProcessBuilder 실행 = new ProcessBuilder(Comandu).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(Entornu);
        int 상태 = 실행.start().waitFor(); if (상태 != 0) throw new IOException("Ferramientes fallu: " + Ferramientes + " (" + 상태 + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] Argumentu) throws Exception {
        if (Argumentu.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String Aición = Argumentu[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(Aición)) throw new IllegalArgumentException("알 수 없는 Aición");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Axustes = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).Llectura();
        Path 소스 = 내부경로(기준,(String)Axustes.get("source")), 커널 = 내부경로(소스,(String)Axustes.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Axustes.get("owned_files");
        for (String Nome : 소유파일들) if (!Files.isRegularFile(내부경로(소스,Nome))) throw new IOException("소스 없음: " + Nome);
        if (Aición.equals("check")) { System.out.println(Axustes.get("country") + " " + Axustes.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Axustes.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 Camín Fallu");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path 압축 = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Axustes.get("vendor_sha256");
        if (!해시(압축).equals(기대해시)) throw new IOException("의존성 SHA-256 불일치");
        Path 표식 = 소스.resolve(".vendor-sha256");
        if (!Files.isRegularFile(표식) || !Files.readString(표식).trim().equals(기대해시)) { 풀기(압축, 소스); Files.writeString(표식,기대해시 + "\n"); }
        Map<String,String> Entornu = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (Entornu.containsKey("IP_CONFIG")) ipConfig = Paths.get(Entornu.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = 기준; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = 소스.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        Entornu.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(Aición) && !Entornu.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Axustes.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                풀기(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            Entornu.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String Nome : 소유파일들) { 계산.update(Nome.getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(내부경로(소스,Nome))); }
        계산.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(계산.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (Aición.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Axustes.get("builder")),Collections.emptyList(),Entornu);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(Argumentu).subList(1,Argumentu.length));
        if (Aición.equals("run") || Aición.equals("desktop")) {
            if (Aición.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Axustes.get("runner")),추가인수,Entornu);
        } else if (Aición.equals("image")) 호출(커널,내부경로(커널,(String)Axustes.get("image_builder")),추가인수,Entornu);
        else if (Aición.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Axustes.get("system_tester")),추가인수,Entornu);
        }
    }
}
