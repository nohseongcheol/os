// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

/** 독립 국가판의 의존성 검사·복원·ساخت_سیستم·실행을 맡는 میزبان Java ابزارها. */
public final class راه_انداز_ویرایش {
    static final class داده_ها_مفسر {
        final String مبداء; int مرتب_کردن;
        داده_ها_مفسر(String متن) { مبداء = متن; }
        void رد_کردن_فاصله_ها() { while (مرتب_کردن < مبداء.length() && Character.isWhitespace(مبداء.charAt(مرتب_کردن))) مرتب_کردن++; }
        Object خواندن() {
            رد_کردن_فاصله_ها(); char نویسه_مقدار = مبداء.charAt(مرتب_کردن++);
            if (نویسه_مقدار == '{') {
                Map<String,Object> سنجش = new LinkedHashMap<>(); رد_کردن_فاصله_ها();
                if (مبداء.charAt(مرتب_کردن) == '}') { مرتب_کردن++; return سنجش; }
                while (true) {
                    String نام = (String)خواندن(); رد_کردن_فاصله_ها(); if (مبداء.charAt(مرتب_کردن++) != ':') throw new IllegalArgumentException("داده_ها مرزبند_مقدار خطا");
                    سنجش.put(نام, خواندن()); رد_کردن_فاصله_ها(); char مرزبند_مقدار = مبداء.charAt(مرتب_کردن++);
                    if (مرزبند_مقدار == '}') return سنجش; if (مرزبند_مقدار != ',') throw new IllegalArgumentException("داده_ها مرزبند_مقدار خطا");
                }
            }
            if (نویسه_مقدار == '[') {
                List<Object> سنجش = new ArrayList<>(); رد_کردن_فاصله_ها();
                if (مبداء.charAt(مرتب_کردن) == ']') { مرتب_کردن++; return سنجش; }
                while (true) {
                    سنجش.add(خواندن()); رد_کردن_فاصله_ها(); char مرزبند_مقدار = مبداء.charAt(مرتب_کردن++);
                    if (مرزبند_مقدار == ']') return سنجش; if (مرزبند_مقدار != ',') throw new IllegalArgumentException("داده_ها مرزبند_مقدار خطا");
                }
            }
            if (نویسه_مقدار == '"') {
                StringBuilder سنجش = new StringBuilder();
                while (true) {
                    char بعدی_مورد = مبداء.charAt(مرتب_کردن++); if (بعدی_مورد == '"') return سنجش.toString();
                    if (بعدی_مورد == '\\') {
                        بعدی_مورد = مبداء.charAt(مرتب_کردن++);
                        if (بعدی_مورد == 'u') { سنجش.append((char)Integer.parseInt(مبداء.substring(مرتب_کردن, مرتب_کردن + 4),16)); مرتب_کردن += 4; continue; }
                        if (بعدی_مورد == 'n') بعدی_مورد = '\n'; else if (بعدی_مورد == 'r') بعدی_مورد = '\r'; else if (بعدی_مورد == 't') بعدی_مورد = '\t';
                        else if (بعدی_مورد == 'b') بعدی_مورد = '\b'; else if (بعدی_مورد == 'f') بعدی_مورد = '\f';
                        else if (بعدی_مورد != '"' && بعدی_مورد != '\\' && بعدی_مورد != '/') throw new IllegalArgumentException("문자 이스케이프 خطا");
                    }
                    سنجش.append(بعدی_مورد);
                }
            }
            int اجرا_2 = مرتب_کردن - 1;
            while (مرتب_کردن < مبداء.length() && ",]} \t\r\n".indexOf(مبداء.charAt(مرتب_کردن)) < 0) مرتب_کردن++;
            String مقدار = مبداء.substring(اجرا_2, مرتب_کردن);
            if (مقدار.equals("true")) return Boolean.TRUE; if (مقدار.equals("false")) return Boolean.FALSE; if (مقدار.equals("null")) return null;
            return Double.valueOf(مقدار);
        }
    }
    static String هاشور_فایل(Path مسیر) throws Exception {
        MessageDigest محاسبه_گر_چکیده = MessageDigest.getInstance("SHA-256"); byte[] داده_ها = new byte[1024 * 1024];
        try (InputStream جریان_ورودی = Files.newInputStream(مسیر)) { for (int طول_مقدار; (طول_مقدار = جریان_ورودی.read(داده_ها)) >= 0;) محاسبه_گر_چکیده.update(داده_ها,0,طول_مقدار); }
        return هاشور_متن(محاسبه_گر_چکیده.digest());
    }
    static String هاشور_متن(byte[] داده_ها) {
        StringBuilder متن = new StringBuilder(); for (byte مقدار : داده_ها) متن.append(String.format(Locale.ROOT,"%02x",مقدار & 255)); return متن.toString();
    }
    static Path مسیر_درون_ریشه(Path نمایش_دادن_جذر, String نام) {
        Path سنجش = نمایش_دادن_جذر.resolve(نام).normalize();
        if (نام.isEmpty() || Paths.get(نام).isAbsolute() || !سنجش.startsWith(نمایش_دادن_جذر) || نام.indexOf('\\') >= 0)
            throw new IllegalArgumentException("범위를 벗어난 مسیر: " + نام);
        for (Path جزء_مسیر : Paths.get(نام)) if (جزء_مسیر.toString().equals("..")) throw new IllegalArgumentException("상위 مسیر 금지: " + نام);
        for (Path مسیر_کنونی = سنجش; مسیر_کنونی != null && مسیر_کنونی.startsWith(نمایش_دادن_جذر); مسیر_کنونی = مسیر_کنونی.getParent())
            if (Files.isSymbolicLink(مسیر_کنونی)) throw new IllegalArgumentException("의존성 경로의 링크 금지: " + نام);
        return سنجش;
    }
    static String خواندن_خروجی_فرمان(List<String> فرمان) throws Exception {
        Process فرآیند_مقدار = new ProcessBuilder(فرمان).redirectError(ProcessBuilder.Redirect.INHERIT).start();
        String سنجش = new String(فرآیند_مقدار.getInputStream().readAllBytes(),StandardCharsets.UTF_8);
        if (فرآیند_مقدار.waitFor() != 0) throw new IOException("فرمان عدم_موفقیت_مقدار: " + فرمان.get(0)); return سنجش;
    }
    static void استخراج(Path آرشیو_مقدار, Path مقصد_مقدار) throws Exception {
        for (String نام : خواندن_خروجی_فرمان(Arrays.asList("tar","-tzf",آرشیو_مقدار.toString())).split("\n")) مسیر_درون_ریشه(مقصد_مقدار, نام);
        for (String خط : خواندن_خروجی_فرمان(Arrays.asList("tar","-tvzf",آرشیو_مقدار.toString())).split("\n"))
            if (!خط.isEmpty() && خط.charAt(0) != '-' && خط.charAt(0) != 'd') throw new IOException("외부 링크 또는 ویژه 파일을 포함한 의존성");
        Files.createDirectories(مقصد_مقدار);
        int وضعیت_مقدار = new ProcessBuilder("tar","--no-same-owner","--no-same-permissions","-xzf",آرشیو_مقدار.toString(),"-C",مقصد_مقدار.toString()).inheritIO().start().waitFor();
        if (وضعیت_مقدار != 0) throw new IOException("의존성 آرشیو_مقدار انتشار_حافظه_تلفن عدم_موفقیت_مقدار");
    }
    static void اجرای_ابزار(Path پوشه_کاری, Path ابزارها, List<String> نشانوندها, Map<String,String> محیط_فرایند) throws Exception {
        List<String> فرمان = new ArrayList<>(Arrays.asList("python3", ابزارها.toString())); فرمان.addAll(نشانوندها);
        ProcessBuilder اجرا_فرمان = new ProcessBuilder(فرمان).directory(پوشه_کاری.toFile()).inheritIO(); اجرا_فرمان.environment().putAll(محیط_فرایند);
        int وضعیت_مقدار = اجرا_فرمان.start().waitFor(); if (وضعیت_مقدار != 0) throw new IOException("ابزارها عدم_موفقیت_مقدار: " + ابزارها + " (" + وضعیت_مقدار + ")");
    }
    @SuppressWarnings("unchecked")
    public static void main(String[] نشانوندها) throws Exception {
        if (نشانوندها.length < 1) throw new IllegalArgumentException("build, run, desktop, image, check, test-system 중 동작을 지정하세요");
        String کنش = نشانوندها[0];
        if (!Arrays.asList("build","run","desktop","image","check","test-system").contains(کنش)) throw new IllegalArgumentException("알 수 없는 کنش");
        Path نمایش_دادن_جذر = Paths.get(System.getProperty("worldos.edition.root")).toAbsolutePath().normalize();
        Map<String,Object> تنظیمات = (Map<String,Object>)new داده_ها_مفسر(Files.readString(نمایش_دادن_جذر.resolve("native.json"),StandardCharsets.UTF_8)).خواندن();
        Path منبع_درخت = مسیر_درون_ریشه(نمایش_دادن_جذر,(String)تنظیمات.get("source")), هسته_مقدار = مسیر_درون_ریشه(منبع_درخت,(String)تنظیمات.get("native"));
        List<String> پرونده_های_ویرایش = (List<String>)(List<?>)تنظیمات.get("owned_files");
        for (String نام : پرونده_های_ویرایش) if (!Files.isRegularFile(مسیر_درون_ریشه(منبع_درخت,نام))) throw new IOException("منبع_درخت 없음: " + نام);
        if (کنش.equals("check")) { System.out.println(تنظیمات.get("country") + " " + تنظیمات.get("language") + " 독립 منبع_درخت تأیید_صحت 완료"); return; }
        String مسیر_نسبی_منابع = (String)تنظیمات.getOrDefault("resource_root", ".");
        if (!مسیر_نسبی_منابع.equals(".") && !مسیر_نسبی_منابع.equals("..")) throw new IllegalArgumentException("의존성 نمایش_دادن_جذر مسیر خطا");
        Path منبع_مقدار = نمایش_دادن_جذر.resolve(مسیر_نسبی_منابع).normalize(); Path آرشیو_مقدار = منبع_مقدار.resolve("native-vendor.tar.gz");
        String چکیده_مورد_انتظار = (String)تنظیمات.get("vendor_sha256");
        if (!هاشور_فایل(آرشیو_مقدار).equals(چکیده_مورد_انتظار)) throw new IOException("의존성 SHA-256 불일치");
        Path نشان_وارسی = منبع_درخت.resolve(".vendor-sha256");
        if (!Files.isRegularFile(نشان_وارسی) || !Files.readString(نشان_وارسی).trim().equals(چکیده_مورد_انتظار)) { استخراج(آرشیو_مقدار, منبع_درخت); Files.writeString(نشان_وارسی,چکیده_مورد_انتظار + "\n"); }
        Map<String,String> محیط_فرایند = new HashMap<>(System.getenv());
        Path ipConfig = null;
        if (محیط_فرایند.containsKey("IP_CONFIG")) ipConfig = Paths.get(محیط_فرایند.get("IP_CONFIG")).toAbsolutePath().normalize();
        else for (Path parent = نمایش_دادن_جذر; parent != null; parent = parent.getParent()) {
            if (Files.isRegularFile(parent.resolve("ip.conf"))) { ipConfig = parent.resolve("ip.conf"); break; }
        }
        if (ipConfig == null) ipConfig = منبع_درخت.resolve("ip.conf");
        if (!Files.isRegularFile(ipConfig)) throw new IOException("Missing ip.conf: " + ipConfig);
        محیط_فرایند.put("IP_CONFIG", ipConfig.toString());
        if (Arrays.asList("run","desktop","test-system").contains(کنش) && !محیط_فرایند.containsKey("QEMU_AARCH64")) {
            Path برنامه_راه_انداز = منبع_مقدار.resolve("host/qemu"), نشان_شبیه_ساز = منبع_مقدار.resolve("host/.qemu-sha256");
            String راه_انداز_هاشور = (String)تنظیمات.get("qemu_sha256");
            if (!Files.isRegularFile(برنامه_راه_انداز) || !Files.isRegularFile(نشان_شبیه_ساز) || !Files.readString(نشان_شبیه_ساز).trim().equals(راه_انداز_هاشور)) {
                Path راه_انداز_آرشیو = منبع_مقدار.resolve("qemu-host.tar.gz"); if (!هاشور_فایل(راه_انداز_آرشیو).equals(راه_انداز_هاشور)) throw new IOException("QEMU SHA-256 불일치");
                استخراج(راه_انداز_آرشیو,منبع_مقدار.resolve("host")); Files.writeString(نشان_شبیه_ساز,راه_انداز_هاشور + "\n");
            }
            محیط_فرایند.put("QEMU_AARCH64",برنامه_راه_انداز.toString());
        }
        MessageDigest محاسبه_گر_چکیده = MessageDigest.getInstance("SHA-256"); Collections.sort(پرونده_های_ویرایش);
        for (String نام : پرونده_های_ویرایش) { محاسبه_گر_چکیده.update(نام.getBytes(StandardCharsets.UTF_8)); محاسبه_گر_چکیده.update(Files.readAllBytes(مسیر_درون_ریشه(منبع_درخت,نام))); }
        محاسبه_گر_چکیده.update("ip.conf\0".getBytes(StandardCharsets.UTF_8)); محاسبه_گر_چکیده.update(Files.readAllBytes(ipConfig));
        String منبع_هاشور = هاشور_متن(محاسبه_گر_چکیده.digest()); Path نشان_ساخت = هسته_مقدار.resolve("build/worldos-source.sha256");
        if (کنش.equals("build") || !Files.isRegularFile(نشان_ساخت) || !Files.readString(نشان_ساخت).trim().equals(منبع_هاشور)) {
            اجرای_ابزار(هسته_مقدار,مسیر_درون_ریشه(هسته_مقدار,(String)تنظیمات.get("builder")),Collections.emptyList(),محیط_فرایند);
            Files.writeString(نشان_ساخت,منبع_هاشور + "\n");
        }
        List<String> آرگومان_های_اضافی = new ArrayList<>(Arrays.asList(نشانوندها).subList(1,نشانوندها.length));
        if (کنش.equals("run") || کنش.equals("desktop")) {
            if (کنش.equals("desktop")) آرگومان_های_اضافی.add(0,"--desktop");
            اجرای_ابزار(هسته_مقدار,مسیر_درون_ریشه(هسته_مقدار,(String)تنظیمات.get("runner")),آرگومان_های_اضافی,محیط_فرایند);
        } else if (کنش.equals("image")) اجرای_ابزار(هسته_مقدار,مسیر_درون_ریشه(هسته_مقدار,(String)تنظیمات.get("image_builder")),آرگومان_های_اضافی,محیط_فرایند);
        else if (کنش.equals("test-system")) {
            آرگومان_های_اضافی.add(0,نمایش_دادن_جذر.toString()); آرگومان_های_اضافی.add(0,"--edition");
            اجرای_ابزار(هسته_مقدار,مسیر_درون_ریشه(هسته_مقدار,(String)تنظیمات.get("system_tester")),آرگومان_های_اضافی,محیط_فرایند);
        }
    }
}
