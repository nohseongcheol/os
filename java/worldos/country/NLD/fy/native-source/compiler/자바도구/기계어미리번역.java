// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.regex.*;

/** Java 클래스 파일에서 독립 ARM64 커널용 C 원문을 만든다. host JDK에서 실행한다. */
public final class 기계어미리번역 {
    static final class 번역오류 extends RuntimeException {
        번역오류(String Beskriuwing) { super(Beskriuwing); }
    }
    static final class 자료읽개 {
        final byte[] 자료;
        int plak;
        자료읽개(byte[] 입력자료) { 자료 = 입력자료; }
        byte[] Lêze(int lingtemaat) {
            if (lingtemaat < 0 || lingtemaat > 자료.length - plak) throw new 번역오류("잘린 클래스 또는 Kommando 자료");
            byte[] ôfrin = Arrays.copyOfRange(자료, plak, plak + lingtemaat); plak += lingtemaat; return ôfrin;
        }
        int 한바이트() { if (plak >= 자료.length) throw new 번역오류("잘린 Kommando 자료"); return 자료[plak++] & 255; }
        int 두바이트() { return (한바이트() << 8) | 한바이트(); }
        int 네바이트() { return (두바이트() << 16) | 두바이트(); }
        int 부호한바이트() { return (byte) 한바이트(); }
        int 부호두바이트() { return (short) 두바이트(); }
    }
    static final class 멤버자료 {
        final int 접근;
        final String Namme, 서술;
        final Map<String, byte[]> Attribút;
        멤버자료(int 접근값, String 이름값, String 서술값, Map<String, byte[]> 속성값) {
            접근 = 접근값; Namme = 이름값; 서술 = 서술값; Attribút = 속성값;
        }
    }
    static final class 함수참조 implements Comparable<함수참조> {
        final String 소유, Namme, 서술;
        함수참조(String 소유값, String 이름값, String 서술값) { 소유 = 소유값; Namme = 이름값; 서술 = 서술값; }
        String[] 부분들() { return new String[]{소유, Namme, 서술}; }
        public int compareTo(함수참조 상대) {
            int 비교값 = 소유.compareTo(상대.소유);
            if (비교값 == 0) 비교값 = Namme.compareTo(상대.Namme);
            return 비교값 == 0 ? 서술.compareTo(상대.서술) : 비교값;
        }
        public boolean equals(Object 상대) { return 상대 instanceof 함수참조 && compareTo((함수참조) 상대) == 0; }
        public int hashCode() { return Objects.hash(소유, Namme, 서술); }
    }
    static final class 클래스자료 {
        final int[] 상수종류;
        final Object[] 상수값;
        final String Namme;
        final List<멤버자료> Fjild, Funksje;
        클래스자료(Path 경로) throws IOException {
            자료읽개 읽개 = new 자료읽개(Files.readAllBytes(경로));
            if (읽개.네바이트() != 0xcafebabe) throw new 번역오류("Java 클래스 표식이 아님");
            읽개.Lêze(4);
            int 개수 = 읽개.두바이트(); 상수종류 = new int[개수]; 상수값 = new Object[개수];
            for (int 순번 = 1; 순번 < 개수; 순번++) {
                int 종류 = 읽개.한바이트(); 상수종류[순번] = 종류;
                switch (종류) {
                    case 1:
                        int lingtemaat = 읽개.두바이트();
                        byte[] 문자자료 = 읽개.Lêze(lingtemaat), 길이붙인자료 = new byte[lingtemaat + 2];
                        길이붙인자료[0] = (byte)(lingtemaat >> 8); 길이붙인자료[1] = (byte)lingtemaat;
                        System.arraycopy(문자자료, 0, 길이붙인자료, 2, lingtemaat);
                        상수값[순번] = new DataInputStream(new ByteArrayInputStream(길이붙인자료)).readUTF(); break;
                    case 3: 상수값[순번] = 읽개.네바이트(); break;
                    case 4: 읽개.Lêze(4); break;
                    case 5: case 6: 읽개.Lêze(8); 순번++; break;
                    case 7: case 8: case 16: 상수값[순번] = 읽개.두바이트(); break;
                    case 9: case 10: case 11: case 12: case 18:
                        상수값[순번] = new int[]{읽개.두바이트(), 읽개.두바이트()}; break;
                    case 15: 상수값[순번] = new int[]{읽개.한바이트(), 읽개.두바이트()}; break;
                    default: throw new 번역오류("지원하지 않는 상수 종류: " + 종류);
                }
            }
            읽개.두바이트(); Namme = 클래스명(읽개.두바이트());
            if (!클래스명(읽개.두바이트()).equals("java/lang/Object") || 읽개.두바이트() != 0)
                throw new 번역오류(Namme + ": 상속 및 인터페이스 미지원");
            Fjild = 멤버읽기(읽개); Funksje = 멤버읽기(읽개); 속성읽기(읽개);
            if (읽개.plak != 읽개.자료.length) throw new 번역오류("클래스 뒤에 남은 자료");
        }
        String 문자(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] != 1) throw new 번역오류("문자 상수 번호 Flater");
            return (String) 상수값[번호];
        }
        String 클래스명(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] != 7) throw new 번역오류("클래스 Ferwizing Flater");
            return 문자((Integer)상수값[번호]);
        }
        함수참조 Ferwizing(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] < 9 || 상수종류[번호] > 11) throw new 번역오류("멤버 Ferwizing Flater");
            int[] 쌍 = (int[])상수값[번호], 이름쌍 = (int[])상수값[쌍[1]];
            return new 함수참조(클래스명(쌍[0]), 문자(이름쌍[0]), 문자(이름쌍[1]));
        }
        Map<String, byte[]> 속성읽기(자료읽개 읽개) {
            Map<String, byte[]> ôfrin = new LinkedHashMap<>();
            int 개수 = 읽개.두바이트();
            for (int 순번 = 0; 순번 < 개수; 순번++) {
                String 속성이름 = 문자(읽개.두바이트()); byte[] Wearde = 읽개.Lêze(읽개.네바이트());
                if (ôfrin.put(속성이름, Wearde) != null) throw new 번역오류("겹친 Attribút: " + 속성이름);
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
        final List<String> Arguminten = new ArrayList<>();
        final String 반환;
        함수형식(String 서술) {
            if (!서술.startsWith("(")) throw new 번역오류("Funksje 서술 Flater: " + 서술);
            int 끝 = 서술.indexOf(')'); if (끝 < 0) throw new 번역오류("Funksje 서술 Flater: " + 서술);
            Arguminten.addAll(형식읽기(서술.substring(1, 끝)));
            List<String> 반환들 = 형식읽기(서술.substring(끝 + 1));
            if (Arguminten.contains("V") || 반환들.size() != 1) throw new 번역오류("Funksje 서술 Flater: " + 서술);
            반환 = 반환들.get(0);
        }
    }
    static List<String> 형식읽기(String 서술) {
        List<String> ôfrin = new ArrayList<>();
        String[] 허용형식 = {"Ljava/lang/String;", "[I", "I", "Z", "B", "C", "S", "V"};
        for (int plak = 0; plak < 서술.length();) {
            String Seleksje = null;
            for (String Opmaak : 허용형식) if (서술.startsWith(Opmaak, plak)) { Seleksje = Opmaak; break; }
            if (Seleksje == null) throw new 번역오류("지원하지 않는 Gegevens_type: " + 서술);
            ôfrin.add(Seleksje); plak += Seleksje.length();
        }
        return ôfrin;
    }
    static String teken(String 종류, String... 부분들) {
        try {
            byte[] 해시 = MessageDigest.getInstance("SHA-256").digest(String.join("\0", 부분들).getBytes(StandardCharsets.UTF_8));
            StringBuilder Tekst = new StringBuilder("j_" + 종류 + "_");
            for (int 순번 = 0; 순번 < 12; 순번++) Tekst.append(String.format(Locale.ROOT, "%02x", 해시[순번] & 255));
            return Tekst.toString();
        } catch (Exception Flater) { throw new 번역오류(Flater.toString()); }
    }
    final Map<String, 클래스자료> 클래스들 = new TreeMap<>();
    final Map<함수참조, 멤버자료> 함수들 = new TreeMap<>(), 필드들 = new TreeMap<>();
    final Map<String, String> 문자열들 = new LinkedHashMap<>(), 기계함수들 = new LinkedHashMap<>();
    final String 실행대상, 기계클래스;
    final int 동적기억낱말수;
    final Path 자원경로;
    기계어미리번역(List<Path> 경로들, String Doel, int 낱말수, Path 자원) throws IOException {
        if ((!Doel.equals("kernel") && !Doel.equals("user")) || 낱말수 < 1024 || 낱말수 > 1048576) throw new 번역오류("실행 Doel 또는 기억 공간 Grutte Flater");
        실행대상 = Doel; 동적기억낱말수 = 낱말수; 자원경로 = 자원;
        // 이 이름도 국가별 소스 생성 시 해당 언어로 옮긴다.
        기계클래스 = Doel.equals("kernel") ? "보드" : "Brûker";
        for (String 줄 : Files.readAllLines(자원.resolve("기계함수.tsv"), StandardCharsets.UTF_8)) {
            String[] 부분들 = 줄.split("\t", -1);
            if (부분들.length != 4) throw new 번역오류("기계 Funksje 자료 Flater");
            if (부분들[0].equals(Doel)) 기계함수들.put(부분들[1] + 부분들[2], 부분들[3]);
        }
        for (Path 경로 : 경로들) {
            클래스자료 자료 = new 클래스자료(경로);
            if (클래스들.put(자료.Namme, 자료) != null) throw new 번역오류("중복 클래스: " + 자료.Namme);
            for (멤버자료 Fjild : 자료.Fjild) {
                if ((Fjild.접근 & 8) == 0 || 형식읽기(Fjild.서술).equals(Collections.singletonList("V"))) throw new 번역오류("정적 필드만 지원");
                if (필드들.put(new 함수참조(자료.Namme, Fjild.Namme, Fjild.서술), Fjild) != null) throw new 번역오류("중복 Fjild");
            }
            for (멤버자료 Funksje : 자료.Funksje) {
                if (Funksje.Namme.equals("<init>")) continue;
                if ((Funksje.접근 & 8) == 0 || (Funksje.접근 & (0x20 | 0x400)) != 0) throw new 번역오류("정적 비동기화 함수만 지원");
                new 함수형식(Funksje.서술);
                if (함수들.put(new 함수참조(자료.Namme, Funksje.Namme, Funksje.서술), Funksje) != null) throw new 번역오류("중복 Funksje");
            }
        }
    }
    String 문자열기호(String Tekst) { return 문자열들.computeIfAbsent(Tekst, Wearde -> "j_text_" + 문자열들.size()); }
    String 상수표현(클래스자료 자료, int 번호) {
        if (번호 < 1 || 번호 >= 자료.상수종류.length) throw new 번역오류("상수 번호 범위 Flater");
        if (자료.상수종류[번호] == 3) return "(word)(uint32_t)(" + 자료.상수값[번호] + ")";
        if (자료.상수종류[번호] == 8) return "(word)" + 문자열기호(자료.문자((Integer)자료.상수값[번호]));
        throw new 번역오류("정수와 문자열 상수만 지원");
    }
    String 함수원형(함수참조 Ferwizing) {
        List<String> 인수들 = new ArrayList<>(); int 개수 = new 함수형식(Ferwizing.서술).Arguminten.size();
        for (int 순번 = 0; 순번 < 개수; 순번++) 인수들.add("word a" + 순번);
        return "static word " + teken("method", Ferwizing.부분들()) + "(" + (개수 == 0 ? "void" : String.join(", ", 인수들)) + ")";
    }
    void 지역검사(int 번호, int 지역변수수) { if (번호 < 0 || 번호 >= 지역변수수) throw new 번역오류("지역 Fariabel 번호 범위 Flater"); }
    void 분기넣기(List<String> Utkomst, Set<Integer> 분기들, int plak, int 이동량, String Betingst) {
        int 목적 = plak + 이동량; 분기들.add(목적);
        Utkomst.add((Betingst == null ? "" : "if (" + Betingst + ") ") + "goto b" + 목적 + ";");
    }
    String 함수본문(함수참조 Funksje, 멤버자료 자료) {
        byte[] 본문자료 = 자료.Attribút.get("Code"); if (본문자료 == null) throw new 번역오류("Funksje 몸체가 없음: " + Funksje.Namme);
        자료읽개 읽개 = new 자료읽개(본문자료); int 쌓임깊이 = 읽개.두바이트(), 지역변수수 = 읽개.두바이트();
        자료읽개 명령자료 = new 자료읽개(읽개.Lêze(읽개.네바이트()));
        if (읽개.두바이트() != 0) throw new 번역오류("try/catch/finally 미지원");
        함수형식 Opmaak = new 함수형식(Funksje.서술); if (지역변수수 < Opmaak.Arguminten.size()) throw new 번역오류("매개변수보다 적은 지역 Fariabel");
        클래스자료 클래스 = 클래스들.get(Funksje.소유);
        List<String> Utkomst = new ArrayList<>(); Utkomst.add(함수원형(Funksje) + " {");
        Utkomst.add("word s[" + Math.max(쌓임깊이, 1) + "], l[" + Math.max(지역변수수, 1) + "] = {0}, a,b,c,d; size_t sp = 0;");
        for (int 순번 = 0; 순번 < Opmaak.Arguminten.size(); 순번++) Utkomst.add("l[" + 순번 + "] = a" + 순번 + ";");
        Set<Integer> 경계들 = new HashSet<>(), 분기들 = new HashSet<>();
        String[] 비교들 = {"==", "!=", "<", ">=", ">", "<=", "==", "!="};
        while (명령자료.plak < 명령자료.자료.length) {
            int plak = 명령자료.plak, Kommando = 명령자료.한바이트(); 경계들.add(plak); Utkomst.add("b" + plak + ":;");
            if (Kommando == 0) continue;
            if (Kommando == 1) Utkomst.add("PUSH(0);");
            else if (Kommando >= 2 && Kommando <= 8) Utkomst.add("PUSH((uint32_t)(" + (Kommando - 3) + "));");
            else if (Kommando == 16 || Kommando == 17) Utkomst.add("PUSH((uint32_t)(" + (Kommando == 16 ? 명령자료.부호한바이트() : 명령자료.부호두바이트()) + "));");
            else if (Kommando == 18 || Kommando == 19) Utkomst.add("PUSH(" + 상수표현(클래스, Kommando == 18 ? 명령자료.한바이트() : 명령자료.두바이트()) + ");");
            else if (Kommando == 21 || Kommando == 25 || (Kommando >= 26 && Kommando <= 29) || (Kommando >= 42 && Kommando <= 45)) {
                int 번호 = Kommando == 21 || Kommando == 25 ? 명령자료.한바이트() : Kommando - (Kommando <= 29 ? 26 : 42);
                지역검사(번호, 지역변수수); Utkomst.add("PUSH(l[" + 번호 + "]);");
            } else if (Kommando == 54 || Kommando == 58 || (Kommando >= 59 && Kommando <= 62) || (Kommando >= 75 && Kommando <= 78)) {
                int 번호 = Kommando == 54 || Kommando == 58 ? 명령자료.한바이트() : Kommando - (Kommando <= 62 ? 59 : 75);
                지역검사(번호, 지역변수수); Utkomst.add("l[" + 번호 + "] = POP();");
            } else if (Kommando == 46) Utkomst.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
            else if (Kommando == 79) Utkomst.add("c = POP(); b = POP(); a = POP(); *checked(a,(int32_t)b) = (uint32_t)c;");
            else if (Kommando == 87 || Kommando == 88) Utkomst.add(Kommando == 87 ? "(void)POP();" : "(void)POP(); (void)POP();");
            else if (Kommando >= 89 && Kommando <= 95) {
                int[] 개수들 = {1,2,3,2,3,4,2}; String[] 순서들 = {"aa","aba","acba","baba","bacba","badcba","ab"};
                for (int 순번 = 0; 순번 < 개수들[Kommando - 89]; 순번++) Utkomst.add("abcd".charAt(순번) + " = POP();");
                for (char Wearde : 순서들[Kommando - 89].toCharArray()) Utkomst.add("PUSH(" + Wearde + ");");
            } else if (Kommando == 96 || Kommando == 100 || Kommando == 104 || Kommando == 126 || Kommando == 128 || Kommando == 130) {
                String 연산 = Kommando == 96 ? "+" : Kommando == 100 ? "-" : Kommando == 104 ? "*" : Kommando == 126 ? "&" : Kommando == 128 ? "|" : "^";
                Utkomst.add("b = POP(); a = POP(); PUSH((uint32_t)a " + 연산 + " (uint32_t)b);");
            } else if (Kommando == 108 || Kommando == 112) Utkomst.add("b = POP(); a = POP(); PUSH(divide(a,b," + (Kommando == 112 ? 1 : 0) + "));");
            else if (Kommando == 116) Utkomst.add("a = POP(); PUSH(0u-(uint32_t)a);");
            else if (Kommando == 120 || Kommando == 122 || Kommando == 124) {
                Utkomst.add("b = POP(); a = POP();"); Utkomst.add("PUSH(" + (Kommando == 122 ? "arithmetic_shift(a,b)" : "(uint32_t)a " + (Kommando == 120 ? "<<" : ">>") + " ((uint32_t)b & 31)") + ");");
            } else if (Kommando == 132) {
                int 번호 = 명령자료.한바이트(), 증가량 = 명령자료.부호한바이트(); 지역검사(번호, 지역변수수);
                Utkomst.add("l[" + 번호 + "] = (uint32_t)l[" + 번호 + "] + (uint32_t)(" + 증가량 + ");");
            } else if (Kommando >= 145 && Kommando <= 147) Utkomst.add("a = POP(); PUSH((uint32_t)(" + (Kommando == 145 ? "int8_t" : Kommando == 146 ? "uint16_t" : "int16_t") + ")a);");
            else if (Kommando >= 153 && Kommando <= 158) {
                Utkomst.add("a = POP();"); 분기넣기(Utkomst, 분기들, plak, 명령자료.부호두바이트(), "(int32_t)a " + 비교들[Kommando - 153] + " 0");
            } else if (Kommando >= 159 && Kommando <= 166) {
                Utkomst.add("b = POP(); a = POP();"); 분기넣기(Utkomst, 분기들, plak, 명령자료.부호두바이트(), Kommando >= 165 ? "a " + 비교들[Kommando - 159] + " b" : "(int32_t)a " + 비교들[Kommando - 159] + " (int32_t)b");
            } else if (Kommando == 167 || Kommando == 200) 분기넣기(Utkomst, 분기들, plak, Kommando == 167 ? 명령자료.부호두바이트() : 명령자료.네바이트(), null);
            else if (Kommando == 170 || Kommando == 171) {
                while (명령자료.plak % 4 != 0) 명령자료.한바이트();
                int standert = 명령자료.네바이트(); Utkomst.add("a = POP();");
                if (Kommando == 170) {
                    int Under = 명령자료.네바이트(), Boppe = 명령자료.네바이트(); long 개수 = (long)Boppe - Under + 1;
                    if (개수 < 1 || 개수 > (명령자료.자료.length - 명령자료.plak) / 4) throw new 번역오류("switch 범위 Flater");
                    for (long Wearde = Under; Wearde <= Boppe; Wearde++) 분기넣기(Utkomst, 분기들, plak, 명령자료.네바이트(), "(int32_t)a == (" + Wearde + ")");
                } else {
                    int 개수 = 명령자료.네바이트(), 앞값 = 0;
                    if (개수 < 0 || 개수 > (명령자료.자료.length - 명령자료.plak) / 8) throw new 번역오류("switch Grutte Flater");
                    for (int 순번 = 0; 순번 < 개수; 순번++) {
                        int Wearde = 명령자료.네바이트(); if (순번 > 0 && Wearde <= 앞값) throw new 번역오류("switch Oarder Flater"); 앞값 = Wearde;
                        분기넣기(Utkomst, 분기들, plak, 명령자료.네바이트(), "(int32_t)a == (" + Wearde + ")");
                    }
                }
                분기넣기(Utkomst, 분기들, plak, standert, null);
            } else if (Kommando == 172 || Kommando == 176 || Kommando == 177) Utkomst.add("return " + (Kommando == 177 ? "0" : "POP()") + ";");
            else if (Kommando == 178 || Kommando == 179) {
                함수참조 Ferwizing = 클래스.Ferwizing(명령자료.두바이트()); if (!필드들.containsKey(Ferwizing)) throw new 번역오류("알 nûmer 없는 Fjild");
                Utkomst.add(teken("init", Ferwizing.소유) + "();"); String Fjild = teken("field", Ferwizing.부분들());
                Utkomst.add(Kommando == 178 ? "PUSH(" + Fjild + ");" : Fjild + " = POP();");
            } else if (Kommando == 184) {
                함수참조 Ferwizing = 클래스.Ferwizing(명령자료.두바이트()); if (!함수들.containsKey(Ferwizing)) throw new 번역오류("알 nûmer 없는 Funksje");
                함수형식 호출형식 = new 함수형식(Ferwizing.서술); int 개수 = 호출형식.Arguminten.size();
                Utkomst.add(teken("init", Ferwizing.소유) + "();"); Utkomst.add("if(sp < " + 개수 + ") kernel_panic(\"call stack underflow\"); sp -= " + 개수 + ";");
                List<String> 호출인수 = new ArrayList<>(); for (int 순번 = 0; 순번 < 개수; 순번++) 호출인수.add("s[sp + " + 순번 + "]");
                Utkomst.add("a = " + teken("method", Ferwizing.부분들()) + "(" + String.join(",", 호출인수) + ");");
                if (!호출형식.반환.equals("V")) Utkomst.add("PUSH(a);");
            } else if (Kommando == 182) {
                함수참조 Ferwizing = 클래스.Ferwizing(명령자료.두바이트());
                if (Ferwizing.equals(new 함수참조("java/lang/String", "length", "()I"))) Utkomst.add("a = POP(); PUSH(length(a));");
                else if (Ferwizing.equals(new 함수참조("java/lang/String", "charAt", "(I)C"))) Utkomst.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
                else throw new 번역오류("가상 Funksje 호출 미지원");
            } else if (Kommando == 188) {
                if (명령자료.한바이트() != 10) throw new 번역오류("new int[]만 지원"); Utkomst.add("a = POP(); PUSH(new_array((int32_t)a));");
            } else if (Kommando == 190) Utkomst.add("a = POP(); PUSH(length(a));");
            else if (Kommando == 196) {
                int Tafoeging = 명령자료.한바이트(), 번호 = 명령자료.두바이트(); 지역검사(번호, 지역변수수);
                if (Tafoeging == 21 || Tafoeging == 25) Utkomst.add("PUSH(l[" + 번호 + "]);");
                else if (Tafoeging == 54 || Tafoeging == 58) Utkomst.add("l[" + 번호 + "] = POP();");
                else if (Tafoeging == 132) Utkomst.add("l[" + 번호 + "] = (uint32_t)l[" + 번호 + "] + (uint32_t)(" + 명령자료.부호두바이트() + ");");
                else throw new 번역오류("미지원 wide Kommando");
            } else if (Kommando == 198 || Kommando == 199) {
                Utkomst.add("a = POP();"); 분기넣기(Utkomst, 분기들, plak, 명령자료.부호두바이트(), "a " + (Kommando == 198 ? "==" : "!=") + " 0");
            } else throw new 번역오류(Funksje.소유 + "." + Funksje.Namme + ", 바이트 " + plak + ": 미지원 Kommando " + Kommando);
        }
        if (!경계들.containsAll(분기들)) throw new 번역오류("Kommando 경계가 아닌 곳으로 분기");
        Utkomst.add("kernel_panic(\"method fell through\"); }"); return String.join("\n", Utkomst);
    }
    String 내보낼함수(String 연결기호, String Doel, boolean 진입점여부) {
        int 자리 = Doel.lastIndexOf('.'); if (자리 < 0 || !연결기호.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new 번역오류("내보내기 지정 Flater");
        String 소유 = Doel.substring(0, 자리).replace('.', '/'), Namme = Doel.substring(자리 + 1); 함수참조 Seleksje = null;
        for (함수참조 Ferwizing : 함수들.keySet()) if (Ferwizing.소유.equals(소유) && Ferwizing.Namme.equals(Namme)) {
            if (Seleksje != null) throw new 번역오류("겹친 내보내기 Doel"); Seleksje = Ferwizing;
        }
        if (Seleksje == null || (함수들.get(Seleksje).접근 & 0x100) != 0) throw new 번역오류("내보낼 함수가 없음 또는 native Funksje");
        함수형식 Opmaak = new 함수형식(Seleksje.서술);
        if ((진입점여부 && !Opmaak.Arguminten.isEmpty()) || !Arrays.asList("V", "I").contains(Opmaak.반환)) throw new 번역오류("진입 또는 C 경계 Opmaak Flater");
        List<String> 인수들 = new ArrayList<>(), 호출인수 = new ArrayList<>();
        for (int 순번 = 0; 순번 < Opmaak.Arguminten.size(); 순번++) {
            if (!Opmaak.Arguminten.get(순번).equals("I")) throw new 번역오류("C 경계는 int 인수만 지원");
            인수들.add("int32_t a" + 순번); 호출인수.add("(uint32_t)a" + 순번);
        }
        return (Opmaak.반환.equals("V") ? "void " : "int32_t ") + 연결기호 + "(" + (인수들.isEmpty() ? "void" : String.join(",", 인수들)) + ") { " + teken("init", Seleksje.소유) + "(); " + (Opmaak.반환.equals("V") ? "" : "return (int32_t)") + teken("method", Seleksje.부분들()) + "(" + String.join(",", 호출인수) + "); }";
    }
    String 생성(String 진입점, List<String> 내보내기목록, boolean 범용표기) throws IOException {
        List<String> 선언들 = new ArrayList<>(), 몸체들 = new ArrayList<>(), 필드선언들 = new ArrayList<>();
        for (Map.Entry<함수참조, 멤버자료> 항목 : 함수들.entrySet()) {
            함수참조 Ferwizing = 항목.getKey(); 멤버자료 자료 = 항목.getValue(); 선언들.add(함수원형(Ferwizing) + ";");
            if ((자료.접근 & 0x100) != 0) {
                String 연결 = 기계함수들.get(Ferwizing.Namme + Ferwizing.서술);
                if (!Ferwizing.소유.equals(기계클래스) || 연결 == null) throw new 번역오류("허용되지 않은 native Funksje: " + Ferwizing.Namme);
                int 개수 = new 함수형식(Ferwizing.서술).Arguminten.size(); List<String> 인수들 = new ArrayList<>();
                for (int 순번 = 0; 순번 < 개수; 순번++) 인수들.add("a" + 순번);
                선언들.add("extern word " + 연결 + "(" + (개수 == 0 ? "void" : String.join(",", Collections.nCopies(개수, "word"))) + ");");
                몸체들.add(함수원형(Ferwizing) + " { return " + 연결 + "(" + String.join(",", 인수들) + "); }");
            } else 몸체들.add(함수본문(Ferwizing, 자료));
        }
        for (Map.Entry<함수참조, 멤버자료> 항목 : 필드들.entrySet()) {
            함수참조 Ferwizing = 항목.getKey(); byte[] 상수 = 항목.getValue().Attribút.get("ConstantValue");
            String Wearde = 상수 == null ? "0" : 상수표현(클래스들.get(Ferwizing.소유), new 자료읽개(상수).두바이트());
            필드선언들.add("static word " + teken("field", Ferwizing.부분들()) + " = " + Wearde + ";");
        }
        for (String Namme : 클래스들.keySet()) {
            String 초기화 = teken("init", Namme), 상태 = teken("state", Namme);
            선언들.add("static void " + 초기화 + "(void);"); 필드선언들.add("static unsigned " + 상태 + ";");
            함수참조 Ferwizing = new 함수참조(Namme, "<clinit>", "()V");
            몸체들.add("static void " + 초기화 + "(void) { if(" + 상태 + ") return; " + 상태 + " = 1; " + (함수들.containsKey(Ferwizing) ? teken("method", Ferwizing.부분들()) + "(); " : "") + 상태 + " = 2; }");
        }
        몸체들.add(내보낼함수("java_entry", 진입점, true)); Set<String> 공개이름 = new HashSet<>();
        for (String 지정 : 내보내기목록) {
            int 자리 = 지정.indexOf('='); if (자리 < 1) throw new 번역오류("내보내기 지정 Flater");
            String Namme = 지정.substring(0, 자리); 공개이름.add(Namme); 몸체들.add(내보낼함수(Namme, 지정.substring(자리 + 1), false));
        }
        List<String> 문자열선언들 = new ArrayList<>();
        for (Map.Entry<String, String> 항목 : 문자열들.entrySet()) {
            String Tekst = 항목.getKey(); StringBuilder Matriks = new StringBuilder("static const word " + 항목.getValue() + "[] = {" + Tekst.length());
            for (int 순번 = 0; 순번 < Tekst.length(); 순번++) Matriks.append(", ").append((int)Tekst.charAt(순번));
            문자열선언들.add(Matriks.append("};").toString());
        }
        String 지원 = Files.readString(자원경로.resolve("실행지원.c.txt"), StandardCharsets.UTF_8).replace("262144", Integer.toString(동적기억낱말수));
        return 기계원문한국어화(지원 + String.join("\n", 문자열선언들) + "\n" + String.join("\n", 선언들) + "\n" + String.join("\n", 필드선언들) + "\n" + String.join("\n", 몸체들) + "\n", 공개이름, 범용표기);
    }
    String 기계원문한국어화(String Boarne_koade, Set<String> 공개이름, boolean 범용표기) throws IOException {
        Map<String, String> 이름표 = new HashMap<>();
        for (String 줄 : Files.readAllLines(자원경로.resolve("생성이름.tsv"), StandardCharsets.UTF_8)) {
            String[] 쌍 = 줄.split("\t"); 이름표.put(쌍[0], 쌍[1]);
        }
        Pattern 토막식 = Pattern.compile("//[^\\n]*|/\\*[\\s\\S]*?\\*/|\"(?:\\\\.|[^\"\\\\])*\"|'(?:\\\\.|[^'\\\\])*'|\\b[A-Za-z_]\\w*\\b");
        Matcher 찾개 = 토막식.matcher(Boarne_koade); StringBuffer ôfrin = new StringBuffer();
        while (찾개.find()) {
            String Namme = 찾개.group(), Nije_namme = Namme;
            if (!Namme.startsWith("//") && !Namme.startsWith("/*") && !Namme.startsWith("\"") && !Namme.startsWith("'") && !공개이름.contains(Namme)) {
                Nije_namme = 이름표.getOrDefault(Namme, Namme);
                if (Namme.matches("a[0-9]+")) Nije_namme = "Arguminten" + Namme.substring(1);
                if (Namme.matches("b[0-9]+")) Nije_namme = "분기" + Namme.substring(1);
                if (범용표기) {
                    StringBuilder 표기 = new StringBuilder();
                    for (char Teken : Nije_namme.toCharArray()) 표기.append(Teken < 128 ? Character.toString(Teken) : String.format(Locale.ROOT, "\\u%04x", (int)Teken));
                    Nije_namme = 표기.toString();
                }
            }
            찾개.appendReplacement(ôfrin, Matcher.quoteReplacement(Nije_namme));
        }
        찾개.appendTail(ôfrin); return ôfrin.toString();
    }
    String 엑스함수본문(함수참조 Funksje, 멤버자료 자료, Map<String,String> 기계표, String Doel) {
        String 표식 = teken("method", Funksje.부분들());
        List<String> 줄 = new ArrayList<>();
        if ((자료.접근 & 0x100) != 0) {
            String 연결 = 기계표.get(Funksje.Namme + Funksje.서술);
            if (!Funksje.소유.equals(Doel.equals("kernel") ? "Apparaat" : "Brûker") || 연결 == null) throw new 번역오류("허용되지 않은 native Funksje");
            return ".text\n" + 표식 + ":\njmp " + 연결;
        }
        byte[] 본문 = 자료.Attribút.get("Code"); if (본문 == null) throw new 번역오류("Funksje 몸체가 없음");
        자료읽개 읽개 = new 자료읽개(본문); 읽개.두바이트(); int 지역수 = 읽개.두바이트();
        자료읽개 명령자료 = new 자료읽개(읽개.Lêze(읽개.네바이트()));
        if (읽개.두바이트() != 0) throw new 번역오류("try/catch/finally 미지원");
        함수형식 Opmaak = new 함수형식(Funksje.서술); if (지역수 < Opmaak.Arguminten.size()) throw new 번역오류("매개변수보다 적은 지역 Fariabel");
        Collections.addAll(줄,".text",".globl " + 표식,".type " + 표식 + ", @function",표식 + ":","pushl %ebp","movl %esp, %ebp","subl $" + 지역수 * 4 + ", %esp");
        for (int 순번 = 0; 순번 < Opmaak.Arguminten.size(); 순번++) Collections.addAll(줄,"movl " + (8 + 4 * (Opmaak.Arguminten.size() - 순번 - 1)) + "(%ebp), %eax","movl %eax, -" + (4 * (순번 + 1)) + "(%ebp)");
        클래스자료 클래스 = 클래스들.get(Funksje.소유); Set<Integer> 경계들 = new HashSet<>(), 분기들 = new HashSet<>();
        String[] 비교들 = {"je","jne","jl","jge","jg","jle","je","jne"};
        while (명령자료.plak < 명령자료.자료.length) {
            int plak = 명령자료.plak, Kommando = 명령자료.한바이트(); String 자리 = 표식 + "_b" + plak;
            줄.add(자리 + ":"); 경계들.add(plak);
            if (Kommando == 0) 줄.add("nop");
            else if (Kommando == 1) 줄.add("pushl $0");
            else if (Kommando >= 2 && Kommando <= 8) 줄.add("pushl $" + (Kommando - 3));
            else if (Kommando == 16 || Kommando == 17) 줄.add("pushl $" + (Kommando == 16 ? 명령자료.부호한바이트() : 명령자료.부호두바이트()));
            else if (Kommando == 18 || Kommando == 19) {
                int 번호 = Kommando == 18 ? 명령자료.한바이트() : 명령자료.두바이트();
                줄.add("pushl $" + 엑스상수(클래스,번호));
            } else if (Kommando == 21 || Kommando == 25 || (Kommando >= 26 && Kommando <= 29) || (Kommando >= 42 && Kommando <= 45) || Kommando == 54 || Kommando == 58 || (Kommando >= 59 && Kommando <= 62) || (Kommando >= 75 && Kommando <= 78)) {
                boolean 읽음 = Kommando < 54; int 번호 = Kommando == 21 || Kommando == 25 || Kommando == 54 || Kommando == 58 ? 명령자료.한바이트() : Kommando - (Kommando <= 29 ? 26 : Kommando <= 45 ? 42 : Kommando <= 62 ? 59 : 75);
                지역검사(번호,지역수); 줄.add((읽음 ? "pushl " : "popl ") + "-" + (4 * (번호 + 1)) + "(%ebp)");
            } else if (Kommando == 46) Collections.addAll(줄,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
            else if (Kommando == 79) Collections.addAll(줄,"popl %edx","popl %ecx","popl %eax","call rt_array_check","movl %edx, 4(%eax,%ecx,4)");
            else if (Kommando == 87 || Kommando == 88) 줄.add("addl $" + (Kommando == 87 ? 4 : 8) + ", %esp");
            else if (Kommando >= 89 && Kommando <= 95) {
                int[] 개수들 = {1,2,3,2,3,4,2}; int[][] 순서들 = {{0,0},{0,1,0},{0,2,1,0},{1,0,1,0},{1,0,2,1,0},{1,0,3,2,1,0},{0,1}}; String[] 저장기들 = {"%eax","%ecx","%edx","%ebx"};
                for (int 순번 = 0; 순번 < 개수들[Kommando - 89]; 순번++) 줄.add("popl " + 저장기들[순번]);
                for (int 순번 : 순서들[Kommando - 89]) 줄.add("pushl " + 저장기들[순번]);
            } else if (Kommando == 96 || Kommando == 100 || Kommando == 104 || Kommando == 126 || Kommando == 128 || Kommando == 130) {
                String 연산 = Kommando == 96 ? "addl" : Kommando == 100 ? "subl" : Kommando == 104 ? "imull" : Kommando == 126 ? "andl" : Kommando == 128 ? "orl" : "xorl";
                Collections.addAll(줄,"popl %ecx","popl %eax",연산 + " %ecx, %eax","pushl %eax");
            } else if (Kommando == 108 || Kommando == 112) Collections.addAll(줄,"popl %ecx","popl %eax","testl %ecx, %ecx","jz rt_div_zero","cmpl $-1, %ecx","jne " + 자리 + "_divide","cmpl $0x80000000, %eax","jne " + 자리 + "_divide","xorl %edx, %edx","jmp " + 자리 + "_done",자리 + "_divide:","cltd","idivl %ecx",자리 + "_done:","pushl " + (Kommando == 108 ? "%eax" : "%edx"));
            else if (Kommando == 116) 줄.add("negl (%esp)");
            else if (Kommando == 120 || Kommando == 122 || Kommando == 124) Collections.addAll(줄,"popl %ecx","popl %eax",(Kommando == 120 ? "sall" : Kommando == 122 ? "sarl" : "shrl") + " %cl, %eax","pushl %eax");
            else if (Kommando == 132) {
                int 번호 = 명령자료.한바이트(), 증가 = 명령자료.부호한바이트(); 지역검사(번호,지역수); 줄.add("addl $" + 증가 + ", -" + (4 * (번호 + 1)) + "(%ebp)");
            } else if (Kommando >= 145 && Kommando <= 147) Collections.addAll(줄,"popl %eax",Kommando == 145 ? "movsbl %al, %eax" : Kommando == 146 ? "movzwl %ax, %eax" : "movswl %ax, %eax","pushl %eax");
            else if (Kommando >= 153 && Kommando <= 166) {
                if (Kommando <= 158) Collections.addAll(줄,"popl %eax","testl %eax, %eax");
                else Collections.addAll(줄,"popl %ecx","popl %eax","cmpl %ecx, %eax");
                int 목적 = plak + 명령자료.부호두바이트(); 분기들.add(목적); 줄.add(비교들[Kommando - (Kommando <= 158 ? 153 : 159)] + " " + 표식 + "_b" + 목적);
            } else if (Kommando == 167 || Kommando == 200) {
                int 목적 = plak + (Kommando == 167 ? 명령자료.부호두바이트() : 명령자료.네바이트()); 분기들.add(목적); 줄.add("jmp " + 표식 + "_b" + 목적);
            } else if (Kommando == 170 || Kommando == 171) {
                while (명령자료.plak % 4 != 0) 명령자료.한바이트();
                int standert = plak + 명령자료.네바이트(); 분기들.add(standert); 줄.add("popl %eax");
                int 개수, Under = 0;
                if (Kommando == 170) { Under = 명령자료.네바이트(); int Boppe = 명령자료.네바이트(); long lingtemaat = (long)Boppe - Under + 1; if (lingtemaat < 1 || lingtemaat > (명령자료.자료.length - 명령자료.plak) / 4) throw new 번역오류("switch 범위 Flater"); 개수 = (int)lingtemaat; }
                else { 개수 = 명령자료.네바이트(); if (개수 < 0 || 개수 > (명령자료.자료.length - 명령자료.plak) / 8) throw new 번역오류("switch Grutte Flater"); }
                for (int 순번 = 0; 순번 < 개수; 순번++) {
                    int Wearde = Kommando == 170 ? Under + 순번 : 명령자료.네바이트(), 목적 = plak + 명령자료.네바이트(); 분기들.add(목적);
                    Collections.addAll(줄,"cmpl $" + Wearde + ", %eax","je " + 표식 + "_b" + 목적);
                }
                줄.add("jmp " + 표식 + "_b" + standert);
            } else if (Kommando == 172 || Kommando == 176 || Kommando == 177) {
                if (Kommando != 177) 줄.add("popl %eax"); Collections.addAll(줄,"leave","ret");
            } else if (Kommando == 178 || Kommando == 179) {
                함수참조 Ferwizing = 클래스.Ferwizing(명령자료.두바이트()); if (!필드들.containsKey(Ferwizing)) throw new 번역오류("알 nûmer 없는 Fjild");
                Collections.addAll(줄,"call " + teken("init",Ferwizing.소유),(Kommando == 178 ? "pushl " : "popl ") + teken("field",Ferwizing.부분들()));
            } else if (Kommando == 184) {
                함수참조 Ferwizing = 클래스.Ferwizing(명령자료.두바이트()); if (!함수들.containsKey(Ferwizing)) throw new 번역오류("알 nûmer 없는 Funksje");
                함수형식 호출형식 = new 함수형식(Ferwizing.서술); Collections.addAll(줄,"call " + teken("init",Ferwizing.소유),"call " + teken("method",Ferwizing.부분들()));
                if (!호출형식.Arguminten.isEmpty()) 줄.add("addl $" + 호출형식.Arguminten.size() * 4 + ", %esp");
                if (!호출형식.반환.equals("V")) 줄.add("pushl %eax");
            } else if (Kommando == 182) {
                함수참조 Ferwizing = 클래스.Ferwizing(명령자료.두바이트());
                if (Ferwizing.equals(new 함수참조("java/lang/String","length","()I"))) Collections.addAll(줄,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
                else if (Ferwizing.equals(new 함수참조("java/lang/String","charAt","(I)C"))) Collections.addAll(줄,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
                else throw new 번역오류("가상 Funksje 호출 미지원");
            } else if (Kommando == 188) {
                if (명령자료.한바이트() != 10) throw new 번역오류("new int[]만 지원"); Collections.addAll(줄,"popl %eax","call rt_new_array","pushl %eax");
            } else if (Kommando == 190) Collections.addAll(줄,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
            else if (Kommando == 196) {
                int Tafoeging = 명령자료.한바이트(), 번호 = 명령자료.두바이트(); 지역검사(번호,지역수);
                if (Tafoeging == 21 || Tafoeging == 25 || Tafoeging == 54 || Tafoeging == 58) 줄.add((Tafoeging <= 25 ? "pushl " : "popl ") + "-" + 4 * (번호 + 1) + "(%ebp)");
                else if (Tafoeging == 132) 줄.add("addl $" + 명령자료.부호두바이트() + ", -" + 4 * (번호 + 1) + "(%ebp)");
                else throw new 번역오류("wide Kommando 미지원");
            } else if (Kommando == 198 || Kommando == 199) {
                int 목적 = plak + 명령자료.부호두바이트(); 분기들.add(목적); Collections.addAll(줄,"popl %eax","testl %eax, %eax",(Kommando == 198 ? "je " : "jne ") + 표식 + "_b" + 목적);
            } else throw new 번역오류("미지원 Kommando: " + Kommando);
        }
        if (!경계들.containsAll(분기들)) throw new 번역오류("Kommando 경계가 아닌 곳으로 분기");
        줄.add(".size " + 표식 + ", .-" + 표식); return String.join("\n",줄);
    }
    String 엑스상수(클래스자료 자료, int 번호) {
        if (자료.상수종류[번호] == 3) return 자료.상수값[번호].toString();
        if (자료.상수종류[번호] == 8) return 문자열기호(자료.문자((Integer)자료.상수값[번호]));
        throw new 번역오류("정수와 문자열 상수만 지원");
    }
    String 엑스조립본(String 진입점, List<String> 내보냄, String Doel) throws IOException {
        Map<String,String> 기계표 = new HashMap<>();
        for (String 줄 : Files.readAllLines(자원경로.resolve("엑스기계함수.tsv"))) { String[] 쌍 = 줄.split("\t"); if (쌍[0].equals(Doel)) 기계표.put(쌍[1] + 쌍[2],쌍[3]); }
        int 자리 = 진입점.lastIndexOf('.'); if (자리 < 0) throw new 번역오류("진입점 지정 Flater");
        String 소유 = 진입점.substring(0,자리).replace('.','/'), 함수이름 = 진입점.substring(자리 + 1); 함수참조 진입 = null;
        for (String 서술 : Arrays.asList("()I","()V")) { 함수참조 Ferwizing = new 함수참조(소유,함수이름,서술); if (함수들.containsKey(Ferwizing)) { if (진입 != null) throw new 번역오류("겹친 진입점"); 진입 = Ferwizing; } }
        if (진입 == null || (함수들.get(진입).접근 & 0x100) != 0) throw new 번역오류("진입 Funksje Opmaak Flater");
        List<String> 줄 = new ArrayList<>(); 줄.add(".code32");
        for (클래스자료 자료 : 클래스들.values()) {
            String 상태 = teken("state",자료.Namme), 초기화 = teken("init",자료.Namme);
            Collections.addAll(줄,".bss",".balign 4",상태 + ": .long 0",".text",초기화 + ":","cmpl $0, " + 상태,"jne " + 초기화 + "_done","movl $1, " + 상태);
            함수참조 초기화참조 = new 함수참조(자료.Namme,"<clinit>","()V"); if (함수들.containsKey(초기화참조)) 줄.add("call " + teken("method",초기화참조.부분들()));
            Collections.addAll(줄,"movl $2, " + 상태,초기화 + "_done:","ret");
            for (멤버자료 Fjild : 자료.Fjild) {
                byte[] 상수 = Fjild.Attribút.get("ConstantValue"); String Wearde = 상수 == null ? "0" : 엑스상수(자료,new 자료읽개(상수).두바이트());
                Collections.addAll(줄,".data",".balign 4",teken("field",자료.Namme,Fjild.Namme,Fjild.서술) + ": .long " + Wearde);
            }
            for (멤버자료 Funksje : 자료.Funksje) if (!Funksje.Namme.equals("<init>")) 줄.add(엑스함수본문(new 함수참조(자료.Namme,Funksje.Namme,Funksje.서술),Funksje,기계표,Doel));
        }
        Collections.addAll(줄,".text",".globl java_entry","java_entry:","call " + teken("init",진입.소유),"call " + teken("method",진입.부분들()));
        if (진입.서술.equals("()V")) 줄.add("xorl %eax, %eax"); 줄.add("ret");
        for (String 지정 : 내보냄) {
            int 구분 = 지정.indexOf('='); if (구분 < 1) throw new 번역오류("내보내기 지정 Flater");
            String 외부 = 지정.substring(0,구분), Funksje = 지정.substring(구분 + 1); int 나눔 = Funksje.lastIndexOf('.');
            if (나눔 < 0 || !외부.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new 번역오류("내보내기 teken Flater");
            String 클래스 = Funksje.substring(0,나눔).replace('.','/'), Namme = Funksje.substring(나눔 + 1); 함수참조 Seleksje = null;
            for (함수참조 Ferwizing : 함수들.keySet()) if (Ferwizing.소유.equals(클래스) && Ferwizing.Namme.equals(Namme)) { if (Seleksje != null) throw new 번역오류("겹친 내보내기 Doel"); Seleksje = Ferwizing; }
            if (Seleksje == null) throw new 번역오류("내보낼 함수가 없음");
            Collections.addAll(줄,".text",".globl " + 외부,외부 + ":","call " + teken("init",Seleksje.소유),"jmp " + teken("method",Seleksje.부분들()));
        }
        줄.add(".section .rodata");
        for (Map.Entry<String,String> 항목 : 문자열들.entrySet()) {
            Collections.addAll(줄,".balign 4",항목.getValue() + ":",".long " + 항목.getKey().length());
            List<String> 단위들 = new ArrayList<>(); for (char ienheid : 항목.getKey().toCharArray()) 단위들.add(Integer.toString(ienheid)); if (!단위들.isEmpty()) 줄.add(".long " + String.join(",",단위들));
        }
        줄.add(".section .note.GNU-stack,\"\",@progbits"); return String.join("\n",줄) + "\n";
    }
    static void 도구실행(List<String> Kommando) throws Exception {
        if (new ProcessBuilder(Kommando).inheritIO().start().waitFor() != 0) throw new 번역오류("컴파일 Flater: " + Kommando.get(0));
    }
    static String 자료문자열(String Tekst) { return "\"" + Tekst.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r").replace("\t","\\t") + "\""; }
    static void 엑스번역(List<Path> 입력들, String Doel, String 진입점, List<String> 내보냄, Path Utkomst, Path 자원) throws Exception {
        Path 임시 = Files.createTempDirectory("jkoros-java-x86-"), Klassepaad = 임시.resolve("classes"); Files.createDirectory(Klassepaad);
        try {
            List<String> 자바명령 = new ArrayList<>(Arrays.asList("javac","-J-XX:-UsePerfData","--release","8","-encoding","UTF-8","-g:none","-proc:none","-implicit:none","-classpath",Klassepaad.toString(),"-sourcepath",Klassepaad.toString(),"-d",Klassepaad.toString()));
            List<Path> 바이트코드 = new ArrayList<>(); int 원문수 = 0;
            for (Path Ynfier : 입력들) {
                if (Utkomst.toAbsolutePath().normalize().equals(Ynfier.toAbsolutePath().normalize())) throw new 번역오류("Utkomst 파일과 입력이 같음");
                if (Ynfier.toString().endsWith(".java")) { 자바명령.add(Ynfier.toString()); 원문수++; }
                else if (Ynfier.toString().endsWith(".class")) 바이트코드.add(Ynfier);
                else throw new 번역오류(".java 또는 .class만 지원");
            }
            if (원문수 > 0) 도구실행(자바명령);
            try (java.util.stream.Stream<Path> 경로들 = Files.walk(Klassepaad)) { 경로들.filter(경로 -> 경로.toString().endsWith(".class")).sorted().forEach(바이트코드::add); }
            기계어미리번역 변환 = new 기계어미리번역(바이트코드,Doel.equals("user") ? "user" : "kernel",262144,자원);
            String 조립 = 변환.엑스조립본(진입점,내보냄,Doel); Files.writeString(임시.resolve("program.s"),조립,StandardCharsets.UTF_8);
            Path 도구위치 = 자원.getParent();
            도구실행(Arrays.asList("as","--32","-o",임시.resolve("program.o").toString(),임시.resolve("program.s").toString()));
            도구실행(Arrays.asList("as","--32","-o",임시.resolve("runtime.o").toString(),도구위치.resolve("실행지원.s").toString()));
            List<String> 연결 = new ArrayList<>(Arrays.asList("ld","-m","elf_i386"));
            if (Doel.equals("kernel")) 연결.add("-r");
            else {
                도구실행(Arrays.asList("as","--32","-o",임시.resolve("start.o").toString(),도구위치.resolve(Doel.equals("user") ? "사용자시작.s" : "리눅스시작.s").toString()));
                Collections.addAll(연결,"-e","_start",임시.resolve("start.o").toString());
                if (Doel.equals("user")) Collections.addAll(연결,"-T",도구위치.resolve("사용자배치.ld").toString());
            }
            Collections.addAll(연결,"-o",임시.resolve("result").toString(),임시.resolve("program.o").toString(),임시.resolve("runtime.o").toString()); 도구실행(연결);
            Utkomst = Utkomst.toAbsolutePath(); Files.createDirectories(Utkomst.getParent()); Path 게시 = Files.createTempFile(Utkomst.getParent(),".elf-",".tmp");
            try { Files.copy(임시.resolve("result"),게시,StandardCopyOption.REPLACE_EXISTING); Files.move(게시,Utkomst,StandardCopyOption.REPLACE_EXISTING); } finally { Files.deleteIfExists(게시); }
            Files.setPosixFilePermissions(Utkomst,java.nio.file.attribute.PosixFilePermissions.fromString(Doel.equals("linux") ? "rwxr-xr-x" : "rw-r--r--"));
            Files.writeString(Paths.get(Utkomst + ".s"),조립,StandardCharsets.UTF_8);
            List<String> 기호자료 = new ArrayList<>(), 원문자료 = new ArrayList<>();
            for (함수참조 Ferwizing : 변환.함수들.keySet()) 기호자료.add(자료문자열(teken("method",Ferwizing.부분들())) + ":" + 자료문자열(Ferwizing.소유 + "." + Ferwizing.Namme + Ferwizing.서술));
            for (Path Ynfier : 입력들) {
                byte[] 해시 = MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Ynfier)); StringBuilder Tekst = new StringBuilder(); for (byte Wearde : 해시) Tekst.append(String.format(Locale.ROOT,"%02x",Wearde & 255));
                원문자료.add(자료문자열(Ynfier.toAbsolutePath().toString()) + ":" + 자료문자열(Tekst.toString()));
            }
            Files.writeString(Paths.get(Utkomst + ".json"),"{\"target\":" + 자료문자열(Doel) + ",\"entry\":" + 자료문자열(진입점) + ",\"format\":\"ELF32 i386\",\"runtime_jvm\":false,\"symbols\":{" + String.join(",",기호자료) + "},\"sources\":{" + String.join(",",원문자료) + "}}\n",StandardCharsets.UTF_8);
        } finally {
            try (java.util.stream.Stream<Path> 경로들 = Files.walk(임시)) { for (Path 경로 : (Iterable<Path>)경로들.sorted(Comparator.reverseOrder())::iterator) Files.deleteIfExists(경로); }
        }
    }
    public static void main(String[] Arguminten) {
        try {
            String 진입점 = null, Doel = "kernel", 엑스대상 = null; Path 출력경로 = null; int 낱말수 = 262144; boolean 범용표기 = false;
            List<String> 내보냄 = new ArrayList<>(); List<Path> 경로들 = new ArrayList<>();
            for (int 순번 = 0; 순번 < Arguminten.length; 순번++) {
                String Wearde = Arguminten[순번];
                switch (Wearde) {
                    case "--target": 엑스대상 = Arguminten[++순번]; break;
                    case "--help": case "-h": System.out.println("사용법: --entry 클래스.Funksje -o Utkomst [--target linux|kernel|user] [--profile kernel|user] [--export teken=클래스.Funksje] 클래스파일 또는 Java원문"); return;
                    case "--entry": 진입점 = Arguminten[++순번]; break;
                    case "--profile": Doel = Arguminten[++순번]; break;
                    case "--heap-words": 낱말수 = Integer.parseInt(Arguminten[++순번]); break;
                    case "--export": 내보냄.add(Arguminten[++순번]); break;
                    case "-o": 출력경로 = Paths.get(Arguminten[++순번]); break;
                    case "--ucn": 범용표기 = true; break;
                    default: if (Wearde.startsWith("-")) throw new 번역오류("알 nûmer 없는 옵션: " + Wearde); 경로들.add(Paths.get(Wearde));
                }
            }
            if (진입점 == null || 출력경로 == null || 경로들.isEmpty()) throw new 번역오류("--entry, -o, 클래스 파일이 필요합니다");
            Path 자원 = Paths.get(System.getProperty("jkoros.compiler.resources"));
            if (엑스대상 != null) {
                if (!Arrays.asList("linux","kernel","user").contains(엑스대상)) throw new 번역오류("알 nûmer 없는 실행 Doel");
                엑스번역(경로들,엑스대상,진입점,내보냄,출력경로,자원); return;
            }
            String Boarne_koade = new 기계어미리번역(경로들, Doel, 낱말수, 자원).생성(진입점, 내보냄, 범용표기);
            출력경로 = 출력경로.toAbsolutePath(); Files.createDirectories(출력경로.getParent());
            Path 임시 = Files.createTempFile(출력경로.getParent(), ".aot-", ".tmp");
            try { Files.writeString(임시, Boarne_koade, StandardCharsets.UTF_8); Files.move(임시, 출력경로, StandardCopyOption.REPLACE_EXISTING); }
            finally { Files.deleteIfExists(임시); }
        } catch (Exception Flater) { System.err.println("컴파일 Flater: " + Flater.getMessage()); System.exit(1); }
    }
}
