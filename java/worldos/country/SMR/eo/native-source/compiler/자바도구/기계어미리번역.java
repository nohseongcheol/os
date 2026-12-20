// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.regex.*;

/** Java 클래스 파일에서 독립 ARM64 커널용 C 원문을 만든다. servilo JDK에서 실행한다. */
public final class 기계어미리번역 {
    static final class 번역오류 extends RuntimeException {
        번역오류(String Priskribo) { super(Priskribo); }
    }
    static final class 자료읽개 {
        final byte[] datumo;
        int pozicio;
        자료읽개(byte[] 입력자료) { datumo = 입력자료; }
        byte[] Lego(int longo) {
            if (longo < 0 || longo > datumo.length - pozicio) throw new 번역오류("잘린 클래스 또는 Komando datumo");
            byte[] rezulto = Arrays.copyOfRange(datumo, pozicio, pozicio + longo); pozicio += longo; return rezulto;
        }
        int 한바이트() { if (pozicio >= datumo.length) throw new 번역오류("잘린 Komando datumo"); return datumo[pozicio++] & 255; }
        int 두바이트() { return (한바이트() << 8) | 한바이트(); }
        int 네바이트() { return (두바이트() << 16) | 두바이트(); }
        int 부호한바이트() { return (byte) 한바이트(); }
        int 부호두바이트() { return (short) 두바이트(); }
    }
    static final class 멤버자료 {
        final int 접근;
        final String Nomo, 서술;
        final Map<String, byte[]> Atributo;
        멤버자료(int 접근값, String 이름값, String 서술값, Map<String, byte[]> 속성값) {
            접근 = 접근값; Nomo = 이름값; 서술 = 서술값; Atributo = 속성값;
        }
    }
    static final class 함수참조 implements Comparable<함수참조> {
        final String 소유, Nomo, 서술;
        함수참조(String 소유값, String 이름값, String 서술값) { 소유 = 소유값; Nomo = 이름값; 서술 = 서술값; }
        String[] 부분들() { return new String[]{소유, Nomo, 서술}; }
        public int compareTo(함수참조 상대) {
            int 비교값 = 소유.compareTo(상대.소유);
            if (비교값 == 0) 비교값 = Nomo.compareTo(상대.Nomo);
            return 비교값 == 0 ? 서술.compareTo(상대.서술) : 비교값;
        }
        public boolean equals(Object 상대) { return 상대 instanceof 함수참조 && compareTo((함수참조) 상대) == 0; }
        public int hashCode() { return Objects.hash(소유, Nomo, 서술); }
    }
    static final class 클래스자료 {
        final int[] 상수종류;
        final Object[] 상수값;
        final String Nomo;
        final List<멤버자료> Kampo, funkcio;
        클래스자료(Path Vojo) throws IOException {
            자료읽개 읽개 = new 자료읽개(Files.readAllBytes(Vojo));
            if (읽개.네바이트() != 0xcafebabe) throw new 번역오류("Java 클래스 표식이 아님");
            읽개.Lego(4);
            int 개수 = 읽개.두바이트(); 상수종류 = new int[개수]; 상수값 = new Object[개수];
            for (int 순번 = 1; 순번 < 개수; 순번++) {
                int 종류 = 읽개.한바이트(); 상수종류[순번] = 종류;
                switch (종류) {
                    case 1:
                        int longo = 읽개.두바이트();
                        byte[] 문자자료 = 읽개.Lego(longo), 길이붙인자료 = new byte[longo + 2];
                        길이붙인자료[0] = (byte)(longo >> 8); 길이붙인자료[1] = (byte)longo;
                        System.arraycopy(문자자료, 0, 길이붙인자료, 2, longo);
                        상수값[순번] = new DataInputStream(new ByteArrayInputStream(길이붙인자료)).readUTF(); break;
                    case 3: 상수값[순번] = 읽개.네바이트(); break;
                    case 4: 읽개.Lego(4); break;
                    case 5: case 6: 읽개.Lego(8); 순번++; break;
                    case 7: case 8: case 16: 상수값[순번] = 읽개.두바이트(); break;
                    case 9: case 10: case 11: case 12: case 18:
                        상수값[순번] = new int[]{읽개.두바이트(), 읽개.두바이트()}; break;
                    case 15: 상수값[순번] = new int[]{읽개.한바이트(), 읽개.두바이트()}; break;
                    default: throw new 번역오류("지원하지 않는 konstanto 종류: " + 종류);
                }
            }
            읽개.두바이트(); Nomo = 클래스명(읽개.두바이트());
            if (!클래스명(읽개.두바이트()).equals("java/lang/Object") || 읽개.두바이트() != 0)
                throw new 번역오류(Nomo + ": 상속 및 인터페이스 미지원");
            Kampo = 멤버읽기(읽개); funkcio = 멤버읽기(읽개); 속성읽기(읽개);
            if (읽개.pozicio != 읽개.datumo.length) throw new 번역오류("클래스 뒤에 남은 datumo");
        }
        String 문자(int indekso) {
            if (indekso < 1 || indekso >= 상수종류.length || 상수종류[indekso] != 1) throw new 번역오류("문자 konstanto indekso eraro");
            return (String) 상수값[indekso];
        }
        String 클래스명(int indekso) {
            if (indekso < 1 || indekso >= 상수종류.length || 상수종류[indekso] != 7) throw new 번역오류("클래스 Referenco eraro");
            return 문자((Integer)상수값[indekso]);
        }
        함수참조 Referenco(int indekso) {
            if (indekso < 1 || indekso >= 상수종류.length || 상수종류[indekso] < 9 || 상수종류[indekso] > 11) throw new 번역오류("멤버 Referenco eraro");
            int[] 쌍 = (int[])상수값[indekso], 이름쌍 = (int[])상수값[쌍[1]];
            return new 함수참조(클래스명(쌍[0]), 문자(이름쌍[0]), 문자(이름쌍[1]));
        }
        Map<String, byte[]> 속성읽기(자료읽개 읽개) {
            Map<String, byte[]> rezulto = new LinkedHashMap<>();
            int 개수 = 읽개.두바이트();
            for (int 순번 = 0; 순번 < 개수; 순번++) {
                String 속성이름 = 문자(읽개.두바이트()); byte[] Valoro = 읽개.Lego(읽개.네바이트());
                if (rezulto.put(속성이름, Valoro) != null) throw new 번역오류("겹친 Atributo: " + 속성이름);
            }
            return rezulto;
        }
        List<멤버자료> 멤버읽기(자료읽개 읽개) {
            List<멤버자료> rezulto = new ArrayList<>(); int 개수 = 읽개.두바이트();
            for (int 순번 = 0; 순번 < 개수; 순번++) {
                int 접근 = 읽개.두바이트(); String 함수이름 = 문자(읽개.두바이트()), 서술 = 문자(읽개.두바이트());
                rezulto.add(new 멤버자료(접근, 함수이름, 서술, 속성읽기(읽개)));
            }
            return rezulto;
        }
    }
    static final class 함수형식 {
        final List<String> Argumentoj = new ArrayList<>();
        final String 반환;
        함수형식(String 서술) {
            if (!서술.startsWith("(")) throw new 번역오류("funkcio 서술 eraro: " + 서술);
            int 끝 = 서술.indexOf(')'); if (끝 < 0) throw new 번역오류("funkcio 서술 eraro: " + 서술);
            Argumentoj.addAll(형식읽기(서술.substring(1, 끝)));
            List<String> 반환들 = 형식읽기(서술.substring(끝 + 1));
            if (Argumentoj.contains("V") || 반환들.size() != 1) throw new 번역오류("funkcio 서술 eraro: " + 서술);
            반환 = 반환들.get(0);
        }
    }
    static List<String> 형식읽기(String 서술) {
        List<String> rezulto = new ArrayList<>();
        String[] 허용형식 = {"Ljava/lang/String;", "[I", "I", "Z", "B", "C", "S", "V"};
        for (int pozicio = 0; pozicio < 서술.length();) {
            String Elekto = null;
            for (String 형식 : 허용형식) if (서술.startsWith(형식, pozicio)) { Elekto = 형식; break; }
            if (Elekto == null) throw new 번역오류("지원하지 않는 Tipo_de_datumoj: " + 서술);
            rezulto.add(Elekto); pozicio += Elekto.length();
        }
        return rezulto;
    }
    static String simbolo(String 종류, String... 부분들) {
        try {
            byte[] 해시 = MessageDigest.getInstance("SHA-256").digest(String.join("\0", 부분들).getBytes(StandardCharsets.UTF_8));
            StringBuilder Teksto = new StringBuilder("j_" + 종류 + "_");
            for (int 순번 = 0; 순번 < 12; 순번++) Teksto.append(String.format(Locale.ROOT, "%02x", 해시[순번] & 255));
            return Teksto.toString();
        } catch (Exception eraro) { throw new 번역오류(eraro.toString()); }
    }
    final Map<String, 클래스자료> 클래스들 = new TreeMap<>();
    final Map<함수참조, 멤버자료> 함수들 = new TreeMap<>(), 필드들 = new TreeMap<>();
    final Map<String, String> 문자열들 = new LinkedHashMap<>(), 기계함수들 = new LinkedHashMap<>();
    final String 실행대상, 기계클래스;
    final int 동적기억낱말수;
    final Path 자원경로;
    기계어미리번역(List<Path> 경로들, String Celo, int 낱말수, Path 자원) throws IOException {
        if ((!Celo.equals("kernel") && !Celo.equals("user")) || 낱말수 < 1024 || 낱말수 > 1048576) throw new 번역오류("실행 Celo 또는 기억 공간 Amplekso eraro");
        실행대상 = Celo; 동적기억낱말수 = 낱말수; 자원경로 = 자원;
        // 이 이름도 국가별 소스 생성 시 해당 언어로 옮긴다.
        기계클래스 = Celo.equals("kernel") ? "보드" : "Uzanto";
        for (String Linio : Files.readAllLines(자원.resolve("기계함수.tsv"), StandardCharsets.UTF_8)) {
            String[] 부분들 = Linio.split("\t", -1);
            if (부분들.length != 4) throw new 번역오류("maŝino funkcio datumo eraro");
            if (부분들[0].equals(Celo)) 기계함수들.put(부분들[1] + 부분들[2], 부분들[3]);
        }
        for (Path Vojo : 경로들) {
            클래스자료 datumo = new 클래스자료(Vojo);
            if (클래스들.put(datumo.Nomo, datumo) != null) throw new 번역오류("중복 클래스: " + datumo.Nomo);
            for (멤버자료 Kampo : datumo.Kampo) {
                if ((Kampo.접근 & 8) == 0 || 형식읽기(Kampo.서술).equals(Collections.singletonList("V"))) throw new 번역오류("정적 필드만 지원");
                if (필드들.put(new 함수참조(datumo.Nomo, Kampo.Nomo, Kampo.서술), Kampo) != null) throw new 번역오류("중복 Kampo");
            }
            for (멤버자료 funkcio : datumo.funkcio) {
                if (funkcio.Nomo.equals("<init>")) continue;
                if ((funkcio.접근 & 8) == 0 || (funkcio.접근 & (0x20 | 0x400)) != 0) throw new 번역오류("정적 비동기화 함수만 지원");
                new 함수형식(funkcio.서술);
                if (함수들.put(new 함수참조(datumo.Nomo, funkcio.Nomo, funkcio.서술), funkcio) != null) throw new 번역오류("중복 funkcio");
            }
        }
    }
    String 문자열기호(String Teksto) { return 문자열들.computeIfAbsent(Teksto, Valoro -> "j_text_" + 문자열들.size()); }
    String 상수표현(클래스자료 datumo, int indekso) {
        if (indekso < 1 || indekso >= datumo.상수종류.length) throw new 번역오류("konstanto indekso 범위 eraro");
        if (datumo.상수종류[indekso] == 3) return "(word)(uint32_t)(" + datumo.상수값[indekso] + ")";
        if (datumo.상수종류[indekso] == 8) return "(word)" + 문자열기호(datumo.문자((Integer)datumo.상수값[indekso]));
        throw new 번역오류("정수와 signoĉeno 상수만 지원");
    }
    String 함수원형(함수참조 Referenco) {
        List<String> 인수들 = new ArrayList<>(); int 개수 = new 함수형식(Referenco.서술).Argumentoj.size();
        for (int 순번 = 0; 순번 < 개수; 순번++) 인수들.add("word a" + 순번);
        return "static word " + simbolo("method", Referenco.부분들()) + "(" + (개수 == 0 ? "void" : String.join(", ", 인수들)) + ")";
    }
    void 지역검사(int indekso, int 지역변수수) { if (indekso < 0 || indekso >= 지역변수수) throw new 번역오류("지역 Variabloj indekso 범위 eraro"); }
    void 분기넣기(List<String> Eligo, Set<Integer> 분기들, int pozicio, int 이동량, String Kondiĉo) {
        int 목적 = pozicio + 이동량; 분기들.add(목적);
        Eligo.add((Kondiĉo == null ? "" : "if (" + Kondiĉo + ") ") + "goto b" + 목적 + ";");
    }
    String 함수본문(함수참조 funkcio, 멤버자료 datumo) {
        byte[] 본문자료 = datumo.Atributo.get("Code"); if (본문자료 == null) throw new 번역오류("funkcio 몸체가 없음: " + funkcio.Nomo);
        자료읽개 읽개 = new 자료읽개(본문자료); int 쌓임깊이 = 읽개.두바이트(), 지역변수수 = 읽개.두바이트();
        자료읽개 명령자료 = new 자료읽개(읽개.Lego(읽개.네바이트()));
        if (읽개.두바이트() != 0) throw new 번역오류("try/catch/finally 미지원");
        함수형식 형식 = new 함수형식(funkcio.서술); if (지역변수수 < 형식.Argumentoj.size()) throw new 번역오류("매개변수보다 적은 지역 Variabloj");
        클래스자료 클래스 = 클래스들.get(funkcio.소유);
        List<String> Eligo = new ArrayList<>(); Eligo.add(함수원형(funkcio) + " {");
        Eligo.add("word s[" + Math.max(쌓임깊이, 1) + "], l[" + Math.max(지역변수수, 1) + "] = {0}, a,b,c,d; size_t sp = 0;");
        for (int 순번 = 0; 순번 < 형식.Argumentoj.size(); 순번++) Eligo.add("l[" + 순번 + "] = a" + 순번 + ";");
        Set<Integer> 경계들 = new HashSet<>(), 분기들 = new HashSet<>();
        String[] 비교들 = {"==", "!=", "<", ">=", ">", "<=", "==", "!="};
        while (명령자료.pozicio < 명령자료.datumo.length) {
            int pozicio = 명령자료.pozicio, Komando = 명령자료.한바이트(); 경계들.add(pozicio); Eligo.add("b" + pozicio + ":;");
            if (Komando == 0) continue;
            if (Komando == 1) Eligo.add("PUSH(0);");
            else if (Komando >= 2 && Komando <= 8) Eligo.add("PUSH((uint32_t)(" + (Komando - 3) + "));");
            else if (Komando == 16 || Komando == 17) Eligo.add("PUSH((uint32_t)(" + (Komando == 16 ? 명령자료.부호한바이트() : 명령자료.부호두바이트()) + "));");
            else if (Komando == 18 || Komando == 19) Eligo.add("PUSH(" + 상수표현(클래스, Komando == 18 ? 명령자료.한바이트() : 명령자료.두바이트()) + ");");
            else if (Komando == 21 || Komando == 25 || (Komando >= 26 && Komando <= 29) || (Komando >= 42 && Komando <= 45)) {
                int indekso = Komando == 21 || Komando == 25 ? 명령자료.한바이트() : Komando - (Komando <= 29 ? 26 : 42);
                지역검사(indekso, 지역변수수); Eligo.add("PUSH(l[" + indekso + "]);");
            } else if (Komando == 54 || Komando == 58 || (Komando >= 59 && Komando <= 62) || (Komando >= 75 && Komando <= 78)) {
                int indekso = Komando == 54 || Komando == 58 ? 명령자료.한바이트() : Komando - (Komando <= 62 ? 59 : 75);
                지역검사(indekso, 지역변수수); Eligo.add("l[" + indekso + "] = POP();");
            } else if (Komando == 46) Eligo.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
            else if (Komando == 79) Eligo.add("c = POP(); b = POP(); a = POP(); *checked(a,(int32_t)b) = (uint32_t)c;");
            else if (Komando == 87 || Komando == 88) Eligo.add(Komando == 87 ? "(void)POP();" : "(void)POP(); (void)POP();");
            else if (Komando >= 89 && Komando <= 95) {
                int[] 개수들 = {1,2,3,2,3,4,2}; String[] 순서들 = {"aa","aba","acba","baba","bacba","badcba","ab"};
                for (int 순번 = 0; 순번 < 개수들[Komando - 89]; 순번++) Eligo.add("abcd".charAt(순번) + " = POP();");
                for (char Valoro : 순서들[Komando - 89].toCharArray()) Eligo.add("PUSH(" + Valoro + ");");
            } else if (Komando == 96 || Komando == 100 || Komando == 104 || Komando == 126 || Komando == 128 || Komando == 130) {
                String 연산 = Komando == 96 ? "+" : Komando == 100 ? "-" : Komando == 104 ? "*" : Komando == 126 ? "&" : Komando == 128 ? "|" : "^";
                Eligo.add("b = POP(); a = POP(); PUSH((uint32_t)a " + 연산 + " (uint32_t)b);");
            } else if (Komando == 108 || Komando == 112) Eligo.add("b = POP(); a = POP(); PUSH(divide(a,b," + (Komando == 112 ? 1 : 0) + "));");
            else if (Komando == 116) Eligo.add("a = POP(); PUSH(0u-(uint32_t)a);");
            else if (Komando == 120 || Komando == 122 || Komando == 124) {
                Eligo.add("b = POP(); a = POP();"); Eligo.add("PUSH(" + (Komando == 122 ? "arithmetic_shift(a,b)" : "(uint32_t)a " + (Komando == 120 ? "<<" : ">>") + " ((uint32_t)b & 31)") + ");");
            } else if (Komando == 132) {
                int indekso = 명령자료.한바이트(), 증가량 = 명령자료.부호한바이트(); 지역검사(indekso, 지역변수수);
                Eligo.add("l[" + indekso + "] = (uint32_t)l[" + indekso + "] + (uint32_t)(" + 증가량 + ");");
            } else if (Komando >= 145 && Komando <= 147) Eligo.add("a = POP(); PUSH((uint32_t)(" + (Komando == 145 ? "int8_t" : Komando == 146 ? "uint16_t" : "int16_t") + ")a);");
            else if (Komando >= 153 && Komando <= 158) {
                Eligo.add("a = POP();"); 분기넣기(Eligo, 분기들, pozicio, 명령자료.부호두바이트(), "(int32_t)a " + 비교들[Komando - 153] + " 0");
            } else if (Komando >= 159 && Komando <= 166) {
                Eligo.add("b = POP(); a = POP();"); 분기넣기(Eligo, 분기들, pozicio, 명령자료.부호두바이트(), Komando >= 165 ? "a " + 비교들[Komando - 159] + " b" : "(int32_t)a " + 비교들[Komando - 159] + " (int32_t)b");
            } else if (Komando == 167 || Komando == 200) 분기넣기(Eligo, 분기들, pozicio, Komando == 167 ? 명령자료.부호두바이트() : 명령자료.네바이트(), null);
            else if (Komando == 170 || Komando == 171) {
                while (명령자료.pozicio % 4 != 0) 명령자료.한바이트();
                int defaŭlto = 명령자료.네바이트(); Eligo.add("a = POP();");
                if (Komando == 170) {
                    int Malsupro = 명령자료.네바이트(), Supre = 명령자료.네바이트(); long 개수 = (long)Supre - Malsupro + 1;
                    if (개수 < 1 || 개수 > (명령자료.datumo.length - 명령자료.pozicio) / 4) throw new 번역오류("switch 범위 eraro");
                    for (long Valoro = Malsupro; Valoro <= Supre; Valoro++) 분기넣기(Eligo, 분기들, pozicio, 명령자료.네바이트(), "(int32_t)a == (" + Valoro + ")");
                } else {
                    int 개수 = 명령자료.네바이트(), 앞값 = 0;
                    if (개수 < 0 || 개수 > (명령자료.datumo.length - 명령자료.pozicio) / 8) throw new 번역오류("switch Amplekso eraro");
                    for (int 순번 = 0; 순번 < 개수; 순번++) {
                        int Valoro = 명령자료.네바이트(); if (순번 > 0 && Valoro <= 앞값) throw new 번역오류("switch Ordigi eraro"); 앞값 = Valoro;
                        분기넣기(Eligo, 분기들, pozicio, 명령자료.네바이트(), "(int32_t)a == (" + Valoro + ")");
                    }
                }
                분기넣기(Eligo, 분기들, pozicio, defaŭlto, null);
            } else if (Komando == 172 || Komando == 176 || Komando == 177) Eligo.add("return " + (Komando == 177 ? "0" : "POP()") + ";");
            else if (Komando == 178 || Komando == 179) {
                함수참조 Referenco = 클래스.Referenco(명령자료.두바이트()); if (!필드들.containsKey(Referenco)) throw new 번역오류("알 nombro 없는 Kampo");
                Eligo.add(simbolo("init", Referenco.소유) + "();"); String Kampo = simbolo("field", Referenco.부분들());
                Eligo.add(Komando == 178 ? "PUSH(" + Kampo + ");" : Kampo + " = POP();");
            } else if (Komando == 184) {
                함수참조 Referenco = 클래스.Referenco(명령자료.두바이트()); if (!함수들.containsKey(Referenco)) throw new 번역오류("알 nombro 없는 funkcio");
                함수형식 호출형식 = new 함수형식(Referenco.서술); int 개수 = 호출형식.Argumentoj.size();
                Eligo.add(simbolo("init", Referenco.소유) + "();"); Eligo.add("if(sp < " + 개수 + ") kernel_panic(\"call stack underflow\"); sp -= " + 개수 + ";");
                List<String> 호출인수 = new ArrayList<>(); for (int 순번 = 0; 순번 < 개수; 순번++) 호출인수.add("s[sp + " + 순번 + "]");
                Eligo.add("a = " + simbolo("method", Referenco.부분들()) + "(" + String.join(",", 호출인수) + ");");
                if (!호출형식.반환.equals("V")) Eligo.add("PUSH(a);");
            } else if (Komando == 182) {
                함수참조 Referenco = 클래스.Referenco(명령자료.두바이트());
                if (Referenco.equals(new 함수참조("java/lang/String", "length", "()I"))) Eligo.add("a = POP(); PUSH(length(a));");
                else if (Referenco.equals(new 함수참조("java/lang/String", "charAt", "(I)C"))) Eligo.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
                else throw new 번역오류("가상 funkcio 호출 미지원");
            } else if (Komando == 188) {
                if (명령자료.한바이트() != 10) throw new 번역오류("new int[]만 지원"); Eligo.add("a = POP(); PUSH(new_array((int32_t)a));");
            } else if (Komando == 190) Eligo.add("a = POP(); PUSH(length(a));");
            else if (Komando == 196) {
                int Sufikso = 명령자료.한바이트(), indekso = 명령자료.두바이트(); 지역검사(indekso, 지역변수수);
                if (Sufikso == 21 || Sufikso == 25) Eligo.add("PUSH(l[" + indekso + "]);");
                else if (Sufikso == 54 || Sufikso == 58) Eligo.add("l[" + indekso + "] = POP();");
                else if (Sufikso == 132) Eligo.add("l[" + indekso + "] = (uint32_t)l[" + indekso + "] + (uint32_t)(" + 명령자료.부호두바이트() + ");");
                else throw new 번역오류("미지원 wide Komando");
            } else if (Komando == 198 || Komando == 199) {
                Eligo.add("a = POP();"); 분기넣기(Eligo, 분기들, pozicio, 명령자료.부호두바이트(), "a " + (Komando == 198 ? "==" : "!=") + " 0");
            } else throw new 번역오류(funkcio.소유 + "." + funkcio.Nomo + ", bitoko " + pozicio + ": 미지원 Komando " + Komando);
        }
        if (!경계들.containsAll(분기들)) throw new 번역오류("Komando 경계가 아닌 곳으로 분기");
        Eligo.add("kernel_panic(\"method fell through\"); }"); return String.join("\n", Eligo);
    }
    String 내보낼함수(String 연결기호, String Celo, boolean 진입점여부) {
        int 자리 = Celo.lastIndexOf('.'); if (자리 < 0 || !연결기호.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new 번역오류("내보내기 지정 eraro");
        String 소유 = Celo.substring(0, 자리).replace('.', '/'), Nomo = Celo.substring(자리 + 1); 함수참조 Elekto = null;
        for (함수참조 Referenco : 함수들.keySet()) if (Referenco.소유.equals(소유) && Referenco.Nomo.equals(Nomo)) {
            if (Elekto != null) throw new 번역오류("겹친 내보내기 Celo"); Elekto = Referenco;
        }
        if (Elekto == null || (함수들.get(Elekto).접근 & 0x100) != 0) throw new 번역오류("내보낼 함수가 없음 또는 native funkcio");
        함수형식 형식 = new 함수형식(Elekto.서술);
        if ((진입점여부 && !형식.Argumentoj.isEmpty()) || !Arrays.asList("V", "I").contains(형식.반환)) throw new 번역오류("진입 또는 C 경계 형식 eraro");
        List<String> 인수들 = new ArrayList<>(), 호출인수 = new ArrayList<>();
        for (int 순번 = 0; 순번 < 형식.Argumentoj.size(); 순번++) {
            if (!형식.Argumentoj.get(순번).equals("I")) throw new 번역오류("C 경계는 int 인수만 지원");
            인수들.add("int32_t a" + 순번); 호출인수.add("(uint32_t)a" + 순번);
        }
        return (형식.반환.equals("V") ? "void " : "int32_t ") + 연결기호 + "(" + (인수들.isEmpty() ? "void" : String.join(",", 인수들)) + ") { " + simbolo("init", Elekto.소유) + "(); " + (형식.반환.equals("V") ? "" : "return (int32_t)") + simbolo("method", Elekto.부분들()) + "(" + String.join(",", 호출인수) + "); }";
    }
    String 생성(String 진입점, List<String> 내보내기목록, boolean 범용표기) throws IOException {
        List<String> 선언들 = new ArrayList<>(), 몸체들 = new ArrayList<>(), 필드선언들 = new ArrayList<>();
        for (Map.Entry<함수참조, 멤버자료> 항목 : 함수들.entrySet()) {
            함수참조 Referenco = 항목.getKey(); 멤버자료 datumo = 항목.getValue(); 선언들.add(함수원형(Referenco) + ";");
            if ((datumo.접근 & 0x100) != 0) {
                String Konekti = 기계함수들.get(Referenco.Nomo + Referenco.서술);
                if (!Referenco.소유.equals(기계클래스) || Konekti == null) throw new 번역오류("허용되지 않은 native funkcio: " + Referenco.Nomo);
                int 개수 = new 함수형식(Referenco.서술).Argumentoj.size(); List<String> 인수들 = new ArrayList<>();
                for (int 순번 = 0; 순번 < 개수; 순번++) 인수들.add("a" + 순번);
                선언들.add("extern word " + Konekti + "(" + (개수 == 0 ? "void" : String.join(",", Collections.nCopies(개수, "word"))) + ");");
                몸체들.add(함수원형(Referenco) + " { return " + Konekti + "(" + String.join(",", 인수들) + "); }");
            } else 몸체들.add(함수본문(Referenco, datumo));
        }
        for (Map.Entry<함수참조, 멤버자료> 항목 : 필드들.entrySet()) {
            함수참조 Referenco = 항목.getKey(); byte[] konstanto = 항목.getValue().Atributo.get("ConstantValue");
            String Valoro = konstanto == null ? "0" : 상수표현(클래스들.get(Referenco.소유), new 자료읽개(konstanto).두바이트());
            필드선언들.add("static word " + simbolo("field", Referenco.부분들()) + " = " + Valoro + ";");
        }
        for (String Nomo : 클래스들.keySet()) {
            String 초기화 = simbolo("init", Nomo), Stato = simbolo("state", Nomo);
            선언들.add("static void " + 초기화 + "(void);"); 필드선언들.add("static unsigned " + Stato + ";");
            함수참조 Referenco = new 함수참조(Nomo, "<clinit>", "()V");
            몸체들.add("static void " + 초기화 + "(void) { if(" + Stato + ") return; " + Stato + " = 1; " + (함수들.containsKey(Referenco) ? simbolo("method", Referenco.부분들()) + "(); " : "") + Stato + " = 2; }");
        }
        몸체들.add(내보낼함수("java_entry", 진입점, true)); Set<String> 공개이름 = new HashSet<>();
        for (String 지정 : 내보내기목록) {
            int 자리 = 지정.indexOf('='); if (자리 < 1) throw new 번역오류("내보내기 지정 eraro");
            String Nomo = 지정.substring(0, 자리); 공개이름.add(Nomo); 몸체들.add(내보낼함수(Nomo, 지정.substring(자리 + 1), false));
        }
        List<String> 문자열선언들 = new ArrayList<>();
        for (Map.Entry<String, String> 항목 : 문자열들.entrySet()) {
            String Teksto = 항목.getKey(); StringBuilder tabelo = new StringBuilder("static const word " + 항목.getValue() + "[] = {" + Teksto.length());
            for (int 순번 = 0; 순번 < Teksto.length(); 순번++) tabelo.append(", ").append((int)Teksto.charAt(순번));
            문자열선언들.add(tabelo.append("};").toString());
        }
        String 지원 = Files.readString(자원경로.resolve("실행지원.c.txt"), StandardCharsets.UTF_8).replace("262144", Integer.toString(동적기억낱말수));
        return 기계원문한국어화(지원 + String.join("\n", 문자열선언들) + "\n" + String.join("\n", 선언들) + "\n" + String.join("\n", 필드선언들) + "\n" + String.join("\n", 몸체들) + "\n", 공개이름, 범용표기);
    }
    String 기계원문한국어화(String FONTO, Set<String> 공개이름, boolean 범용표기) throws IOException {
        Map<String, String> 이름표 = new HashMap<>();
        for (String Linio : Files.readAllLines(자원경로.resolve("생성이름.tsv"), StandardCharsets.UTF_8)) {
            String[] 쌍 = Linio.split("\t"); 이름표.put(쌍[0], 쌍[1]);
        }
        Pattern 토막식 = Pattern.compile("//[^\\n]*|/\\*[\\s\\S]*?\\*/|\"(?:\\\\.|[^\"\\\\])*\"|'(?:\\\\.|[^'\\\\])*'|\\b[A-Za-z_]\\w*\\b");
        Matcher 찾개 = 토막식.matcher(FONTO); StringBuffer rezulto = new StringBuffer();
        while (찾개.find()) {
            String Nomo = 찾개.group(), Nova_nomo = Nomo;
            if (!Nomo.startsWith("//") && !Nomo.startsWith("/*") && !Nomo.startsWith("\"") && !Nomo.startsWith("'") && !공개이름.contains(Nomo)) {
                Nova_nomo = 이름표.getOrDefault(Nomo, Nomo);
                if (Nomo.matches("a[0-9]+")) Nova_nomo = "Argumentoj" + Nomo.substring(1);
                if (Nomo.matches("b[0-9]+")) Nova_nomo = "분기" + Nomo.substring(1);
                if (범용표기) {
                    StringBuilder simbolaro = new StringBuilder();
                    for (char signo : Nova_nomo.toCharArray()) simbolaro.append(signo < 128 ? Character.toString(signo) : String.format(Locale.ROOT, "\\u%04x", (int)signo));
                    Nova_nomo = simbolaro.toString();
                }
            }
            찾개.appendReplacement(rezulto, Matcher.quoteReplacement(Nova_nomo));
        }
        찾개.appendTail(rezulto); return rezulto.toString();
    }
    String 엑스함수본문(함수참조 funkcio, 멤버자료 datumo, Map<String,String> 기계표, String Celo) {
        String 표식 = simbolo("method", funkcio.부분들());
        List<String> Linio = new ArrayList<>();
        if ((datumo.접근 & 0x100) != 0) {
            String Konekti = 기계표.get(funkcio.Nomo + funkcio.서술);
            if (!funkcio.소유.equals(Celo.equals("kernel") ? "aparato" : "Uzanto") || Konekti == null) throw new 번역오류("허용되지 않은 native funkcio");
            return ".text\n" + 표식 + ":\njmp " + Konekti;
        }
        byte[] 본문 = datumo.Atributo.get("Code"); if (본문 == null) throw new 번역오류("funkcio 몸체가 없음");
        자료읽개 읽개 = new 자료읽개(본문); 읽개.두바이트(); int 지역수 = 읽개.두바이트();
        자료읽개 명령자료 = new 자료읽개(읽개.Lego(읽개.네바이트()));
        if (읽개.두바이트() != 0) throw new 번역오류("try/catch/finally 미지원");
        함수형식 형식 = new 함수형식(funkcio.서술); if (지역수 < 형식.Argumentoj.size()) throw new 번역오류("매개변수보다 적은 지역 Variabloj");
        Collections.addAll(Linio,".text",".globl " + 표식,".type " + 표식 + ", @function",표식 + ":","pushl %ebp","movl %esp, %ebp","subl $" + 지역수 * 4 + ", %esp");
        for (int 순번 = 0; 순번 < 형식.Argumentoj.size(); 순번++) Collections.addAll(Linio,"movl " + (8 + 4 * (형식.Argumentoj.size() - 순번 - 1)) + "(%ebp), %eax","movl %eax, -" + (4 * (순번 + 1)) + "(%ebp)");
        클래스자료 클래스 = 클래스들.get(funkcio.소유); Set<Integer> 경계들 = new HashSet<>(), 분기들 = new HashSet<>();
        String[] 비교들 = {"je","jne","jl","jge","jg","jle","je","jne"};
        while (명령자료.pozicio < 명령자료.datumo.length) {
            int pozicio = 명령자료.pozicio, Komando = 명령자료.한바이트(); String 자리 = 표식 + "_b" + pozicio;
            Linio.add(자리 + ":"); 경계들.add(pozicio);
            if (Komando == 0) Linio.add("nop");
            else if (Komando == 1) Linio.add("pushl $0");
            else if (Komando >= 2 && Komando <= 8) Linio.add("pushl $" + (Komando - 3));
            else if (Komando == 16 || Komando == 17) Linio.add("pushl $" + (Komando == 16 ? 명령자료.부호한바이트() : 명령자료.부호두바이트()));
            else if (Komando == 18 || Komando == 19) {
                int indekso = Komando == 18 ? 명령자료.한바이트() : 명령자료.두바이트();
                Linio.add("pushl $" + 엑스상수(클래스,indekso));
            } else if (Komando == 21 || Komando == 25 || (Komando >= 26 && Komando <= 29) || (Komando >= 42 && Komando <= 45) || Komando == 54 || Komando == 58 || (Komando >= 59 && Komando <= 62) || (Komando >= 75 && Komando <= 78)) {
                boolean 읽음 = Komando < 54; int indekso = Komando == 21 || Komando == 25 || Komando == 54 || Komando == 58 ? 명령자료.한바이트() : Komando - (Komando <= 29 ? 26 : Komando <= 45 ? 42 : Komando <= 62 ? 59 : 75);
                지역검사(indekso,지역수); Linio.add((읽음 ? "pushl " : "popl ") + "-" + (4 * (indekso + 1)) + "(%ebp)");
            } else if (Komando == 46) Collections.addAll(Linio,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
            else if (Komando == 79) Collections.addAll(Linio,"popl %edx","popl %ecx","popl %eax","call rt_array_check","movl %edx, 4(%eax,%ecx,4)");
            else if (Komando == 87 || Komando == 88) Linio.add("addl $" + (Komando == 87 ? 4 : 8) + ", %esp");
            else if (Komando >= 89 && Komando <= 95) {
                int[] 개수들 = {1,2,3,2,3,4,2}; int[][] 순서들 = {{0,0},{0,1,0},{0,2,1,0},{1,0,1,0},{1,0,2,1,0},{1,0,3,2,1,0},{0,1}}; String[] 저장기들 = {"%eax","%ecx","%edx","%ebx"};
                for (int 순번 = 0; 순번 < 개수들[Komando - 89]; 순번++) Linio.add("popl " + 저장기들[순번]);
                for (int 순번 : 순서들[Komando - 89]) Linio.add("pushl " + 저장기들[순번]);
            } else if (Komando == 96 || Komando == 100 || Komando == 104 || Komando == 126 || Komando == 128 || Komando == 130) {
                String 연산 = Komando == 96 ? "addl" : Komando == 100 ? "subl" : Komando == 104 ? "imull" : Komando == 126 ? "andl" : Komando == 128 ? "orl" : "xorl";
                Collections.addAll(Linio,"popl %ecx","popl %eax",연산 + " %ecx, %eax","pushl %eax");
            } else if (Komando == 108 || Komando == 112) Collections.addAll(Linio,"popl %ecx","popl %eax","testl %ecx, %ecx","jz rt_div_zero","cmpl $-1, %ecx","jne " + 자리 + "_divide","cmpl $0x80000000, %eax","jne " + 자리 + "_divide","xorl %edx, %edx","jmp " + 자리 + "_done",자리 + "_divide:","cltd","idivl %ecx",자리 + "_done:","pushl " + (Komando == 108 ? "%eax" : "%edx"));
            else if (Komando == 116) Linio.add("negl (%esp)");
            else if (Komando == 120 || Komando == 122 || Komando == 124) Collections.addAll(Linio,"popl %ecx","popl %eax",(Komando == 120 ? "sall" : Komando == 122 ? "sarl" : "shrl") + " %cl, %eax","pushl %eax");
            else if (Komando == 132) {
                int indekso = 명령자료.한바이트(), 증가 = 명령자료.부호한바이트(); 지역검사(indekso,지역수); Linio.add("addl $" + 증가 + ", -" + (4 * (indekso + 1)) + "(%ebp)");
            } else if (Komando >= 145 && Komando <= 147) Collections.addAll(Linio,"popl %eax",Komando == 145 ? "movsbl %al, %eax" : Komando == 146 ? "movzwl %ax, %eax" : "movswl %ax, %eax","pushl %eax");
            else if (Komando >= 153 && Komando <= 166) {
                if (Komando <= 158) Collections.addAll(Linio,"popl %eax","testl %eax, %eax");
                else Collections.addAll(Linio,"popl %ecx","popl %eax","cmpl %ecx, %eax");
                int 목적 = pozicio + 명령자료.부호두바이트(); 분기들.add(목적); Linio.add(비교들[Komando - (Komando <= 158 ? 153 : 159)] + " " + 표식 + "_b" + 목적);
            } else if (Komando == 167 || Komando == 200) {
                int 목적 = pozicio + (Komando == 167 ? 명령자료.부호두바이트() : 명령자료.네바이트()); 분기들.add(목적); Linio.add("jmp " + 표식 + "_b" + 목적);
            } else if (Komando == 170 || Komando == 171) {
                while (명령자료.pozicio % 4 != 0) 명령자료.한바이트();
                int defaŭlto = pozicio + 명령자료.네바이트(); 분기들.add(defaŭlto); Linio.add("popl %eax");
                int 개수, Malsupro = 0;
                if (Komando == 170) { Malsupro = 명령자료.네바이트(); int Supre = 명령자료.네바이트(); long longo = (long)Supre - Malsupro + 1; if (longo < 1 || longo > (명령자료.datumo.length - 명령자료.pozicio) / 4) throw new 번역오류("switch 범위 eraro"); 개수 = (int)longo; }
                else { 개수 = 명령자료.네바이트(); if (개수 < 0 || 개수 > (명령자료.datumo.length - 명령자료.pozicio) / 8) throw new 번역오류("switch Amplekso eraro"); }
                for (int 순번 = 0; 순번 < 개수; 순번++) {
                    int Valoro = Komando == 170 ? Malsupro + 순번 : 명령자료.네바이트(), 목적 = pozicio + 명령자료.네바이트(); 분기들.add(목적);
                    Collections.addAll(Linio,"cmpl $" + Valoro + ", %eax","je " + 표식 + "_b" + 목적);
                }
                Linio.add("jmp " + 표식 + "_b" + defaŭlto);
            } else if (Komando == 172 || Komando == 176 || Komando == 177) {
                if (Komando != 177) Linio.add("popl %eax"); Collections.addAll(Linio,"leave","ret");
            } else if (Komando == 178 || Komando == 179) {
                함수참조 Referenco = 클래스.Referenco(명령자료.두바이트()); if (!필드들.containsKey(Referenco)) throw new 번역오류("알 nombro 없는 Kampo");
                Collections.addAll(Linio,"call " + simbolo("init",Referenco.소유),(Komando == 178 ? "pushl " : "popl ") + simbolo("field",Referenco.부분들()));
            } else if (Komando == 184) {
                함수참조 Referenco = 클래스.Referenco(명령자료.두바이트()); if (!함수들.containsKey(Referenco)) throw new 번역오류("알 nombro 없는 funkcio");
                함수형식 호출형식 = new 함수형식(Referenco.서술); Collections.addAll(Linio,"call " + simbolo("init",Referenco.소유),"call " + simbolo("method",Referenco.부분들()));
                if (!호출형식.Argumentoj.isEmpty()) Linio.add("addl $" + 호출형식.Argumentoj.size() * 4 + ", %esp");
                if (!호출형식.반환.equals("V")) Linio.add("pushl %eax");
            } else if (Komando == 182) {
                함수참조 Referenco = 클래스.Referenco(명령자료.두바이트());
                if (Referenco.equals(new 함수참조("java/lang/String","length","()I"))) Collections.addAll(Linio,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
                else if (Referenco.equals(new 함수참조("java/lang/String","charAt","(I)C"))) Collections.addAll(Linio,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
                else throw new 번역오류("가상 funkcio 호출 미지원");
            } else if (Komando == 188) {
                if (명령자료.한바이트() != 10) throw new 번역오류("new int[]만 지원"); Collections.addAll(Linio,"popl %eax","call rt_new_array","pushl %eax");
            } else if (Komando == 190) Collections.addAll(Linio,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
            else if (Komando == 196) {
                int Sufikso = 명령자료.한바이트(), indekso = 명령자료.두바이트(); 지역검사(indekso,지역수);
                if (Sufikso == 21 || Sufikso == 25 || Sufikso == 54 || Sufikso == 58) Linio.add((Sufikso <= 25 ? "pushl " : "popl ") + "-" + 4 * (indekso + 1) + "(%ebp)");
                else if (Sufikso == 132) Linio.add("addl $" + 명령자료.부호두바이트() + ", -" + 4 * (indekso + 1) + "(%ebp)");
                else throw new 번역오류("wide Komando 미지원");
            } else if (Komando == 198 || Komando == 199) {
                int 목적 = pozicio + 명령자료.부호두바이트(); 분기들.add(목적); Collections.addAll(Linio,"popl %eax","testl %eax, %eax",(Komando == 198 ? "je " : "jne ") + 표식 + "_b" + 목적);
            } else throw new 번역오류("미지원 Komando: " + Komando);
        }
        if (!경계들.containsAll(분기들)) throw new 번역오류("Komando 경계가 아닌 곳으로 분기");
        Linio.add(".size " + 표식 + ", .-" + 표식); return String.join("\n",Linio);
    }
    String 엑스상수(클래스자료 datumo, int indekso) {
        if (datumo.상수종류[indekso] == 3) return datumo.상수값[indekso].toString();
        if (datumo.상수종류[indekso] == 8) return 문자열기호(datumo.문자((Integer)datumo.상수값[indekso]));
        throw new 번역오류("정수와 signoĉeno 상수만 지원");
    }
    String 엑스조립본(String 진입점, List<String> 내보냄, String Celo) throws IOException {
        Map<String,String> 기계표 = new HashMap<>();
        for (String Linio : Files.readAllLines(자원경로.resolve("엑스기계함수.tsv"))) { String[] 쌍 = Linio.split("\t"); if (쌍[0].equals(Celo)) 기계표.put(쌍[1] + 쌍[2],쌍[3]); }
        int 자리 = 진입점.lastIndexOf('.'); if (자리 < 0) throw new 번역오류("진입점 지정 eraro");
        String 소유 = 진입점.substring(0,자리).replace('.','/'), 함수이름 = 진입점.substring(자리 + 1); 함수참조 진입 = null;
        for (String 서술 : Arrays.asList("()I","()V")) { 함수참조 Referenco = new 함수참조(소유,함수이름,서술); if (함수들.containsKey(Referenco)) { if (진입 != null) throw new 번역오류("겹친 진입점"); 진입 = Referenco; } }
        if (진입 == null || (함수들.get(진입).접근 & 0x100) != 0) throw new 번역오류("진입 funkcio 형식 eraro");
        List<String> Linio = new ArrayList<>(); Linio.add(".code32");
        for (클래스자료 datumo : 클래스들.values()) {
            String Stato = simbolo("state",datumo.Nomo), 초기화 = simbolo("init",datumo.Nomo);
            Collections.addAll(Linio,".bss",".balign 4",Stato + ": .long 0",".text",초기화 + ":","cmpl $0, " + Stato,"jne " + 초기화 + "_done","movl $1, " + Stato);
            함수참조 초기화참조 = new 함수참조(datumo.Nomo,"<clinit>","()V"); if (함수들.containsKey(초기화참조)) Linio.add("call " + simbolo("method",초기화참조.부분들()));
            Collections.addAll(Linio,"movl $2, " + Stato,초기화 + "_done:","ret");
            for (멤버자료 Kampo : datumo.Kampo) {
                byte[] konstanto = Kampo.Atributo.get("ConstantValue"); String Valoro = konstanto == null ? "0" : 엑스상수(datumo,new 자료읽개(konstanto).두바이트());
                Collections.addAll(Linio,".data",".balign 4",simbolo("field",datumo.Nomo,Kampo.Nomo,Kampo.서술) + ": .long " + Valoro);
            }
            for (멤버자료 funkcio : datumo.funkcio) if (!funkcio.Nomo.equals("<init>")) Linio.add(엑스함수본문(new 함수참조(datumo.Nomo,funkcio.Nomo,funkcio.서술),funkcio,기계표,Celo));
        }
        Collections.addAll(Linio,".text",".globl java_entry","java_entry:","call " + simbolo("init",진입.소유),"call " + simbolo("method",진입.부분들()));
        if (진입.서술.equals("()V")) Linio.add("xorl %eax, %eax"); Linio.add("ret");
        for (String 지정 : 내보냄) {
            int 구분 = 지정.indexOf('='); if (구분 < 1) throw new 번역오류("내보내기 지정 eraro");
            String 외부 = 지정.substring(0,구분), funkcio = 지정.substring(구분 + 1); int 나눔 = funkcio.lastIndexOf('.');
            if (나눔 < 0 || !외부.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new 번역오류("내보내기 simbolo eraro");
            String 클래스 = funkcio.substring(0,나눔).replace('.','/'), Nomo = funkcio.substring(나눔 + 1); 함수참조 Elekto = null;
            for (함수참조 Referenco : 함수들.keySet()) if (Referenco.소유.equals(클래스) && Referenco.Nomo.equals(Nomo)) { if (Elekto != null) throw new 번역오류("겹친 내보내기 Celo"); Elekto = Referenco; }
            if (Elekto == null) throw new 번역오류("내보낼 함수가 없음");
            Collections.addAll(Linio,".text",".globl " + 외부,외부 + ":","call " + simbolo("init",Elekto.소유),"jmp " + simbolo("method",Elekto.부분들()));
        }
        Linio.add(".section .rodata");
        for (Map.Entry<String,String> 항목 : 문자열들.entrySet()) {
            Collections.addAll(Linio,".balign 4",항목.getValue() + ":",".long " + 항목.getKey().length());
            List<String> 단위들 = new ArrayList<>(); for (char Unuo : 항목.getKey().toCharArray()) 단위들.add(Integer.toString(Unuo)); if (!단위들.isEmpty()) Linio.add(".long " + String.join(",",단위들));
        }
        Linio.add(".section .note.GNU-stack,\"\",@progbits"); return String.join("\n",Linio) + "\n";
    }
    static void 도구실행(List<String> Komando) throws Exception {
        if (new ProcessBuilder(Komando).inheritIO().start().waitFor() != 0) throw new 번역오류("컴파일 eraro: " + Komando.get(0));
    }
    static String 자료문자열(String Teksto) { return "\"" + Teksto.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r").replace("\t","\\t") + "\""; }
    static void 엑스번역(List<Path> 입력들, String Celo, String 진입점, List<String> 내보냄, Path Eligo, Path 자원) throws Exception {
        Path 임시 = Files.createTempDirectory("jkoros-java-x86-"), Klasa_vojo = 임시.resolve("classes"); Files.createDirectory(Klasa_vojo);
        try {
            List<String> 자바명령 = new ArrayList<>(Arrays.asList("javac","-J-XX:-UsePerfData","--release","8","-encoding","UTF-8","-g:none","-proc:none","-implicit:none","-classpath",Klasa_vojo.toString(),"-sourcepath",Klasa_vojo.toString(),"-d",Klasa_vojo.toString()));
            List<Path> 바이트코드 = new ArrayList<>(); int 원문수 = 0;
            for (Path Enigo : 입력들) {
                if (Eligo.toAbsolutePath().normalize().equals(Enigo.toAbsolutePath().normalize())) throw new 번역오류("Eligo 파일과 입력이 같음");
                if (Enigo.toString().endsWith(".java")) { 자바명령.add(Enigo.toString()); 원문수++; }
                else if (Enigo.toString().endsWith(".class")) 바이트코드.add(Enigo);
                else throw new 번역오류(".java 또는 .class만 지원");
            }
            if (원문수 > 0) 도구실행(자바명령);
            try (java.util.stream.Stream<Path> 경로들 = Files.walk(Klasa_vojo)) { 경로들.filter(Vojo -> Vojo.toString().endsWith(".class")).sorted().forEach(바이트코드::add); }
            기계어미리번역 Konverti = new 기계어미리번역(바이트코드,Celo.equals("user") ? "user" : "kernel",262144,자원);
            String 조립 = Konverti.엑스조립본(진입점,내보냄,Celo); Files.writeString(임시.resolve("program.s"),조립,StandardCharsets.UTF_8);
            Path 도구위치 = 자원.getParent();
            도구실행(Arrays.asList("as","--32","-o",임시.resolve("program.o").toString(),임시.resolve("program.s").toString()));
            도구실행(Arrays.asList("as","--32","-o",임시.resolve("runtime.o").toString(),도구위치.resolve("실행지원.s").toString()));
            List<String> Konekti = new ArrayList<>(Arrays.asList("ld","-m","elf_i386"));
            if (Celo.equals("kernel")) Konekti.add("-r");
            else {
                도구실행(Arrays.asList("as","--32","-o",임시.resolve("start.o").toString(),도구위치.resolve(Celo.equals("user") ? "사용자시작.s" : "리눅스시작.s").toString()));
                Collections.addAll(Konekti,"-e","_start",임시.resolve("start.o").toString());
                if (Celo.equals("user")) Collections.addAll(Konekti,"-T",도구위치.resolve("사용자배치.ld").toString());
            }
            Collections.addAll(Konekti,"-o",임시.resolve("result").toString(),임시.resolve("program.o").toString(),임시.resolve("runtime.o").toString()); 도구실행(Konekti);
            Eligo = Eligo.toAbsolutePath(); Files.createDirectories(Eligo.getParent()); Path 게시 = Files.createTempFile(Eligo.getParent(),".elf-",".tmp");
            try { Files.copy(임시.resolve("result"),게시,StandardCopyOption.REPLACE_EXISTING); Files.move(게시,Eligo,StandardCopyOption.REPLACE_EXISTING); } finally { Files.deleteIfExists(게시); }
            Files.setPosixFilePermissions(Eligo,java.nio.file.attribute.PosixFilePermissions.fromString(Celo.equals("linux") ? "rwxr-xr-x" : "rw-r--r--"));
            Files.writeString(Paths.get(Eligo + ".s"),조립,StandardCharsets.UTF_8);
            List<String> 기호자료 = new ArrayList<>(), 원문자료 = new ArrayList<>();
            for (함수참조 Referenco : Konverti.함수들.keySet()) 기호자료.add(자료문자열(simbolo("method",Referenco.부분들())) + ":" + 자료문자열(Referenco.소유 + "." + Referenco.Nomo + Referenco.서술));
            for (Path Enigo : 입력들) {
                byte[] 해시 = MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Enigo)); StringBuilder Teksto = new StringBuilder(); for (byte Valoro : 해시) Teksto.append(String.format(Locale.ROOT,"%02x",Valoro & 255));
                원문자료.add(자료문자열(Enigo.toAbsolutePath().toString()) + ":" + 자료문자열(Teksto.toString()));
            }
            Files.writeString(Paths.get(Eligo + ".json"),"{\"target\":" + 자료문자열(Celo) + ",\"entry\":" + 자료문자열(진입점) + ",\"format\":\"ELF32 i386\",\"runtime_jvm\":false,\"symbols\":{" + String.join(",",기호자료) + "},\"sources\":{" + String.join(",",원문자료) + "}}\n",StandardCharsets.UTF_8);
        } finally {
            try (java.util.stream.Stream<Path> 경로들 = Files.walk(임시)) { for (Path Vojo : (Iterable<Path>)경로들.sorted(Comparator.reverseOrder())::iterator) Files.deleteIfExists(Vojo); }
        }
    }
    public static void main(String[] Argumentoj) {
        try {
            String 진입점 = null, Celo = "kernel", 엑스대상 = null; Path 출력경로 = null; int 낱말수 = 262144; boolean 범용표기 = false;
            List<String> 내보냄 = new ArrayList<>(); List<Path> 경로들 = new ArrayList<>();
            for (int 순번 = 0; 순번 < Argumentoj.length; 순번++) {
                String Valoro = Argumentoj[순번];
                switch (Valoro) {
                    case "--target": 엑스대상 = Argumentoj[++순번]; break;
                    case "--help": case "-h": System.out.println("사용법: --entry 클래스.funkcio -o Eligo [--target linux|kernel|user] [--profile kernel|user] [--export simbolo=클래스.funkcio] 클래스파일 또는 Java원문"); return;
                    case "--entry": 진입점 = Argumentoj[++순번]; break;
                    case "--profile": Celo = Argumentoj[++순번]; break;
                    case "--heap-words": 낱말수 = Integer.parseInt(Argumentoj[++순번]); break;
                    case "--export": 내보냄.add(Argumentoj[++순번]); break;
                    case "-o": 출력경로 = Paths.get(Argumentoj[++순번]); break;
                    case "--ucn": 범용표기 = true; break;
                    default: if (Valoro.startsWith("-")) throw new 번역오류("알 nombro 없는 옵션: " + Valoro); 경로들.add(Paths.get(Valoro));
                }
            }
            if (진입점 == null || 출력경로 == null || 경로들.isEmpty()) throw new 번역오류("--entry, -o, 클래스 파일이 필요합니다");
            Path 자원 = Paths.get(System.getProperty("jkoros.compiler.resources"));
            if (엑스대상 != null) {
                if (!Arrays.asList("linux","kernel","user").contains(엑스대상)) throw new 번역오류("알 nombro 없는 실행 Celo");
                엑스번역(경로들,엑스대상,진입점,내보냄,출력경로,자원); return;
            }
            String FONTO = new 기계어미리번역(경로들, Celo, 낱말수, 자원).생성(진입점, 내보냄, 범용표기);
            출력경로 = 출력경로.toAbsolutePath(); Files.createDirectories(출력경로.getParent());
            Path 임시 = Files.createTempFile(출력경로.getParent(), ".aot-", ".tmp");
            try { Files.writeString(임시, FONTO, StandardCharsets.UTF_8); Files.move(임시, 출력경로, StandardCopyOption.REPLACE_EXISTING); }
            finally { Files.deleteIfExists(임시); }
        } catch (Exception eraro) { System.err.println("컴파일 eraro: " + eraro.getMessage()); System.exit(1); }
    }
}
