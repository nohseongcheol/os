// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 Asneftaɣ Java Ifecka. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String Tangalt_taɣbalut; int Adeg;
        자료해석기(String 글) { Tangalt_taɣbalut = 글; }
        void 빈칸() { while (Adeg < Tangalt_taɣbalut.length() && Character.isWhitespace(Tangalt_taɣbalut.charAt(Adeg))) Adeg++; }
        Object 읽기() {
            빈칸(); char Asekkil = Tangalt_taɣbalut.charAt(Adeg++);
            if (Asekkil == '{') {
                Map<String,Object> Agmuḍ = new LinkedHashMap<>(); 빈칸();
                if (Tangalt_taɣbalut.charAt(Adeg) == '}') { Adeg++; return Agmuḍ; }
                while (true) {
                    String Isem = (String)읽기(); 빈칸(); if (Tangalt_taɣbalut.charAt(Adeg++) != ':') throw new IllegalArgumentException("자료 구분 Agul");
                    Agmuḍ.put(Isem, 읽기()); 빈칸(); char 구분 = Tangalt_taɣbalut.charAt(Adeg++);
                    if (구분 == '}') return Agmuḍ; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Agul");
                }
            }
            if (Asekkil == '[') {
                List<Object> Agmuḍ = new ArrayList<>(); 빈칸();
                if (Tangalt_taɣbalut.charAt(Adeg) == ']') { Adeg++; return Agmuḍ; }
                while (true) {
                    Agmuḍ.add(읽기()); 빈칸(); char 구분 = Tangalt_taɣbalut.charAt(Adeg++);
                    if (구분 == ']') return Agmuḍ; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Agul");
                }
            }
            if (Asekkil == '"') {
                StringBuilder Agmuḍ = new StringBuilder();
                while (true) {
                    char Ɣer_zdat = Tangalt_taɣbalut.charAt(Adeg++); if (Ɣer_zdat == '"') return Agmuḍ.toString();
                    if (Ɣer_zdat == '\\') {
                        Ɣer_zdat = Tangalt_taɣbalut.charAt(Adeg++);
                        if (Ɣer_zdat == 'u') { Agmuḍ.append((char)Integer.parseInt(Tangalt_taɣbalut.substring(Adeg, Adeg + 4),16)); Adeg += 4; continue; }
                        if (Ɣer_zdat == 'n') Ɣer_zdat = '\n'; else if (Ɣer_zdat == 'r') Ɣer_zdat = '\r'; else if (Ɣer_zdat == 't') Ɣer_zdat = '\t';
                        else if (Ɣer_zdat == 'b') Ɣer_zdat = '\b'; else if (Ɣer_zdat == 'f') Ɣer_zdat = '\f';
                        else if (Ɣer_zdat != '"' && Ɣer_zdat != '\\' && Ɣer_zdat != '/') throw new IllegalArgumentException("asekkil 이스케이프 Agul");
                    }
                    Agmuḍ.append(Ɣer_zdat);
                }
            }
            int 시작 = Adeg - 1;
            while (Adeg < Tangalt_taɣbalut.length() && ",]} \t\r\n".indexOf(Tangalt_taɣbalut.charAt(Adeg)) < 0) Adeg++;
            String Azal = Tangalt_taɣbalut.substring(시작, Adeg);
            if (Azal.equals("true")) return Boolean.TRUE; if (Azal.equals("false")) return Boolean.FALSE; if (Azal.equals("null")) return null;
            return Double.valueOf(Azal);
        }
    }
    static String 해시(Path Abrid) throws Exception {
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); byte[] 자료 = new byte[1024 * 1024];
        try (InputStream Anekcam = Files.newInputStream(Abrid)) { for (int Tanzagt; (Tanzagt = Anekcam.read(자료)) >= 0;) 계산.update(자료,0,Tanzagt); }
        return 해시글(계산.digest());
    }
    static String 해시글(byte[] 자료) {
        StringBuilder 글 = new StringBuilder(); for (byte Azal : 자료) 글.append(String.format(Locale.ROOT,"%02x",Azal & 255)); return 글.toString();
    }
    static Path 내부경로(Path 기준, String Isem) {
        Path Agmuḍ = 기준.resolve(Isem).normalize();
        if (Isem.isEmpty() || Paths.get(Isem).isAbsolute() || !Agmuḍ.startsWith(기준) || Isem.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 Abrid: " + Isem);
        for (Path 부분 : Paths.get(Isem)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 Abrid 금지: " + Isem);
        for (Path 현재 = Agmuḍ; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + Isem);
        return Agmuḍ;
    }
    static String 명령출력(List<String> 명령) throws Exception {
        Process 과정 = new ProcessBuilder(명령).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String Agmuḍ = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("명령 실패: " + 명령.get(0)); return Agmuḍ;
    }
    static void Ssef(Path Aɣbar, Path 목적) throws Exception {
        for (String Isem : 명령출력(Arrays.asList("tar","-tzf",Aɣbar.toString())).split("\n")) 내부경로(목적, Isem);
        for (String Izirig : 명령출력(Arrays.asList("tar","-tvzf",Aɣbar.toString())).split("\n"))
            if (!Izirig.isEmpty() && Izirig.charAt(0) != '-' && Izirig.charAt(0) != 'd') throw new IOException("외부 링크 또는 Uslig 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int Addad = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",Aɣbar.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (Addad != 0) throw new IOException("의존성 Aɣbar 해제 실패");
    }
    static void 호출(Path 작업경로, Path Ifecka, List<String> Ifukal, Map<String,String> Tawnaḍt) throws Exception {
        List<String> 명령 = new ArrayList<>(Arrays.asList("python3", Ifecka.toString())); 명령.addAll(Ifukal);
        ProcessBuilder 실행 = new ProcessBuilder(명령).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(Tawnaḍt);
        int Addad = 실행.start().waitFor(); if (Addad != 0) throw new IOException("Ifecka 실패: " + Ifecka + " (" + Addad + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] Ifukal) throws Exception {
        if (Ifukal.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String Tigawt = Ifukal[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(Tigawt)) throw new IllegalArgumentException("알 수 없는 Tigawt");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Iɣewwaṛen = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).읽기();
        Path 소스 = 내부경로(기준,(String)Iɣewwaṛen.get("source")), 커널 = 내부경로(소스,(String)Iɣewwaṛen.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Iɣewwaṛen.get("owned_files");
        for (String Isem : 소유파일들) if (!Files.isRegularFile(내부경로(소스,Isem))) throw new IOException("소스 없음: " + Isem);
        if (Tigawt.equals("check")) { System.out.println(Iɣewwaṛen.get("country") + " " + Iɣewwaṛen.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Iɣewwaṛen.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 Abrid Agul");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path Aɣbar = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Iɣewwaṛen.get("vendor_sha256");
        if (!해시(Aɣbar).equals(기대해시)) throw new IOException("의존성 SHA-256 불일치");
        Path 표식 = 소스.resolve(".vendor-sha256");
        if (!Files.isRegularFile(표식) || !Files.readString(표식).trim().equals(기대해시)) { Ssef(Aɣbar, 소스); Files.writeString(표식,기대해시 + "\n"); }
        Map<String,String> Tawnaḍt = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (Tawnaḍt.containsKey("IP_CONFIG")) ipConfig = Paths.get(Tawnaḍt.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = 기준; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = 소스.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        Tawnaḍt.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(Tigawt) && !Tawnaḍt.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Iɣewwaṛen.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                Ssef(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            Tawnaḍt.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String Isem : 소유파일들) { 계산.update(Isem.getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(내부경로(소스,Isem))); }
        계산.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(계산.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (Tigawt.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Iɣewwaṛen.get("builder")),Collections.emptyList(),Tawnaḍt);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(Ifukal).subList(1,Ifukal.length));
        if (Tigawt.equals("run") || Tigawt.equals("desktop")) {
            if (Tigawt.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Iɣewwaṛen.get("runner")),추가인수,Tawnaḍt);
        } else if (Tigawt.equals("image")) 호출(커널,내부경로(커널,(String)Iɣewwaṛen.get("image_builder")),추가인수,Tawnaḍt);
        else if (Tigawt.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Iɣewwaṛen.get("system_tester")),추가인수,Tawnaḍt);
        }
    }
}
