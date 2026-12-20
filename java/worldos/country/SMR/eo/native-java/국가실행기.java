// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 servilo Java Iloj. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String FONTO; int pozicio;
        자료해석기(String Teksto) { FONTO = Teksto; }
        void 빈칸() { while (pozicio < FONTO.length() && Character.isWhitespace(FONTO.charAt(pozicio))) pozicio++; }
        Object Lego() {
            빈칸(); char signo = FONTO.charAt(pozicio++);
            if (signo == '{') {
                Map<String,Object> rezulto = new LinkedHashMap<>(); 빈칸();
                if (FONTO.charAt(pozicio) == '}') { pozicio++; return rezulto; }
                while (true) {
                    String Nomo = (String)Lego(); 빈칸(); if (FONTO.charAt(pozicio++) != ':') throw new IllegalArgumentException("datumo 구분 eraro");
                    rezulto.put(Nomo, Lego()); 빈칸(); char 구분 = FONTO.charAt(pozicio++);
                    if (구분 == '}') return rezulto; if (구분 != ',') throw new IllegalArgumentException("datumo 구분 eraro");
                }
            }
            if (signo == '[') {
                List<Object> rezulto = new ArrayList<>(); 빈칸();
                if (FONTO.charAt(pozicio) == ']') { pozicio++; return rezulto; }
                while (true) {
                    rezulto.add(Lego()); 빈칸(); char 구분 = FONTO.charAt(pozicio++);
                    if (구분 == ']') return rezulto; if (구분 != ',') throw new IllegalArgumentException("datumo 구분 eraro");
                }
            }
            if (signo == '"') {
                StringBuilder rezulto = new StringBuilder();
                while (true) {
                    char Antaŭen = FONTO.charAt(pozicio++); if (Antaŭen == '"') return rezulto.toString();
                    if (Antaŭen == '\\') {
                        Antaŭen = FONTO.charAt(pozicio++);
                        if (Antaŭen == 'u') { rezulto.append((char)Integer.parseInt(FONTO.substring(pozicio, pozicio + 4),16)); pozicio += 4; continue; }
                        if (Antaŭen == 'n') Antaŭen = '\n'; else if (Antaŭen == 'r') Antaŭen = '\r'; else if (Antaŭen == 't') Antaŭen = '\t';
                        else if (Antaŭen == 'b') Antaŭen = '\b'; else if (Antaŭen == 'f') Antaŭen = '\f';
                        else if (Antaŭen != '"' && Antaŭen != '\\' && Antaŭen != '/') throw new IllegalArgumentException("문자 이스케이프 eraro");
                    }
                    rezulto.append(Antaŭen);
                }
            }
            int Ruli = pozicio - 1;
            while (pozicio < FONTO.length() && ",]} \t\r\n".indexOf(FONTO.charAt(pozicio)) < 0) pozicio++;
            String Valoro = FONTO.substring(Ruli, pozicio);
            if (Valoro.equals("true")) return Boolean.TRUE; if (Valoro.equals("false")) return Boolean.FALSE; if (Valoro.equals("null")) return null;
            return Double.valueOf(Valoro);
        }
    }
    static String 해시(Path Vojo) throws Exception {
        MessageDigest kalkulado = MessageDigest.getInstance("SHA-256"); byte[] datumo = new byte[1024 * 1024];
        try (InputStream Enigo = Files.newInputStream(Vojo)) { for (int longo; (longo = Enigo.read(datumo)) >= 0;) kalkulado.update(datumo,0,longo); }
        return 해시글(kalkulado.digest());
    }
    static String 해시글(byte[] datumo) {
        StringBuilder Teksto = new StringBuilder(); for (byte Valoro : datumo) Teksto.append(String.format(Locale.ROOT,"%02x",Valoro & 255)); return Teksto.toString();
    }
    static Path 내부경로(Path 기준, String Nomo) {
        Path rezulto = 기준.resolve(Nomo).normalize();
        if (Nomo.isEmpty() || Paths.get(Nomo).isAbsolute() || !rezulto.startsWith(기준) || Nomo.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 Vojo: " + Nomo);
        for (Path 부분 : Paths.get(Nomo)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 Vojo 금지: " + Nomo);
        for (Path 현재 = rezulto; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + Nomo);
        return rezulto;
    }
    static String 명령출력(List<String> Komando) throws Exception {
        Process 과정 = new ProcessBuilder(Komando).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String rezulto = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("Komando malsukceso: " + Komando.get(0)); return rezulto;
    }
    static void Elpaki(Path Arĥivo, Path 목적) throws Exception {
        for (String Nomo : 명령출력(Arrays.asList("tar","-tzf",Arĥivo.toString())).split("\n")) 내부경로(목적, Nomo);
        for (String Linio : 명령출력(Arrays.asList("tar","-tvzf",Arĥivo.toString())).split("\n"))
            if (!Linio.isEmpty() && Linio.charAt(0) != '-' && Linio.charAt(0) != 'd') throw new IOException("외부 링크 또는 Speciala 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int Stato = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",Arĥivo.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (Stato != 0) throw new IOException("의존성 Arĥivo 해제 malsukceso");
    }
    static void 호출(Path 작업경로, Path Iloj, List<String> Argumentoj, Map<String,String> Medio) throws Exception {
        List<String> Komando = new ArrayList<>(Arrays.asList("python3", Iloj.toString())); Komando.addAll(Argumentoj);
        ProcessBuilder 실행 = new ProcessBuilder(Komando).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(Medio);
        int Stato = 실행.start().waitFor(); if (Stato != 0) throw new IOException("Iloj malsukceso: " + Iloj + " (" + Stato + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] Argumentoj) throws Exception {
        if (Argumentoj.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String Ago = Argumentoj[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(Ago)) throw new IllegalArgumentException("알 nombro 없는 Ago");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Agordoj = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).Lego();
        Path 소스 = 내부경로(기준,(String)Agordoj.get("source")), 커널 = 내부경로(소스,(String)Agordoj.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Agordoj.get("owned_files");
        for (String Nomo : 소유파일들) if (!Files.isRegularFile(내부경로(소스,Nomo))) throw new IOException("소스 없음: " + Nomo);
        if (Ago.equals("check")) { System.out.println(Agordoj.get("country") + " " + Agordoj.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Agordoj.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 Vojo eraro");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path Arĥivo = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Agordoj.get("vendor_sha256");
        if (!해시(Arĥivo).equals(기대해시)) throw new IOException("의존성 SHA-256 불일치");
        Path 표식 = 소스.resolve(".vendor-sha256");
        if (!Files.isRegularFile(표식) || !Files.readString(표식).trim().equals(기대해시)) { Elpaki(Arĥivo, 소스); Files.writeString(표식,기대해시 + "\n"); }
        Map<String,String> Medio = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (Medio.containsKey("IP_CONFIG")) ipConfig = Paths.get(Medio.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = 기준; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = 소스.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        Medio.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(Ago) && !Medio.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Agordoj.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                Elpaki(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            Medio.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest kalkulado = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String Nomo : 소유파일들) { kalkulado.update(Nomo.getBytes(StandardCharsets.UTF_8)); kalkulado.update(Files.readAllBytes(내부경로(소스,Nomo))); }
        kalkulado.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); kalkulado.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(kalkulado.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (Ago.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Agordoj.get("builder")),Collections.emptyList(),Medio);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(Argumentoj).subList(1,Argumentoj.length));
        if (Ago.equals("run") || Ago.equals("desktop")) {
            if (Ago.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Agordoj.get("runner")),추가인수,Medio);
        } else if (Ago.equals("image")) 호출(커널,내부경로(커널,(String)Agordoj.get("image_builder")),추가인수,Medio);
        else if (Ago.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Agordoj.get("system_tester")),추가인수,Medio);
        }
    }
}
