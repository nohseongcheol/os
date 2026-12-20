// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.regex.*;

/** Java 클래스 파일에서 독립 ARM64 커널용 C 원문을 만든다. 호스트 JDK에서 실행한다. */
public final class 기계어미리번역 {
    static final class 번역오류 extends RuntimeException {
        번역오류(String Descrizion) { super(Descrizion); }
    }
    static final class 자료읽개 {
        final byte[] 자료;
        int Posizion;
        자료읽개(byte[] 입력자료) { 자료 = 입력자료; }
        byte[] Lei(int 길이) {
            if (길이 < 0 || 길이 > 자료.length - Posizion) throw new 번역오류("잘린 클래스 또는 Comant 자료");
            byte[] ôfrin = Arrays.copyOfRange(자료, Posizion, Posizion + 길이); Posizion += 길이; return ôfrin;
        }
        int 한바이트() { if (Posizion >= 자료.length) throw new 번역오류("잘린 Comant 자료"); return 자료[Posizion++] & 255; }
        int 두바이트() { return (한바이트() << 8) | 한바이트(); }
        int 네바이트() { return (두바이트() << 16) | 두바이트(); }
        int 부호한바이트() { return (byte) 한바이트(); }
        int 부호두바이트() { return (short) 두바이트(); }
    }
    static final class 멤버자료 {
        final int 접근;
        final String Nom, 서술;
        final Map<String, byte[]> Atribût;
        멤버자료(int 접근값, String 이름값, String 서술값, Map<String, byte[]> 속성값) {
            접근 = 접근값; Nom = 이름값; 서술 = 서술값; Atribût = 속성값;
        }
    }
    static final class 함수참조 implements Comparable<함수참조> {
        final String 소유, Nom, 서술;
        함수참조(String 소유값, String 이름값, String 서술값) { 소유 = 소유값; Nom = 이름값; 서술 = 서술값; }
        String[] 부분들() { return new String[]{소유, Nom, 서술}; }
        public int compareTo(함수참조 상대) {
            int 비교값 = 소유.compareTo(상대.소유);
            if (비교값 == 0) 비교값 = Nom.compareTo(상대.Nom);
            return 비교값 == 0 ? 서술.compareTo(상대.서술) : 비교값;
        }
        public boolean equals(Object 상대) { return 상대 instanceof 함수참조 && compareTo((함수참조) 상대) == 0; }
        public int hashCode() { return Objects.hash(소유, Nom, 서술); }
    }
    static final class 클래스자료 {
        final int[] 상수종류;
        final Object[] 상수값;
        final String Nom;
        final List<멤버자료> Cjamp, Funzion;
        클래스자료(Path Percors) throws IOException {
            자료읽개 읽개 = new 자료읽개(Files.readAllBytes(Percors));
            if (읽개.네바이트() != 0xcafebabe) throw new 번역오류("Java 클래스 표식이 아님");
            읽개.Lei(4);
            int 개수 = 읽개.두바이트(); 상수종류 = new int[개수]; 상수값 = new Object[개수];
            for (int 순번 = 1; 순번 < 개수; 순번++) {
                int 종류 = 읽개.한바이트(); 상수종류[순번] = 종류;
                switch (종류) {
                    case 1:
                        int 길이 = 읽개.두바이트();
                        byte[] 문자자료 = 읽개.Lei(길이), 길이붙인자료 = new byte[길이 + 2];
                        길이붙인자료[0] = (byte)(길이 >> 8); 길이붙인자료[1] = (byte)길이;
                        System.arraycopy(문자자료, 0, 길이붙인자료, 2, 길이);
                        상수값[순번] = new DataInputStream(new ByteArrayInputStream(길이붙인자료)).readUTF(); break;
                    case 3: 상수값[순번] = 읽개.네바이트(); break;
                    case 4: 읽개.Lei(4); break;
                    case 5: case 6: 읽개.Lei(8); 순번++; break;
                    case 7: case 8: case 16: 상수값[순번] = 읽개.두바이트(); break;
                    case 9: case 10: case 11: case 12: case 18:
                        상수값[순번] = new int[]{읽개.두바이트(), 읽개.두바이트()}; break;
                    case 15: 상수값[순번] = new int[]{읽개.한바이트(), 읽개.두바이트()}; break;
                    default: throw new 번역오류("지원하지 않는 상수 종류: " + 종류);
                }
            }
            읽개.두바이트(); Nom = 클래스명(읽개.두바이트());
            if (!클래스명(읽개.두바이트()).equals("java/lang/Object") || 읽개.두바이트() != 0)
                throw new 번역오류(Nom + ": 상속 및 인터페이스 미지원");
            Cjamp = 멤버읽기(읽개); Funzion = 멤버읽기(읽개); 속성읽기(읽개);
            if (읽개.Posizion != 읽개.자료.length) throw new 번역오류("클래스 뒤에 남은 자료");
        }
        String 문자(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] != 1) throw new 번역오류("문자 상수 번호 Erôr");
            return (String) 상수값[번호];
        }
        String 클래스명(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] != 7) throw new 번역오류("클래스 참조 Erôr");
            return 문자((Integer)상수값[번호]);
        }
        함수참조 참조(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] < 9 || 상수종류[번호] > 11) throw new 번역오류("멤버 참조 Erôr");
            int[] 쌍 = (int[])상수값[번호], 이름쌍 = (int[])상수값[쌍[1]];
            return new 함수참조(클래스명(쌍[0]), 문자(이름쌍[0]), 문자(이름쌍[1]));
        }
        Map<String, byte[]> 속성읽기(자료읽개 읽개) {
            Map<String, byte[]> ôfrin = new LinkedHashMap<>();
            int 개수 = 읽개.두바이트();
            for (int 순번 = 0; 순번 < 개수; 순번++) {
                String 속성이름 = 문자(읽개.두바이트()); byte[] Valôr = 읽개.Lei(읽개.네바이트());
                if (ôfrin.put(속성이름, Valôr) != null) throw new 번역오류("겹친 Atribût: " + 속성이름);
            }
            return ôfrin;
        }
        List<멤버자료> 멤버읽기(자료읽개 읽개) {
            List<멤버자료> ôfrin = new ArrayList<>(); int 개수 = 읽개.두바이트();
            for (int 순번 = 0; 순번 < 개수; 순번++) {
                int 접근 = 읽개.두바이트(); String 함수이름 = 문자(읽개.두바이트()), 서술 = 문자(읽개.두바이트());
                ôfrin.add(new 멤버자료(접근, 함수이름, 서술, 속성읽기(읽개)));
            }
            return ôfrin;
        }
    }
    static final class 함수형식 {
        final List<String> Argoments = new ArrayList<>();
        final String 반환;
        함수형식(String 서술) {
            if (!서술.startsWith("(")) throw new 번역오류("Funzion 서술 Erôr: " + 서술);
            int 끝 = 서술.indexOf(')'); if (끝 < 0) throw new 번역오류("Funzion 서술 Erôr: " + 서술);
            Argoments.addAll(형식읽기(서술.substring(1, 끝)));
            List<String> 반환들 = 형식읽기(서술.substring(끝 + 1));
            if (Argoments.contains("V") || 반환들.size() != 1) throw new 번역오류("Funzion 서술 Erôr: " + 서술);
            반환 = 반환들.get(0);
        }
    }
    static List<String> 형식읽기(String 서술) {
        List<String> ôfrin = new ArrayList<>();
        String[] 허용형식 = {"Ljava/lang/String;", "[I", "I", "Z", "B", "C", "S", "V"};
        for (int Posizion = 0; Posizion < 서술.length();) {
            String Selezion = null;
            for (String 형식 : 허용형식) if (서술.startsWith(형식, Posizion)) { Selezion = 형식; break; }
            if (Selezion == null) throw new 번역오류("지원하지 않는 자료형: " + 서술);
            ôfrin.add(Selezion); Posizion += Selezion.length();
        }
        return ôfrin;
    }
    static String 기호(String 종류, String... 부분들) {
        try {
            byte[] 해시 = MessageDigest.getInstance("SHA-256").digest(String.join("\0", 부분들).getBytes(StandardCharsets.UTF_8));
            StringBuilder Test = new StringBuilder("j_" + 종류 + "_");
            for (int 순번 = 0; 순번 < 12; 순번++) Test.append(String.format(Locale.ROOT, "%02x", 해시[순번] & 255));
            return Test.toString();
        } catch (Exception Erôr) { throw new 번역오류(Erôr.toString()); }
    }
    final Map<String, 클래스자료> 클래스들 = new TreeMap<>();
    final Map<함수참조, 멤버자료> 함수들 = new TreeMap<>(), 필드들 = new TreeMap<>();
    final Map<String, String> 문자열들 = new LinkedHashMap<>(), 기계함수들 = new LinkedHashMap<>();
    final String 실행대상, 기계클래스;
    final int 동적기억낱말수;
    final Path 자원경로;
    기계어미리번역(List<Path> 경로들, String Obietîf, int 낱말수, Path 자원) throws IOException {
        if ((!Obietîf.equals("kernel") && !Obietîf.equals("user")) || 낱말수 < 1024 || 낱말수 > 1048576) throw new 번역오류("실행 Obietîf 또는 기억 공간 Dimension Erôr");
        실행대상 = Obietîf; 동적기억낱말수 = 낱말수; 자원경로 = 자원;
        // 이 이름도 국가별 소스 생성 시 해당 언어로 옮긴다.
        기계클래스 = Obietîf.equals("kernel") ? "보드" : "사용자";
        for (String Rie : Files.readAllLines(자원.resolve("기계함수.tsv"), StandardCharsets.UTF_8)) {
            String[] 부분들 = Rie.split("\t", -1);
            if (부분들.length != 4) throw new 번역오류("기계 Funzion 자료 Erôr");
            if (부분들[0].equals(Obietîf)) 기계함수들.put(부분들[1] + 부분들[2], 부분들[3]);
        }
        for (Path Percors : 경로들) {
            클래스자료 자료 = new 클래스자료(Percors);
            if (클래스들.put(자료.Nom, 자료) != null) throw new 번역오류("중복 클래스: " + 자료.Nom);
            for (멤버자료 Cjamp : 자료.Cjamp) {
                if ((Cjamp.접근 & 8) == 0 || 형식읽기(Cjamp.서술).equals(Collections.singletonList("V"))) throw new 번역오류("정적 필드만 지원");
                if (필드들.put(new 함수참조(자료.Nom, Cjamp.Nom, Cjamp.서술), Cjamp) != null) throw new 번역오류("중복 Cjamp");
            }
            for (멤버자료 Funzion : 자료.Funzion) {
                if (Funzion.Nom.equals("<init>")) continue;
                if ((Funzion.접근 & 8) == 0 || (Funzion.접근 & (0x20 | 0x400)) != 0) throw new 번역오류("정적 비동기화 함수만 지원");
                new 함수형식(Funzion.서술);
                if (함수들.put(new 함수참조(자료.Nom, Funzion.Nom, Funzion.서술), Funzion) != null) throw new 번역오류("중복 Funzion");
            }
        }
    }
    String 문자열기호(String Test) { return 문자열들.computeIfAbsent(Test, Valôr -> "j_text_" + 문자열들.size()); }
    String 상수표현(클래스자료 자료, int 번호) {
        if (번호 < 1 || 번호 >= 자료.상수종류.length) throw new 번역오류("상수 번호 범위 Erôr");
        if (자료.상수종류[번호] == 3) return "(word)(uint32_t)(" + 자료.상수값[번호] + ")";
        if (자료.상수종류[번호] == 8) return "(word)" + 문자열기호(자료.문자((Integer)자료.상수값[번호]));
        throw new 번역오류("정수와 문자열 상수만 지원");
    }
    String 함수원형(함수참조 참조) {
        List<String> 인수들 = new ArrayList<>(); int 개수 = new 함수형식(참조.서술).Argoments.size();
        for (int 순번 = 0; 순번 < 개수; 순번++) 인수들.add("word a" + 순번);
        return "static word " + 기호("method", 참조.부분들()) + "(" + (개수 == 0 ? "void" : String.join(", ", 인수들)) + ")";
    }
    void 지역검사(int 번호, int 지역변수수) { if (번호 < 0 || 번호 >= 지역변수수) throw new 번역오류("지역 Variabile 번호 범위 Erôr"); }
    void 분기넣기(List<String> Jessude, Set<Integer> 분기들, int Posizion, int 이동량, String cundizion) {
        int 목적 = Posizion + 이동량; 분기들.add(목적);
        Jessude.add((cundizion == null ? "" : "if (" + cundizion + ") ") + "goto b" + 목적 + ";");
    }
    String 함수본문(함수참조 Funzion, 멤버자료 자료) {
        byte[] 본문자료 = 자료.Atribût.get("Code"); if (본문자료 == null) throw new 번역오류("Funzion 몸체가 없음: " + Funzion.Nom);
        자료읽개 읽개 = new 자료읽개(본문자료); int 쌓임깊이 = 읽개.두바이트(), 지역변수수 = 읽개.두바이트();
        자료읽개 명령자료 = new 자료읽개(읽개.Lei(읽개.네바이트()));
        if (읽개.두바이트() != 0) throw new 번역오류("try/catch/finally 미지원");
        함수형식 형식 = new 함수형식(Funzion.서술); if (지역변수수 < 형식.Argoments.size()) throw new 번역오류("매개변수보다 적은 지역 Variabile");
        클래스자료 클래스 = 클래스들.get(Funzion.소유);
        List<String> Jessude = new ArrayList<>(); Jessude.add(함수원형(Funzion) + " {");
        Jessude.add("word s[" + Math.max(쌓임깊이, 1) + "], l[" + Math.max(지역변수수, 1) + "] = {0}, a,b,c,d; size_t sp = 0;");
        for (int 순번 = 0; 순번 < 형식.Argoments.size(); 순번++) Jessude.add("l[" + 순번 + "] = a" + 순번 + ";");
        Set<Integer> 경계들 = new HashSet<>(), 분기들 = new HashSet<>();
        String[] 비교들 = {"==", "!=", "<", ">=", ">", "<=", "==", "!="};
        while (명령자료.Posizion < 명령자료.자료.length) {
            int Posizion = 명령자료.Posizion, Comant = 명령자료.한바이트(); 경계들.add(Posizion); Jessude.add("b" + Posizion + ":;");
            if (Comant == 0) continue;
            if (Comant == 1) Jessude.add("PUSH(0);");
            else if (Comant >= 2 && Comant <= 8) Jessude.add("PUSH((uint32_t)(" + (Comant - 3) + "));");
            else if (Comant == 16 || Comant == 17) Jessude.add("PUSH((uint32_t)(" + (Comant == 16 ? 명령자료.부호한바이트() : 명령자료.부호두바이트()) + "));");
            else if (Comant == 18 || Comant == 19) Jessude.add("PUSH(" + 상수표현(클래스, Comant == 18 ? 명령자료.한바이트() : 명령자료.두바이트()) + ");");
            else if (Comant == 21 || Comant == 25 || (Comant >= 26 && Comant <= 29) || (Comant >= 42 && Comant <= 45)) {
                int 번호 = Comant == 21 || Comant == 25 ? 명령자료.한바이트() : Comant - (Comant <= 29 ? 26 : 42);
                지역검사(번호, 지역변수수); Jessude.add("PUSH(l[" + 번호 + "]);");
            } else if (Comant == 54 || Comant == 58 || (Comant >= 59 && Comant <= 62) || (Comant >= 75 && Comant <= 78)) {
                int 번호 = Comant == 54 || Comant == 58 ? 명령자료.한바이트() : Comant - (Comant <= 62 ? 59 : 75);
                지역검사(번호, 지역변수수); Jessude.add("l[" + 번호 + "] = POP();");
            } else if (Comant == 46) Jessude.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
            else if (Comant == 79) Jessude.add("c = POP(); b = POP(); a = POP(); *checked(a,(int32_t)b) = (uint32_t)c;");
            else if (Comant == 87 || Comant == 88) Jessude.add(Comant == 87 ? "(void)POP();" : "(void)POP(); (void)POP();");
            else if (Comant >= 89 && Comant <= 95) {
                int[] 개수들 = {1,2,3,2,3,4,2}; String[] 순서들 = {"aa","aba","acba","baba","bacba","badcba","ab"};
                for (int 순번 = 0; 순번 < 개수들[Comant - 89]; 순번++) Jessude.add("abcd".charAt(순번) + " = POP();");
                for (char Valôr : 순서들[Comant - 89].toCharArray()) Jessude.add("PUSH(" + Valôr + ");");
            } else if (Comant == 96 || Comant == 100 || Comant == 104 || Comant == 126 || Comant == 128 || Comant == 130) {
                String 연산 = Comant == 96 ? "+" : Comant == 100 ? "-" : Comant == 104 ? "*" : Comant == 126 ? "&" : Comant == 128 ? "|" : "^";
                Jessude.add("b = POP(); a = POP(); PUSH((uint32_t)a " + 연산 + " (uint32_t)b);");
            } else if (Comant == 108 || Comant == 112) Jessude.add("b = POP(); a = POP(); PUSH(divide(a,b," + (Comant == 112 ? 1 : 0) + "));");
            else if (Comant == 116) Jessude.add("a = POP(); PUSH(0u-(uint32_t)a);");
            else if (Comant == 120 || Comant == 122 || Comant == 124) {
                Jessude.add("b = POP(); a = POP();"); Jessude.add("PUSH(" + (Comant == 122 ? "arithmetic_shift(a,b)" : "(uint32_t)a " + (Comant == 120 ? "<<" : ">>") + " ((uint32_t)b & 31)") + ");");
            } else if (Comant == 132) {
                int 번호 = 명령자료.한바이트(), 증가량 = 명령자료.부호한바이트(); 지역검사(번호, 지역변수수);
                Jessude.add("l[" + 번호 + "] = (uint32_t)l[" + 번호 + "] + (uint32_t)(" + 증가량 + ");");
            } else if (Comant >= 145 && Comant <= 147) Jessude.add("a = POP(); PUSH((uint32_t)(" + (Comant == 145 ? "int8_t" : Comant == 146 ? "uint16_t" : "int16_t") + ")a);");
            else if (Comant >= 153 && Comant <= 158) {
                Jessude.add("a = POP();"); 분기넣기(Jessude, 분기들, Posizion, 명령자료.부호두바이트(), "(int32_t)a " + 비교들[Comant - 153] + " 0");
            } else if (Comant >= 159 && Comant <= 166) {
                Jessude.add("b = POP(); a = POP();"); 분기넣기(Jessude, 분기들, Posizion, 명령자료.부호두바이트(), Comant >= 165 ? "a " + 비교들[Comant - 159] + " b" : "(int32_t)a " + 비교들[Comant - 159] + " (int32_t)b");
            } else if (Comant == 167 || Comant == 200) 분기넣기(Jessude, 분기들, Posizion, Comant == 167 ? 명령자료.부호두바이트() : 명령자료.네바이트(), null);
            else if (Comant == 170 || Comant == 171) {
                while (명령자료.Posizion % 4 != 0) 명령자료.한바이트();
                int Predefinide = 명령자료.네바이트(); Jessude.add("a = POP();");
                if (Comant == 170) {
                    int 아래 = 명령자료.네바이트(), 위 = 명령자료.네바이트(); long 개수 = (long)위 - 아래 + 1;
                    if (개수 < 1 || 개수 > (명령자료.자료.length - 명령자료.Posizion) / 4) throw new 번역오류("switch 범위 Erôr");
                    for (long Valôr = 아래; Valôr <= 위; Valôr++) 분기넣기(Jessude, 분기들, Posizion, 명령자료.네바이트(), "(int32_t)a == (" + Valôr + ")");
                } else {
                    int 개수 = 명령자료.네바이트(), 앞값 = 0;
                    if (개수 < 0 || 개수 > (명령자료.자료.length - 명령자료.Posizion) / 8) throw new 번역오류("switch Dimension Erôr");
                    for (int 순번 = 0; 순번 < 개수; 순번++) {
                        int Valôr = 명령자료.네바이트(); if (순번 > 0 && Valôr <= 앞값) throw new 번역오류("switch 순서 Erôr"); 앞값 = Valôr;
                        분기넣기(Jessude, 분기들, Posizion, 명령자료.네바이트(), "(int32_t)a == (" + Valôr + ")");
                    }
                }
                분기넣기(Jessude, 분기들, Posizion, Predefinide, null);
            } else if (Comant == 172 || Comant == 176 || Comant == 177) Jessude.add("return " + (Comant == 177 ? "0" : "POP()") + ";");
            else if (Comant == 178 || Comant == 179) {
                함수참조 참조 = 클래스.참조(명령자료.두바이트()); if (!필드들.containsKey(참조)) throw new 번역오류("알 numar 없는 Cjamp");
                Jessude.add(기호("init", 참조.소유) + "();"); String Cjamp = 기호("field", 참조.부분들());
                Jessude.add(Comant == 178 ? "PUSH(" + Cjamp + ");" : Cjamp + " = POP();");
            } else if (Comant == 184) {
                함수참조 참조 = 클래스.참조(명령자료.두바이트()); if (!함수들.containsKey(참조)) throw new 번역오류("알 numar 없는 Funzion");
                함수형식 호출형식 = new 함수형식(참조.서술); int 개수 = 호출형식.Argoments.size();
                Jessude.add(기호("init", 참조.소유) + "();"); Jessude.add("if(sp < " + 개수 + ") kernel_panic(\"call stack underflow\"); sp -= " + 개수 + ";");
                List<String> 호출인수 = new ArrayList<>(); for (int 순번 = 0; 순번 < 개수; 순번++) 호출인수.add("s[sp + " + 순번 + "]");
                Jessude.add("a = " + 기호("method", 참조.부분들()) + "(" + String.join(",", 호출인수) + ");");
                if (!호출형식.반환.equals("V")) Jessude.add("PUSH(a);");
            } else if (Comant == 182) {
                함수참조 참조 = 클래스.참조(명령자료.두바이트());
                if (참조.equals(new 함수참조("java/lang/String", "length", "()I"))) Jessude.add("a = POP(); PUSH(length(a));");
                else if (참조.equals(new 함수참조("java/lang/String", "charAt", "(I)C"))) Jessude.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
                else throw new 번역오류("가상 Funzion 호출 미지원");
            } else if (Comant == 188) {
                if (명령자료.한바이트() != 10) throw new 번역오류("new int[]만 지원"); Jessude.add("a = POP(); PUSH(new_array((int32_t)a));");
            } else if (Comant == 190) Jessude.add("a = POP(); PUSH(length(a));");
            else if (Comant == 196) {
                int Estension = 명령자료.한바이트(), 번호 = 명령자료.두바이트(); 지역검사(번호, 지역변수수);
                if (Estension == 21 || Estension == 25) Jessude.add("PUSH(l[" + 번호 + "]);");
                else if (Estension == 54 || Estension == 58) Jessude.add("l[" + 번호 + "] = POP();");
                else if (Estension == 132) Jessude.add("l[" + 번호 + "] = (uint32_t)l[" + 번호 + "] + (uint32_t)(" + 명령자료.부호두바이트() + ");");
                else throw new 번역오류("미지원 wide Comant");
            } else if (Comant == 198 || Comant == 199) {
                Jessude.add("a = POP();"); 분기넣기(Jessude, 분기들, Posizion, 명령자료.부호두바이트(), "a " + (Comant == 198 ? "==" : "!=") + " 0");
            } else throw new 번역오류(Funzion.소유 + "." + Funzion.Nom + ", 바이트 " + Posizion + ": 미지원 Comant " + Comant);
        }
        if (!경계들.containsAll(분기들)) throw new 번역오류("Comant 경계가 아닌 곳으로 분기");
        Jessude.add("kernel_panic(\"method fell through\"); }"); return String.join("\n", Jessude);
    }
    String 내보낼함수(String 연결기호, String Obietîf, boolean 진입점여부) {
        int 자리 = Obietîf.lastIndexOf('.'); if (자리 < 0 || !연결기호.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new 번역오류("내보내기 지정 Erôr");
        String 소유 = Obietîf.substring(0, 자리).replace('.', '/'), Nom = Obietîf.substring(자리 + 1); 함수참조 Selezion = null;
        for (함수참조 참조 : 함수들.keySet()) if (참조.소유.equals(소유) && 참조.Nom.equals(Nom)) {
            if (Selezion != null) throw new 번역오류("겹친 내보내기 Obietîf"); Selezion = 참조;
        }
        if (Selezion == null || (함수들.get(Selezion).접근 & 0x100) != 0) throw new 번역오류("내보낼 함수가 없음 또는 native Funzion");
        함수형식 형식 = new 함수형식(Selezion.서술);
        if ((진입점여부 && !형식.Argoments.isEmpty()) || !Arrays.asList("V", "I").contains(형식.반환)) throw new 번역오류("진입 또는 C 경계 형식 Erôr");
        List<String> 인수들 = new ArrayList<>(), 호출인수 = new ArrayList<>();
        for (int 순번 = 0; 순번 < 형식.Argoments.size(); 순번++) {
            if (!형식.Argoments.get(순번).equals("I")) throw new 번역오류("C 경계는 int 인수만 지원");
            인수들.add("int32_t a" + 순번); 호출인수.add("(uint32_t)a" + 순번);
        }
        return (형식.반환.equals("V") ? "void " : "int32_t ") + 연결기호 + "(" + (인수들.isEmpty() ? "void" : String.join(",", 인수들)) + ") { " + 기호("init", Selezion.소유) + "(); " + (형식.반환.equals("V") ? "" : "return (int32_t)") + 기호("method", Selezion.부분들()) + "(" + String.join(",", 호출인수) + "); }";
    }
    String 생성(String 진입점, List<String> 내보내기목록, boolean 범용표기) throws IOException {
        List<String> 선언들 = new ArrayList<>(), 몸체들 = new ArrayList<>(), 필드선언들 = new ArrayList<>();
        for (Map.Entry<함수참조, 멤버자료> 항목 : 함수들.entrySet()) {
            함수참조 참조 = 항목.getKey(); 멤버자료 자료 = 항목.getValue(); 선언들.add(함수원형(참조) + ";");
            if ((자료.접근 & 0x100) != 0) {
                String Conetiti = 기계함수들.get(참조.Nom + 참조.서술);
                if (!참조.소유.equals(기계클래스) || Conetiti == null) throw new 번역오류("허용되지 않은 native Funzion: " + 참조.Nom);
                int 개수 = new 함수형식(참조.서술).Argoments.size(); List<String> 인수들 = new ArrayList<>();
                for (int 순번 = 0; 순번 < 개수; 순번++) 인수들.add("a" + 순번);
                선언들.add("extern word " + Conetiti + "(" + (개수 == 0 ? "void" : String.join(",", Collections.nCopies(개수, "word"))) + ");");
                몸체들.add(함수원형(참조) + " { return " + Conetiti + "(" + String.join(",", 인수들) + "); }");
            } else 몸체들.add(함수본문(참조, 자료));
        }
        for (Map.Entry<함수참조, 멤버자료> 항목 : 필드들.entrySet()) {
            함수참조 참조 = 항목.getKey(); byte[] 상수 = 항목.getValue().Atribût.get("ConstantValue");
            String Valôr = 상수 == null ? "0" : 상수표현(클래스들.get(참조.소유), new 자료읽개(상수).두바이트());
            필드선언들.add("static word " + 기호("field", 참조.부분들()) + " = " + Valôr + ";");
        }
        for (String Nom : 클래스들.keySet()) {
            String 초기화 = 기호("init", Nom), Stât = 기호("state", Nom);
            선언들.add("static void " + 초기화 + "(void);"); 필드선언들.add("static unsigned " + Stât + ";");
            함수참조 참조 = new 함수참조(Nom, "<clinit>", "()V");
            몸체들.add("static void " + 초기화 + "(void) { if(" + Stât + ") return; " + Stât + " = 1; " + (함수들.containsKey(참조) ? 기호("method", 참조.부분들()) + "(); " : "") + Stât + " = 2; }");
        }
        몸체들.add(내보낼함수("java_entry", 진입점, true)); Set<String> 공개이름 = new HashSet<>();
        for (String 지정 : 내보내기목록) {
            int 자리 = 지정.indexOf('='); if (자리 < 1) throw new 번역오류("내보내기 지정 Erôr");
            String Nom = 지정.substring(0, 자리); 공개이름.add(Nom); 몸체들.add(내보낼함수(Nom, 지정.substring(자리 + 1), false));
        }
        List<String> 문자열선언들 = new ArrayList<>();
        for (Map.Entry<String, String> 항목 : 문자열들.entrySet()) {
            String Test = 항목.getKey(); StringBuilder 배열 = new StringBuilder("static const word " + 항목.getValue() + "[] = {" + Test.length());
            for (int 순번 = 0; 순번 < Test.length(); 순번++) 배열.append(", ").append((int)Test.charAt(순번));
            문자열선언들.add(배열.append("};").toString());
        }
        String 지원 = Files.readString(자원경로.resolve("실행지원.c.txt"), StandardCharsets.UTF_8).replace("262144", Integer.toString(동적기억낱말수));
        return 기계원문한국어화(지원 + String.join("\n", 문자열선언들) + "\n" + String.join("\n", 선언들) + "\n" + String.join("\n", 필드선언들) + "\n" + String.join("\n", 몸체들) + "\n", 공개이름, 범용표기);
    }
    String 기계원문한국어화(String 원문, Set<String> 공개이름, boolean 범용표기) throws IOException {
        Map<String, String> 이름표 = new HashMap<>();
        for (String Rie : Files.readAllLines(자원경로.resolve("생성이름.tsv"), StandardCharsets.UTF_8)) {
            String[] 쌍 = Rie.split("\t"); 이름표.put(쌍[0], 쌍[1]);
        }
        Pattern 토막식 = Pattern.compile("//[^\\n]*|/\\*[\\s\\S]*?\\*/|\"(?:\\\\.|[^\"\\\\])*\"|'(?:\\\\.|[^'\\\\])*'|\\b[A-Za-z_]\\w*\\b");
        Matcher 찾개 = 토막식.matcher(원문); StringBuffer ôfrin = new StringBuffer();
        while (찾개.find()) {
            String Nom = 찾개.group(), Gnûf_non = Nom;
            if (!Nom.startsWith("//") && !Nom.startsWith("/*") && !Nom.startsWith("\"") && !Nom.startsWith("'") && !공개이름.contains(Nom)) {
                Gnûf_non = 이름표.getOrDefault(Nom, Nom);
                if (Nom.matches("a[0-9]+")) Gnûf_non = "Argoments" + Nom.substring(1);
                if (Nom.matches("b[0-9]+")) Gnûf_non = "분기" + Nom.substring(1);
                if (범용표기) {
                    StringBuilder 표기 = new StringBuilder();
                    for (char 글자 : Gnûf_non.toCharArray()) 표기.append(글자 < 128 ? Character.toString(글자) : String.format(Locale.ROOT, "\\u%04x", (int)글자));
                    Gnûf_non = 표기.toString();
                }
            }
            찾개.appendReplacement(ôfrin, Matcher.quoteReplacement(Gnûf_non));
        }
        찾개.appendTail(ôfrin); return ôfrin.toString();
    }
    String 엑스함수본문(함수참조 Funzion, 멤버자료 자료, Map<String,String> 기계표, String Obietîf) {
        String 표식 = 기호("method", Funzion.부분들());
        List<String> Rie = new ArrayList<>();
        if ((자료.접근 & 0x100) != 0) {
            String Conetiti = 기계표.get(Funzion.Nom + Funzion.서술);
            if (!Funzion.소유.equals(Obietîf.equals("kernel") ? "Dispositîf" : "사용자") || Conetiti == null) throw new 번역오류("허용되지 않은 native Funzion");
            return ".text\n" + 표식 + ":\njmp " + Conetiti;
        }
        byte[] 본문 = 자료.Atribût.get("Code"); if (본문 == null) throw new 번역오류("Funzion 몸체가 없음");
        자료읽개 읽개 = new 자료읽개(본문); 읽개.두바이트(); int 지역수 = 읽개.두바이트();
        자료읽개 명령자료 = new 자료읽개(읽개.Lei(읽개.네바이트()));
        if (읽개.두바이트() != 0) throw new 번역오류("try/catch/finally 미지원");
        함수형식 형식 = new 함수형식(Funzion.서술); if (지역수 < 형식.Argoments.size()) throw new 번역오류("매개변수보다 적은 지역 Variabile");
        Collections.addAll(Rie,".text",".globl " + 표식,".type " + 표식 + ", @function",표식 + ":","pushl %ebp","movl %esp, %ebp","subl $" + 지역수 * 4 + ", %esp");
        for (int 순번 = 0; 순번 < 형식.Argoments.size(); 순번++) Collections.addAll(Rie,"movl " + (8 + 4 * (형식.Argoments.size() - 순번 - 1)) + "(%ebp), %eax","movl %eax, -" + (4 * (순번 + 1)) + "(%ebp)");
        클래스자료 클래스 = 클래스들.get(Funzion.소유); Set<Integer> 경계들 = new HashSet<>(), 분기들 = new HashSet<>();
        String[] 비교들 = {"je","jne","jl","jge","jg","jle","je","jne"};
        while (명령자료.Posizion < 명령자료.자료.length) {
            int Posizion = 명령자료.Posizion, Comant = 명령자료.한바이트(); String 자리 = 표식 + "_b" + Posizion;
            Rie.add(자리 + ":"); 경계들.add(Posizion);
            if (Comant == 0) Rie.add("nop");
            else if (Comant == 1) Rie.add("pushl $0");
            else if (Comant >= 2 && Comant <= 8) Rie.add("pushl $" + (Comant - 3));
            else if (Comant == 16 || Comant == 17) Rie.add("pushl $" + (Comant == 16 ? 명령자료.부호한바이트() : 명령자료.부호두바이트()));
            else if (Comant == 18 || Comant == 19) {
                int 번호 = Comant == 18 ? 명령자료.한바이트() : 명령자료.두바이트();
                Rie.add("pushl $" + 엑스상수(클래스,번호));
            } else if (Comant == 21 || Comant == 25 || (Comant >= 26 && Comant <= 29) || (Comant >= 42 && Comant <= 45) || Comant == 54 || Comant == 58 || (Comant >= 59 && Comant <= 62) || (Comant >= 75 && Comant <= 78)) {
                boolean 읽음 = Comant < 54; int 번호 = Comant == 21 || Comant == 25 || Comant == 54 || Comant == 58 ? 명령자료.한바이트() : Comant - (Comant <= 29 ? 26 : Comant <= 45 ? 42 : Comant <= 62 ? 59 : 75);
                지역검사(번호,지역수); Rie.add((읽음 ? "pushl " : "popl ") + "-" + (4 * (번호 + 1)) + "(%ebp)");
            } else if (Comant == 46) Collections.addAll(Rie,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
            else if (Comant == 79) Collections.addAll(Rie,"popl %edx","popl %ecx","popl %eax","call rt_array_check","movl %edx, 4(%eax,%ecx,4)");
            else if (Comant == 87 || Comant == 88) Rie.add("addl $" + (Comant == 87 ? 4 : 8) + ", %esp");
            else if (Comant >= 89 && Comant <= 95) {
                int[] 개수들 = {1,2,3,2,3,4,2}; int[][] 순서들 = {{0,0},{0,1,0},{0,2,1,0},{1,0,1,0},{1,0,2,1,0},{1,0,3,2,1,0},{0,1}}; String[] 저장기들 = {"%eax","%ecx","%edx","%ebx"};
                for (int 순번 = 0; 순번 < 개수들[Comant - 89]; 순번++) Rie.add("popl " + 저장기들[순번]);
                for (int 순번 : 순서들[Comant - 89]) Rie.add("pushl " + 저장기들[순번]);
            } else if (Comant == 96 || Comant == 100 || Comant == 104 || Comant == 126 || Comant == 128 || Comant == 130) {
                String 연산 = Comant == 96 ? "addl" : Comant == 100 ? "subl" : Comant == 104 ? "imull" : Comant == 126 ? "andl" : Comant == 128 ? "orl" : "xorl";
                Collections.addAll(Rie,"popl %ecx","popl %eax",연산 + " %ecx, %eax","pushl %eax");
            } else if (Comant == 108 || Comant == 112) Collections.addAll(Rie,"popl %ecx","popl %eax","testl %ecx, %ecx","jz rt_div_zero","cmpl $-1, %ecx","jne " + 자리 + "_divide","cmpl $0x80000000, %eax","jne " + 자리 + "_divide","xorl %edx, %edx","jmp " + 자리 + "_done",자리 + "_divide:","cltd","idivl %ecx",자리 + "_done:","pushl " + (Comant == 108 ? "%eax" : "%edx"));
            else if (Comant == 116) Rie.add("negl (%esp)");
            else if (Comant == 120 || Comant == 122 || Comant == 124) Collections.addAll(Rie,"popl %ecx","popl %eax",(Comant == 120 ? "sall" : Comant == 122 ? "sarl" : "shrl") + " %cl, %eax","pushl %eax");
            else if (Comant == 132) {
                int 번호 = 명령자료.한바이트(), 증가 = 명령자료.부호한바이트(); 지역검사(번호,지역수); Rie.add("addl $" + 증가 + ", -" + (4 * (번호 + 1)) + "(%ebp)");
            } else if (Comant >= 145 && Comant <= 147) Collections.addAll(Rie,"popl %eax",Comant == 145 ? "movsbl %al, %eax" : Comant == 146 ? "movzwl %ax, %eax" : "movswl %ax, %eax","pushl %eax");
            else if (Comant >= 153 && Comant <= 166) {
                if (Comant <= 158) Collections.addAll(Rie,"popl %eax","testl %eax, %eax");
                else Collections.addAll(Rie,"popl %ecx","popl %eax","cmpl %ecx, %eax");
                int 목적 = Posizion + 명령자료.부호두바이트(); 분기들.add(목적); Rie.add(비교들[Comant - (Comant <= 158 ? 153 : 159)] + " " + 표식 + "_b" + 목적);
            } else if (Comant == 167 || Comant == 200) {
                int 목적 = Posizion + (Comant == 167 ? 명령자료.부호두바이트() : 명령자료.네바이트()); 분기들.add(목적); Rie.add("jmp " + 표식 + "_b" + 목적);
            } else if (Comant == 170 || Comant == 171) {
                while (명령자료.Posizion % 4 != 0) 명령자료.한바이트();
                int Predefinide = Posizion + 명령자료.네바이트(); 분기들.add(Predefinide); Rie.add("popl %eax");
                int 개수, 아래 = 0;
                if (Comant == 170) { 아래 = 명령자료.네바이트(); int 위 = 명령자료.네바이트(); long 길이 = (long)위 - 아래 + 1; if (길이 < 1 || 길이 > (명령자료.자료.length - 명령자료.Posizion) / 4) throw new 번역오류("switch 범위 Erôr"); 개수 = (int)길이; }
                else { 개수 = 명령자료.네바이트(); if (개수 < 0 || 개수 > (명령자료.자료.length - 명령자료.Posizion) / 8) throw new 번역오류("switch Dimension Erôr"); }
                for (int 순번 = 0; 순번 < 개수; 순번++) {
                    int Valôr = Comant == 170 ? 아래 + 순번 : 명령자료.네바이트(), 목적 = Posizion + 명령자료.네바이트(); 분기들.add(목적);
                    Collections.addAll(Rie,"cmpl $" + Valôr + ", %eax","je " + 표식 + "_b" + 목적);
                }
                Rie.add("jmp " + 표식 + "_b" + Predefinide);
            } else if (Comant == 172 || Comant == 176 || Comant == 177) {
                if (Comant != 177) Rie.add("popl %eax"); Collections.addAll(Rie,"leave","ret");
            } else if (Comant == 178 || Comant == 179) {
                함수참조 참조 = 클래스.참조(명령자료.두바이트()); if (!필드들.containsKey(참조)) throw new 번역오류("알 numar 없는 Cjamp");
                Collections.addAll(Rie,"call " + 기호("init",참조.소유),(Comant == 178 ? "pushl " : "popl ") + 기호("field",참조.부분들()));
            } else if (Comant == 184) {
                함수참조 참조 = 클래스.참조(명령자료.두바이트()); if (!함수들.containsKey(참조)) throw new 번역오류("알 numar 없는 Funzion");
                함수형식 호출형식 = new 함수형식(참조.서술); Collections.addAll(Rie,"call " + 기호("init",참조.소유),"call " + 기호("method",참조.부분들()));
                if (!호출형식.Argoments.isEmpty()) Rie.add("addl $" + 호출형식.Argoments.size() * 4 + ", %esp");
                if (!호출형식.반환.equals("V")) Rie.add("pushl %eax");
            } else if (Comant == 182) {
                함수참조 참조 = 클래스.참조(명령자료.두바이트());
                if (참조.equals(new 함수참조("java/lang/String","length","()I"))) Collections.addAll(Rie,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
                else if (참조.equals(new 함수참조("java/lang/String","charAt","(I)C"))) Collections.addAll(Rie,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
                else throw new 번역오류("가상 Funzion 호출 미지원");
            } else if (Comant == 188) {
                if (명령자료.한바이트() != 10) throw new 번역오류("new int[]만 지원"); Collections.addAll(Rie,"popl %eax","call rt_new_array","pushl %eax");
            } else if (Comant == 190) Collections.addAll(Rie,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
            else if (Comant == 196) {
                int Estension = 명령자료.한바이트(), 번호 = 명령자료.두바이트(); 지역검사(번호,지역수);
                if (Estension == 21 || Estension == 25 || Estension == 54 || Estension == 58) Rie.add((Estension <= 25 ? "pushl " : "popl ") + "-" + 4 * (번호 + 1) + "(%ebp)");
                else if (Estension == 132) Rie.add("addl $" + 명령자료.부호두바이트() + ", -" + 4 * (번호 + 1) + "(%ebp)");
                else throw new 번역오류("wide Comant 미지원");
            } else if (Comant == 198 || Comant == 199) {
                int 목적 = Posizion + 명령자료.부호두바이트(); 분기들.add(목적); Collections.addAll(Rie,"popl %eax","testl %eax, %eax",(Comant == 198 ? "je " : "jne ") + 표식 + "_b" + 목적);
            } else throw new 번역오류("미지원 Comant: " + Comant);
        }
        if (!경계들.containsAll(분기들)) throw new 번역오류("Comant 경계가 아닌 곳으로 분기");
        Rie.add(".size " + 표식 + ", .-" + 표식); return String.join("\n",Rie);
    }
    String 엑스상수(클래스자료 자료, int 번호) {
        if (자료.상수종류[번호] == 3) return 자료.상수값[번호].toString();
        if (자료.상수종류[번호] == 8) return 문자열기호(자료.문자((Integer)자료.상수값[번호]));
        throw new 번역오류("정수와 문자열 상수만 지원");
    }
    String 엑스조립본(String 진입점, List<String> 내보냄, String Obietîf) throws IOException {
        Map<String,String> 기계표 = new HashMap<>();
        for (String Rie : Files.readAllLines(자원경로.resolve("엑스기계함수.tsv"))) { String[] 쌍 = Rie.split("\t"); if (쌍[0].equals(Obietîf)) 기계표.put(쌍[1] + 쌍[2],쌍[3]); }
        int 자리 = 진입점.lastIndexOf('.'); if (자리 < 0) throw new 번역오류("진입점 지정 Erôr");
        String 소유 = 진입점.substring(0,자리).replace('.','/'), 함수이름 = 진입점.substring(자리 + 1); 함수참조 진입 = null;
        for (String 서술 : Arrays.asList("()I","()V")) { 함수참조 참조 = new 함수참조(소유,함수이름,서술); if (함수들.containsKey(참조)) { if (진입 != null) throw new 번역오류("겹친 진입점"); 진입 = 참조; } }
        if (진입 == null || (함수들.get(진입).접근 & 0x100) != 0) throw new 번역오류("진입 Funzion 형식 Erôr");
        List<String> Rie = new ArrayList<>(); Rie.add(".code32");
        for (클래스자료 자료 : 클래스들.values()) {
            String Stât = 기호("state",자료.Nom), 초기화 = 기호("init",자료.Nom);
            Collections.addAll(Rie,".bss",".balign 4",Stât + ": .long 0",".text",초기화 + ":","cmpl $0, " + Stât,"jne " + 초기화 + "_done","movl $1, " + Stât);
            함수참조 초기화참조 = new 함수참조(자료.Nom,"<clinit>","()V"); if (함수들.containsKey(초기화참조)) Rie.add("call " + 기호("method",초기화참조.부분들()));
            Collections.addAll(Rie,"movl $2, " + Stât,초기화 + "_done:","ret");
            for (멤버자료 Cjamp : 자료.Cjamp) {
                byte[] 상수 = Cjamp.Atribût.get("ConstantValue"); String Valôr = 상수 == null ? "0" : 엑스상수(자료,new 자료읽개(상수).두바이트());
                Collections.addAll(Rie,".data",".balign 4",기호("field",자료.Nom,Cjamp.Nom,Cjamp.서술) + ": .long " + Valôr);
            }
            for (멤버자료 Funzion : 자료.Funzion) if (!Funzion.Nom.equals("<init>")) Rie.add(엑스함수본문(new 함수참조(자료.Nom,Funzion.Nom,Funzion.서술),Funzion,기계표,Obietîf));
        }
        Collections.addAll(Rie,".text",".globl java_entry","java_entry:","call " + 기호("init",진입.소유),"call " + 기호("method",진입.부분들()));
        if (진입.서술.equals("()V")) Rie.add("xorl %eax, %eax"); Rie.add("ret");
        for (String 지정 : 내보냄) {
            int 구분 = 지정.indexOf('='); if (구분 < 1) throw new 번역오류("내보내기 지정 Erôr");
            String 외부 = 지정.substring(0,구분), Funzion = 지정.substring(구분 + 1); int 나눔 = Funzion.lastIndexOf('.');
            if (나눔 < 0 || !외부.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new 번역오류("내보내기 기호 Erôr");
            String 클래스 = Funzion.substring(0,나눔).replace('.','/'), Nom = Funzion.substring(나눔 + 1); 함수참조 Selezion = null;
            for (함수참조 참조 : 함수들.keySet()) if (참조.소유.equals(클래스) && 참조.Nom.equals(Nom)) { if (Selezion != null) throw new 번역오류("겹친 내보내기 Obietîf"); Selezion = 참조; }
            if (Selezion == null) throw new 번역오류("내보낼 함수가 없음");
            Collections.addAll(Rie,".text",".globl " + 외부,외부 + ":","call " + 기호("init",Selezion.소유),"jmp " + 기호("method",Selezion.부분들()));
        }
        Rie.add(".section .rodata");
        for (Map.Entry<String,String> 항목 : 문자열들.entrySet()) {
            Collections.addAll(Rie,".balign 4",항목.getValue() + ":",".long " + 항목.getKey().length());
            List<String> 단위들 = new ArrayList<>(); for (char Unitât : 항목.getKey().toCharArray()) 단위들.add(Integer.toString(Unitât)); if (!단위들.isEmpty()) Rie.add(".long " + String.join(",",단위들));
        }
        Rie.add(".section .note.GNU-stack,\"\",@progbits"); return String.join("\n",Rie) + "\n";
    }
    static void 도구실행(List<String> Comant) throws Exception {
        if (new ProcessBuilder(Comant).inheritIO().start().waitFor() != 0) throw new 번역오류("컴파일 Erôr: " + Comant.get(0));
    }
    static String 자료문자열(String Test) { return "\"" + Test.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r").replace("\t","\\t") + "\""; }
    static void 엑스번역(List<Path> 입력들, String Obietîf, String 진입점, List<String> 내보냄, Path Jessude, Path 자원) throws Exception {
        Path 임시 = Files.createTempDirectory("jkoros-java-x86-"), 클래스경로 = 임시.resolve("classes"); Files.createDirectory(클래스경로);
        try {
            List<String> 자바명령 = new ArrayList<>(Arrays.asList("javac","-J-XX:-UsePerfData","--release","8","-encoding","UTF-8","-g:none","-proc:none","-implicit:none","-classpath",클래스경로.toString(),"-sourcepath",클래스경로.toString(),"-d",클래스경로.toString()));
            List<Path> 바이트코드 = new ArrayList<>(); int 원문수 = 0;
            for (Path 입력 : 입력들) {
                if (Jessude.toAbsolutePath().normalize().equals(입력.toAbsolutePath().normalize())) throw new 번역오류("Jessude 파일과 입력이 같음");
                if (입력.toString().endsWith(".java")) { 자바명령.add(입력.toString()); 원문수++; }
                else if (입력.toString().endsWith(".class")) 바이트코드.add(입력);
                else throw new 번역오류(".java 또는 .class만 지원");
            }
            if (원문수 > 0) 도구실행(자바명령);
            try (java.util.stream.Stream<Path> 경로들 = Files.walk(클래스경로)) { 경로들.filter(Percors -> Percors.toString().endsWith(".class")).sorted().forEach(바이트코드::add); }
            기계어미리번역 Convertìs = new 기계어미리번역(바이트코드,Obietîf.equals("user") ? "user" : "kernel",262144,자원);
            String 조립 = Convertìs.엑스조립본(진입점,내보냄,Obietîf); Files.writeString(임시.resolve("program.s"),조립,StandardCharsets.UTF_8);
            Path 도구위치 = 자원.getParent();
            도구실행(Arrays.asList("as","--32","-o",임시.resolve("program.o").toString(),임시.resolve("program.s").toString()));
            도구실행(Arrays.asList("as","--32","-o",임시.resolve("runtime.o").toString(),도구위치.resolve("실행지원.s").toString()));
            List<String> Conetiti = new ArrayList<>(Arrays.asList("ld","-m","elf_i386"));
            if (Obietîf.equals("kernel")) Conetiti.add("-r");
            else {
                도구실행(Arrays.asList("as","--32","-o",임시.resolve("start.o").toString(),도구위치.resolve(Obietîf.equals("user") ? "사용자시작.s" : "리눅스시작.s").toString()));
                Collections.addAll(Conetiti,"-e","_start",임시.resolve("start.o").toString());
                if (Obietîf.equals("user")) Collections.addAll(Conetiti,"-T",도구위치.resolve("사용자배치.ld").toString());
            }
            Collections.addAll(Conetiti,"-o",임시.resolve("result").toString(),임시.resolve("program.o").toString(),임시.resolve("runtime.o").toString()); 도구실행(Conetiti);
            Jessude = Jessude.toAbsolutePath(); Files.createDirectories(Jessude.getParent()); Path 게시 = Files.createTempFile(Jessude.getParent(),".elf-",".tmp");
            try { Files.copy(임시.resolve("result"),게시,StandardCopyOption.REPLACE_EXISTING); Files.move(게시,Jessude,StandardCopyOption.REPLACE_EXISTING); } finally { Files.deleteIfExists(게시); }
            Files.setPosixFilePermissions(Jessude,java.nio.file.attribute.PosixFilePermissions.fromString(Obietîf.equals("linux") ? "rwxr-xr-x" : "rw-r--r--"));
            Files.writeString(Paths.get(Jessude + ".s"),조립,StandardCharsets.UTF_8);
            List<String> 기호자료 = new ArrayList<>(), 원문자료 = new ArrayList<>();
            for (함수참조 참조 : Convertìs.함수들.keySet()) 기호자료.add(자료문자열(기호("method",참조.부분들())) + ":" + 자료문자열(참조.소유 + "." + 참조.Nom + 참조.서술));
            for (Path 입력 : 입력들) {
                byte[] 해시 = MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(입력)); StringBuilder Test = new StringBuilder(); for (byte Valôr : 해시) Test.append(String.format(Locale.ROOT,"%02x",Valôr & 255));
                원문자료.add(자료문자열(입력.toAbsolutePath().toString()) + ":" + 자료문자열(Test.toString()));
            }
            Files.writeString(Paths.get(Jessude + ".json"),"{\"target\":" + 자료문자열(Obietîf) + ",\"entry\":" + 자료문자열(진입점) + ",\"format\":\"ELF32 i386\",\"runtime_jvm\":false,\"symbols\":{" + String.join(",",기호자료) + "},\"sources\":{" + String.join(",",원문자료) + "}}\n",StandardCharsets.UTF_8);
        } finally {
            try (java.util.stream.Stream<Path> 경로들 = Files.walk(임시)) { for (Path Percors : (Iterable<Path>)경로들.sorted(Comparator.reverseOrder())::iterator) Files.deleteIfExists(Percors); }
        }
    }
    public static void main(String[] Argoments) {
        try {
            String 진입점 = null, Obietîf = "kernel", 엑스대상 = null; Path 출력경로 = null; int 낱말수 = 262144; boolean 범용표기 = false;
            List<String> 내보냄 = new ArrayList<>(); List<Path> 경로들 = new ArrayList<>();
            for (int 순번 = 0; 순번 < Argoments.length; 순번++) {
                String Valôr = Argoments[순번];
                switch (Valôr) {
                    case "--target": 엑스대상 = Argoments[++순번]; break;
                    case "--help": case "-h": System.out.println("사용법: --entry 클래스.Funzion -o Jessude [--target linux|kernel|user] [--profile kernel|user] [--export 기호=클래스.Funzion] 클래스파일 또는 Java원문"); return;
                    case "--entry": 진입점 = Argoments[++순번]; break;
                    case "--profile": Obietîf = Argoments[++순번]; break;
                    case "--heap-words": 낱말수 = Integer.parseInt(Argoments[++순번]); break;
                    case "--export": 내보냄.add(Argoments[++순번]); break;
                    case "-o": 출력경로 = Paths.get(Argoments[++순번]); break;
                    case "--ucn": 범용표기 = true; break;
                    default: if (Valôr.startsWith("-")) throw new 번역오류("알 numar 없는 옵션: " + Valôr); 경로들.add(Paths.get(Valôr));
                }
            }
            if (진입점 == null || 출력경로 == null || 경로들.isEmpty()) throw new 번역오류("--entry, -o, 클래스 파일이 필요합니다");
            Path 자원 = Paths.get(System.getProperty("jkoros.compiler.resources"));
            if (엑스대상 != null) {
                if (!Arrays.asList("linux","kernel","user").contains(엑스대상)) throw new 번역오류("알 numar 없는 실행 Obietîf");
                엑스번역(경로들,엑스대상,진입점,내보냄,출력경로,자원); return;
            }
            String 원문 = new 기계어미리번역(경로들, Obietîf, 낱말수, 자원).생성(진입점, 내보냄, 범용표기);
            출력경로 = 출력경로.toAbsolutePath(); Files.createDirectories(출력경로.getParent());
            Path 임시 = Files.createTempFile(출력경로.getParent(), ".aot-", ".tmp");
            try { Files.writeString(임시, 원문, StandardCharsets.UTF_8); Files.move(임시, 출력경로, StandardCopyOption.REPLACE_EXISTING); }
            finally { Files.deleteIfExists(임시); }
        } catch (Exception Erôr) { System.err.println("컴파일 Erôr: " + Erôr.getMessage()); System.exit(1); }
    }
}
