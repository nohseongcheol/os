// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 Ахост Java Амаругақәа. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String Ахалагаратәи_акод; int Аҭагылазаашьа;
        자료해석기(String 글) { Ахалагаратәи_акод = 글; }
        void 빈칸() { while (Аҭагылазаашьа < Ахалагаратәи_акод.length() && Character.isWhitespace(Ахалагаратәи_акод.charAt(Аҭагылазаашьа))) Аҭагылазаашьа++; }
        Object 읽기() {
            빈칸(); char Асимвол = Ахалагаратәи_акод.charAt(Аҭагылазаашьа++);
            if (Асимвол == '{') {
                Map<String,Object> Алҵшәа = new LinkedHashMap<>(); 빈칸();
                if (Ахалагаратәи_акод.charAt(Аҭагылазаашьа) == '}') { Аҭагылазаашьа++; return Алҵшәа; }
                while (true) {
                    String Ахьӡ = (String)읽기(); 빈칸(); if (Ахалагаратәи_акод.charAt(Аҭагылазаашьа++) != ':') throw new IllegalArgumentException("자료 구분 Агха");
                    Алҵшәа.put(Ахьӡ, 읽기()); 빈칸(); char 구분 = Ахалагаратәи_акод.charAt(Аҭагылазаашьа++);
                    if (구분 == '}') return Алҵшәа; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Агха");
                }
            }
            if (Асимвол == '[') {
                List<Object> Алҵшәа = new ArrayList<>(); 빈칸();
                if (Ахалагаратәи_акод.charAt(Аҭагылазаашьа) == ']') { Аҭагылазаашьа++; return Алҵшәа; }
                while (true) {
                    Алҵшәа.add(읽기()); 빈칸(); char 구분 = Ахалагаратәи_акод.charAt(Аҭагылазаашьа++);
                    if (구분 == ']') return Алҵшәа; if (구분 != ',') throw new IllegalArgumentException("자료 구분 Агха");
                }
            }
            if (Асимвол == '"') {
                StringBuilder Алҵшәа = new StringBuilder();
                while (true) {
                    char Анаҩс = Ахалагаратәи_акод.charAt(Аҭагылазаашьа++); if (Анаҩс == '"') return Алҵшәа.toString();
                    if (Анаҩс == '\\') {
                        Анаҩс = Ахалагаратәи_акод.charAt(Аҭагылазаашьа++);
                        if (Анаҩс == 'u') { Алҵшәа.append((char)Integer.parseInt(Ахалагаратәи_акод.substring(Аҭагылазаашьа, Аҭагылазаашьа + 4),16)); Аҭагылазаашьа += 4; continue; }
                        if (Анаҩс == 'n') Анаҩс = '\n'; else if (Анаҩс == 'r') Анаҩс = '\r'; else if (Анаҩс == 't') Анаҩс = '\t';
                        else if (Анаҩс == 'b') Анаҩс = '\b'; else if (Анаҩс == 'f') Анаҩс = '\f';
                        else if (Анаҩс != '"' && Анаҩс != '\\' && Анаҩс != '/') throw new IllegalArgumentException("문자 이스케이프 Агха");
                    }
                    Алҵшәа.append(Анаҩс);
                }
            }
            int 시작 = Аҭагылазаашьа - 1;
            while (Аҭагылазаашьа < Ахалагаратәи_акод.length() && ",]} \t\r\n".indexOf(Ахалагаратәи_акод.charAt(Аҭагылазаашьа)) < 0) Аҭагылазаашьа++;
            String Аҵакы = Ахалагаратәи_акод.substring(시작, Аҭагылазаашьа);
            if (Аҵакы.equals("true")) return Boolean.TRUE; if (Аҵакы.equals("false")) return Boolean.FALSE; if (Аҵакы.equals("null")) return null;
            return Double.valueOf(Аҵакы);
        }
    }
    static String 해시(Path 경로) throws Exception {
        MessageDigest аҳасаб = MessageDigest.getInstance("SHA-256"); byte[] 자료 = new byte[1024 * 1024];
        try (InputStream Аҭагалара = Files.newInputStream(경로)) { for (int Аура; (Аура = Аҭагалара.read(자료)) >= 0;) аҳасаб.update(자료,0,Аура); }
        return 해시글(аҳасаб.digest());
    }
    static String 해시글(byte[] 자료) {
        StringBuilder 글 = new StringBuilder(); for (byte Аҵакы : 자료) 글.append(String.format(Locale.ROOT,"%02x",Аҵакы & 255)); return 글.toString();
    }
    static Path 내부경로(Path 기준, String Ахьӡ) {
        Path Алҵшәа = 기준.resolve(Ахьӡ).normalize();
        if (Ахьӡ.isEmpty() || Paths.get(Ахьӡ).isAbsolute() || !Алҵшәа.startsWith(기준) || Ахьӡ.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 경로: " + Ахьӡ);
        for (Path 부분 : Paths.get(Ахьӡ)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 경로 금지: " + Ахьӡ);
        for (Path 현재 = Алҵшәа; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + Ахьӡ);
        return Алҵшәа;
    }
    static String 명령출력(List<String> 명령) throws Exception {
        Process 과정 = new ProcessBuilder(명령).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String Алҵшәа = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("명령 실패: " + 명령.get(0)); return Алҵшәа;
    }
    static void 풀기(Path Архив, Path 목적) throws Exception {
        for (String Ахьӡ : 명령출력(Arrays.asList("tar","-tzf",Архив.toString())).split("\n")) 내부경로(목적, Ахьӡ);
        for (String 줄 : 명령출력(Arrays.asList("tar","-tvzf",Архив.toString())).split("\n"))
            if (!줄.isEmpty() && 줄.charAt(0) != '-' && 줄.charAt(0) != 'd') throw new IOException("외부 링크 또는 Испециалу 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int Аҵакыра = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",Архив.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (Аҵакыра != 0) throw new IOException("의존성 Архив 해제 실패");
    }
    static void 호출(Path 작업경로, Path Амаругақәа, List<String> 인수, Map<String,String> аҭагылазаашьа) throws Exception {
        List<String> 명령 = new ArrayList<>(Arrays.asList("python3", Амаругақәа.toString())); 명령.addAll(인수);
        ProcessBuilder 실행 = new ProcessBuilder(명령).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(аҭагылазаашьа);
        int Аҵакыра = 실행.start().waitFor(); if (Аҵакыра != 0) throw new IOException("Амаругақәа 실패: " + Амаругақәа + " (" + Аҵакыра + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] 인수) throws Exception {
        if (인수.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String Аҟаҵара = 인수[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(Аҟаҵара)) throw new IllegalArgumentException("알 аномер 없는 Аҟаҵара");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Архиарақәа = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).읽기();
        Path 소스 = 내부경로(기준,(String)Архиарақәа.get("source")), агәаҭа = 내부경로(소스,(String)Архиарақәа.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Архиарақәа.get("owned_files");
        for (String Ахьӡ : 소유파일들) if (!Files.isRegularFile(내부경로(소스,Ахьӡ))) throw new IOException("소스 없음: " + Ахьӡ);
        if (Аҟаҵара.equals("check")) { System.out.println(Архиарақәа.get("country") + " " + Архиарақәа.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Архиарақәа.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 경로 Агха");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path Архив = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Архиарақәа.get("vendor_sha256");
        if (!해시(Архив).equals(기대해시)) throw new IOException("의존성 SHA-256 불일치");
        Path 표식 = 소스.resolve(".vendor-sha256");
        if (!Files.isRegularFile(표식) || !Files.readString(표식).trim().equals(기대해시)) { 풀기(Архив, 소스); Files.writeString(표식,기대해시 + "\n"); }
        Map<String,String> аҭагылазаашьа = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (аҭагылазаашьа.containsKey("IP_CONFIG")) ipConfig = Paths.get(аҭагылазаашьа.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = 기준; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = 소스.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        аҭагылазаашьа.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(Аҟаҵара) && !аҭагылазаашьа.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Архиарақәа.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                풀기(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            аҭагылазаашьа.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest аҳасаб = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String Ахьӡ : 소유파일들) { аҳасаб.update(Ахьӡ.getBytes(StandardCharsets.UTF_8)); аҳасаб.update(Files.readAllBytes(내부경로(소스,Ахьӡ))); }
        аҳасаб.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); аҳасаб.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(аҳасаб.digest()); Path 빌드표식 = агәаҭа.resolve("build/worldos-source.sha256");
        if (Аҟаҵара.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(агәаҭа,내부경로(агәаҭа,(String)Архиарақәа.get("builder")),Collections.emptyList(),аҭагылазаашьа);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(인수).subList(1,인수.length));
        if (Аҟаҵара.equals("run") || Аҟаҵара.equals("desktop")) {
            if (Аҟаҵара.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(агәаҭа,내부경로(агәаҭа,(String)Архиарақәа.get("runner")),추가인수,аҭагылазаашьа);
        } else if (Аҟаҵара.equals("image")) 호출(агәаҭа,내부경로(агәаҭа,(String)Архиарақәа.get("image_builder")),추가인수,аҭагылазаашьа);
        else if (Аҟаҵара.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(агәаҭа,내부경로(агәаҭа,(String)Архиарақәа.get("system_tester")),추가인수,аҭагылазаашьа);
        }
    }
}
