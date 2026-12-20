// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·빌드·실행을 맡는 òste Java Aisinas. */
public final class 국가실행기 {
    static final class 자료해석기 {
        final String Sorga; int Posicion;
        자료해석기(String Tèxte) { Sorga = Tèxte; }
        void 빈칸() { while (Posicion < Sorga.length() && Character.isWhitespace(Sorga.charAt(Posicion))) Posicion++; }
        Object Lectura() {
            빈칸(); char Caractèr = Sorga.charAt(Posicion++);
            if (Caractèr == '{') {
                Map<String,Object> resultat = new LinkedHashMap<>(); 빈칸();
                if (Sorga.charAt(Posicion) == '}') { Posicion++; return resultat; }
                while (true) {
                    String Nom = (String)Lectura(); 빈칸(); if (Sorga.charAt(Posicion++) != ':') throw new IllegalArgumentException("자료 구분 ERROR");
                    resultat.put(Nom, Lectura()); 빈칸(); char 구분 = Sorga.charAt(Posicion++);
                    if (구분 == '}') return resultat; if (구분 != ',') throw new IllegalArgumentException("자료 구분 ERROR");
                }
            }
            if (Caractèr == '[') {
                List<Object> resultat = new ArrayList<>(); 빈칸();
                if (Sorga.charAt(Posicion) == ']') { Posicion++; return resultat; }
                while (true) {
                    resultat.add(Lectura()); 빈칸(); char 구분 = Sorga.charAt(Posicion++);
                    if (구분 == ']') return resultat; if (구분 != ',') throw new IllegalArgumentException("자료 구분 ERROR");
                }
            }
            if (Caractèr == '"') {
                StringBuilder resultat = new StringBuilder();
                while (true) {
                    char Següent = Sorga.charAt(Posicion++); if (Següent == '"') return resultat.toString();
                    if (Següent == '\\') {
                        Següent = Sorga.charAt(Posicion++);
                        if (Següent == 'u') { resultat.append((char)Integer.parseInt(Sorga.substring(Posicion, Posicion + 4),16)); Posicion += 4; continue; }
                        if (Següent == 'n') Següent = '\n'; else if (Següent == 'r') Següent = '\r'; else if (Següent == 't') Següent = '\t';
                        else if (Següent == 'b') Següent = '\b'; else if (Següent == 'f') Següent = '\f';
                        else if (Següent != '"' && Següent != '\\' && Següent != '/') throw new IllegalArgumentException("문자 이스케이프 ERROR");
                    }
                    resultat.append(Següent);
                }
            }
            int Executar_2 = Posicion - 1;
            while (Posicion < Sorga.length() && ",]} \t\r\n".indexOf(Sorga.charAt(Posicion)) < 0) Posicion++;
            String Valor = Sorga.substring(Executar_2, Posicion);
            if (Valor.equals("true")) return Boolean.TRUE; if (Valor.equals("false")) return Boolean.FALSE; if (Valor.equals("null")) return null;
            return Double.valueOf(Valor);
        }
    }
    static String 해시(Path CAMIN) throws Exception {
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); byte[] 자료 = new byte[1024 * 1024];
        try (InputStream Entrada = Files.newInputStream(CAMIN)) { for (int longor; (longor = Entrada.read(자료)) >= 0;) 계산.update(자료,0,longor); }
        return 해시글(계산.digest());
    }
    static String 해시글(byte[] 자료) {
        StringBuilder Tèxte = new StringBuilder(); for (byte Valor : 자료) Tèxte.append(String.format(Locale.ROOT,"%02x",Valor & 255)); return Tèxte.toString();
    }
    static Path 내부경로(Path 기준, String Nom) {
        Path resultat = 기준.resolve(Nom).normalize();
        if (Nom.isEmpty() || Paths.get(Nom).isAbsolute() || !resultat.startsWith(기준) || Nom.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 CAMIN: " + Nom);
        for (Path 부분 : Paths.get(Nom)) if (부분.toString().equals("..")) throw new IllegalArgumentException("상위 CAMIN 금지: " + Nom);
        for (Path 현재 = resultat; 현재 != null && 현재.startsWith(기준); 현재 = 현재.getParent())
            if (Files.isSymbolicLink(현재)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + Nom);
        return resultat;
    }
    static String 명령출력(List<String> Comanda) throws Exception {
        Process 과정 = new ProcessBuilder(Comanda).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String resultat = new String(과정.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (과정.waitFor() != 0) throw new IOException("Comanda 실패: " + Comanda.get(0)); return resultat;
    }
    static void Extraire(Path Archiu, Path 목적) throws Exception {
        for (String Nom : 명령출력(Arrays.asList("tar","-tzf",Archiu.toString())).split("\n")) 내부경로(목적, Nom);
        for (String Linha : 명령출력(Arrays.asList("tar","-tvzf",Archiu.toString())).split("\n"))
            if (!Linha.isEmpty() && Linha.charAt(0) != '-' && Linha.charAt(0) != 'd') throw new IOException("외부 링크 또는 Especial 파일을 포함한 의존성");
        Files.createDirectories(목적);
        int Estat = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",Archiu.toString(),"-C",목적.toString()).inheritIO().start().waitFor();
        if (Estat != 0) throw new IOException("의존성 Archiu 해제 실패");
    }
    static void 호출(Path 작업경로, Path Aisinas, List<String> 인수, Map<String,String> Environament) throws Exception {
        List<String> Comanda = new ArrayList<>(Arrays.asList("python3", Aisinas.toString())); Comanda.addAll(인수);
        ProcessBuilder 실행 = new ProcessBuilder(Comanda).directory(작업경로.toFile()).inheritIO(); 실행.environment().putAll(Environament);
        int Estat = 실행.start().waitFor(); if (Estat != 0) throw new IOException("Aisinas 실패: " + Aisinas + " (" + Estat + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] 인수) throws Exception {
        if (인수.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String Accion = 인수[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(Accion)) throw new IllegalArgumentException("알 수 없는 Accion");
        Path 기준 = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Paramètres = (Map<String,Object>)new 자료해석기(Files.readString(기준.resolve("native.json"),StandardCharsets.UTF_8)).Lectura();
        Path 소스 = 내부경로(기준,(String)Paramètres.get("source")), 커널 = 내부경로(소스,(String)Paramètres.get("native"));
        List<String> 소유파일들 = (List<String>)(List<?>)Paramètres.get("owned_files");
        for (String Nom : 소유파일들) if (!Files.isRegularFile(내부경로(소스,Nom))) throw new IOException("소스 없음: " + Nom);
        if (Accion.equals("check")) { System.out.println(Paramètres.get("country") + " " + Paramètres.get("language") + " 독립 소스 확인 완료"); return; }
        String 자원상대 = (String)Paramètres.getOrDefault("resource_root", ".");
        if (!자원상대.equals(".") && !자원상대.equals("..")) throw new IllegalArgumentException("의존성 기준 CAMIN ERROR");
        Path 자원 = 기준.resolve(자원상대).normalize(); Path Archiu = 자원.resolve("native-vendor.tar.gz");
        String 기대해시 = (String)Paramètres.get("vendor_sha256");
        if (!해시(Archiu).equals(기대해시)) throw new IOException("의존성 SHA-256 불일치");
        Path 표식 = 소스.resolve(".vendor-sha256");
        if (!Files.isRegularFile(표식) || !Files.readString(표식).trim().equals(기대해시)) { Extraire(Archiu, 소스); Files.writeString(표식,기대해시 + "\n"); }
        Map<String,String> Environament = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (Environament.containsKey("IP_CONFIG")) ipConfig = Paths.get(Environament.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = 기준; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = 소스.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        Environament.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(Accion) && !Environament.containsKey("QEMU_AARCH64")) {
            Path 실행기 = 자원.resolve("host/qemu"), 실행기표식 = 자원.resolve("host/.qemu-sha256");
            String 실행기해시 = (String)Paramètres.get("qemu_sha256");
            if (!Files.isRegularFile(실행기) || !Files.isRegularFile(실행기표식) || !Files.readString(실행기표식).trim().equals(실행기해시)) {
                Path 실행기압축 = 자원.resolve("qemu-host.tar.gz"); if (!해시(실행기압축).equals(실행기해시)) throw new IOException("QEMU SHA-256 불일치");
                Extraire(실행기압축,자원.resolve("host")); Files.writeString(실행기표식,실행기해시 + "\n");
            }
            Environament.put("QEMU_AARCH64",실행기.toString());
        }
        MessageDigest 계산 = MessageDigest.getInstance("SHA-256"); Collections.sort(소유파일들);
        for (String Nom : 소유파일들) { 계산.update(Nom.getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(내부경로(소스,Nom))); }
        계산.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); 계산.update(Files.readAllBytes(ipConfig));
        String 소스해시 = 해시글(계산.digest()); Path 빌드표식 = 커널.resolve("build/worldos-source.sha256");
        if (Accion.equals("build") || !Files.isRegularFile(빌드표식) || !Files.readString(빌드표식).trim().equals(소스해시)) {
            호출(커널,내부경로(커널,(String)Paramètres.get("builder")),Collections.emptyList(),Environament);
            Files.writeString(빌드표식,소스해시 + "\n");
        }
        List<String> 추가인수 = new ArrayList<>(Arrays.asList(인수).subList(1,인수.length));
        if (Accion.equals("run") || Accion.equals("desktop")) {
            if (Accion.equals("desktop")) 추가인수.add(0,"--desktop");
            호출(커널,내부경로(커널,(String)Paramètres.get("runner")),추가인수,Environament);
        } else if (Accion.equals("image")) 호출(커널,내부경로(커널,(String)Paramètres.get("image_builder")),추가인수,Environament);
        else if (Accion.equals("test-system")) {
            추가인수.add(0,기준.toString()); 추가인수.add(0,"--edition");
            호출(커널,내부경로(커널,(String)Paramètres.get("system_tester")),추가인수,Environament);
        }
    }
}
