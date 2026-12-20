// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·tóg_córas·실행을 맡는 óstach Java Uirlisí. */
public final class TosaitheoirAnEagráin {
    static final class ParsálaíJSON {
        final String FOINSE; int suíomh;
        ParsálaíJSON(String Téacs) { FOINSE = Téacs; }
        void scipeáilSpásBán() { while (suíomh < FOINSE.length() && Character.isWhitespace(FOINSE.charAt(suíomh))) suíomh++; }
        Object Léigh() {
            scipeáilSpásBán(); char carachtar_VALUE = FOINSE.charAt(suíomh++);
            if (carachtar_VALUE == '{') {
                Map<String,Object> tomhas = new LinkedHashMap<>(); scipeáilSpásBán();
                if (FOINSE.charAt(suíomh) == '}') { suíomh++; return tomhas; }
                while (true) {
                    String Ainm = (String)Léigh(); scipeáilSpásBán(); if (FOINSE.charAt(suíomh++) != ':') throw new IllegalArgumentException("sonraí teormharcóir_VALUE ERREÁID");
                    tomhas.put(Ainm, Léigh()); scipeáilSpásBán(); char teormharcóir_VALUE = FOINSE.charAt(suíomh++);
                    if (teormharcóir_VALUE == '}') return tomhas; if (teormharcóir_VALUE != ',') throw new IllegalArgumentException("sonraí teormharcóir_VALUE ERREÁID");
                }
            }
            if (carachtar_VALUE == '[') {
                List<Object> tomhas = new ArrayList<>(); scipeáilSpásBán();
                if (FOINSE.charAt(suíomh) == ']') { suíomh++; return tomhas; }
                while (true) {
                    tomhas.add(Léigh()); scipeáilSpásBán(); char teormharcóir_VALUE = FOINSE.charAt(suíomh++);
                    if (teormharcóir_VALUE == ']') return tomhas; if (teormharcóir_VALUE != ',') throw new IllegalArgumentException("sonraí teormharcóir_VALUE ERREÁID");
                }
            }
            if (carachtar_VALUE == '"') {
                StringBuilder tomhas = new StringBuilder();
                while (true) {
                    char Ar_aghaidh_mír = FOINSE.charAt(suíomh++); if (Ar_aghaidh_mír == '"') return tomhas.toString();
                    if (Ar_aghaidh_mír == '\\') {
                        Ar_aghaidh_mír = FOINSE.charAt(suíomh++);
                        if (Ar_aghaidh_mír == 'u') { tomhas.append((char)Integer.parseInt(FOINSE.substring(suíomh, suíomh + 4),16)); suíomh += 4; continue; }
                        if (Ar_aghaidh_mír == 'n') Ar_aghaidh_mír = '\n'; else if (Ar_aghaidh_mír == 'r') Ar_aghaidh_mír = '\r'; else if (Ar_aghaidh_mír == 't') Ar_aghaidh_mír = '\t';
                        else if (Ar_aghaidh_mír == 'b') Ar_aghaidh_mír = '\b'; else if (Ar_aghaidh_mír == 'f') Ar_aghaidh_mír = '\f';
                        else if (Ar_aghaidh_mír != '"' && Ar_aghaidh_mír != '\\' && Ar_aghaidh_mír != '/') throw new IllegalArgumentException("문자 이스케이프 ERREÁID");
                    }
                    tomhas.append(Ar_aghaidh_mír);
                }
            }
            int Rith_2 = suíomh - 1;
            while (suíomh < FOINSE.length() && ",]} \t\r\n".indexOf(FOINSE.charAt(suíomh)) < 0) suíomh++;
            String VALUE = FOINSE.substring(Rith_2, suíomh);
            if (VALUE.equals("true")) return Boolean.TRUE; if (VALUE.equals("false")) return Boolean.FALSE; if (VALUE.equals("null")) return null;
            return Double.valueOf(VALUE);
        }
    }
    static String hais_comhad(Path CONAIR) throws Exception {
        MessageDigest áiritheoirAchoimre = MessageDigest.getInstance("SHA-256"); byte[] sonraí = new byte[1024 * 1024];
        try (InputStream sruthIonchuir = Files.newInputStream(CONAIR)) { for (int fad_VALUE; (fad_VALUE = sruthIonchuir.read(sonraí)) >= 0;) áiritheoirAchoimre.update(sonraí,0,fad_VALUE); }
        return hais_SMS(áiritheoirAchoimre.digest());
    }
    static String hais_SMS(byte[] sonraí) {
        StringBuilder Téacs = new StringBuilder(); for (byte VALUE : sonraí) Téacs.append(String.format(Locale.ROOT,"%02x",VALUE & 255)); return Téacs.toString();
    }
    static Path cosánLaistigh(Path teilgean_fréamh, String Ainm) {
        Path tomhas = teilgean_fréamh.resolve(Ainm).normalize();
        if (Ainm.isEmpty() || Paths.get(Ainm).isAbsolute() || !tomhas.startsWith(teilgean_fréamh) || Ainm.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 CONAIR: " + Ainm);
        for (Path mírChosáin : Paths.get(Ainm)) if (mírChosáin.toString().equals("..")) throw new IllegalArgumentException("상위 CONAIR 금지: " + Ainm);
        for (Path cosánReatha = tomhas; cosánReatha != null && cosánReatha.startsWith(teilgean_fréamh); cosánReatha = cosánReatha.getParent())
            if (Files.isSymbolicLink(cosánReatha)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + Ainm);
        return tomhas;
    }
    static String léighAschurOrdaithe(List<String> Ordú) throws Exception {
        Process Próiseas_VALUE = new ProcessBuilder(Ordú).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String tomhas = new String(Próiseas_VALUE.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (Próiseas_VALUE.waitFor() != 0) throw new IOException("Ordú teip_VALUE: " + Ordú.get(0)); return tomhas;
    }
    static void bain_amach(Path Cartlann_VALUE, Path sprioc_VALUE) throws Exception {
        for (String Ainm : léighAschurOrdaithe(Arrays.asList("tar","-tzf",Cartlann_VALUE.toString())).split("\n")) cosánLaistigh(sprioc_VALUE, Ainm);
        for (String Líne : léighAschurOrdaithe(Arrays.asList("tar","-tvzf",Cartlann_VALUE.toString())).split("\n"))
            if (!Líne.isEmpty() && Líne.charAt(0) != '-' && Líne.charAt(0) != 'd') throw new IOException("외부 링크 또는 Speisialta 파일을 포함한 의존성");
        Files.createDirectories(sprioc_VALUE);
        int staid_VALUE = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",Cartlann_VALUE.toString(),"-C",sprioc_VALUE.toString()).inheritIO().start().waitFor();
        if (staid_VALUE != 0) throw new IOException("의존성 Cartlann_VALUE leagan_Stóras teip_VALUE");
    }
    static void rithUirlis(Path comhadlannOibre, Path Uirlisí, List<String> Argóintí, Map<String,String> timpeallachtPhróisis) throws Exception {
        List<String> Ordú = new ArrayList<>(Arrays.asList("python3", Uirlisí.toString())); Ordú.addAll(Argóintí);
        ProcessBuilder Rith_ordú = new ProcessBuilder(Ordú).directory(comhadlannOibre.toFile()).inheritIO(); Rith_ordú.environment().putAll(timpeallachtPhróisis);
        int staid_VALUE = Rith_ordú.start().waitFor(); if (staid_VALUE != 0) throw new IOException("Uirlisí teip_VALUE: " + Uirlisí + " (" + staid_VALUE + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] Argóintí) throws Exception {
        if (Argóintí.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String Gníomh = Argóintí[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(Gníomh)) throw new IllegalArgumentException("알 수 없는 Gníomh");
        Path teilgean_fréamh = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> Socruithe = (Map<String,Object>)new ParsálaíJSON(Files.readString(teilgean_fréamh.resolve("native.json"),StandardCharsets.UTF_8)).Léigh();
        Path foinse_crann = cosánLaistigh(teilgean_fréamh,(String)Socruithe.get("source")), eithne_VALUE = cosánLaistigh(foinse_crann,(String)Socruithe.get("native"));
        List<String> comhaidAnEagráin = (List<String>)(List<?>)Socruithe.get("owned_files");
        for (String Ainm : comhaidAnEagráin) if (!Files.isRegularFile(cosánLaistigh(foinse_crann,Ainm))) throw new IOException("foinse_crann 없음: " + Ainm);
        if (Gníomh.equals("check")) { System.out.println(Socruithe.get("country") + " " + Socruithe.get("language") + " 독립 foinse_crann fíoraigh 완료"); return; }
        String cosánCoibhneastaAcmhainní = (String)Socruithe.getOrDefault("resource_root", ".");
        if (!cosánCoibhneastaAcmhainní.equals(".") && !cosánCoibhneastaAcmhainní.equals("..")) throw new IllegalArgumentException("의존성 teilgean_fréamh CONAIR ERREÁID");
        Path acmhainn_VALUE = teilgean_fréamh.resolve(cosánCoibhneastaAcmhainní).normalize(); Path Cartlann_VALUE = acmhainn_VALUE.resolve("native-vendor.tar.gz");
        String achoimreIonchais = (String)Socruithe.get("vendor_sha256");
        if (!hais_comhad(Cartlann_VALUE).equals(achoimreIonchais)) throw new IOException("의존성 SHA-256 불일치");
        Path marcSeiceála = foinse_crann.resolve(".vendor-sha256");
        if (!Files.isRegularFile(marcSeiceála) || !Files.readString(marcSeiceála).trim().equals(achoimreIonchais)) { bain_amach(Cartlann_VALUE, foinse_crann); Files.writeString(marcSeiceála,achoimreIonchais + "\n"); }
        Map<String,String> timpeallachtPhróisis = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (timpeallachtPhróisis.containsKey("IP_CONFIG")) ipConfig = Paths.get(timpeallachtPhróisis.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = teilgean_fréamh; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = foinse_crann.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        timpeallachtPhróisis.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(Gníomh) && !timpeallachtPhróisis.containsKey("QEMU_AARCH64")) {
            Path clár_tarraiceán_feidhmchlár = acmhainn_VALUE.resolve("host/qemu"), marcAnAithriseora = acmhainn_VALUE.resolve("host/.qemu-sha256");
            String tarraiceán_feidhmchlár_hais = (String)Socruithe.get("qemu_sha256");
            if (!Files.isRegularFile(clár_tarraiceán_feidhmchlár) || !Files.isRegularFile(marcAnAithriseora) || !Files.readString(marcAnAithriseora).trim().equals(tarraiceán_feidhmchlár_hais)) {
                Path tarraiceán_feidhmchlár_Cartlann = acmhainn_VALUE.resolve("qemu-host.tar.gz"); if (!hais_comhad(tarraiceán_feidhmchlár_Cartlann).equals(tarraiceán_feidhmchlár_hais)) throw new IOException("QEMU SHA-256 불일치");
                bain_amach(tarraiceán_feidhmchlár_Cartlann,acmhainn_VALUE.resolve("host")); Files.writeString(marcAnAithriseora,tarraiceán_feidhmchlár_hais + "\n");
            }
            timpeallachtPhróisis.put("QEMU_AARCH64",clár_tarraiceán_feidhmchlár.toString());
        }
        MessageDigest áiritheoirAchoimre = MessageDigest.getInstance("SHA-256"); Collections.sort(comhaidAnEagráin);
        for (String Ainm : comhaidAnEagráin) { áiritheoirAchoimre.update(Ainm.getBytes(StandardCharsets.UTF_8)); áiritheoirAchoimre.update(Files.readAllBytes(cosánLaistigh(foinse_crann,Ainm))); }
        áiritheoirAchoimre.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); áiritheoirAchoimre.update(Files.readAllBytes(ipConfig));
        String foinse_hais = hais_SMS(áiritheoirAchoimre.digest()); Path marcTógála = eithne_VALUE.resolve("build/worldos-source.sha256");
        if (Gníomh.equals("build") || !Files.isRegularFile(marcTógála) || !Files.readString(marcTógála).trim().equals(foinse_hais)) {
            rithUirlis(eithne_VALUE,cosánLaistigh(eithne_VALUE,(String)Socruithe.get("builder")),Collections.emptyList(),timpeallachtPhróisis);
            Files.writeString(marcTógála,foinse_hais + "\n");
        }
        List<String> argóintíBreise = new ArrayList<>(Arrays.asList(Argóintí).subList(1,Argóintí.length));
        if (Gníomh.equals("run") || Gníomh.equals("desktop")) {
            if (Gníomh.equals("desktop")) argóintíBreise.add(0,"--desktop");
            rithUirlis(eithne_VALUE,cosánLaistigh(eithne_VALUE,(String)Socruithe.get("runner")),argóintíBreise,timpeallachtPhróisis);
        } else if (Gníomh.equals("image")) rithUirlis(eithne_VALUE,cosánLaistigh(eithne_VALUE,(String)Socruithe.get("image_builder")),argóintíBreise,timpeallachtPhróisis);
        else if (Gníomh.equals("test-system")) {
            argóintíBreise.add(0,teilgean_fréamh.toString()); argóintíBreise.add(0,"--edition");
            rithUirlis(eithne_VALUE,cosánLaistigh(eithne_VALUE,(String)Socruithe.get("system_tester")),argóintíBreise,timpeallachtPhróisis);
        }
    }
}
