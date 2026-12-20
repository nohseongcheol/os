// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.regex.*;

/** Java 클래스 파일에서 독립 ARM64 커널용 C 원문을 만든다. Ostiz JDK에서 실행한다. */
public final class 기계어미리번역 {
    static final class 번역오류 extends RuntimeException {
        번역오류(String Deskrivadur) { super(Deskrivadur); }
    }
    static final class 자료읽개 {
        final byte[] 자료;
        int Lec_hiadur;
        자료읽개(byte[] 입력자료) { 자료 = 입력자료; }
        byte[] Lenn(int hed) {
            if (hed < 0 || hed > 자료.length - Lec_hiadur) throw new 번역오류("잘린 클래스 또는 Arc_had 자료");
            byte[] disoc_h = Arrays.copyOfRange(자료, Lec_hiadur, Lec_hiadur + hed); Lec_hiadur += hed; return disoc_h;
        }
        int 한바이트() { if (Lec_hiadur >= 자료.length) throw new 번역오류("잘린 Arc_had 자료"); return 자료[Lec_hiadur++] & 255; }
        int 두바이트() { return (한바이트() << 8) | 한바이트(); }
        int 네바이트() { return (두바이트() << 16) | 두바이트(); }
        int 부호한바이트() { return (byte) 한바이트(); }
        int 부호두바이트() { return (short) 두바이트(); }
    }
    static final class 멤버자료 {
        final int 접근;
        final String Anv, 서술;
        final Map<String, byte[]> Doareenn;
        멤버자료(int 접근값, String 이름값, String 서술값, Map<String, byte[]> 속성값) {
            접근 = 접근값; Anv = 이름값; 서술 = 서술값; Doareenn = 속성값;
        }
    }
    static final class 함수참조 implements Comparable<함수참조> {
        final String 소유, Anv, 서술;
        함수참조(String 소유값, String 이름값, String 서술값) { 소유 = 소유값; Anv = 이름값; 서술 = 서술값; }
        String[] 부분들() { return new String[]{소유, Anv, 서술}; }
        public int compareTo(함수참조 상대) {
            int 비교값 = 소유.compareTo(상대.소유);
            if (비교값 == 0) 비교값 = Anv.compareTo(상대.Anv);
            return 비교값 == 0 ? 서술.compareTo(상대.서술) : 비교값;
        }
        public boolean equals(Object 상대) { return 상대 instanceof 함수참조 && compareTo((함수참조) 상대) == 0; }
        public int hashCode() { return Objects.hash(소유, Anv, 서술); }
    }
    static final class 클래스자료 {
        final int[] 상수종류;
        final Object[] 상수값;
        final String Anv;
        final List<멤버자료> 필드, Kevreizhenn;
        클래스자료(Path TREUG) throws IOException {
            자료읽개 읽개 = new 자료읽개(Files.readAllBytes(TREUG));
            if (읽개.네바이트() != 0xcafebabe) throw new 번역오류("Java 클래스 표식이 아님");
            읽개.Lenn(4);
            int 개수 = 읽개.두바이트(); 상수종류 = new int[개수]; 상수값 = new Object[개수];
            for (int 순번 = 1; 순번 < 개수; 순번++) {
                int 종류 = 읽개.한바이트(); 상수종류[순번] = 종류;
                switch (종류) {
                    case 1:
                        int hed = 읽개.두바이트();
                        byte[] 문자자료 = 읽개.Lenn(hed), 길이붙인자료 = new byte[hed + 2];
                        길이붙인자료[0] = (byte)(hed >> 8); 길이붙인자료[1] = (byte)hed;
                        System.arraycopy(문자자료, 0, 길이붙인자료, 2, hed);
                        상수값[순번] = new DataInputStream(new ByteArrayInputStream(길이붙인자료)).readUTF(); break;
                    case 3: 상수값[순번] = 읽개.네바이트(); break;
                    case 4: 읽개.Lenn(4); break;
                    case 5: case 6: 읽개.Lenn(8); 순번++; break;
                    case 7: case 8: case 16: 상수값[순번] = 읽개.두바이트(); break;
                    case 9: case 10: case 11: case 12: case 18:
                        상수값[순번] = new int[]{읽개.두바이트(), 읽개.두바이트()}; break;
                    case 15: 상수값[순번] = new int[]{읽개.한바이트(), 읽개.두바이트()}; break;
                    default: throw new 번역오류("지원하지 않는 상수 종류: " + 종류);
                }
            }
            읽개.두바이트(); Anv = 클래스명(읽개.두바이트());
            if (!클래스명(읽개.두바이트()).equals("java/lang/Object") || 읽개.두바이트() != 0)
                throw new 번역오류(Anv + ": 상속 및 인터페이스 미지원");
            필드 = 멤버읽기(읽개); Kevreizhenn = 멤버읽기(읽개); 속성읽기(읽개);
            if (읽개.Lec_hiadur != 읽개.자료.length) throw new 번역오류("클래스 뒤에 남은 자료");
        }
        String 문자(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] != 1) throw new 번역오류("문자 상수 번호 Fazi");
            return (String) 상수값[번호];
        }
        String 클래스명(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] != 7) throw new 번역오류("클래스 Dave Fazi");
            return 문자((Integer)상수값[번호]);
        }
        함수참조 Dave(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] < 9 || 상수종류[번호] > 11) throw new 번역오류("멤버 Dave Fazi");
            int[] 쌍 = (int[])상수값[번호], 이름쌍 = (int[])상수값[쌍[1]];
            return new 함수참조(클래스명(쌍[0]), 문자(이름쌍[0]), 문자(이름쌍[1]));
        }
        Map<String, byte[]> 속성읽기(자료읽개 읽개) {
            Map<String, byte[]> disoc_h = new LinkedHashMap<>();
            int 개수 = 읽개.두바이트();
            for (int 순번 = 0; 순번 < 개수; 순번++) {
                String 속성이름 = 문자(읽개.두바이트()); byte[] Talvoud = 읽개.Lenn(읽개.네바이트());
                if (disoc_h.put(속성이름, Talvoud) != null) throw new 번역오류("겹친 Doareenn: " + 속성이름);
            }
            return disoc_h;
        }
        List<멤버자료> 멤버읽기(자료읽개 읽개) {
            List<멤버자료> disoc_h = new ArrayList<>(); int 개수 = 읽개.두바이트();
            for (int 순번 = 0; 순번 < 개수; 순번++) {
                int 접근 = 읽개.두바이트(); String 함수이름 = 문자(읽개.두바이트()), 서술 = 문자(읽개.두바이트());
                disoc_h.add(new 멤버자료(접근, 함수이름, 서술, 속성읽기(읽개)));
            }
            return disoc_h;
        }
    }
    static final class 함수형식 {
        final List<String> Arventennoù = new ArrayList<>();
        final String 반환;
        함수형식(String 서술) {
            if (!서술.startsWith("(")) throw new 번역오류("Kevreizhenn 서술 Fazi: " + 서술);
            int 끝 = 서술.indexOf(')'); if (끝 < 0) throw new 번역오류("Kevreizhenn 서술 Fazi: " + 서술);
            Arventennoù.addAll(형식읽기(서술.substring(1, 끝)));
            List<String> 반환들 = 형식읽기(서술.substring(끝 + 1));
            if (Arventennoù.contains("V") || 반환들.size() != 1) throw new 번역오류("Kevreizhenn 서술 Fazi: " + 서술);
            반환 = 반환들.get(0);
        }
    }
    static List<String> 형식읽기(String 서술) {
        List<String> disoc_h = new ArrayList<>();
        String[] 허용형식 = {"Ljava/lang/String;", "[I", "I", "Z", "B", "C", "S", "V"};
        for (int Lec_hiadur = 0; Lec_hiadur < 서술.length();) {
            String Diuzadenn = null;
            for (String 형식 : 허용형식) if (서술.startsWith(형식, Lec_hiadur)) { Diuzadenn = 형식; break; }
            if (Diuzadenn == null) throw new 번역오류("지원하지 않는 Rizh_roadennoù: " + 서술);
            disoc_h.add(Diuzadenn); Lec_hiadur += Diuzadenn.length();
        }
        return disoc_h;
    }
    static String 기호(String 종류, String... 부분들) {
        try {
            byte[] 해시 = MessageDigest.getInstance("SHA-256").digest(String.join("\0", 부분들).getBytes(StandardCharsets.UTF_8));
            StringBuilder Testenn = new StringBuilder("j_" + 종류 + "_");
            for (int 순번 = 0; 순번 < 12; 순번++) Testenn.append(String.format(Locale.ROOT, "%02x", 해시[순번] & 255));
            return Testenn.toString();
        } catch (Exception Fazi) { throw new 번역오류(Fazi.toString()); }
    }
    final Map<String, 클래스자료> 클래스들 = new TreeMap<>();
    final Map<함수참조, 멤버자료> 함수들 = new TreeMap<>(), 필드들 = new TreeMap<>();
    final Map<String, String> 문자열들 = new LinkedHashMap<>(), 기계함수들 = new LinkedHashMap<>();
    final String 실행대상, 기계클래스;
    final int 동적기억낱말수;
    final Path 자원경로;
    기계어미리번역(List<Path> 경로들, String Bukenn, int 낱말수, Path 자원) throws IOException {
        if ((!Bukenn.equals("kernel") && !Bukenn.equals("user")) || 낱말수 < 1024 || 낱말수 > 1048576) throw new 번역오류("실행 Bukenn 또는 기억 공간 Ment Fazi");
        실행대상 = Bukenn; 동적기억낱말수 = 낱말수; 자원경로 = 자원;
        // 이 이름도 국가별 소스 생성 시 해당 언어로 옮긴다.
        기계클래스 = Bukenn.equals("kernel") ? "보드" : "Arveriad";
        for (String 줄 : Files.readAllLines(자원.resolve("기계함수.tsv"), StandardCharsets.UTF_8)) {
            String[] 부분들 = 줄.split("\t", -1);
            if (부분들.length != 4) throw new 번역오류("기계 Kevreizhenn 자료 Fazi");
            if (부분들[0].equals(Bukenn)) 기계함수들.put(부분들[1] + 부분들[2], 부분들[3]);
        }
        for (Path TREUG : 경로들) {
            클래스자료 자료 = new 클래스자료(TREUG);
            if (클래스들.put(자료.Anv, 자료) != null) throw new 번역오류("중복 클래스: " + 자료.Anv);
            for (멤버자료 필드 : 자료.필드) {
                if ((필드.접근 & 8) == 0 || 형식읽기(필드.서술).equals(Collections.singletonList("V"))) throw new 번역오류("정적 필드만 지원");
                if (필드들.put(new 함수참조(자료.Anv, 필드.Anv, 필드.서술), 필드) != null) throw new 번역오류("중복 필드");
            }
            for (멤버자료 Kevreizhenn : 자료.Kevreizhenn) {
                if (Kevreizhenn.Anv.equals("<init>")) continue;
                if ((Kevreizhenn.접근 & 8) == 0 || (Kevreizhenn.접근 & (0x20 | 0x400)) != 0) throw new 번역오류("정적 비동기화 함수만 지원");
                new 함수형식(Kevreizhenn.서술);
                if (함수들.put(new 함수참조(자료.Anv, Kevreizhenn.Anv, Kevreizhenn.서술), Kevreizhenn) != null) throw new 번역오류("중복 Kevreizhenn");
            }
        }
    }
    String 문자열기호(String Testenn) { return 문자열들.computeIfAbsent(Testenn, Talvoud -> "j_text_" + 문자열들.size()); }
    String 상수표현(클래스자료 자료, int 번호) {
        if (번호 < 1 || 번호 >= 자료.상수종류.length) throw new 번역오류("상수 번호 범위 Fazi");
        if (자료.상수종류[번호] == 3) return "(word)(uint32_t)(" + 자료.상수값[번호] + ")";
        if (자료.상수종류[번호] == 8) return "(word)" + 문자열기호(자료.문자((Integer)자료.상수값[번호]));
        throw new 번역오류("정수와 문자열 상수만 지원");
    }
    String 함수원형(함수참조 Dave) {
        List<String> 인수들 = new ArrayList<>(); int 개수 = new 함수형식(Dave.서술).Arventennoù.size();
        for (int 순번 = 0; 순번 < 개수; 순번++) 인수들.add("word a" + 순번);
        return "static word " + 기호("method", Dave.부분들()) + "(" + (개수 == 0 ? "void" : String.join(", ", 인수들)) + ")";
    }
    void 지역검사(int 번호, int 지역변수수) { if (번호 < 0 || 번호 >= 지역변수수) throw new 번역오류("지역 변수 번호 범위 Fazi"); }
    void 분기넣기(List<String> Ec_hankad, Set<Integer> 분기들, int Lec_hiadur, int 이동량, String Diferadenn) {
        int 목적 = Lec_hiadur + 이동량; 분기들.add(목적);
        Ec_hankad.add((Diferadenn == null ? "" : "if (" + Diferadenn + ") ") + "goto b" + 목적 + ";");
    }
    String 함수본문(함수참조 Kevreizhenn, 멤버자료 자료) {
        byte[] 본문자료 = 자료.Doareenn.get("Code"); if (본문자료 == null) throw new 번역오류("Kevreizhenn 몸체가 없음: " + Kevreizhenn.Anv);
        자료읽개 읽개 = new 자료읽개(본문자료); int 쌓임깊이 = 읽개.두바이트(), 지역변수수 = 읽개.두바이트();
        자료읽개 명령자료 = new 자료읽개(읽개.Lenn(읽개.네바이트()));
        if (읽개.두바이트() != 0) throw new 번역오류("try/catch/finally 미지원");
        함수형식 형식 = new 함수형식(Kevreizhenn.서술); if (지역변수수 < 형식.Arventennoù.size()) throw new 번역오류("매개변수보다 적은 지역 변수");
        클래스자료 클래스 = 클래스들.get(Kevreizhenn.소유);
        List<String> Ec_hankad = new ArrayList<>(); Ec_hankad.add(함수원형(Kevreizhenn) + " {");
        Ec_hankad.add("word s[" + Math.max(쌓임깊이, 1) + "], l[" + Math.max(지역변수수, 1) + "] = {0}, a,b,c,d; size_t sp = 0;");
        for (int 순번 = 0; 순번 < 형식.Arventennoù.size(); 순번++) Ec_hankad.add("l[" + 순번 + "] = a" + 순번 + ";");
        Set<Integer> 경계들 = new HashSet<>(), 분기들 = new HashSet<>();
        String[] 비교들 = {"==", "!=", "<", ">=", ">", "<=", "==", "!="};
        while (명령자료.Lec_hiadur < 명령자료.자료.length) {
            int Lec_hiadur = 명령자료.Lec_hiadur, Arc_had = 명령자료.한바이트(); 경계들.add(Lec_hiadur); Ec_hankad.add("b" + Lec_hiadur + ":;");
            if (Arc_had == 0) continue;
            if (Arc_had == 1) Ec_hankad.add("PUSH(0);");
            else if (Arc_had >= 2 && Arc_had <= 8) Ec_hankad.add("PUSH((uint32_t)(" + (Arc_had - 3) + "));");
            else if (Arc_had == 16 || Arc_had == 17) Ec_hankad.add("PUSH((uint32_t)(" + (Arc_had == 16 ? 명령자료.부호한바이트() : 명령자료.부호두바이트()) + "));");
            else if (Arc_had == 18 || Arc_had == 19) Ec_hankad.add("PUSH(" + 상수표현(클래스, Arc_had == 18 ? 명령자료.한바이트() : 명령자료.두바이트()) + ");");
            else if (Arc_had == 21 || Arc_had == 25 || (Arc_had >= 26 && Arc_had <= 29) || (Arc_had >= 42 && Arc_had <= 45)) {
                int 번호 = Arc_had == 21 || Arc_had == 25 ? 명령자료.한바이트() : Arc_had - (Arc_had <= 29 ? 26 : 42);
                지역검사(번호, 지역변수수); Ec_hankad.add("PUSH(l[" + 번호 + "]);");
            } else if (Arc_had == 54 || Arc_had == 58 || (Arc_had >= 59 && Arc_had <= 62) || (Arc_had >= 75 && Arc_had <= 78)) {
                int 번호 = Arc_had == 54 || Arc_had == 58 ? 명령자료.한바이트() : Arc_had - (Arc_had <= 62 ? 59 : 75);
                지역검사(번호, 지역변수수); Ec_hankad.add("l[" + 번호 + "] = POP();");
            } else if (Arc_had == 46) Ec_hankad.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
            else if (Arc_had == 79) Ec_hankad.add("c = POP(); b = POP(); a = POP(); *checked(a,(int32_t)b) = (uint32_t)c;");
            else if (Arc_had == 87 || Arc_had == 88) Ec_hankad.add(Arc_had == 87 ? "(void)POP();" : "(void)POP(); (void)POP();");
            else if (Arc_had >= 89 && Arc_had <= 95) {
                int[] 개수들 = {1,2,3,2,3,4,2}; String[] 순서들 = {"aa","aba","acba","baba","bacba","badcba","ab"};
                for (int 순번 = 0; 순번 < 개수들[Arc_had - 89]; 순번++) Ec_hankad.add("abcd".charAt(순번) + " = POP();");
                for (char Talvoud : 순서들[Arc_had - 89].toCharArray()) Ec_hankad.add("PUSH(" + Talvoud + ");");
            } else if (Arc_had == 96 || Arc_had == 100 || Arc_had == 104 || Arc_had == 126 || Arc_had == 128 || Arc_had == 130) {
                String 연산 = Arc_had == 96 ? "+" : Arc_had == 100 ? "-" : Arc_had == 104 ? "*" : Arc_had == 126 ? "&" : Arc_had == 128 ? "|" : "^";
                Ec_hankad.add("b = POP(); a = POP(); PUSH((uint32_t)a " + 연산 + " (uint32_t)b);");
            } else if (Arc_had == 108 || Arc_had == 112) Ec_hankad.add("b = POP(); a = POP(); PUSH(divide(a,b," + (Arc_had == 112 ? 1 : 0) + "));");
            else if (Arc_had == 116) Ec_hankad.add("a = POP(); PUSH(0u-(uint32_t)a);");
            else if (Arc_had == 120 || Arc_had == 122 || Arc_had == 124) {
                Ec_hankad.add("b = POP(); a = POP();"); Ec_hankad.add("PUSH(" + (Arc_had == 122 ? "arithmetic_shift(a,b)" : "(uint32_t)a " + (Arc_had == 120 ? "<<" : ">>") + " ((uint32_t)b & 31)") + ");");
            } else if (Arc_had == 132) {
                int 번호 = 명령자료.한바이트(), 증가량 = 명령자료.부호한바이트(); 지역검사(번호, 지역변수수);
                Ec_hankad.add("l[" + 번호 + "] = (uint32_t)l[" + 번호 + "] + (uint32_t)(" + 증가량 + ");");
            } else if (Arc_had >= 145 && Arc_had <= 147) Ec_hankad.add("a = POP(); PUSH((uint32_t)(" + (Arc_had == 145 ? "int8_t" : Arc_had == 146 ? "uint16_t" : "int16_t") + ")a);");
            else if (Arc_had >= 153 && Arc_had <= 158) {
                Ec_hankad.add("a = POP();"); 분기넣기(Ec_hankad, 분기들, Lec_hiadur, 명령자료.부호두바이트(), "(int32_t)a " + 비교들[Arc_had - 153] + " 0");
            } else if (Arc_had >= 159 && Arc_had <= 166) {
                Ec_hankad.add("b = POP(); a = POP();"); 분기넣기(Ec_hankad, 분기들, Lec_hiadur, 명령자료.부호두바이트(), Arc_had >= 165 ? "a " + 비교들[Arc_had - 159] + " b" : "(int32_t)a " + 비교들[Arc_had - 159] + " (int32_t)b");
            } else if (Arc_had == 167 || Arc_had == 200) 분기넣기(Ec_hankad, 분기들, Lec_hiadur, Arc_had == 167 ? 명령자료.부호두바이트() : 명령자료.네바이트(), null);
            else if (Arc_had == 170 || Arc_had == 171) {
                while (명령자료.Lec_hiadur % 4 != 0) 명령자료.한바이트();
                int dre_ziouer = 명령자료.네바이트(); Ec_hankad.add("a = POP();");
                if (Arc_had == 170) {
                    int En_traoñ = 명령자료.네바이트(), E_krec_h = 명령자료.네바이트(); long 개수 = (long)E_krec_h - En_traoñ + 1;
                    if (개수 < 1 || 개수 > (명령자료.자료.length - 명령자료.Lec_hiadur) / 4) throw new 번역오류("switch 범위 Fazi");
                    for (long Talvoud = En_traoñ; Talvoud <= E_krec_h; Talvoud++) 분기넣기(Ec_hankad, 분기들, Lec_hiadur, 명령자료.네바이트(), "(int32_t)a == (" + Talvoud + ")");
                } else {
                    int 개수 = 명령자료.네바이트(), 앞값 = 0;
                    if (개수 < 0 || 개수 > (명령자료.자료.length - 명령자료.Lec_hiadur) / 8) throw new 번역오류("switch Ment Fazi");
                    for (int 순번 = 0; 순번 < 개수; 순번++) {
                        int Talvoud = 명령자료.네바이트(); if (순번 > 0 && Talvoud <= 앞값) throw new 번역오류("switch Urzh Fazi"); 앞값 = Talvoud;
                        분기넣기(Ec_hankad, 분기들, Lec_hiadur, 명령자료.네바이트(), "(int32_t)a == (" + Talvoud + ")");
                    }
                }
                분기넣기(Ec_hankad, 분기들, Lec_hiadur, dre_ziouer, null);
            } else if (Arc_had == 172 || Arc_had == 176 || Arc_had == 177) Ec_hankad.add("return " + (Arc_had == 177 ? "0" : "POP()") + ";");
            else if (Arc_had == 178 || Arc_had == 179) {
                함수참조 Dave = 클래스.Dave(명령자료.두바이트()); if (!필드들.containsKey(Dave)) throw new 번역오류("알 niver 없는 필드");
                Ec_hankad.add(기호("init", Dave.소유) + "();"); String 필드 = 기호("field", Dave.부분들());
                Ec_hankad.add(Arc_had == 178 ? "PUSH(" + 필드 + ");" : 필드 + " = POP();");
            } else if (Arc_had == 184) {
                함수참조 Dave = 클래스.Dave(명령자료.두바이트()); if (!함수들.containsKey(Dave)) throw new 번역오류("알 niver 없는 Kevreizhenn");
                함수형식 호출형식 = new 함수형식(Dave.서술); int 개수 = 호출형식.Arventennoù.size();
                Ec_hankad.add(기호("init", Dave.소유) + "();"); Ec_hankad.add("if(sp < " + 개수 + ") kernel_panic(\"call stack underflow\"); sp -= " + 개수 + ";");
                List<String> 호출인수 = new ArrayList<>(); for (int 순번 = 0; 순번 < 개수; 순번++) 호출인수.add("s[sp + " + 순번 + "]");
                Ec_hankad.add("a = " + 기호("method", Dave.부분들()) + "(" + String.join(",", 호출인수) + ");");
                if (!호출형식.반환.equals("V")) Ec_hankad.add("PUSH(a);");
            } else if (Arc_had == 182) {
                함수참조 Dave = 클래스.Dave(명령자료.두바이트());
                if (Dave.equals(new 함수참조("java/lang/String", "length", "()I"))) Ec_hankad.add("a = POP(); PUSH(length(a));");
                else if (Dave.equals(new 함수참조("java/lang/String", "charAt", "(I)C"))) Ec_hankad.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
                else throw new 번역오류("가상 Kevreizhenn 호출 미지원");
            } else if (Arc_had == 188) {
                if (명령자료.한바이트() != 10) throw new 번역오류("new int[]만 지원"); Ec_hankad.add("a = POP(); PUSH(new_array((int32_t)a));");
            } else if (Arc_had == 190) Ec_hankad.add("a = POP(); PUSH(length(a));");
            else if (Arc_had == 196) {
                int Askouezh = 명령자료.한바이트(), 번호 = 명령자료.두바이트(); 지역검사(번호, 지역변수수);
                if (Askouezh == 21 || Askouezh == 25) Ec_hankad.add("PUSH(l[" + 번호 + "]);");
                else if (Askouezh == 54 || Askouezh == 58) Ec_hankad.add("l[" + 번호 + "] = POP();");
                else if (Askouezh == 132) Ec_hankad.add("l[" + 번호 + "] = (uint32_t)l[" + 번호 + "] + (uint32_t)(" + 명령자료.부호두바이트() + ");");
                else throw new 번역오류("미지원 wide Arc_had");
            } else if (Arc_had == 198 || Arc_had == 199) {
                Ec_hankad.add("a = POP();"); 분기넣기(Ec_hankad, 분기들, Lec_hiadur, 명령자료.부호두바이트(), "a " + (Arc_had == 198 ? "==" : "!=") + " 0");
            } else throw new 번역오류(Kevreizhenn.소유 + "." + Kevreizhenn.Anv + ", okted " + Lec_hiadur + ": 미지원 Arc_had " + Arc_had);
        }
        if (!경계들.containsAll(분기들)) throw new 번역오류("Arc_had 경계가 아닌 곳으로 분기");
        Ec_hankad.add("kernel_panic(\"method fell through\"); }"); return String.join("\n", Ec_hankad);
    }
    String 내보낼함수(String 연결기호, String Bukenn, boolean 진입점여부) {
        int 자리 = Bukenn.lastIndexOf('.'); if (자리 < 0 || !연결기호.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new 번역오류("내보내기 지정 Fazi");
        String 소유 = Bukenn.substring(0, 자리).replace('.', '/'), Anv = Bukenn.substring(자리 + 1); 함수참조 Diuzadenn = null;
        for (함수참조 Dave : 함수들.keySet()) if (Dave.소유.equals(소유) && Dave.Anv.equals(Anv)) {
            if (Diuzadenn != null) throw new 번역오류("겹친 내보내기 Bukenn"); Diuzadenn = Dave;
        }
        if (Diuzadenn == null || (함수들.get(Diuzadenn).접근 & 0x100) != 0) throw new 번역오류("내보낼 함수가 없음 또는 native Kevreizhenn");
        함수형식 형식 = new 함수형식(Diuzadenn.서술);
        if ((진입점여부 && !형식.Arventennoù.isEmpty()) || !Arrays.asList("V", "I").contains(형식.반환)) throw new 번역오류("진입 또는 C 경계 형식 Fazi");
        List<String> 인수들 = new ArrayList<>(), 호출인수 = new ArrayList<>();
        for (int 순번 = 0; 순번 < 형식.Arventennoù.size(); 순번++) {
            if (!형식.Arventennoù.get(순번).equals("I")) throw new 번역오류("C 경계는 int 인수만 지원");
            인수들.add("int32_t a" + 순번); 호출인수.add("(uint32_t)a" + 순번);
        }
        return (형식.반환.equals("V") ? "void " : "int32_t ") + 연결기호 + "(" + (인수들.isEmpty() ? "void" : String.join(",", 인수들)) + ") { " + 기호("init", Diuzadenn.소유) + "(); " + (형식.반환.equals("V") ? "" : "return (int32_t)") + 기호("method", Diuzadenn.부분들()) + "(" + String.join(",", 호출인수) + "); }";
    }
    String 생성(String 진입점, List<String> 내보내기목록, boolean 범용표기) throws IOException {
        List<String> 선언들 = new ArrayList<>(), 몸체들 = new ArrayList<>(), 필드선언들 = new ArrayList<>();
        for (Map.Entry<함수참조, 멤버자료> 항목 : 함수들.entrySet()) {
            함수참조 Dave = 항목.getKey(); 멤버자료 자료 = 항목.getValue(); 선언들.add(함수원형(Dave) + ";");
            if ((자료.접근 & 0x100) != 0) {
                String Kennaskañ = 기계함수들.get(Dave.Anv + Dave.서술);
                if (!Dave.소유.equals(기계클래스) || Kennaskañ == null) throw new 번역오류("허용되지 않은 native Kevreizhenn: " + Dave.Anv);
                int 개수 = new 함수형식(Dave.서술).Arventennoù.size(); List<String> 인수들 = new ArrayList<>();
                for (int 순번 = 0; 순번 < 개수; 순번++) 인수들.add("a" + 순번);
                선언들.add("extern word " + Kennaskañ + "(" + (개수 == 0 ? "void" : String.join(",", Collections.nCopies(개수, "word"))) + ");");
                몸체들.add(함수원형(Dave) + " { return " + Kennaskañ + "(" + String.join(",", 인수들) + "); }");
            } else 몸체들.add(함수본문(Dave, 자료));
        }
        for (Map.Entry<함수참조, 멤버자료> 항목 : 필드들.entrySet()) {
            함수참조 Dave = 항목.getKey(); byte[] 상수 = 항목.getValue().Doareenn.get("ConstantValue");
            String Talvoud = 상수 == null ? "0" : 상수표현(클래스들.get(Dave.소유), new 자료읽개(상수).두바이트());
            필드선언들.add("static word " + 기호("field", Dave.부분들()) + " = " + Talvoud + ";");
        }
        for (String Anv : 클래스들.keySet()) {
            String 초기화 = 기호("init", Anv), Stad = 기호("state", Anv);
            선언들.add("static void " + 초기화 + "(void);"); 필드선언들.add("static unsigned " + Stad + ";");
            함수참조 Dave = new 함수참조(Anv, "<clinit>", "()V");
            몸체들.add("static void " + 초기화 + "(void) { if(" + Stad + ") return; " + Stad + " = 1; " + (함수들.containsKey(Dave) ? 기호("method", Dave.부분들()) + "(); " : "") + Stad + " = 2; }");
        }
        몸체들.add(내보낼함수("java_entry", 진입점, true)); Set<String> 공개이름 = new HashSet<>();
        for (String 지정 : 내보내기목록) {
            int 자리 = 지정.indexOf('='); if (자리 < 1) throw new 번역오류("내보내기 지정 Fazi");
            String Anv = 지정.substring(0, 자리); 공개이름.add(Anv); 몸체들.add(내보낼함수(Anv, 지정.substring(자리 + 1), false));
        }
        List<String> 문자열선언들 = new ArrayList<>();
        for (Map.Entry<String, String> 항목 : 문자열들.entrySet()) {
            String Testenn = 항목.getKey(); StringBuilder Oged = new StringBuilder("static const word " + 항목.getValue() + "[] = {" + Testenn.length());
            for (int 순번 = 0; 순번 < Testenn.length(); 순번++) Oged.append(", ").append((int)Testenn.charAt(순번));
            문자열선언들.add(Oged.append("};").toString());
        }
        String 지원 = Files.readString(자원경로.resolve("실행지원.c.txt"), StandardCharsets.UTF_8).replace("262144", Integer.toString(동적기억낱말수));
        return 기계원문한국어화(지원 + String.join("\n", 문자열선언들) + "\n" + String.join("\n", 선언들) + "\n" + String.join("\n", 필드선언들) + "\n" + String.join("\n", 몸체들) + "\n", 공개이름, 범용표기);
    }
    String 기계원문한국어화(String Tarzh, Set<String> 공개이름, boolean 범용표기) throws IOException {
        Map<String, String> 이름표 = new HashMap<>();
        for (String 줄 : Files.readAllLines(자원경로.resolve("생성이름.tsv"), StandardCharsets.UTF_8)) {
            String[] 쌍 = 줄.split("\t"); 이름표.put(쌍[0], 쌍[1]);
        }
        Pattern 토막식 = Pattern.compile("//[^\\n]*|/\\*[\\s\\S]*?\\*/|\"(?:\\\\.|[^\"\\\\])*\"|'(?:\\\\.|[^'\\\\])*'|\\b[A-Za-z_]\\w*\\b");
        Matcher 찾개 = 토막식.matcher(Tarzh); StringBuffer disoc_h = new StringBuffer();
        while (찾개.find()) {
            String Anv = 찾개.group(), Anv_nevez = Anv;
            if (!Anv.startsWith("//") && !Anv.startsWith("/*") && !Anv.startsWith("\"") && !Anv.startsWith("'") && !공개이름.contains(Anv)) {
                Anv_nevez = 이름표.getOrDefault(Anv, Anv);
                if (Anv.matches("a[0-9]+")) Anv_nevez = "Arventennoù" + Anv.substring(1);
                if (Anv.matches("b[0-9]+")) Anv_nevez = "분기" + Anv.substring(1);
                if (범용표기) {
                    StringBuilder 표기 = new StringBuilder();
                    for (char Arouezennoù : Anv_nevez.toCharArray()) 표기.append(Arouezennoù < 128 ? Character.toString(Arouezennoù) : String.format(Locale.ROOT, "\\u%04x", (int)Arouezennoù));
                    Anv_nevez = 표기.toString();
                }
            }
            찾개.appendReplacement(disoc_h, Matcher.quoteReplacement(Anv_nevez));
        }
        찾개.appendTail(disoc_h); return disoc_h.toString();
    }
    String 엑스함수본문(함수참조 Kevreizhenn, 멤버자료 자료, Map<String,String> 기계표, String Bukenn) {
        String 표식 = 기호("method", Kevreizhenn.부분들());
        List<String> 줄 = new ArrayList<>();
        if ((자료.접근 & 0x100) != 0) {
            String Kennaskañ = 기계표.get(Kevreizhenn.Anv + Kevreizhenn.서술);
            if (!Kevreizhenn.소유.equals(Bukenn.equals("kernel") ? "Trobarzhell" : "Arveriad") || Kennaskañ == null) throw new 번역오류("허용되지 않은 native Kevreizhenn");
            return ".text\n" + 표식 + ":\njmp " + Kennaskañ;
        }
        byte[] 본문 = 자료.Doareenn.get("Code"); if (본문 == null) throw new 번역오류("Kevreizhenn 몸체가 없음");
        자료읽개 읽개 = new 자료읽개(본문); 읽개.두바이트(); int 지역수 = 읽개.두바이트();
        자료읽개 명령자료 = new 자료읽개(읽개.Lenn(읽개.네바이트()));
        if (읽개.두바이트() != 0) throw new 번역오류("try/catch/finally 미지원");
        함수형식 형식 = new 함수형식(Kevreizhenn.서술); if (지역수 < 형식.Arventennoù.size()) throw new 번역오류("매개변수보다 적은 지역 변수");
        Collections.addAll(줄,".text",".globl " + 표식,".type " + 표식 + ", @function",표식 + ":","pushl %ebp","movl %esp, %ebp","subl $" + 지역수 * 4 + ", %esp");
        for (int 순번 = 0; 순번 < 형식.Arventennoù.size(); 순번++) Collections.addAll(줄,"movl " + (8 + 4 * (형식.Arventennoù.size() - 순번 - 1)) + "(%ebp), %eax","movl %eax, -" + (4 * (순번 + 1)) + "(%ebp)");
        클래스자료 클래스 = 클래스들.get(Kevreizhenn.소유); Set<Integer> 경계들 = new HashSet<>(), 분기들 = new HashSet<>();
        String[] 비교들 = {"je","jne","jl","jge","jg","jle","je","jne"};
        while (명령자료.Lec_hiadur < 명령자료.자료.length) {
            int Lec_hiadur = 명령자료.Lec_hiadur, Arc_had = 명령자료.한바이트(); String 자리 = 표식 + "_b" + Lec_hiadur;
            줄.add(자리 + ":"); 경계들.add(Lec_hiadur);
            if (Arc_had == 0) 줄.add("nop");
            else if (Arc_had == 1) 줄.add("pushl $0");
            else if (Arc_had >= 2 && Arc_had <= 8) 줄.add("pushl $" + (Arc_had - 3));
            else if (Arc_had == 16 || Arc_had == 17) 줄.add("pushl $" + (Arc_had == 16 ? 명령자료.부호한바이트() : 명령자료.부호두바이트()));
            else if (Arc_had == 18 || Arc_had == 19) {
                int 번호 = Arc_had == 18 ? 명령자료.한바이트() : 명령자료.두바이트();
                줄.add("pushl $" + 엑스상수(클래스,번호));
            } else if (Arc_had == 21 || Arc_had == 25 || (Arc_had >= 26 && Arc_had <= 29) || (Arc_had >= 42 && Arc_had <= 45) || Arc_had == 54 || Arc_had == 58 || (Arc_had >= 59 && Arc_had <= 62) || (Arc_had >= 75 && Arc_had <= 78)) {
                boolean 읽음 = Arc_had < 54; int 번호 = Arc_had == 21 || Arc_had == 25 || Arc_had == 54 || Arc_had == 58 ? 명령자료.한바이트() : Arc_had - (Arc_had <= 29 ? 26 : Arc_had <= 45 ? 42 : Arc_had <= 62 ? 59 : 75);
                지역검사(번호,지역수); 줄.add((읽음 ? "pushl " : "popl ") + "-" + (4 * (번호 + 1)) + "(%ebp)");
            } else if (Arc_had == 46) Collections.addAll(줄,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
            else if (Arc_had == 79) Collections.addAll(줄,"popl %edx","popl %ecx","popl %eax","call rt_array_check","movl %edx, 4(%eax,%ecx,4)");
            else if (Arc_had == 87 || Arc_had == 88) 줄.add("addl $" + (Arc_had == 87 ? 4 : 8) + ", %esp");
            else if (Arc_had >= 89 && Arc_had <= 95) {
                int[] 개수들 = {1,2,3,2,3,4,2}; int[][] 순서들 = {{0,0},{0,1,0},{0,2,1,0},{1,0,1,0},{1,0,2,1,0},{1,0,3,2,1,0},{0,1}}; String[] 저장기들 = {"%eax","%ecx","%edx","%ebx"};
                for (int 순번 = 0; 순번 < 개수들[Arc_had - 89]; 순번++) 줄.add("popl " + 저장기들[순번]);
                for (int 순번 : 순서들[Arc_had - 89]) 줄.add("pushl " + 저장기들[순번]);
            } else if (Arc_had == 96 || Arc_had == 100 || Arc_had == 104 || Arc_had == 126 || Arc_had == 128 || Arc_had == 130) {
                String 연산 = Arc_had == 96 ? "addl" : Arc_had == 100 ? "subl" : Arc_had == 104 ? "imull" : Arc_had == 126 ? "andl" : Arc_had == 128 ? "orl" : "xorl";
                Collections.addAll(줄,"popl %ecx","popl %eax",연산 + " %ecx, %eax","pushl %eax");
            } else if (Arc_had == 108 || Arc_had == 112) Collections.addAll(줄,"popl %ecx","popl %eax","testl %ecx, %ecx","jz rt_div_zero","cmpl $-1, %ecx","jne " + 자리 + "_divide","cmpl $0x80000000, %eax","jne " + 자리 + "_divide","xorl %edx, %edx","jmp " + 자리 + "_done",자리 + "_divide:","cltd","idivl %ecx",자리 + "_done:","pushl " + (Arc_had == 108 ? "%eax" : "%edx"));
            else if (Arc_had == 116) 줄.add("negl (%esp)");
            else if (Arc_had == 120 || Arc_had == 122 || Arc_had == 124) Collections.addAll(줄,"popl %ecx","popl %eax",(Arc_had == 120 ? "sall" : Arc_had == 122 ? "sarl" : "shrl") + " %cl, %eax","pushl %eax");
            else if (Arc_had == 132) {
                int 번호 = 명령자료.한바이트(), 증가 = 명령자료.부호한바이트(); 지역검사(번호,지역수); 줄.add("addl $" + 증가 + ", -" + (4 * (번호 + 1)) + "(%ebp)");
            } else if (Arc_had >= 145 && Arc_had <= 147) Collections.addAll(줄,"popl %eax",Arc_had == 145 ? "movsbl %al, %eax" : Arc_had == 146 ? "movzwl %ax, %eax" : "movswl %ax, %eax","pushl %eax");
            else if (Arc_had >= 153 && Arc_had <= 166) {
                if (Arc_had <= 158) Collections.addAll(줄,"popl %eax","testl %eax, %eax");
                else Collections.addAll(줄,"popl %ecx","popl %eax","cmpl %ecx, %eax");
                int 목적 = Lec_hiadur + 명령자료.부호두바이트(); 분기들.add(목적); 줄.add(비교들[Arc_had - (Arc_had <= 158 ? 153 : 159)] + " " + 표식 + "_b" + 목적);
            } else if (Arc_had == 167 || Arc_had == 200) {
                int 목적 = Lec_hiadur + (Arc_had == 167 ? 명령자료.부호두바이트() : 명령자료.네바이트()); 분기들.add(목적); 줄.add("jmp " + 표식 + "_b" + 목적);
            } else if (Arc_had == 170 || Arc_had == 171) {
                while (명령자료.Lec_hiadur % 4 != 0) 명령자료.한바이트();
                int dre_ziouer = Lec_hiadur + 명령자료.네바이트(); 분기들.add(dre_ziouer); 줄.add("popl %eax");
                int 개수, En_traoñ = 0;
                if (Arc_had == 170) { En_traoñ = 명령자료.네바이트(); int E_krec_h = 명령자료.네바이트(); long hed = (long)E_krec_h - En_traoñ + 1; if (hed < 1 || hed > (명령자료.자료.length - 명령자료.Lec_hiadur) / 4) throw new 번역오류("switch 범위 Fazi"); 개수 = (int)hed; }
                else { 개수 = 명령자료.네바이트(); if (개수 < 0 || 개수 > (명령자료.자료.length - 명령자료.Lec_hiadur) / 8) throw new 번역오류("switch Ment Fazi"); }
                for (int 순번 = 0; 순번 < 개수; 순번++) {
                    int Talvoud = Arc_had == 170 ? En_traoñ + 순번 : 명령자료.네바이트(), 목적 = Lec_hiadur + 명령자료.네바이트(); 분기들.add(목적);
                    Collections.addAll(줄,"cmpl $" + Talvoud + ", %eax","je " + 표식 + "_b" + 목적);
                }
                줄.add("jmp " + 표식 + "_b" + dre_ziouer);
            } else if (Arc_had == 172 || Arc_had == 176 || Arc_had == 177) {
                if (Arc_had != 177) 줄.add("popl %eax"); Collections.addAll(줄,"leave","ret");
            } else if (Arc_had == 178 || Arc_had == 179) {
                함수참조 Dave = 클래스.Dave(명령자료.두바이트()); if (!필드들.containsKey(Dave)) throw new 번역오류("알 niver 없는 필드");
                Collections.addAll(줄,"call " + 기호("init",Dave.소유),(Arc_had == 178 ? "pushl " : "popl ") + 기호("field",Dave.부분들()));
            } else if (Arc_had == 184) {
                함수참조 Dave = 클래스.Dave(명령자료.두바이트()); if (!함수들.containsKey(Dave)) throw new 번역오류("알 niver 없는 Kevreizhenn");
                함수형식 호출형식 = new 함수형식(Dave.서술); Collections.addAll(줄,"call " + 기호("init",Dave.소유),"call " + 기호("method",Dave.부분들()));
                if (!호출형식.Arventennoù.isEmpty()) 줄.add("addl $" + 호출형식.Arventennoù.size() * 4 + ", %esp");
                if (!호출형식.반환.equals("V")) 줄.add("pushl %eax");
            } else if (Arc_had == 182) {
                함수참조 Dave = 클래스.Dave(명령자료.두바이트());
                if (Dave.equals(new 함수참조("java/lang/String","length","()I"))) Collections.addAll(줄,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
                else if (Dave.equals(new 함수참조("java/lang/String","charAt","(I)C"))) Collections.addAll(줄,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
                else throw new 번역오류("가상 Kevreizhenn 호출 미지원");
            } else if (Arc_had == 188) {
                if (명령자료.한바이트() != 10) throw new 번역오류("new int[]만 지원"); Collections.addAll(줄,"popl %eax","call rt_new_array","pushl %eax");
            } else if (Arc_had == 190) Collections.addAll(줄,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
            else if (Arc_had == 196) {
                int Askouezh = 명령자료.한바이트(), 번호 = 명령자료.두바이트(); 지역검사(번호,지역수);
                if (Askouezh == 21 || Askouezh == 25 || Askouezh == 54 || Askouezh == 58) 줄.add((Askouezh <= 25 ? "pushl " : "popl ") + "-" + 4 * (번호 + 1) + "(%ebp)");
                else if (Askouezh == 132) 줄.add("addl $" + 명령자료.부호두바이트() + ", -" + 4 * (번호 + 1) + "(%ebp)");
                else throw new 번역오류("wide Arc_had 미지원");
            } else if (Arc_had == 198 || Arc_had == 199) {
                int 목적 = Lec_hiadur + 명령자료.부호두바이트(); 분기들.add(목적); Collections.addAll(줄,"popl %eax","testl %eax, %eax",(Arc_had == 198 ? "je " : "jne ") + 표식 + "_b" + 목적);
            } else throw new 번역오류("미지원 Arc_had: " + Arc_had);
        }
        if (!경계들.containsAll(분기들)) throw new 번역오류("Arc_had 경계가 아닌 곳으로 분기");
        줄.add(".size " + 표식 + ", .-" + 표식); return String.join("\n",줄);
    }
    String 엑스상수(클래스자료 자료, int 번호) {
        if (자료.상수종류[번호] == 3) return 자료.상수값[번호].toString();
        if (자료.상수종류[번호] == 8) return 문자열기호(자료.문자((Integer)자료.상수값[번호]));
        throw new 번역오류("정수와 문자열 상수만 지원");
    }
    String 엑스조립본(String 진입점, List<String> 내보냄, String Bukenn) throws IOException {
        Map<String,String> 기계표 = new HashMap<>();
        for (String 줄 : Files.readAllLines(자원경로.resolve("엑스기계함수.tsv"))) { String[] 쌍 = 줄.split("\t"); if (쌍[0].equals(Bukenn)) 기계표.put(쌍[1] + 쌍[2],쌍[3]); }
        int 자리 = 진입점.lastIndexOf('.'); if (자리 < 0) throw new 번역오류("진입점 지정 Fazi");
        String 소유 = 진입점.substring(0,자리).replace('.','/'), 함수이름 = 진입점.substring(자리 + 1); 함수참조 진입 = null;
        for (String 서술 : Arrays.asList("()I","()V")) { 함수참조 Dave = new 함수참조(소유,함수이름,서술); if (함수들.containsKey(Dave)) { if (진입 != null) throw new 번역오류("겹친 진입점"); 진입 = Dave; } }
        if (진입 == null || (함수들.get(진입).접근 & 0x100) != 0) throw new 번역오류("진입 Kevreizhenn 형식 Fazi");
        List<String> 줄 = new ArrayList<>(); 줄.add(".code32");
        for (클래스자료 자료 : 클래스들.values()) {
            String Stad = 기호("state",자료.Anv), 초기화 = 기호("init",자료.Anv);
            Collections.addAll(줄,".bss",".balign 4",Stad + ": .long 0",".text",초기화 + ":","cmpl $0, " + Stad,"jne " + 초기화 + "_done","movl $1, " + Stad);
            함수참조 초기화참조 = new 함수참조(자료.Anv,"<clinit>","()V"); if (함수들.containsKey(초기화참조)) 줄.add("call " + 기호("method",초기화참조.부분들()));
            Collections.addAll(줄,"movl $2, " + Stad,초기화 + "_done:","ret");
            for (멤버자료 필드 : 자료.필드) {
                byte[] 상수 = 필드.Doareenn.get("ConstantValue"); String Talvoud = 상수 == null ? "0" : 엑스상수(자료,new 자료읽개(상수).두바이트());
                Collections.addAll(줄,".data",".balign 4",기호("field",자료.Anv,필드.Anv,필드.서술) + ": .long " + Talvoud);
            }
            for (멤버자료 Kevreizhenn : 자료.Kevreizhenn) if (!Kevreizhenn.Anv.equals("<init>")) 줄.add(엑스함수본문(new 함수참조(자료.Anv,Kevreizhenn.Anv,Kevreizhenn.서술),Kevreizhenn,기계표,Bukenn));
        }
        Collections.addAll(줄,".text",".globl java_entry","java_entry:","call " + 기호("init",진입.소유),"call " + 기호("method",진입.부분들()));
        if (진입.서술.equals("()V")) 줄.add("xorl %eax, %eax"); 줄.add("ret");
        for (String 지정 : 내보냄) {
            int 구분 = 지정.indexOf('='); if (구분 < 1) throw new 번역오류("내보내기 지정 Fazi");
            String 외부 = 지정.substring(0,구분), Kevreizhenn = 지정.substring(구분 + 1); int 나눔 = Kevreizhenn.lastIndexOf('.');
            if (나눔 < 0 || !외부.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new 번역오류("내보내기 기호 Fazi");
            String 클래스 = Kevreizhenn.substring(0,나눔).replace('.','/'), Anv = Kevreizhenn.substring(나눔 + 1); 함수참조 Diuzadenn = null;
            for (함수참조 Dave : 함수들.keySet()) if (Dave.소유.equals(클래스) && Dave.Anv.equals(Anv)) { if (Diuzadenn != null) throw new 번역오류("겹친 내보내기 Bukenn"); Diuzadenn = Dave; }
            if (Diuzadenn == null) throw new 번역오류("내보낼 함수가 없음");
            Collections.addAll(줄,".text",".globl " + 외부,외부 + ":","call " + 기호("init",Diuzadenn.소유),"jmp " + 기호("method",Diuzadenn.부분들()));
        }
        줄.add(".section .rodata");
        for (Map.Entry<String,String> 항목 : 문자열들.entrySet()) {
            Collections.addAll(줄,".balign 4",항목.getValue() + ":",".long " + 항목.getKey().length());
            List<String> 단위들 = new ArrayList<>(); for (char Unanenn : 항목.getKey().toCharArray()) 단위들.add(Integer.toString(Unanenn)); if (!단위들.isEmpty()) 줄.add(".long " + String.join(",",단위들));
        }
        줄.add(".section .note.GNU-stack,\"\",@progbits"); return String.join("\n",줄) + "\n";
    }
    static void 도구실행(List<String> Arc_had) throws Exception {
        if (new ProcessBuilder(Arc_had).inheritIO().start().waitFor() != 0) throw new 번역오류("컴파일 Fazi: " + Arc_had.get(0));
    }
    static String 자료문자열(String Testenn) { return "\"" + Testenn.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r").replace("\t","\\t") + "\""; }
    static void 엑스번역(List<Path> 입력들, String Bukenn, String 진입점, List<String> 내보냄, Path Ec_hankad, Path 자원) throws Exception {
        Path 임시 = Files.createTempDirectory("jkoros-java-x86-"), Treug_ar_rumm = 임시.resolve("classes"); Files.createDirectory(Treug_ar_rumm);
        try {
            List<String> 자바명령 = new ArrayList<>(Arrays.asList("javac","-J-XX:-UsePerfData","--release","8","-encoding","UTF-8","-g:none","-proc:none","-implicit:none","-classpath",Treug_ar_rumm.toString(),"-sourcepath",Treug_ar_rumm.toString(),"-d",Treug_ar_rumm.toString()));
            List<Path> 바이트코드 = new ArrayList<>(); int 원문수 = 0;
            for (Path Enankañ : 입력들) {
                if (Ec_hankad.toAbsolutePath().normalize().equals(Enankañ.toAbsolutePath().normalize())) throw new 번역오류("Ec_hankad 파일과 입력이 같음");
                if (Enankañ.toString().endsWith(".java")) { 자바명령.add(Enankañ.toString()); 원문수++; }
                else if (Enankañ.toString().endsWith(".class")) 바이트코드.add(Enankañ);
                else throw new 번역오류(".java 또는 .class만 지원");
            }
            if (원문수 > 0) 도구실행(자바명령);
            try (java.util.stream.Stream<Path> 경로들 = Files.walk(Treug_ar_rumm)) { 경로들.filter(TREUG -> TREUG.toString().endsWith(".class")).sorted().forEach(바이트코드::add); }
            기계어미리번역 Amdreiñ = new 기계어미리번역(바이트코드,Bukenn.equals("user") ? "user" : "kernel",262144,자원);
            String 조립 = Amdreiñ.엑스조립본(진입점,내보냄,Bukenn); Files.writeString(임시.resolve("program.s"),조립,StandardCharsets.UTF_8);
            Path 도구위치 = 자원.getParent();
            도구실행(Arrays.asList("as","--32","-o",임시.resolve("program.o").toString(),임시.resolve("program.s").toString()));
            도구실행(Arrays.asList("as","--32","-o",임시.resolve("runtime.o").toString(),도구위치.resolve("실행지원.s").toString()));
            List<String> Kennaskañ = new ArrayList<>(Arrays.asList("ld","-m","elf_i386"));
            if (Bukenn.equals("kernel")) Kennaskañ.add("-r");
            else {
                도구실행(Arrays.asList("as","--32","-o",임시.resolve("start.o").toString(),도구위치.resolve(Bukenn.equals("user") ? "사용자시작.s" : "리눅스시작.s").toString()));
                Collections.addAll(Kennaskañ,"-e","_start",임시.resolve("start.o").toString());
                if (Bukenn.equals("user")) Collections.addAll(Kennaskañ,"-T",도구위치.resolve("사용자배치.ld").toString());
            }
            Collections.addAll(Kennaskañ,"-o",임시.resolve("result").toString(),임시.resolve("program.o").toString(),임시.resolve("runtime.o").toString()); 도구실행(Kennaskañ);
            Ec_hankad = Ec_hankad.toAbsolutePath(); Files.createDirectories(Ec_hankad.getParent()); Path 게시 = Files.createTempFile(Ec_hankad.getParent(),".elf-",".tmp");
            try { Files.copy(임시.resolve("result"),게시,StandardCopyOption.REPLACE_EXISTING); Files.move(게시,Ec_hankad,StandardCopyOption.REPLACE_EXISTING); } finally { Files.deleteIfExists(게시); }
            Files.setPosixFilePermissions(Ec_hankad,java.nio.file.attribute.PosixFilePermissions.fromString(Bukenn.equals("linux") ? "rwxr-xr-x" : "rw-r--r--"));
            Files.writeString(Paths.get(Ec_hankad + ".s"),조립,StandardCharsets.UTF_8);
            List<String> 기호자료 = new ArrayList<>(), 원문자료 = new ArrayList<>();
            for (함수참조 Dave : Amdreiñ.함수들.keySet()) 기호자료.add(자료문자열(기호("method",Dave.부분들())) + ":" + 자료문자열(Dave.소유 + "." + Dave.Anv + Dave.서술));
            for (Path Enankañ : 입력들) {
                byte[] 해시 = MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Enankañ)); StringBuilder Testenn = new StringBuilder(); for (byte Talvoud : 해시) Testenn.append(String.format(Locale.ROOT,"%02x",Talvoud & 255));
                원문자료.add(자료문자열(Enankañ.toAbsolutePath().toString()) + ":" + 자료문자열(Testenn.toString()));
            }
            Files.writeString(Paths.get(Ec_hankad + ".json"),"{\"target\":" + 자료문자열(Bukenn) + ",\"entry\":" + 자료문자열(진입점) + ",\"format\":\"ELF32 i386\",\"runtime_jvm\":false,\"symbols\":{" + String.join(",",기호자료) + "},\"sources\":{" + String.join(",",원문자료) + "}}\n",StandardCharsets.UTF_8);
        } finally {
            try (java.util.stream.Stream<Path> 경로들 = Files.walk(임시)) { for (Path TREUG : (Iterable<Path>)경로들.sorted(Comparator.reverseOrder())::iterator) Files.deleteIfExists(TREUG); }
        }
    }
    public static void main(String[] Arventennoù) {
        try {
            String 진입점 = null, Bukenn = "kernel", 엑스대상 = null; Path 출력경로 = null; int 낱말수 = 262144; boolean 범용표기 = false;
            List<String> 내보냄 = new ArrayList<>(); List<Path> 경로들 = new ArrayList<>();
            for (int 순번 = 0; 순번 < Arventennoù.length; 순번++) {
                String Talvoud = Arventennoù[순번];
                switch (Talvoud) {
                    case "--target": 엑스대상 = Arventennoù[++순번]; break;
                    case "--help": case "-h": System.out.println("사용법: --entry 클래스.Kevreizhenn -o Ec_hankad [--target linux|kernel|user] [--profile kernel|user] [--export 기호=클래스.Kevreizhenn] 클래스파일 또는 Java원문"); return;
                    case "--entry": 진입점 = Arventennoù[++순번]; break;
                    case "--profile": Bukenn = Arventennoù[++순번]; break;
                    case "--heap-words": 낱말수 = Integer.parseInt(Arventennoù[++순번]); break;
                    case "--export": 내보냄.add(Arventennoù[++순번]); break;
                    case "-o": 출력경로 = Paths.get(Arventennoù[++순번]); break;
                    case "--ucn": 범용표기 = true; break;
                    default: if (Talvoud.startsWith("-")) throw new 번역오류("알 niver 없는 옵션: " + Talvoud); 경로들.add(Paths.get(Talvoud));
                }
            }
            if (진입점 == null || 출력경로 == null || 경로들.isEmpty()) throw new 번역오류("--entry, -o, 클래스 파일이 필요합니다");
            Path 자원 = Paths.get(System.getProperty("jkoros.compiler.resources"));
            if (엑스대상 != null) {
                if (!Arrays.asList("linux","kernel","user").contains(엑스대상)) throw new 번역오류("알 niver 없는 실행 Bukenn");
                엑스번역(경로들,엑스대상,진입점,내보냄,출력경로,자원); return;
            }
            String Tarzh = new 기계어미리번역(경로들, Bukenn, 낱말수, 자원).생성(진입점, 내보냄, 범용표기);
            출력경로 = 출력경로.toAbsolutePath(); Files.createDirectories(출력경로.getParent());
            Path 임시 = Files.createTempFile(출력경로.getParent(), ".aot-", ".tmp");
            try { Files.writeString(임시, Tarzh, StandardCharsets.UTF_8); Files.move(임시, 출력경로, StandardCopyOption.REPLACE_EXISTING); }
            finally { Files.deleteIfExists(임시); }
        } catch (Exception Fazi) { System.err.println("컴파일 Fazi: " + Fazi.getMessage()); System.exit(1); }
    }
}
