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
        번역오류(String Опис) { super(Опис); }
    }
    static final class 자료읽개 {
        final byte[] податак;
        int Положај;
        자료읽개(byte[] 입력자료) { податак = 입력자료; }
        byte[] Чита(int дужина) {
            if (дужина < 0 || дужина > податак.length - Положај) throw new 번역오류("잘린 클래스 또는 Наредба податак");
            byte[] ИСХОД = Arrays.copyOfRange(податак, Положај, Положај + дужина); Положај += дужина; return ИСХОД;
        }
        int 한바이트() { if (Положај >= податак.length) throw new 번역오류("잘린 Наредба податак"); return податак[Положај++] & 255; }
        int 두바이트() { return (한바이트() << 8) | 한바이트(); }
        int 네바이트() { return (두바이트() << 16) | 두바이트(); }
        int 부호한바이트() { return (byte) 한바이트(); }
        int 부호두바이트() { return (short) 두바이트(); }
    }
    static final class 멤버자료 {
        final int 접근;
        final String Назив, 서술;
        final Map<String, byte[]> Атрибут;
        멤버자료(int 접근값, String 이름값, String 서술값, Map<String, byte[]> 속성값) {
            접근 = 접근값; Назив = 이름값; 서술 = 서술값; Атрибут = 속성값;
        }
    }
    static final class 함수참조 implements Comparable<함수참조> {
        final String 소유, Назив, 서술;
        함수참조(String 소유값, String 이름값, String 서술값) { 소유 = 소유값; Назив = 이름값; 서술 = 서술값; }
        String[] 부분들() { return new String[]{소유, Назив, 서술}; }
        public int compareTo(함수참조 상대) {
            int 비교값 = 소유.compareTo(상대.소유);
            if (비교값 == 0) 비교값 = Назив.compareTo(상대.Назив);
            return 비교값 == 0 ? 서술.compareTo(상대.서술) : 비교값;
        }
        public boolean equals(Object 상대) { return 상대 instanceof 함수참조 && compareTo((함수참조) 상대) == 0; }
        public int hashCode() { return Objects.hash(소유, Назив, 서술); }
    }
    static final class 클래스자료 {
        final int[] 상수종류;
        final Object[] 상수값;
        final String Назив;
        final List<멤버자료> Поље, Функција;
        클래스자료(Path ПУТАЊА) throws IOException {
            자료읽개 읽개 = new 자료읽개(Files.readAllBytes(ПУТАЊА));
            if (읽개.네바이트() != 0xcafebabe) throw new 번역오류("Java 클래스 표식이 아님");
            읽개.Чита(4);
            int 개수 = 읽개.두바이트(); 상수종류 = new int[개수]; 상수값 = new Object[개수];
            for (int 순번 = 1; 순번 < 개수; 순번++) {
                int 종류 = 읽개.한바이트(); 상수종류[순번] = 종류;
                switch (종류) {
                    case 1:
                        int дужина = 읽개.두바이트();
                        byte[] 문자자료 = 읽개.Чита(дужина), 길이붙인자료 = new byte[дужина + 2];
                        길이붙인자료[0] = (byte)(дужина >> 8); 길이붙인자료[1] = (byte)дужина;
                        System.arraycopy(문자자료, 0, 길이붙인자료, 2, дужина);
                        상수값[순번] = new DataInputStream(new ByteArrayInputStream(길이붙인자료)).readUTF(); break;
                    case 3: 상수값[순번] = 읽개.네바이트(); break;
                    case 4: 읽개.Чита(4); break;
                    case 5: case 6: 읽개.Чита(8); 순번++; break;
                    case 7: case 8: case 16: 상수값[순번] = 읽개.두바이트(); break;
                    case 9: case 10: case 11: case 12: case 18:
                        상수값[순번] = new int[]{읽개.두바이트(), 읽개.두바이트()}; break;
                    case 15: 상수값[순번] = new int[]{읽개.한바이트(), 읽개.두바이트()}; break;
                    default: throw new 번역오류("지원하지 않는 상수 종류: " + 종류);
                }
            }
            읽개.두바이트(); Назив = 클래스명(읽개.두바이트());
            if (!클래스명(읽개.두바이트()).equals("java/lang/Object") || 읽개.두바이트() != 0)
                throw new 번역오류(Назив + ": 상속 및 인터페이스 미지원");
            Поље = 멤버읽기(읽개); Функција = 멤버읽기(읽개); 속성읽기(읽개);
            if (읽개.Положај != 읽개.податак.length) throw new 번역오류("클래스 뒤에 남은 податак");
        }
        String 문자(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] != 1) throw new 번역오류("문자 상수 번호 ГРЕШКА");
            return (String) 상수값[번호];
        }
        String 클래스명(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] != 7) throw new 번역오류("클래스 Референца ГРЕШКА");
            return 문자((Integer)상수값[번호]);
        }
        함수참조 Референца(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] < 9 || 상수종류[번호] > 11) throw new 번역오류("멤버 Референца ГРЕШКА");
            int[] 쌍 = (int[])상수값[번호], 이름쌍 = (int[])상수값[쌍[1]];
            return new 함수참조(클래스명(쌍[0]), 문자(이름쌍[0]), 문자(이름쌍[1]));
        }
        Map<String, byte[]> 속성읽기(자료읽개 읽개) {
            Map<String, byte[]> ИСХОД = new LinkedHashMap<>();
            int 개수 = 읽개.두바이트();
            for (int 순번 = 0; 순번 < 개수; 순번++) {
                String 속성이름 = 문자(읽개.두바이트()); byte[] Вредност = 읽개.Чита(읽개.네바이트());
                if (ИСХОД.put(속성이름, Вредност) != null) throw new 번역오류("겹친 Атрибут: " + 속성이름);
            }
            return ИСХОД;
        }
        List<멤버자료> 멤버읽기(자료읽개 읽개) {
            List<멤버자료> ИСХОД = new ArrayList<>(); int 개수 = 읽개.두바이트();
            for (int 순번 = 0; 순번 < 개수; 순번++) {
                int 접근 = 읽개.두바이트(); String 함수이름 = 문자(읽개.두바이트()), 서술 = 문자(읽개.두바이트());
                ИСХОД.add(new 멤버자료(접근, 함수이름, 서술, 속성읽기(읽개)));
            }
            return ИСХОД;
        }
    }
    static final class 함수형식 {
        final List<String> Аргументи = new ArrayList<>();
        final String 반환;
        함수형식(String 서술) {
            if (!서술.startsWith("(")) throw new 번역오류("Функција 서술 ГРЕШКА: " + 서술);
            int 끝 = 서술.indexOf(')'); if (끝 < 0) throw new 번역오류("Функција 서술 ГРЕШКА: " + 서술);
            Аргументи.addAll(형식읽기(서술.substring(1, 끝)));
            List<String> 반환들 = 형식읽기(서술.substring(끝 + 1));
            if (Аргументи.contains("V") || 반환들.size() != 1) throw new 번역오류("Функција 서술 ГРЕШКА: " + 서술);
            반환 = 반환들.get(0);
        }
    }
    static List<String> 형식읽기(String 서술) {
        List<String> ИСХОД = new ArrayList<>();
        String[] 허용형식 = {"Ljava/lang/String;", "[I", "I", "Z", "B", "C", "S", "V"};
        for (int Положај = 0; Положај < 서술.length();) {
            String Избор = null;
            for (String 형식 : 허용형식) if (서술.startsWith(형식, Положај)) { Избор = 형식; break; }
            if (Избор == null) throw new 번역오류("지원하지 않는 자료형: " + 서술);
            ИСХОД.add(Избор); Положај += Избор.length();
        }
        return ИСХОД;
    }
    static String симбол(String 종류, String... 부분들) {
        try {
            byte[] 해시 = MessageDigest.getInstance("SHA-256").digest(String.join("\0", 부분들).getBytes(StandardCharsets.UTF_8));
            StringBuilder Текст = new StringBuilder("j_" + 종류 + "_");
            for (int 순번 = 0; 순번 < 12; 순번++) Текст.append(String.format(Locale.ROOT, "%02x", 해시[순번] & 255));
            return Текст.toString();
        } catch (Exception ГРЕШКА) { throw new 번역오류(ГРЕШКА.toString()); }
    }
    final Map<String, 클래스자료> 클래스들 = new TreeMap<>();
    final Map<함수참조, 멤버자료> 함수들 = new TreeMap<>(), 필드들 = new TreeMap<>();
    final Map<String, String> 문자열들 = new LinkedHashMap<>(), 기계함수들 = new LinkedHashMap<>();
    final String 실행대상, 기계클래스;
    final int 동적기억낱말수;
    final Path 자원경로;
    기계어미리번역(List<Path> 경로들, String Мета, int 낱말수, Path 자원) throws IOException {
        if ((!Мета.equals("kernel") && !Мета.equals("user")) || 낱말수 < 1024 || 낱말수 > 1048576) throw new 번역오류("실행 Мета 또는 기억 공간 Величина ГРЕШКА");
        실행대상 = Мета; 동적기억낱말수 = 낱말수; 자원경로 = 자원;
        // 이 이름도 국가별 소스 생성 시 해당 언어로 옮긴다.
        기계클래스 = Мета.equals("kernel") ? "보드" : "Корисник";
        for (String Ред : Files.readAllLines(자원.resolve("기계함수.tsv"), StandardCharsets.UTF_8)) {
            String[] 부분들 = Ред.split("\t", -1);
            if (부분들.length != 4) throw new 번역오류("기계 Функција податак ГРЕШКА");
            if (부분들[0].equals(Мета)) 기계함수들.put(부분들[1] + 부분들[2], 부분들[3]);
        }
        for (Path ПУТАЊА : 경로들) {
            클래스자료 податак = new 클래스자료(ПУТАЊА);
            if (클래스들.put(податак.Назив, податак) != null) throw new 번역오류("중복 클래스: " + податак.Назив);
            for (멤버자료 Поље : податак.Поље) {
                if ((Поље.접근 & 8) == 0 || 형식읽기(Поље.서술).equals(Collections.singletonList("V"))) throw new 번역오류("Статично 필드만 지원");
                if (필드들.put(new 함수참조(податак.Назив, Поље.Назив, Поље.서술), Поље) != null) throw new 번역오류("중복 Поље");
            }
            for (멤버자료 Функција : податак.Функција) {
                if (Функција.Назив.equals("<init>")) continue;
                if ((Функција.접근 & 8) == 0 || (Функција.접근 & (0x20 | 0x400)) != 0) throw new 번역오류("Статично 비동기화 함수만 지원");
                new 함수형식(Функција.서술);
                if (함수들.put(new 함수참조(податак.Назив, Функција.Назив, Функција.서술), Функција) != null) throw new 번역오류("중복 Функција");
            }
        }
    }
    String 문자열기호(String Текст) { return 문자열들.computeIfAbsent(Текст, Вредност -> "j_text_" + 문자열들.size()); }
    String 상수표현(클래스자료 податак, int 번호) {
        if (번호 < 1 || 번호 >= податак.상수종류.length) throw new 번역오류("상수 번호 범위 ГРЕШКА");
        if (податак.상수종류[번호] == 3) return "(word)(uint32_t)(" + податак.상수값[번호] + ")";
        if (податак.상수종류[번호] == 8) return "(word)" + 문자열기호(податак.문자((Integer)податак.상수값[번호]));
        throw new 번역오류("정수와 문자열 상수만 지원");
    }
    String 함수원형(함수참조 Референца) {
        List<String> 인수들 = new ArrayList<>(); int 개수 = new 함수형식(Референца.서술).Аргументи.size();
        for (int 순번 = 0; 순번 < 개수; 순번++) 인수들.add("word a" + 순번);
        return "static word " + симбол("method", Референца.부분들()) + "(" + (개수 == 0 ? "void" : String.join(", ", 인수들)) + ")";
    }
    void 지역검사(int 번호, int 지역변수수) { if (번호 < 0 || 번호 >= 지역변수수) throw new 번역오류("지역 Променљива 번호 범위 ГРЕШКА"); }
    void 분기넣기(List<String> Излаз, Set<Integer> 분기들, int Положај, int 이동량, String Услов) {
        int 목적 = Положај + 이동량; 분기들.add(목적);
        Излаз.add((Услов == null ? "" : "if (" + Услов + ") ") + "goto b" + 목적 + ";");
    }
    String 함수본문(함수참조 Функција, 멤버자료 податак) {
        byte[] 본문자료 = податак.Атрибут.get("Code"); if (본문자료 == null) throw new 번역오류("Функција 몸체가 없음: " + Функција.Назив);
        자료읽개 읽개 = new 자료읽개(본문자료); int 쌓임깊이 = 읽개.두바이트(), 지역변수수 = 읽개.두바이트();
        자료읽개 명령자료 = new 자료읽개(읽개.Чита(읽개.네바이트()));
        if (읽개.두바이트() != 0) throw new 번역오류("try/catch/finally 미지원");
        함수형식 형식 = new 함수형식(Функција.서술); if (지역변수수 < 형식.Аргументи.size()) throw new 번역오류("매개변수보다 적은 지역 Променљива");
        클래스자료 클래스 = 클래스들.get(Функција.소유);
        List<String> Излаз = new ArrayList<>(); Излаз.add(함수원형(Функција) + " {");
        Излаз.add("word s[" + Math.max(쌓임깊이, 1) + "], l[" + Math.max(지역변수수, 1) + "] = {0}, a,b,c,d; size_t sp = 0;");
        for (int 순번 = 0; 순번 < 형식.Аргументи.size(); 순번++) Излаз.add("l[" + 순번 + "] = a" + 순번 + ";");
        Set<Integer> 경계들 = new HashSet<>(), 분기들 = new HashSet<>();
        String[] 비교들 = {"==", "!=", "<", ">=", ">", "<=", "==", "!="};
        while (명령자료.Положај < 명령자료.податак.length) {
            int Положај = 명령자료.Положај, Наредба = 명령자료.한바이트(); 경계들.add(Положај); Излаз.add("b" + Положај + ":;");
            if (Наредба == 0) continue;
            if (Наредба == 1) Излаз.add("PUSH(0);");
            else if (Наредба >= 2 && Наредба <= 8) Излаз.add("PUSH((uint32_t)(" + (Наредба - 3) + "));");
            else if (Наредба == 16 || Наредба == 17) Излаз.add("PUSH((uint32_t)(" + (Наредба == 16 ? 명령자료.부호한바이트() : 명령자료.부호두바이트()) + "));");
            else if (Наредба == 18 || Наредба == 19) Излаз.add("PUSH(" + 상수표현(클래스, Наредба == 18 ? 명령자료.한바이트() : 명령자료.두바이트()) + ");");
            else if (Наредба == 21 || Наредба == 25 || (Наредба >= 26 && Наредба <= 29) || (Наредба >= 42 && Наредба <= 45)) {
                int 번호 = Наредба == 21 || Наредба == 25 ? 명령자료.한바이트() : Наредба - (Наредба <= 29 ? 26 : 42);
                지역검사(번호, 지역변수수); Излаз.add("PUSH(l[" + 번호 + "]);");
            } else if (Наредба == 54 || Наредба == 58 || (Наредба >= 59 && Наредба <= 62) || (Наредба >= 75 && Наредба <= 78)) {
                int 번호 = Наредба == 54 || Наредба == 58 ? 명령자료.한바이트() : Наредба - (Наредба <= 62 ? 59 : 75);
                지역검사(번호, 지역변수수); Излаз.add("l[" + 번호 + "] = POP();");
            } else if (Наредба == 46) Излаз.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
            else if (Наредба == 79) Излаз.add("c = POP(); b = POP(); a = POP(); *checked(a,(int32_t)b) = (uint32_t)c;");
            else if (Наредба == 87 || Наредба == 88) Излаз.add(Наредба == 87 ? "(void)POP();" : "(void)POP(); (void)POP();");
            else if (Наредба >= 89 && Наредба <= 95) {
                int[] 개수들 = {1,2,3,2,3,4,2}; String[] 순서들 = {"aa","aba","acba","baba","bacba","badcba","ab"};
                for (int 순번 = 0; 순번 < 개수들[Наредба - 89]; 순번++) Излаз.add("abcd".charAt(순번) + " = POP();");
                for (char Вредност : 순서들[Наредба - 89].toCharArray()) Излаз.add("PUSH(" + Вредност + ");");
            } else if (Наредба == 96 || Наредба == 100 || Наредба == 104 || Наредба == 126 || Наредба == 128 || Наредба == 130) {
                String 연산 = Наредба == 96 ? "+" : Наредба == 100 ? "-" : Наредба == 104 ? "*" : Наредба == 126 ? "&" : Наредба == 128 ? "|" : "^";
                Излаз.add("b = POP(); a = POP(); PUSH((uint32_t)a " + 연산 + " (uint32_t)b);");
            } else if (Наредба == 108 || Наредба == 112) Излаз.add("b = POP(); a = POP(); PUSH(divide(a,b," + (Наредба == 112 ? 1 : 0) + "));");
            else if (Наредба == 116) Излаз.add("a = POP(); PUSH(0u-(uint32_t)a);");
            else if (Наредба == 120 || Наредба == 122 || Наредба == 124) {
                Излаз.add("b = POP(); a = POP();"); Излаз.add("PUSH(" + (Наредба == 122 ? "arithmetic_shift(a,b)" : "(uint32_t)a " + (Наредба == 120 ? "<<" : ">>") + " ((uint32_t)b & 31)") + ");");
            } else if (Наредба == 132) {
                int 번호 = 명령자료.한바이트(), 증가량 = 명령자료.부호한바이트(); 지역검사(번호, 지역변수수);
                Излаз.add("l[" + 번호 + "] = (uint32_t)l[" + 번호 + "] + (uint32_t)(" + 증가량 + ");");
            } else if (Наредба >= 145 && Наредба <= 147) Излаз.add("a = POP(); PUSH((uint32_t)(" + (Наредба == 145 ? "int8_t" : Наредба == 146 ? "uint16_t" : "int16_t") + ")a);");
            else if (Наредба >= 153 && Наредба <= 158) {
                Излаз.add("a = POP();"); 분기넣기(Излаз, 분기들, Положај, 명령자료.부호두바이트(), "(int32_t)a " + 비교들[Наредба - 153] + " 0");
            } else if (Наредба >= 159 && Наредба <= 166) {
                Излаз.add("b = POP(); a = POP();"); 분기넣기(Излаз, 분기들, Положај, 명령자료.부호두바이트(), Наредба >= 165 ? "a " + 비교들[Наредба - 159] + " b" : "(int32_t)a " + 비교들[Наредба - 159] + " (int32_t)b");
            } else if (Наредба == 167 || Наредба == 200) 분기넣기(Излаз, 분기들, Положај, Наредба == 167 ? 명령자료.부호두바이트() : 명령자료.네바이트(), null);
            else if (Наредба == 170 || Наредба == 171) {
                while (명령자료.Положај % 4 != 0) 명령자료.한바이트();
                int Подразумевано = 명령자료.네바이트(); Излаз.add("a = POP();");
                if (Наредба == 170) {
                    int Дно = 명령자료.네바이트(), Врх = 명령자료.네바이트(); long 개수 = (long)Врх - Дно + 1;
                    if (개수 < 1 || 개수 > (명령자료.податак.length - 명령자료.Положај) / 4) throw new 번역오류("switch 범위 ГРЕШКА");
                    for (long Вредност = Дно; Вредност <= Врх; Вредност++) 분기넣기(Излаз, 분기들, Положај, 명령자료.네바이트(), "(int32_t)a == (" + Вредност + ")");
                } else {
                    int 개수 = 명령자료.네바이트(), 앞값 = 0;
                    if (개수 < 0 || 개수 > (명령자료.податак.length - 명령자료.Положај) / 8) throw new 번역오류("switch Величина ГРЕШКА");
                    for (int 순번 = 0; 순번 < 개수; 순번++) {
                        int Вредност = 명령자료.네바이트(); if (순번 > 0 && Вредност <= 앞값) throw new 번역오류("switch 순서 ГРЕШКА"); 앞값 = Вредност;
                        분기넣기(Излаз, 분기들, Положај, 명령자료.네바이트(), "(int32_t)a == (" + Вредност + ")");
                    }
                }
                분기넣기(Излаз, 분기들, Положај, Подразумевано, null);
            } else if (Наредба == 172 || Наредба == 176 || Наредба == 177) Излаз.add("return " + (Наредба == 177 ? "0" : "POP()") + ";");
            else if (Наредба == 178 || Наредба == 179) {
                함수참조 Референца = 클래스.Референца(명령자료.두바이트()); if (!필드들.containsKey(Референца)) throw new 번역오류("알 број 없는 Поље");
                Излаз.add(симбол("init", Референца.소유) + "();"); String Поље = симбол("field", Референца.부분들());
                Излаз.add(Наредба == 178 ? "PUSH(" + Поље + ");" : Поље + " = POP();");
            } else if (Наредба == 184) {
                함수참조 Референца = 클래스.Референца(명령자료.두바이트()); if (!함수들.containsKey(Референца)) throw new 번역오류("알 број 없는 Функција");
                함수형식 호출형식 = new 함수형식(Референца.서술); int 개수 = 호출형식.Аргументи.size();
                Излаз.add(симбол("init", Референца.소유) + "();"); Излаз.add("if(sp < " + 개수 + ") kernel_panic(\"call stack underflow\"); sp -= " + 개수 + ";");
                List<String> 호출인수 = new ArrayList<>(); for (int 순번 = 0; 순번 < 개수; 순번++) 호출인수.add("s[sp + " + 순번 + "]");
                Излаз.add("a = " + симбол("method", Референца.부분들()) + "(" + String.join(",", 호출인수) + ");");
                if (!호출형식.반환.equals("V")) Излаз.add("PUSH(a);");
            } else if (Наредба == 182) {
                함수참조 Референца = 클래스.Референца(명령자료.두바이트());
                if (Референца.equals(new 함수참조("java/lang/String", "length", "()I"))) Излаз.add("a = POP(); PUSH(length(a));");
                else if (Референца.equals(new 함수참조("java/lang/String", "charAt", "(I)C"))) Излаз.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
                else throw new 번역오류("가상 Функција 호출 미지원");
            } else if (Наредба == 188) {
                if (명령자료.한바이트() != 10) throw new 번역오류("new int[]만 지원"); Излаз.add("a = POP(); PUSH(new_array((int32_t)a));");
            } else if (Наредба == 190) Излаз.add("a = POP(); PUSH(length(a));");
            else if (Наредба == 196) {
                int Проширење = 명령자료.한바이트(), 번호 = 명령자료.두바이트(); 지역검사(번호, 지역변수수);
                if (Проширење == 21 || Проширење == 25) Излаз.add("PUSH(l[" + 번호 + "]);");
                else if (Проширење == 54 || Проширење == 58) Излаз.add("l[" + 번호 + "] = POP();");
                else if (Проширење == 132) Излаз.add("l[" + 번호 + "] = (uint32_t)l[" + 번호 + "] + (uint32_t)(" + 명령자료.부호두바이트() + ");");
                else throw new 번역오류("미지원 wide Наредба");
            } else if (Наредба == 198 || Наредба == 199) {
                Излаз.add("a = POP();"); 분기넣기(Излаз, 분기들, Положај, 명령자료.부호두바이트(), "a " + (Наредба == 198 ? "==" : "!=") + " 0");
            } else throw new 번역오류(Функција.소유 + "." + Функција.Назив + ", бајт " + Положај + ": 미지원 Наредба " + Наредба);
        }
        if (!경계들.containsAll(분기들)) throw new 번역오류("Наредба 경계가 아닌 곳으로 분기");
        Излаз.add("kernel_panic(\"method fell through\"); }"); return String.join("\n", Излаз);
    }
    String 내보낼함수(String 연결기호, String Мета, boolean 진입점여부) {
        int 자리 = Мета.lastIndexOf('.'); if (자리 < 0 || !연결기호.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new 번역오류("내보내기 지정 ГРЕШКА");
        String 소유 = Мета.substring(0, 자리).replace('.', '/'), Назив = Мета.substring(자리 + 1); 함수참조 Избор = null;
        for (함수참조 Референца : 함수들.keySet()) if (Референца.소유.equals(소유) && Референца.Назив.equals(Назив)) {
            if (Избор != null) throw new 번역오류("겹친 내보내기 Мета"); Избор = Референца;
        }
        if (Избор == null || (함수들.get(Избор).접근 & 0x100) != 0) throw new 번역오류("내보낼 함수가 없음 또는 native Функција");
        함수형식 형식 = new 함수형식(Избор.서술);
        if ((진입점여부 && !형식.Аргументи.isEmpty()) || !Arrays.asList("V", "I").contains(형식.반환)) throw new 번역오류("진입 또는 C 경계 형식 ГРЕШКА");
        List<String> 인수들 = new ArrayList<>(), 호출인수 = new ArrayList<>();
        for (int 순번 = 0; 순번 < 형식.Аргументи.size(); 순번++) {
            if (!형식.Аргументи.get(순번).equals("I")) throw new 번역오류("C 경계는 int 인수만 지원");
            인수들.add("int32_t a" + 순번); 호출인수.add("(uint32_t)a" + 순번);
        }
        return (형식.반환.equals("V") ? "void " : "int32_t ") + 연결기호 + "(" + (인수들.isEmpty() ? "void" : String.join(",", 인수들)) + ") { " + симбол("init", Избор.소유) + "(); " + (형식.반환.equals("V") ? "" : "return (int32_t)") + симбол("method", Избор.부분들()) + "(" + String.join(",", 호출인수) + "); }";
    }
    String 생성(String 진입점, List<String> 내보내기목록, boolean 범용표기) throws IOException {
        List<String> 선언들 = new ArrayList<>(), 몸체들 = new ArrayList<>(), 필드선언들 = new ArrayList<>();
        for (Map.Entry<함수참조, 멤버자료> 항목 : 함수들.entrySet()) {
            함수참조 Референца = 항목.getKey(); 멤버자료 податак = 항목.getValue(); 선언들.add(함수원형(Референца) + ";");
            if ((податак.접근 & 0x100) != 0) {
                String Повежи_се = 기계함수들.get(Референца.Назив + Референца.서술);
                if (!Референца.소유.equals(기계클래스) || Повежи_се == null) throw new 번역오류("허용되지 않은 native Функција: " + Референца.Назив);
                int 개수 = new 함수형식(Референца.서술).Аргументи.size(); List<String> 인수들 = new ArrayList<>();
                for (int 순번 = 0; 순번 < 개수; 순번++) 인수들.add("a" + 순번);
                선언들.add("extern word " + Повежи_се + "(" + (개수 == 0 ? "void" : String.join(",", Collections.nCopies(개수, "word"))) + ");");
                몸체들.add(함수원형(Референца) + " { return " + Повежи_се + "(" + String.join(",", 인수들) + "); }");
            } else 몸체들.add(함수본문(Референца, податак));
        }
        for (Map.Entry<함수참조, 멤버자료> 항목 : 필드들.entrySet()) {
            함수참조 Референца = 항목.getKey(); byte[] 상수 = 항목.getValue().Атрибут.get("ConstantValue");
            String Вредност = 상수 == null ? "0" : 상수표현(클래스들.get(Референца.소유), new 자료읽개(상수).두바이트());
            필드선언들.add("static word " + симбол("field", Референца.부분들()) + " = " + Вредност + ";");
        }
        for (String Назив : 클래스들.keySet()) {
            String 초기화 = симбол("init", Назив), 상태 = симбол("state", Назив);
            선언들.add("static void " + 초기화 + "(void);"); 필드선언들.add("static unsigned " + 상태 + ";");
            함수참조 Референца = new 함수참조(Назив, "<clinit>", "()V");
            몸체들.add("static void " + 초기화 + "(void) { if(" + 상태 + ") return; " + 상태 + " = 1; " + (함수들.containsKey(Референца) ? симбол("method", Референца.부분들()) + "(); " : "") + 상태 + " = 2; }");
        }
        몸체들.add(내보낼함수("java_entry", 진입점, true)); Set<String> 공개이름 = new HashSet<>();
        for (String 지정 : 내보내기목록) {
            int 자리 = 지정.indexOf('='); if (자리 < 1) throw new 번역오류("내보내기 지정 ГРЕШКА");
            String Назив = 지정.substring(0, 자리); 공개이름.add(Назив); 몸체들.add(내보낼함수(Назив, 지정.substring(자리 + 1), false));
        }
        List<String> 문자열선언들 = new ArrayList<>();
        for (Map.Entry<String, String> 항목 : 문자열들.entrySet()) {
            String Текст = 항목.getKey(); StringBuilder Низ = new StringBuilder("static const word " + 항목.getValue() + "[] = {" + Текст.length());
            for (int 순번 = 0; 순번 < Текст.length(); 순번++) Низ.append(", ").append((int)Текст.charAt(순번));
            문자열선언들.add(Низ.append("};").toString());
        }
        String 지원 = Files.readString(자원경로.resolve("실행지원.c.txt"), StandardCharsets.UTF_8).replace("262144", Integer.toString(동적기억낱말수));
        return 기계원문한국어화(지원 + String.join("\n", 문자열선언들) + "\n" + String.join("\n", 선언들) + "\n" + String.join("\n", 필드선언들) + "\n" + String.join("\n", 몸체들) + "\n", 공개이름, 범용표기);
    }
    String 기계원문한국어화(String ИЗВОР, Set<String> 공개이름, boolean 범용표기) throws IOException {
        Map<String, String> 이름표 = new HashMap<>();
        for (String Ред : Files.readAllLines(자원경로.resolve("생성이름.tsv"), StandardCharsets.UTF_8)) {
            String[] 쌍 = Ред.split("\t"); 이름표.put(쌍[0], 쌍[1]);
        }
        Pattern 토막식 = Pattern.compile("//[^\\n]*|/\\*[\\s\\S]*?\\*/|\"(?:\\\\.|[^\"\\\\])*\"|'(?:\\\\.|[^'\\\\])*'|\\b[A-Za-z_]\\w*\\b");
        Matcher 찾개 = 토막식.matcher(ИЗВОР); StringBuffer ИСХОД = new StringBuffer();
        while (찾개.find()) {
            String Назив = 찾개.group(), Ново_име = Назив;
            if (!Назив.startsWith("//") && !Назив.startsWith("/*") && !Назив.startsWith("\"") && !Назив.startsWith("'") && !공개이름.contains(Назив)) {
                Ново_име = 이름표.getOrDefault(Назив, Назив);
                if (Назив.matches("a[0-9]+")) Ново_име = "Аргументи" + Назив.substring(1);
                if (Назив.matches("b[0-9]+")) Ново_име = "분기" + Назив.substring(1);
                if (범용표기) {
                    StringBuilder 표기 = new StringBuilder();
                    for (char Знак : Ново_име.toCharArray()) 표기.append(Знак < 128 ? Character.toString(Знак) : String.format(Locale.ROOT, "\\u%04x", (int)Знак));
                    Ново_име = 표기.toString();
                }
            }
            찾개.appendReplacement(ИСХОД, Matcher.quoteReplacement(Ново_име));
        }
        찾개.appendTail(ИСХОД); return ИСХОД.toString();
    }
    String 엑스함수본문(함수참조 Функција, 멤버자료 податак, Map<String,String> 기계표, String Мета) {
        String 표식 = симбол("method", Функција.부분들());
        List<String> Ред = new ArrayList<>();
        if ((податак.접근 & 0x100) != 0) {
            String Повежи_се = 기계표.get(Функција.Назив + Функција.서술);
            if (!Функција.소유.equals(Мета.equals("kernel") ? "Уређај" : "Корисник") || Повежи_се == null) throw new 번역오류("허용되지 않은 native Функција");
            return ".text\n" + 표식 + ":\njmp " + Повежи_се;
        }
        byte[] 본문 = податак.Атрибут.get("Code"); if (본문 == null) throw new 번역오류("Функција 몸체가 없음");
        자료읽개 읽개 = new 자료읽개(본문); 읽개.두바이트(); int 지역수 = 읽개.두바이트();
        자료읽개 명령자료 = new 자료읽개(읽개.Чита(읽개.네바이트()));
        if (읽개.두바이트() != 0) throw new 번역오류("try/catch/finally 미지원");
        함수형식 형식 = new 함수형식(Функција.서술); if (지역수 < 형식.Аргументи.size()) throw new 번역오류("매개변수보다 적은 지역 Променљива");
        Collections.addAll(Ред,".text",".globl " + 표식,".type " + 표식 + ", @function",표식 + ":","pushl %ebp","movl %esp, %ebp","subl $" + 지역수 * 4 + ", %esp");
        for (int 순번 = 0; 순번 < 형식.Аргументи.size(); 순번++) Collections.addAll(Ред,"movl " + (8 + 4 * (형식.Аргументи.size() - 순번 - 1)) + "(%ebp), %eax","movl %eax, -" + (4 * (순번 + 1)) + "(%ebp)");
        클래스자료 클래스 = 클래스들.get(Функција.소유); Set<Integer> 경계들 = new HashSet<>(), 분기들 = new HashSet<>();
        String[] 비교들 = {"je","jne","jl","jge","jg","jle","je","jne"};
        while (명령자료.Положај < 명령자료.податак.length) {
            int Положај = 명령자료.Положај, Наредба = 명령자료.한바이트(); String 자리 = 표식 + "_b" + Положај;
            Ред.add(자리 + ":"); 경계들.add(Положај);
            if (Наредба == 0) Ред.add("nop");
            else if (Наредба == 1) Ред.add("pushl $0");
            else if (Наредба >= 2 && Наредба <= 8) Ред.add("pushl $" + (Наредба - 3));
            else if (Наредба == 16 || Наредба == 17) Ред.add("pushl $" + (Наредба == 16 ? 명령자료.부호한바이트() : 명령자료.부호두바이트()));
            else if (Наредба == 18 || Наредба == 19) {
                int 번호 = Наредба == 18 ? 명령자료.한바이트() : 명령자료.두바이트();
                Ред.add("pushl $" + 엑스상수(클래스,번호));
            } else if (Наредба == 21 || Наредба == 25 || (Наредба >= 26 && Наредба <= 29) || (Наредба >= 42 && Наредба <= 45) || Наредба == 54 || Наредба == 58 || (Наредба >= 59 && Наредба <= 62) || (Наредба >= 75 && Наредба <= 78)) {
                boolean 읽음 = Наредба < 54; int 번호 = Наредба == 21 || Наредба == 25 || Наредба == 54 || Наредба == 58 ? 명령자료.한바이트() : Наредба - (Наредба <= 29 ? 26 : Наредба <= 45 ? 42 : Наредба <= 62 ? 59 : 75);
                지역검사(번호,지역수); Ред.add((읽음 ? "pushl " : "popl ") + "-" + (4 * (번호 + 1)) + "(%ebp)");
            } else if (Наредба == 46) Collections.addAll(Ред,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
            else if (Наредба == 79) Collections.addAll(Ред,"popl %edx","popl %ecx","popl %eax","call rt_array_check","movl %edx, 4(%eax,%ecx,4)");
            else if (Наредба == 87 || Наредба == 88) Ред.add("addl $" + (Наредба == 87 ? 4 : 8) + ", %esp");
            else if (Наредба >= 89 && Наредба <= 95) {
                int[] 개수들 = {1,2,3,2,3,4,2}; int[][] 순서들 = {{0,0},{0,1,0},{0,2,1,0},{1,0,1,0},{1,0,2,1,0},{1,0,3,2,1,0},{0,1}}; String[] 저장기들 = {"%eax","%ecx","%edx","%ebx"};
                for (int 순번 = 0; 순번 < 개수들[Наредба - 89]; 순번++) Ред.add("popl " + 저장기들[순번]);
                for (int 순번 : 순서들[Наредба - 89]) Ред.add("pushl " + 저장기들[순번]);
            } else if (Наредба == 96 || Наредба == 100 || Наредба == 104 || Наредба == 126 || Наредба == 128 || Наредба == 130) {
                String 연산 = Наредба == 96 ? "addl" : Наредба == 100 ? "subl" : Наредба == 104 ? "imull" : Наредба == 126 ? "andl" : Наредба == 128 ? "orl" : "xorl";
                Collections.addAll(Ред,"popl %ecx","popl %eax",연산 + " %ecx, %eax","pushl %eax");
            } else if (Наредба == 108 || Наредба == 112) Collections.addAll(Ред,"popl %ecx","popl %eax","testl %ecx, %ecx","jz rt_div_zero","cmpl $-1, %ecx","jne " + 자리 + "_divide","cmpl $0x80000000, %eax","jne " + 자리 + "_divide","xorl %edx, %edx","jmp " + 자리 + "_done",자리 + "_divide:","cltd","idivl %ecx",자리 + "_done:","pushl " + (Наредба == 108 ? "%eax" : "%edx"));
            else if (Наредба == 116) Ред.add("negl (%esp)");
            else if (Наредба == 120 || Наредба == 122 || Наредба == 124) Collections.addAll(Ред,"popl %ecx","popl %eax",(Наредба == 120 ? "sall" : Наредба == 122 ? "sarl" : "shrl") + " %cl, %eax","pushl %eax");
            else if (Наредба == 132) {
                int 번호 = 명령자료.한바이트(), 증가 = 명령자료.부호한바이트(); 지역검사(번호,지역수); Ред.add("addl $" + 증가 + ", -" + (4 * (번호 + 1)) + "(%ebp)");
            } else if (Наредба >= 145 && Наредба <= 147) Collections.addAll(Ред,"popl %eax",Наредба == 145 ? "movsbl %al, %eax" : Наредба == 146 ? "movzwl %ax, %eax" : "movswl %ax, %eax","pushl %eax");
            else if (Наредба >= 153 && Наредба <= 166) {
                if (Наредба <= 158) Collections.addAll(Ред,"popl %eax","testl %eax, %eax");
                else Collections.addAll(Ред,"popl %ecx","popl %eax","cmpl %ecx, %eax");
                int 목적 = Положај + 명령자료.부호두바이트(); 분기들.add(목적); Ред.add(비교들[Наредба - (Наредба <= 158 ? 153 : 159)] + " " + 표식 + "_b" + 목적);
            } else if (Наредба == 167 || Наредба == 200) {
                int 목적 = Положај + (Наредба == 167 ? 명령자료.부호두바이트() : 명령자료.네바이트()); 분기들.add(목적); Ред.add("jmp " + 표식 + "_b" + 목적);
            } else if (Наредба == 170 || Наредба == 171) {
                while (명령자료.Положај % 4 != 0) 명령자료.한바이트();
                int Подразумевано = Положај + 명령자료.네바이트(); 분기들.add(Подразумевано); Ред.add("popl %eax");
                int 개수, Дно = 0;
                if (Наредба == 170) { Дно = 명령자료.네바이트(); int Врх = 명령자료.네바이트(); long дужина = (long)Врх - Дно + 1; if (дужина < 1 || дужина > (명령자료.податак.length - 명령자료.Положај) / 4) throw new 번역오류("switch 범위 ГРЕШКА"); 개수 = (int)дужина; }
                else { 개수 = 명령자료.네바이트(); if (개수 < 0 || 개수 > (명령자료.податак.length - 명령자료.Положај) / 8) throw new 번역오류("switch Величина ГРЕШКА"); }
                for (int 순번 = 0; 순번 < 개수; 순번++) {
                    int Вредност = Наредба == 170 ? Дно + 순번 : 명령자료.네바이트(), 목적 = Положај + 명령자료.네바이트(); 분기들.add(목적);
                    Collections.addAll(Ред,"cmpl $" + Вредност + ", %eax","je " + 표식 + "_b" + 목적);
                }
                Ред.add("jmp " + 표식 + "_b" + Подразумевано);
            } else if (Наредба == 172 || Наредба == 176 || Наредба == 177) {
                if (Наредба != 177) Ред.add("popl %eax"); Collections.addAll(Ред,"leave","ret");
            } else if (Наредба == 178 || Наредба == 179) {
                함수참조 Референца = 클래스.Референца(명령자료.두바이트()); if (!필드들.containsKey(Референца)) throw new 번역오류("알 број 없는 Поље");
                Collections.addAll(Ред,"call " + симбол("init",Референца.소유),(Наредба == 178 ? "pushl " : "popl ") + симбол("field",Референца.부분들()));
            } else if (Наредба == 184) {
                함수참조 Референца = 클래스.Референца(명령자료.두바이트()); if (!함수들.containsKey(Референца)) throw new 번역오류("알 број 없는 Функција");
                함수형식 호출형식 = new 함수형식(Референца.서술); Collections.addAll(Ред,"call " + симбол("init",Референца.소유),"call " + симбол("method",Референца.부분들()));
                if (!호출형식.Аргументи.isEmpty()) Ред.add("addl $" + 호출형식.Аргументи.size() * 4 + ", %esp");
                if (!호출형식.반환.equals("V")) Ред.add("pushl %eax");
            } else if (Наредба == 182) {
                함수참조 Референца = 클래스.Референца(명령자료.두바이트());
                if (Референца.equals(new 함수참조("java/lang/String","length","()I"))) Collections.addAll(Ред,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
                else if (Референца.equals(new 함수참조("java/lang/String","charAt","(I)C"))) Collections.addAll(Ред,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
                else throw new 번역오류("가상 Функција 호출 미지원");
            } else if (Наредба == 188) {
                if (명령자료.한바이트() != 10) throw new 번역오류("new int[]만 지원"); Collections.addAll(Ред,"popl %eax","call rt_new_array","pushl %eax");
            } else if (Наредба == 190) Collections.addAll(Ред,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
            else if (Наредба == 196) {
                int Проширење = 명령자료.한바이트(), 번호 = 명령자료.두바이트(); 지역검사(번호,지역수);
                if (Проширење == 21 || Проширење == 25 || Проширење == 54 || Проширење == 58) Ред.add((Проширење <= 25 ? "pushl " : "popl ") + "-" + 4 * (번호 + 1) + "(%ebp)");
                else if (Проширење == 132) Ред.add("addl $" + 명령자료.부호두바이트() + ", -" + 4 * (번호 + 1) + "(%ebp)");
                else throw new 번역오류("wide Наредба 미지원");
            } else if (Наредба == 198 || Наредба == 199) {
                int 목적 = Положај + 명령자료.부호두바이트(); 분기들.add(목적); Collections.addAll(Ред,"popl %eax","testl %eax, %eax",(Наредба == 198 ? "je " : "jne ") + 표식 + "_b" + 목적);
            } else throw new 번역오류("미지원 Наредба: " + Наредба);
        }
        if (!경계들.containsAll(분기들)) throw new 번역오류("Наредба 경계가 아닌 곳으로 분기");
        Ред.add(".size " + 표식 + ", .-" + 표식); return String.join("\n",Ред);
    }
    String 엑스상수(클래스자료 податак, int 번호) {
        if (податак.상수종류[번호] == 3) return податак.상수값[번호].toString();
        if (податак.상수종류[번호] == 8) return 문자열기호(податак.문자((Integer)податак.상수값[번호]));
        throw new 번역오류("정수와 문자열 상수만 지원");
    }
    String 엑스조립본(String 진입점, List<String> 내보냄, String Мета) throws IOException {
        Map<String,String> 기계표 = new HashMap<>();
        for (String Ред : Files.readAllLines(자원경로.resolve("엑스기계함수.tsv"))) { String[] 쌍 = Ред.split("\t"); if (쌍[0].equals(Мета)) 기계표.put(쌍[1] + 쌍[2],쌍[3]); }
        int 자리 = 진입점.lastIndexOf('.'); if (자리 < 0) throw new 번역오류("진입점 지정 ГРЕШКА");
        String 소유 = 진입점.substring(0,자리).replace('.','/'), 함수이름 = 진입점.substring(자리 + 1); 함수참조 진입 = null;
        for (String 서술 : Arrays.asList("()I","()V")) { 함수참조 Референца = new 함수참조(소유,함수이름,서술); if (함수들.containsKey(Референца)) { if (진입 != null) throw new 번역오류("겹친 진입점"); 진입 = Референца; } }
        if (진입 == null || (함수들.get(진입).접근 & 0x100) != 0) throw new 번역오류("진입 Функција 형식 ГРЕШКА");
        List<String> Ред = new ArrayList<>(); Ред.add(".code32");
        for (클래스자료 податак : 클래스들.values()) {
            String 상태 = симбол("state",податак.Назив), 초기화 = симбол("init",податак.Назив);
            Collections.addAll(Ред,".bss",".balign 4",상태 + ": .long 0",".text",초기화 + ":","cmpl $0, " + 상태,"jne " + 초기화 + "_done","movl $1, " + 상태);
            함수참조 초기화참조 = new 함수참조(податак.Назив,"<clinit>","()V"); if (함수들.containsKey(초기화참조)) Ред.add("call " + симбол("method",초기화참조.부분들()));
            Collections.addAll(Ред,"movl $2, " + 상태,초기화 + "_done:","ret");
            for (멤버자료 Поље : податак.Поље) {
                byte[] 상수 = Поље.Атрибут.get("ConstantValue"); String Вредност = 상수 == null ? "0" : 엑스상수(податак,new 자료읽개(상수).두바이트());
                Collections.addAll(Ред,".data",".balign 4",симбол("field",податак.Назив,Поље.Назив,Поље.서술) + ": .long " + Вредност);
            }
            for (멤버자료 Функција : податак.Функција) if (!Функција.Назив.equals("<init>")) Ред.add(엑스함수본문(new 함수참조(податак.Назив,Функција.Назив,Функција.서술),Функција,기계표,Мета));
        }
        Collections.addAll(Ред,".text",".globl java_entry","java_entry:","call " + симбол("init",진입.소유),"call " + симбол("method",진입.부분들()));
        if (진입.서술.equals("()V")) Ред.add("xorl %eax, %eax"); Ред.add("ret");
        for (String 지정 : 내보냄) {
            int 구분 = 지정.indexOf('='); if (구분 < 1) throw new 번역오류("내보내기 지정 ГРЕШКА");
            String 외부 = 지정.substring(0,구분), Функција = 지정.substring(구분 + 1); int 나눔 = Функција.lastIndexOf('.');
            if (나눔 < 0 || !외부.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new 번역오류("내보내기 симбол ГРЕШКА");
            String 클래스 = Функција.substring(0,나눔).replace('.','/'), Назив = Функција.substring(나눔 + 1); 함수참조 Избор = null;
            for (함수참조 Референца : 함수들.keySet()) if (Референца.소유.equals(클래스) && Референца.Назив.equals(Назив)) { if (Избор != null) throw new 번역오류("겹친 내보내기 Мета"); Избор = Референца; }
            if (Избор == null) throw new 번역오류("내보낼 함수가 없음");
            Collections.addAll(Ред,".text",".globl " + 외부,외부 + ":","call " + симбол("init",Избор.소유),"jmp " + симбол("method",Избор.부분들()));
        }
        Ред.add(".section .rodata");
        for (Map.Entry<String,String> 항목 : 문자열들.entrySet()) {
            Collections.addAll(Ред,".balign 4",항목.getValue() + ":",".long " + 항목.getKey().length());
            List<String> 단위들 = new ArrayList<>(); for (char Јединица : 항목.getKey().toCharArray()) 단위들.add(Integer.toString(Јединица)); if (!단위들.isEmpty()) Ред.add(".long " + String.join(",",단위들));
        }
        Ред.add(".section .note.GNU-stack,\"\",@progbits"); return String.join("\n",Ред) + "\n";
    }
    static void 도구실행(List<String> Наредба) throws Exception {
        if (new ProcessBuilder(Наредба).inheritIO().start().waitFor() != 0) throw new 번역오류("컴파일 ГРЕШКА: " + Наредба.get(0));
    }
    static String 자료문자열(String Текст) { return "\"" + Текст.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r").replace("\t","\\t") + "\""; }
    static void 엑스번역(List<Path> 입력들, String Мета, String 진입점, List<String> 내보냄, Path Излаз, Path 자원) throws Exception {
        Path 임시 = Files.createTempDirectory("jkoros-java-x86-"), Путања_класе = 임시.resolve("classes"); Files.createDirectory(Путања_класе);
        try {
            List<String> 자바명령 = new ArrayList<>(Arrays.asList("javac","-J-XX:-UsePerfData","--release","8","-encoding","UTF-8","-g:none","-proc:none","-implicit:none","-classpath",Путања_класе.toString(),"-sourcepath",Путања_класе.toString(),"-d",Путања_класе.toString()));
            List<Path> 바이트코드 = new ArrayList<>(); int 원문수 = 0;
            for (Path Унос : 입력들) {
                if (Излаз.toAbsolutePath().normalize().equals(Унос.toAbsolutePath().normalize())) throw new 번역오류("Излаз 파일과 입력이 같음");
                if (Унос.toString().endsWith(".java")) { 자바명령.add(Унос.toString()); 원문수++; }
                else if (Унос.toString().endsWith(".class")) 바이트코드.add(Унос);
                else throw new 번역오류(".java 또는 .class만 지원");
            }
            if (원문수 > 0) 도구실행(자바명령);
            try (java.util.stream.Stream<Path> 경로들 = Files.walk(Путања_класе)) { 경로들.filter(ПУТАЊА -> ПУТАЊА.toString().endsWith(".class")).sorted().forEach(바이트코드::add); }
            기계어미리번역 Претвори = new 기계어미리번역(바이트코드,Мета.equals("user") ? "user" : "kernel",262144,자원);
            String 조립 = Претвори.엑스조립본(진입점,내보냄,Мета); Files.writeString(임시.resolve("program.s"),조립,StandardCharsets.UTF_8);
            Path 도구위치 = 자원.getParent();
            도구실행(Arrays.asList("as","--32","-o",임시.resolve("program.o").toString(),임시.resolve("program.s").toString()));
            도구실행(Arrays.asList("as","--32","-o",임시.resolve("runtime.o").toString(),도구위치.resolve("실행지원.s").toString()));
            List<String> Повежи_се = new ArrayList<>(Arrays.asList("ld","-m","elf_i386"));
            if (Мета.equals("kernel")) Повежи_се.add("-r");
            else {
                도구실행(Arrays.asList("as","--32","-o",임시.resolve("start.o").toString(),도구위치.resolve(Мета.equals("user") ? "사용자시작.s" : "리눅스시작.s").toString()));
                Collections.addAll(Повежи_се,"-e","_start",임시.resolve("start.o").toString());
                if (Мета.equals("user")) Collections.addAll(Повежи_се,"-T",도구위치.resolve("사용자배치.ld").toString());
            }
            Collections.addAll(Повежи_се,"-o",임시.resolve("result").toString(),임시.resolve("program.o").toString(),임시.resolve("runtime.o").toString()); 도구실행(Повежи_се);
            Излаз = Излаз.toAbsolutePath(); Files.createDirectories(Излаз.getParent()); Path 게시 = Files.createTempFile(Излаз.getParent(),".elf-",".tmp");
            try { Files.copy(임시.resolve("result"),게시,StandardCopyOption.REPLACE_EXISTING); Files.move(게시,Излаз,StandardCopyOption.REPLACE_EXISTING); } finally { Files.deleteIfExists(게시); }
            Files.setPosixFilePermissions(Излаз,java.nio.file.attribute.PosixFilePermissions.fromString(Мета.equals("linux") ? "rwxr-xr-x" : "rw-r--r--"));
            Files.writeString(Paths.get(Излаз + ".s"),조립,StandardCharsets.UTF_8);
            List<String> 기호자료 = new ArrayList<>(), 원문자료 = new ArrayList<>();
            for (함수참조 Референца : Претвори.함수들.keySet()) 기호자료.add(자료문자열(симбол("method",Референца.부분들())) + ":" + 자료문자열(Референца.소유 + "." + Референца.Назив + Референца.서술));
            for (Path Унос : 입력들) {
                byte[] 해시 = MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Унос)); StringBuilder Текст = new StringBuilder(); for (byte Вредност : 해시) Текст.append(String.format(Locale.ROOT,"%02x",Вредност & 255));
                원문자료.add(자료문자열(Унос.toAbsolutePath().toString()) + ":" + 자료문자열(Текст.toString()));
            }
            Files.writeString(Paths.get(Излаз + ".json"),"{\"target\":" + 자료문자열(Мета) + ",\"entry\":" + 자료문자열(진입점) + ",\"format\":\"ELF32 i386\",\"runtime_jvm\":false,\"symbols\":{" + String.join(",",기호자료) + "},\"sources\":{" + String.join(",",원문자료) + "}}\n",StandardCharsets.UTF_8);
        } finally {
            try (java.util.stream.Stream<Path> 경로들 = Files.walk(임시)) { for (Path ПУТАЊА : (Iterable<Path>)경로들.sorted(Comparator.reverseOrder())::iterator) Files.deleteIfExists(ПУТАЊА); }
        }
    }
    public static void main(String[] Аргументи) {
        try {
            String 진입점 = null, Мета = "kernel", 엑스대상 = null; Path 출력경로 = null; int 낱말수 = 262144; boolean 범용표기 = false;
            List<String> 내보냄 = new ArrayList<>(); List<Path> 경로들 = new ArrayList<>();
            for (int 순번 = 0; 순번 < Аргументи.length; 순번++) {
                String Вредност = Аргументи[순번];
                switch (Вредност) {
                    case "--target": 엑스대상 = Аргументи[++순번]; break;
                    case "--help": case "-h": System.out.println("사용법: --entry 클래스.Функција -o Излаз [--target linux|kernel|user] [--profile kernel|user] [--export симбол=클래스.Функција] 클래스파일 또는 Java원문"); return;
                    case "--entry": 진입점 = Аргументи[++순번]; break;
                    case "--profile": Мета = Аргументи[++순번]; break;
                    case "--heap-words": 낱말수 = Integer.parseInt(Аргументи[++순번]); break;
                    case "--export": 내보냄.add(Аргументи[++순번]); break;
                    case "-o": 출력경로 = Paths.get(Аргументи[++순번]); break;
                    case "--ucn": 범용표기 = true; break;
                    default: if (Вредност.startsWith("-")) throw new 번역오류("알 број 없는 옵션: " + Вредност); 경로들.add(Paths.get(Вредност));
                }
            }
            if (진입점 == null || 출력경로 == null || 경로들.isEmpty()) throw new 번역오류("--entry, -o, 클래스 파일이 필요합니다");
            Path 자원 = Paths.get(System.getProperty("jkoros.compiler.resources"));
            if (엑스대상 != null) {
                if (!Arrays.asList("linux","kernel","user").contains(엑스대상)) throw new 번역오류("알 број 없는 실행 Мета");
                엑스번역(경로들,엑스대상,진입점,내보냄,출력경로,자원); return;
            }
            String ИЗВОР = new 기계어미리번역(경로들, Мета, 낱말수, 자원).생성(진입점, 내보냄, 범용표기);
            출력경로 = 출력경로.toAbsolutePath(); Files.createDirectories(출력경로.getParent());
            Path 임시 = Files.createTempFile(출력경로.getParent(), ".aot-", ".tmp");
            try { Files.writeString(임시, ИЗВОР, StandardCharsets.UTF_8); Files.move(임시, 출력경로, StandardCopyOption.REPLACE_EXISTING); }
            finally { Files.deleteIfExists(임시); }
        } catch (Exception ГРЕШКА) { System.err.println("컴파일 ГРЕШКА: " + ГРЕШКА.getMessage()); System.exit(1); }
    }
}
