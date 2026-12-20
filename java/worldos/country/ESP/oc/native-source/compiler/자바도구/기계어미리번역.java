// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.regex.*;

/** Java 클래스 파일에서 독립 ARM64 커널용 C 원문을 만든다. òste JDK에서 실행한다. */
public final class 기계어미리번역 {
    static final class 번역오류 extends RuntimeException {
        번역오류(String Descripcion) { super(Descripcion); }
    }
    static final class 자료읽개 {
        final byte[] 자료;
        int Posicion;
        자료읽개(byte[] 입력자료) { 자료 = 입력자료; }
        byte[] Lectura(int longor) {
            if (longor < 0 || longor > 자료.length - Posicion) throw new 번역오류("잘린 클래스 또는 Comanda 자료");
            byte[] resultat = Arrays.copyOfRange(자료, Posicion, Posicion + longor); Posicion += longor; return resultat;
        }
        int 한바이트() { if (Posicion >= 자료.length) throw new 번역오류("잘린 Comanda 자료"); return 자료[Posicion++] & 255; }
        int 두바이트() { return (한바이트() << 8) | 한바이트(); }
        int 네바이트() { return (두바이트() << 16) | 두바이트(); }
        int 부호한바이트() { return (byte) 한바이트(); }
        int 부호두바이트() { return (short) 두바이트(); }
    }
    static final class 멤버자료 {
        final int 접근;
        final String Nom, 서술;
        final Map<String, byte[]> Atribut;
        멤버자료(int 접근값, String 이름값, String 서술값, Map<String, byte[]> 속성값) {
            접근 = 접근값; Nom = 이름값; 서술 = 서술값; Atribut = 속성값;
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
        final List<멤버자료> Camp, Foncion;
        클래스자료(Path CAMIN) throws IOException {
            자료읽개 읽개 = new 자료읽개(Files.readAllBytes(CAMIN));
            if (읽개.네바이트() != 0xcafebabe) throw new 번역오류("Java 클래스 표식이 아님");
            읽개.Lectura(4);
            int 개수 = 읽개.두바이트(); 상수종류 = new int[개수]; 상수값 = new Object[개수];
            for (int 순번 = 1; 순번 < 개수; 순번++) {
                int 종류 = 읽개.한바이트(); 상수종류[순번] = 종류;
                switch (종류) {
                    case 1:
                        int longor = 읽개.두바이트();
                        byte[] 문자자료 = 읽개.Lectura(longor), 길이붙인자료 = new byte[longor + 2];
                        길이붙인자료[0] = (byte)(longor >> 8); 길이붙인자료[1] = (byte)longor;
                        System.arraycopy(문자자료, 0, 길이붙인자료, 2, longor);
                        상수값[순번] = new DataInputStream(new ByteArrayInputStream(길이붙인자료)).readUTF(); break;
                    case 3: 상수값[순번] = 읽개.네바이트(); break;
                    case 4: 읽개.Lectura(4); break;
                    case 5: case 6: 읽개.Lectura(8); 순번++; break;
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
            Camp = 멤버읽기(읽개); Foncion = 멤버읽기(읽개); 속성읽기(읽개);
            if (읽개.Posicion != 읽개.자료.length) throw new 번역오류("클래스 뒤에 남은 자료");
        }
        String 문자(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] != 1) throw new 번역오류("문자 상수 번호 ERROR");
            return (String) 상수값[번호];
        }
        String 클래스명(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] != 7) throw new 번역오류("클래스 Referéncia ERROR");
            return 문자((Integer)상수값[번호]);
        }
        함수참조 Referéncia(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] < 9 || 상수종류[번호] > 11) throw new 번역오류("멤버 Referéncia ERROR");
            int[] 쌍 = (int[])상수값[번호], 이름쌍 = (int[])상수값[쌍[1]];
            return new 함수참조(클래스명(쌍[0]), 문자(이름쌍[0]), 문자(이름쌍[1]));
        }
        Map<String, byte[]> 속성읽기(자료읽개 읽개) {
            Map<String, byte[]> resultat = new LinkedHashMap<>();
            int 개수 = 읽개.두바이트();
            for (int 순번 = 0; 순번 < 개수; 순번++) {
                String 속성이름 = 문자(읽개.두바이트()); byte[] Valor = 읽개.Lectura(읽개.네바이트());
                if (resultat.put(속성이름, Valor) != null) throw new 번역오류("겹친 Atribut: " + 속성이름);
            }
            return resultat;
        }
        List<멤버자료> 멤버읽기(자료읽개 읽개) {
            List<멤버자료> resultat = new ArrayList<>(); int 개수 = 읽개.두바이트();
            for (int 순번 = 0; 순번 < 개수; 순번++) {
                int 접근 = 읽개.두바이트(); String 함수이름 = 문자(읽개.두바이트()), 서술 = 문자(읽개.두바이트());
                resultat.add(new 멤버자료(접근, 함수이름, 서술, 속성읽기(읽개)));
            }
            return resultat;
        }
    }
    static final class 함수형식 {
        final List<String> 인수 = new ArrayList<>();
        final String 반환;
        함수형식(String 서술) {
            if (!서술.startsWith("(")) throw new 번역오류("Foncion 서술 ERROR: " + 서술);
            int 끝 = 서술.indexOf(')'); if (끝 < 0) throw new 번역오류("Foncion 서술 ERROR: " + 서술);
            인수.addAll(형식읽기(서술.substring(1, 끝)));
            List<String> 반환들 = 형식읽기(서술.substring(끝 + 1));
            if (인수.contains("V") || 반환들.size() != 1) throw new 번역오류("Foncion 서술 ERROR: " + 서술);
            반환 = 반환들.get(0);
        }
    }
    static List<String> 형식읽기(String 서술) {
        List<String> resultat = new ArrayList<>();
        String[] 허용형식 = {"Ljava/lang/String;", "[I", "I", "Z", "B", "C", "S", "V"};
        for (int Posicion = 0; Posicion < 서술.length();) {
            String Seleccion = null;
            for (String 형식 : 허용형식) if (서술.startsWith(형식, Posicion)) { Seleccion = 형식; break; }
            if (Seleccion == null) throw new 번역오류("지원하지 않는 Tipe_de_donadas: " + 서술);
            resultat.add(Seleccion); Posicion += Seleccion.length();
        }
        return resultat;
    }
    static String 기호(String 종류, String... 부분들) {
        try {
            byte[] 해시 = MessageDigest.getInstance("SHA-256").digest(String.join("\0", 부분들).getBytes(StandardCharsets.UTF_8));
            StringBuilder Tèxte = new StringBuilder("j_" + 종류 + "_");
            for (int 순번 = 0; 순번 < 12; 순번++) Tèxte.append(String.format(Locale.ROOT, "%02x", 해시[순번] & 255));
            return Tèxte.toString();
        } catch (Exception ERROR) { throw new 번역오류(ERROR.toString()); }
    }
    final Map<String, 클래스자료> 클래스들 = new TreeMap<>();
    final Map<함수참조, 멤버자료> 함수들 = new TreeMap<>(), 필드들 = new TreeMap<>();
    final Map<String, String> 문자열들 = new LinkedHashMap<>(), 기계함수들 = new LinkedHashMap<>();
    final String 실행대상, 기계클래스;
    final int 동적기억낱말수;
    final Path 자원경로;
    기계어미리번역(List<Path> 경로들, String Cibla, int 낱말수, Path 자원) throws IOException {
        if ((!Cibla.equals("kernel") && !Cibla.equals("user")) || 낱말수 < 1024 || 낱말수 > 1048576) throw new 번역오류("실행 Cibla 또는 기억 공간 Talha ERROR");
        실행대상 = Cibla; 동적기억낱말수 = 낱말수; 자원경로 = 자원;
        // 이 이름도 국가별 소스 생성 시 해당 언어로 옮긴다.
        기계클래스 = Cibla.equals("kernel") ? "보드" : "Utilizaire";
        for (String Linha : Files.readAllLines(자원.resolve("기계함수.tsv"), StandardCharsets.UTF_8)) {
            String[] 부분들 = Linha.split("\t", -1);
            if (부분들.length != 4) throw new 번역오류("maquina Foncion 자료 ERROR");
            if (부분들[0].equals(Cibla)) 기계함수들.put(부분들[1] + 부분들[2], 부분들[3]);
        }
        for (Path CAMIN : 경로들) {
            클래스자료 자료 = new 클래스자료(CAMIN);
            if (클래스들.put(자료.Nom, 자료) != null) throw new 번역오류("중복 클래스: " + 자료.Nom);
            for (멤버자료 Camp : 자료.Camp) {
                if ((Camp.접근 & 8) == 0 || 형식읽기(Camp.서술).equals(Collections.singletonList("V"))) throw new 번역오류("정적 필드만 지원");
                if (필드들.put(new 함수참조(자료.Nom, Camp.Nom, Camp.서술), Camp) != null) throw new 번역오류("중복 Camp");
            }
            for (멤버자료 Foncion : 자료.Foncion) {
                if (Foncion.Nom.equals("<init>")) continue;
                if ((Foncion.접근 & 8) == 0 || (Foncion.접근 & (0x20 | 0x400)) != 0) throw new 번역오류("정적 비동기화 함수만 지원");
                new 함수형식(Foncion.서술);
                if (함수들.put(new 함수참조(자료.Nom, Foncion.Nom, Foncion.서술), Foncion) != null) throw new 번역오류("중복 Foncion");
            }
        }
    }
    String 문자열기호(String Tèxte) { return 문자열들.computeIfAbsent(Tèxte, Valor -> "j_text_" + 문자열들.size()); }
    String 상수표현(클래스자료 자료, int 번호) {
        if (번호 < 1 || 번호 >= 자료.상수종류.length) throw new 번역오류("상수 번호 범위 ERROR");
        if (자료.상수종류[번호] == 3) return "(word)(uint32_t)(" + 자료.상수값[번호] + ")";
        if (자료.상수종류[번호] == 8) return "(word)" + 문자열기호(자료.문자((Integer)자료.상수값[번호]));
        throw new 번역오류("정수와 문자열 상수만 지원");
    }
    String 함수원형(함수참조 Referéncia) {
        List<String> 인수들 = new ArrayList<>(); int 개수 = new 함수형식(Referéncia.서술).인수.size();
        for (int 순번 = 0; 순번 < 개수; 순번++) 인수들.add("word a" + 순번);
        return "static word " + 기호("method", Referéncia.부분들()) + "(" + (개수 == 0 ? "void" : String.join(", ", 인수들)) + ")";
    }
    void 지역검사(int 번호, int 지역변수수) { if (번호 < 0 || 번호 >= 지역변수수) throw new 번역오류("지역 Variabla 번호 범위 ERROR"); }
    void 분기넣기(List<String> Sortida, Set<Integer> 분기들, int Posicion, int 이동량, String condicion) {
        int 목적 = Posicion + 이동량; 분기들.add(목적);
        Sortida.add((condicion == null ? "" : "if (" + condicion + ") ") + "goto b" + 목적 + ";");
    }
    String 함수본문(함수참조 Foncion, 멤버자료 자료) {
        byte[] 본문자료 = 자료.Atribut.get("Code"); if (본문자료 == null) throw new 번역오류("Foncion 몸체가 없음: " + Foncion.Nom);
        자료읽개 읽개 = new 자료읽개(본문자료); int 쌓임깊이 = 읽개.두바이트(), 지역변수수 = 읽개.두바이트();
        자료읽개 명령자료 = new 자료읽개(읽개.Lectura(읽개.네바이트()));
        if (읽개.두바이트() != 0) throw new 번역오류("try/catch/finally 미지원");
        함수형식 형식 = new 함수형식(Foncion.서술); if (지역변수수 < 형식.인수.size()) throw new 번역오류("매개변수보다 적은 지역 Variabla");
        클래스자료 클래스 = 클래스들.get(Foncion.소유);
        List<String> Sortida = new ArrayList<>(); Sortida.add(함수원형(Foncion) + " {");
        Sortida.add("word s[" + Math.max(쌓임깊이, 1) + "], l[" + Math.max(지역변수수, 1) + "] = {0}, a,b,c,d; size_t sp = 0;");
        for (int 순번 = 0; 순번 < 형식.인수.size(); 순번++) Sortida.add("l[" + 순번 + "] = a" + 순번 + ";");
        Set<Integer> 경계들 = new HashSet<>(), 분기들 = new HashSet<>();
        String[] 비교들 = {"==", "!=", "<", ">=", ">", "<=", "==", "!="};
        while (명령자료.Posicion < 명령자료.자료.length) {
            int Posicion = 명령자료.Posicion, Comanda = 명령자료.한바이트(); 경계들.add(Posicion); Sortida.add("b" + Posicion + ":;");
            if (Comanda == 0) continue;
            if (Comanda == 1) Sortida.add("PUSH(0);");
            else if (Comanda >= 2 && Comanda <= 8) Sortida.add("PUSH((uint32_t)(" + (Comanda - 3) + "));");
            else if (Comanda == 16 || Comanda == 17) Sortida.add("PUSH((uint32_t)(" + (Comanda == 16 ? 명령자료.부호한바이트() : 명령자료.부호두바이트()) + "));");
            else if (Comanda == 18 || Comanda == 19) Sortida.add("PUSH(" + 상수표현(클래스, Comanda == 18 ? 명령자료.한바이트() : 명령자료.두바이트()) + ");");
            else if (Comanda == 21 || Comanda == 25 || (Comanda >= 26 && Comanda <= 29) || (Comanda >= 42 && Comanda <= 45)) {
                int 번호 = Comanda == 21 || Comanda == 25 ? 명령자료.한바이트() : Comanda - (Comanda <= 29 ? 26 : 42);
                지역검사(번호, 지역변수수); Sortida.add("PUSH(l[" + 번호 + "]);");
            } else if (Comanda == 54 || Comanda == 58 || (Comanda >= 59 && Comanda <= 62) || (Comanda >= 75 && Comanda <= 78)) {
                int 번호 = Comanda == 54 || Comanda == 58 ? 명령자료.한바이트() : Comanda - (Comanda <= 62 ? 59 : 75);
                지역검사(번호, 지역변수수); Sortida.add("l[" + 번호 + "] = POP();");
            } else if (Comanda == 46) Sortida.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
            else if (Comanda == 79) Sortida.add("c = POP(); b = POP(); a = POP(); *checked(a,(int32_t)b) = (uint32_t)c;");
            else if (Comanda == 87 || Comanda == 88) Sortida.add(Comanda == 87 ? "(void)POP();" : "(void)POP(); (void)POP();");
            else if (Comanda >= 89 && Comanda <= 95) {
                int[] 개수들 = {1,2,3,2,3,4,2}; String[] 순서들 = {"aa","aba","acba","baba","bacba","badcba","ab"};
                for (int 순번 = 0; 순번 < 개수들[Comanda - 89]; 순번++) Sortida.add("abcd".charAt(순번) + " = POP();");
                for (char Valor : 순서들[Comanda - 89].toCharArray()) Sortida.add("PUSH(" + Valor + ");");
            } else if (Comanda == 96 || Comanda == 100 || Comanda == 104 || Comanda == 126 || Comanda == 128 || Comanda == 130) {
                String 연산 = Comanda == 96 ? "+" : Comanda == 100 ? "-" : Comanda == 104 ? "*" : Comanda == 126 ? "&" : Comanda == 128 ? "|" : "^";
                Sortida.add("b = POP(); a = POP(); PUSH((uint32_t)a " + 연산 + " (uint32_t)b);");
            } else if (Comanda == 108 || Comanda == 112) Sortida.add("b = POP(); a = POP(); PUSH(divide(a,b," + (Comanda == 112 ? 1 : 0) + "));");
            else if (Comanda == 116) Sortida.add("a = POP(); PUSH(0u-(uint32_t)a);");
            else if (Comanda == 120 || Comanda == 122 || Comanda == 124) {
                Sortida.add("b = POP(); a = POP();"); Sortida.add("PUSH(" + (Comanda == 122 ? "arithmetic_shift(a,b)" : "(uint32_t)a " + (Comanda == 120 ? "<<" : ">>") + " ((uint32_t)b & 31)") + ");");
            } else if (Comanda == 132) {
                int 번호 = 명령자료.한바이트(), 증가량 = 명령자료.부호한바이트(); 지역검사(번호, 지역변수수);
                Sortida.add("l[" + 번호 + "] = (uint32_t)l[" + 번호 + "] + (uint32_t)(" + 증가량 + ");");
            } else if (Comanda >= 145 && Comanda <= 147) Sortida.add("a = POP(); PUSH((uint32_t)(" + (Comanda == 145 ? "int8_t" : Comanda == 146 ? "uint16_t" : "int16_t") + ")a);");
            else if (Comanda >= 153 && Comanda <= 158) {
                Sortida.add("a = POP();"); 분기넣기(Sortida, 분기들, Posicion, 명령자료.부호두바이트(), "(int32_t)a " + 비교들[Comanda - 153] + " 0");
            } else if (Comanda >= 159 && Comanda <= 166) {
                Sortida.add("b = POP(); a = POP();"); 분기넣기(Sortida, 분기들, Posicion, 명령자료.부호두바이트(), Comanda >= 165 ? "a " + 비교들[Comanda - 159] + " b" : "(int32_t)a " + 비교들[Comanda - 159] + " (int32_t)b");
            } else if (Comanda == 167 || Comanda == 200) 분기넣기(Sortida, 분기들, Posicion, Comanda == 167 ? 명령자료.부호두바이트() : 명령자료.네바이트(), null);
            else if (Comanda == 170 || Comanda == 171) {
                while (명령자료.Posicion % 4 != 0) 명령자료.한바이트();
                int per_defaut = 명령자료.네바이트(); Sortida.add("a = POP();");
                if (Comanda == 170) {
                    int Aval = 명령자료.네바이트(), Amont = 명령자료.네바이트(); long 개수 = (long)Amont - Aval + 1;
                    if (개수 < 1 || 개수 > (명령자료.자료.length - 명령자료.Posicion) / 4) throw new 번역오류("switch 범위 ERROR");
                    for (long Valor = Aval; Valor <= Amont; Valor++) 분기넣기(Sortida, 분기들, Posicion, 명령자료.네바이트(), "(int32_t)a == (" + Valor + ")");
                } else {
                    int 개수 = 명령자료.네바이트(), 앞값 = 0;
                    if (개수 < 0 || 개수 > (명령자료.자료.length - 명령자료.Posicion) / 8) throw new 번역오류("switch Talha ERROR");
                    for (int 순번 = 0; 순번 < 개수; 순번++) {
                        int Valor = 명령자료.네바이트(); if (순번 > 0 && Valor <= 앞값) throw new 번역오류("switch Òrdre ERROR"); 앞값 = Valor;
                        분기넣기(Sortida, 분기들, Posicion, 명령자료.네바이트(), "(int32_t)a == (" + Valor + ")");
                    }
                }
                분기넣기(Sortida, 분기들, Posicion, per_defaut, null);
            } else if (Comanda == 172 || Comanda == 176 || Comanda == 177) Sortida.add("return " + (Comanda == 177 ? "0" : "POP()") + ";");
            else if (Comanda == 178 || Comanda == 179) {
                함수참조 Referéncia = 클래스.Referéncia(명령자료.두바이트()); if (!필드들.containsKey(Referéncia)) throw new 번역오류("알 수 없는 Camp");
                Sortida.add(기호("init", Referéncia.소유) + "();"); String Camp = 기호("field", Referéncia.부분들());
                Sortida.add(Comanda == 178 ? "PUSH(" + Camp + ");" : Camp + " = POP();");
            } else if (Comanda == 184) {
                함수참조 Referéncia = 클래스.Referéncia(명령자료.두바이트()); if (!함수들.containsKey(Referéncia)) throw new 번역오류("알 수 없는 Foncion");
                함수형식 호출형식 = new 함수형식(Referéncia.서술); int 개수 = 호출형식.인수.size();
                Sortida.add(기호("init", Referéncia.소유) + "();"); Sortida.add("if(sp < " + 개수 + ") kernel_panic(\"call stack underflow\"); sp -= " + 개수 + ";");
                List<String> 호출인수 = new ArrayList<>(); for (int 순번 = 0; 순번 < 개수; 순번++) 호출인수.add("s[sp + " + 순번 + "]");
                Sortida.add("a = " + 기호("method", Referéncia.부분들()) + "(" + String.join(",", 호출인수) + ");");
                if (!호출형식.반환.equals("V")) Sortida.add("PUSH(a);");
            } else if (Comanda == 182) {
                함수참조 Referéncia = 클래스.Referéncia(명령자료.두바이트());
                if (Referéncia.equals(new 함수참조("java/lang/String", "length", "()I"))) Sortida.add("a = POP(); PUSH(length(a));");
                else if (Referéncia.equals(new 함수참조("java/lang/String", "charAt", "(I)C"))) Sortida.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
                else throw new 번역오류("가상 Foncion 호출 미지원");
            } else if (Comanda == 188) {
                if (명령자료.한바이트() != 10) throw new 번역오류("new int[]만 지원"); Sortida.add("a = POP(); PUSH(new_array((int32_t)a));");
            } else if (Comanda == 190) Sortida.add("a = POP(); PUSH(length(a));");
            else if (Comanda == 196) {
                int Extension = 명령자료.한바이트(), 번호 = 명령자료.두바이트(); 지역검사(번호, 지역변수수);
                if (Extension == 21 || Extension == 25) Sortida.add("PUSH(l[" + 번호 + "]);");
                else if (Extension == 54 || Extension == 58) Sortida.add("l[" + 번호 + "] = POP();");
                else if (Extension == 132) Sortida.add("l[" + 번호 + "] = (uint32_t)l[" + 번호 + "] + (uint32_t)(" + 명령자료.부호두바이트() + ");");
                else throw new 번역오류("미지원 wide Comanda");
            } else if (Comanda == 198 || Comanda == 199) {
                Sortida.add("a = POP();"); 분기넣기(Sortida, 분기들, Posicion, 명령자료.부호두바이트(), "a " + (Comanda == 198 ? "==" : "!=") + " 0");
            } else throw new 번역오류(Foncion.소유 + "." + Foncion.Nom + ", octets " + Posicion + ": 미지원 Comanda " + Comanda);
        }
        if (!경계들.containsAll(분기들)) throw new 번역오류("Comanda 경계가 아닌 곳으로 분기");
        Sortida.add("kernel_panic(\"method fell through\"); }"); return String.join("\n", Sortida);
    }
    String 내보낼함수(String 연결기호, String Cibla, boolean 진입점여부) {
        int 자리 = Cibla.lastIndexOf('.'); if (자리 < 0 || !연결기호.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new 번역오류("내보내기 지정 ERROR");
        String 소유 = Cibla.substring(0, 자리).replace('.', '/'), Nom = Cibla.substring(자리 + 1); 함수참조 Seleccion = null;
        for (함수참조 Referéncia : 함수들.keySet()) if (Referéncia.소유.equals(소유) && Referéncia.Nom.equals(Nom)) {
            if (Seleccion != null) throw new 번역오류("겹친 내보내기 Cibla"); Seleccion = Referéncia;
        }
        if (Seleccion == null || (함수들.get(Seleccion).접근 & 0x100) != 0) throw new 번역오류("내보낼 함수가 없음 또는 native Foncion");
        함수형식 형식 = new 함수형식(Seleccion.서술);
        if ((진입점여부 && !형식.인수.isEmpty()) || !Arrays.asList("V", "I").contains(형식.반환)) throw new 번역오류("진입 또는 C 경계 형식 ERROR");
        List<String> 인수들 = new ArrayList<>(), 호출인수 = new ArrayList<>();
        for (int 순번 = 0; 순번 < 형식.인수.size(); 순번++) {
            if (!형식.인수.get(순번).equals("I")) throw new 번역오류("C 경계는 int 인수만 지원");
            인수들.add("int32_t a" + 순번); 호출인수.add("(uint32_t)a" + 순번);
        }
        return (형식.반환.equals("V") ? "void " : "int32_t ") + 연결기호 + "(" + (인수들.isEmpty() ? "void" : String.join(",", 인수들)) + ") { " + 기호("init", Seleccion.소유) + "(); " + (형식.반환.equals("V") ? "" : "return (int32_t)") + 기호("method", Seleccion.부분들()) + "(" + String.join(",", 호출인수) + "); }";
    }
    String 생성(String 진입점, List<String> 내보내기목록, boolean 범용표기) throws IOException {
        List<String> 선언들 = new ArrayList<>(), 몸체들 = new ArrayList<>(), 필드선언들 = new ArrayList<>();
        for (Map.Entry<함수참조, 멤버자료> 항목 : 함수들.entrySet()) {
            함수참조 Referéncia = 항목.getKey(); 멤버자료 자료 = 항목.getValue(); 선언들.add(함수원형(Referéncia) + ";");
            if ((자료.접근 & 0x100) != 0) {
                String Se_connectar = 기계함수들.get(Referéncia.Nom + Referéncia.서술);
                if (!Referéncia.소유.equals(기계클래스) || Se_connectar == null) throw new 번역오류("허용되지 않은 native Foncion: " + Referéncia.Nom);
                int 개수 = new 함수형식(Referéncia.서술).인수.size(); List<String> 인수들 = new ArrayList<>();
                for (int 순번 = 0; 순번 < 개수; 순번++) 인수들.add("a" + 순번);
                선언들.add("extern word " + Se_connectar + "(" + (개수 == 0 ? "void" : String.join(",", Collections.nCopies(개수, "word"))) + ");");
                몸체들.add(함수원형(Referéncia) + " { return " + Se_connectar + "(" + String.join(",", 인수들) + "); }");
            } else 몸체들.add(함수본문(Referéncia, 자료));
        }
        for (Map.Entry<함수참조, 멤버자료> 항목 : 필드들.entrySet()) {
            함수참조 Referéncia = 항목.getKey(); byte[] 상수 = 항목.getValue().Atribut.get("ConstantValue");
            String Valor = 상수 == null ? "0" : 상수표현(클래스들.get(Referéncia.소유), new 자료읽개(상수).두바이트());
            필드선언들.add("static word " + 기호("field", Referéncia.부분들()) + " = " + Valor + ";");
        }
        for (String Nom : 클래스들.keySet()) {
            String 초기화 = 기호("init", Nom), Estat = 기호("state", Nom);
            선언들.add("static void " + 초기화 + "(void);"); 필드선언들.add("static unsigned " + Estat + ";");
            함수참조 Referéncia = new 함수참조(Nom, "<clinit>", "()V");
            몸체들.add("static void " + 초기화 + "(void) { if(" + Estat + ") return; " + Estat + " = 1; " + (함수들.containsKey(Referéncia) ? 기호("method", Referéncia.부분들()) + "(); " : "") + Estat + " = 2; }");
        }
        몸체들.add(내보낼함수("java_entry", 진입점, true)); Set<String> 공개이름 = new HashSet<>();
        for (String 지정 : 내보내기목록) {
            int 자리 = 지정.indexOf('='); if (자리 < 1) throw new 번역오류("내보내기 지정 ERROR");
            String Nom = 지정.substring(0, 자리); 공개이름.add(Nom); 몸체들.add(내보낼함수(Nom, 지정.substring(자리 + 1), false));
        }
        List<String> 문자열선언들 = new ArrayList<>();
        for (Map.Entry<String, String> 항목 : 문자열들.entrySet()) {
            String Tèxte = 항목.getKey(); StringBuilder Matritz = new StringBuilder("static const word " + 항목.getValue() + "[] = {" + Tèxte.length());
            for (int 순번 = 0; 순번 < Tèxte.length(); 순번++) Matritz.append(", ").append((int)Tèxte.charAt(순번));
            문자열선언들.add(Matritz.append("};").toString());
        }
        String 지원 = Files.readString(자원경로.resolve("실행지원.c.txt"), StandardCharsets.UTF_8).replace("262144", Integer.toString(동적기억낱말수));
        return 기계원문한국어화(지원 + String.join("\n", 문자열선언들) + "\n" + String.join("\n", 선언들) + "\n" + String.join("\n", 필드선언들) + "\n" + String.join("\n", 몸체들) + "\n", 공개이름, 범용표기);
    }
    String 기계원문한국어화(String Sorga, Set<String> 공개이름, boolean 범용표기) throws IOException {
        Map<String, String> 이름표 = new HashMap<>();
        for (String Linha : Files.readAllLines(자원경로.resolve("생성이름.tsv"), StandardCharsets.UTF_8)) {
            String[] 쌍 = Linha.split("\t"); 이름표.put(쌍[0], 쌍[1]);
        }
        Pattern 토막식 = Pattern.compile("//[^\\n]*|/\\*[\\s\\S]*?\\*/|\"(?:\\\\.|[^\"\\\\])*\"|'(?:\\\\.|[^'\\\\])*'|\\b[A-Za-z_]\\w*\\b");
        Matcher 찾개 = 토막식.matcher(Sorga); StringBuffer resultat = new StringBuffer();
        while (찾개.find()) {
            String Nom = 찾개.group(), Nom_novèl = Nom;
            if (!Nom.startsWith("//") && !Nom.startsWith("/*") && !Nom.startsWith("\"") && !Nom.startsWith("'") && !공개이름.contains(Nom)) {
                Nom_novèl = 이름표.getOrDefault(Nom, Nom);
                if (Nom.matches("a[0-9]+")) Nom_novèl = "인수" + Nom.substring(1);
                if (Nom.matches("b[0-9]+")) Nom_novèl = "분기" + Nom.substring(1);
                if (범용표기) {
                    StringBuilder 표기 = new StringBuilder();
                    for (char Caractèr : Nom_novèl.toCharArray()) 표기.append(Caractèr < 128 ? Character.toString(Caractèr) : String.format(Locale.ROOT, "\\u%04x", (int)Caractèr));
                    Nom_novèl = 표기.toString();
                }
            }
            찾개.appendReplacement(resultat, Matcher.quoteReplacement(Nom_novèl));
        }
        찾개.appendTail(resultat); return resultat.toString();
    }
    String 엑스함수본문(함수참조 Foncion, 멤버자료 자료, Map<String,String> 기계표, String Cibla) {
        String 표식 = 기호("method", Foncion.부분들());
        List<String> Linha = new ArrayList<>();
        if ((자료.접근 & 0x100) != 0) {
            String Se_connectar = 기계표.get(Foncion.Nom + Foncion.서술);
            if (!Foncion.소유.equals(Cibla.equals("kernel") ? "Aparelh" : "Utilizaire") || Se_connectar == null) throw new 번역오류("허용되지 않은 native Foncion");
            return ".text\n" + 표식 + ":\njmp " + Se_connectar;
        }
        byte[] 본문 = 자료.Atribut.get("Code"); if (본문 == null) throw new 번역오류("Foncion 몸체가 없음");
        자료읽개 읽개 = new 자료읽개(본문); 읽개.두바이트(); int 지역수 = 읽개.두바이트();
        자료읽개 명령자료 = new 자료읽개(읽개.Lectura(읽개.네바이트()));
        if (읽개.두바이트() != 0) throw new 번역오류("try/catch/finally 미지원");
        함수형식 형식 = new 함수형식(Foncion.서술); if (지역수 < 형식.인수.size()) throw new 번역오류("매개변수보다 적은 지역 Variabla");
        Collections.addAll(Linha,".text",".globl " + 표식,".type " + 표식 + ", @function",표식 + ":","pushl %ebp","movl %esp, %ebp","subl $" + 지역수 * 4 + ", %esp");
        for (int 순번 = 0; 순번 < 형식.인수.size(); 순번++) Collections.addAll(Linha,"movl " + (8 + 4 * (형식.인수.size() - 순번 - 1)) + "(%ebp), %eax","movl %eax, -" + (4 * (순번 + 1)) + "(%ebp)");
        클래스자료 클래스 = 클래스들.get(Foncion.소유); Set<Integer> 경계들 = new HashSet<>(), 분기들 = new HashSet<>();
        String[] 비교들 = {"je","jne","jl","jge","jg","jle","je","jne"};
        while (명령자료.Posicion < 명령자료.자료.length) {
            int Posicion = 명령자료.Posicion, Comanda = 명령자료.한바이트(); String 자리 = 표식 + "_b" + Posicion;
            Linha.add(자리 + ":"); 경계들.add(Posicion);
            if (Comanda == 0) Linha.add("nop");
            else if (Comanda == 1) Linha.add("pushl $0");
            else if (Comanda >= 2 && Comanda <= 8) Linha.add("pushl $" + (Comanda - 3));
            else if (Comanda == 16 || Comanda == 17) Linha.add("pushl $" + (Comanda == 16 ? 명령자료.부호한바이트() : 명령자료.부호두바이트()));
            else if (Comanda == 18 || Comanda == 19) {
                int 번호 = Comanda == 18 ? 명령자료.한바이트() : 명령자료.두바이트();
                Linha.add("pushl $" + 엑스상수(클래스,번호));
            } else if (Comanda == 21 || Comanda == 25 || (Comanda >= 26 && Comanda <= 29) || (Comanda >= 42 && Comanda <= 45) || Comanda == 54 || Comanda == 58 || (Comanda >= 59 && Comanda <= 62) || (Comanda >= 75 && Comanda <= 78)) {
                boolean 읽음 = Comanda < 54; int 번호 = Comanda == 21 || Comanda == 25 || Comanda == 54 || Comanda == 58 ? 명령자료.한바이트() : Comanda - (Comanda <= 29 ? 26 : Comanda <= 45 ? 42 : Comanda <= 62 ? 59 : 75);
                지역검사(번호,지역수); Linha.add((읽음 ? "pushl " : "popl ") + "-" + (4 * (번호 + 1)) + "(%ebp)");
            } else if (Comanda == 46) Collections.addAll(Linha,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
            else if (Comanda == 79) Collections.addAll(Linha,"popl %edx","popl %ecx","popl %eax","call rt_array_check","movl %edx, 4(%eax,%ecx,4)");
            else if (Comanda == 87 || Comanda == 88) Linha.add("addl $" + (Comanda == 87 ? 4 : 8) + ", %esp");
            else if (Comanda >= 89 && Comanda <= 95) {
                int[] 개수들 = {1,2,3,2,3,4,2}; int[][] 순서들 = {{0,0},{0,1,0},{0,2,1,0},{1,0,1,0},{1,0,2,1,0},{1,0,3,2,1,0},{0,1}}; String[] 저장기들 = {"%eax","%ecx","%edx","%ebx"};
                for (int 순번 = 0; 순번 < 개수들[Comanda - 89]; 순번++) Linha.add("popl " + 저장기들[순번]);
                for (int 순번 : 순서들[Comanda - 89]) Linha.add("pushl " + 저장기들[순번]);
            } else if (Comanda == 96 || Comanda == 100 || Comanda == 104 || Comanda == 126 || Comanda == 128 || Comanda == 130) {
                String 연산 = Comanda == 96 ? "addl" : Comanda == 100 ? "subl" : Comanda == 104 ? "imull" : Comanda == 126 ? "andl" : Comanda == 128 ? "orl" : "xorl";
                Collections.addAll(Linha,"popl %ecx","popl %eax",연산 + " %ecx, %eax","pushl %eax");
            } else if (Comanda == 108 || Comanda == 112) Collections.addAll(Linha,"popl %ecx","popl %eax","testl %ecx, %ecx","jz rt_div_zero","cmpl $-1, %ecx","jne " + 자리 + "_divide","cmpl $0x80000000, %eax","jne " + 자리 + "_divide","xorl %edx, %edx","jmp " + 자리 + "_done",자리 + "_divide:","cltd","idivl %ecx",자리 + "_done:","pushl " + (Comanda == 108 ? "%eax" : "%edx"));
            else if (Comanda == 116) Linha.add("negl (%esp)");
            else if (Comanda == 120 || Comanda == 122 || Comanda == 124) Collections.addAll(Linha,"popl %ecx","popl %eax",(Comanda == 120 ? "sall" : Comanda == 122 ? "sarl" : "shrl") + " %cl, %eax","pushl %eax");
            else if (Comanda == 132) {
                int 번호 = 명령자료.한바이트(), 증가 = 명령자료.부호한바이트(); 지역검사(번호,지역수); Linha.add("addl $" + 증가 + ", -" + (4 * (번호 + 1)) + "(%ebp)");
            } else if (Comanda >= 145 && Comanda <= 147) Collections.addAll(Linha,"popl %eax",Comanda == 145 ? "movsbl %al, %eax" : Comanda == 146 ? "movzwl %ax, %eax" : "movswl %ax, %eax","pushl %eax");
            else if (Comanda >= 153 && Comanda <= 166) {
                if (Comanda <= 158) Collections.addAll(Linha,"popl %eax","testl %eax, %eax");
                else Collections.addAll(Linha,"popl %ecx","popl %eax","cmpl %ecx, %eax");
                int 목적 = Posicion + 명령자료.부호두바이트(); 분기들.add(목적); Linha.add(비교들[Comanda - (Comanda <= 158 ? 153 : 159)] + " " + 표식 + "_b" + 목적);
            } else if (Comanda == 167 || Comanda == 200) {
                int 목적 = Posicion + (Comanda == 167 ? 명령자료.부호두바이트() : 명령자료.네바이트()); 분기들.add(목적); Linha.add("jmp " + 표식 + "_b" + 목적);
            } else if (Comanda == 170 || Comanda == 171) {
                while (명령자료.Posicion % 4 != 0) 명령자료.한바이트();
                int per_defaut = Posicion + 명령자료.네바이트(); 분기들.add(per_defaut); Linha.add("popl %eax");
                int 개수, Aval = 0;
                if (Comanda == 170) { Aval = 명령자료.네바이트(); int Amont = 명령자료.네바이트(); long longor = (long)Amont - Aval + 1; if (longor < 1 || longor > (명령자료.자료.length - 명령자료.Posicion) / 4) throw new 번역오류("switch 범위 ERROR"); 개수 = (int)longor; }
                else { 개수 = 명령자료.네바이트(); if (개수 < 0 || 개수 > (명령자료.자료.length - 명령자료.Posicion) / 8) throw new 번역오류("switch Talha ERROR"); }
                for (int 순번 = 0; 순번 < 개수; 순번++) {
                    int Valor = Comanda == 170 ? Aval + 순번 : 명령자료.네바이트(), 목적 = Posicion + 명령자료.네바이트(); 분기들.add(목적);
                    Collections.addAll(Linha,"cmpl $" + Valor + ", %eax","je " + 표식 + "_b" + 목적);
                }
                Linha.add("jmp " + 표식 + "_b" + per_defaut);
            } else if (Comanda == 172 || Comanda == 176 || Comanda == 177) {
                if (Comanda != 177) Linha.add("popl %eax"); Collections.addAll(Linha,"leave","ret");
            } else if (Comanda == 178 || Comanda == 179) {
                함수참조 Referéncia = 클래스.Referéncia(명령자료.두바이트()); if (!필드들.containsKey(Referéncia)) throw new 번역오류("알 수 없는 Camp");
                Collections.addAll(Linha,"call " + 기호("init",Referéncia.소유),(Comanda == 178 ? "pushl " : "popl ") + 기호("field",Referéncia.부분들()));
            } else if (Comanda == 184) {
                함수참조 Referéncia = 클래스.Referéncia(명령자료.두바이트()); if (!함수들.containsKey(Referéncia)) throw new 번역오류("알 수 없는 Foncion");
                함수형식 호출형식 = new 함수형식(Referéncia.서술); Collections.addAll(Linha,"call " + 기호("init",Referéncia.소유),"call " + 기호("method",Referéncia.부분들()));
                if (!호출형식.인수.isEmpty()) Linha.add("addl $" + 호출형식.인수.size() * 4 + ", %esp");
                if (!호출형식.반환.equals("V")) Linha.add("pushl %eax");
            } else if (Comanda == 182) {
                함수참조 Referéncia = 클래스.Referéncia(명령자료.두바이트());
                if (Referéncia.equals(new 함수참조("java/lang/String","length","()I"))) Collections.addAll(Linha,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
                else if (Referéncia.equals(new 함수참조("java/lang/String","charAt","(I)C"))) Collections.addAll(Linha,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
                else throw new 번역오류("가상 Foncion 호출 미지원");
            } else if (Comanda == 188) {
                if (명령자료.한바이트() != 10) throw new 번역오류("new int[]만 지원"); Collections.addAll(Linha,"popl %eax","call rt_new_array","pushl %eax");
            } else if (Comanda == 190) Collections.addAll(Linha,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
            else if (Comanda == 196) {
                int Extension = 명령자료.한바이트(), 번호 = 명령자료.두바이트(); 지역검사(번호,지역수);
                if (Extension == 21 || Extension == 25 || Extension == 54 || Extension == 58) Linha.add((Extension <= 25 ? "pushl " : "popl ") + "-" + 4 * (번호 + 1) + "(%ebp)");
                else if (Extension == 132) Linha.add("addl $" + 명령자료.부호두바이트() + ", -" + 4 * (번호 + 1) + "(%ebp)");
                else throw new 번역오류("wide Comanda 미지원");
            } else if (Comanda == 198 || Comanda == 199) {
                int 목적 = Posicion + 명령자료.부호두바이트(); 분기들.add(목적); Collections.addAll(Linha,"popl %eax","testl %eax, %eax",(Comanda == 198 ? "je " : "jne ") + 표식 + "_b" + 목적);
            } else throw new 번역오류("미지원 Comanda: " + Comanda);
        }
        if (!경계들.containsAll(분기들)) throw new 번역오류("Comanda 경계가 아닌 곳으로 분기");
        Linha.add(".size " + 표식 + ", .-" + 표식); return String.join("\n",Linha);
    }
    String 엑스상수(클래스자료 자료, int 번호) {
        if (자료.상수종류[번호] == 3) return 자료.상수값[번호].toString();
        if (자료.상수종류[번호] == 8) return 문자열기호(자료.문자((Integer)자료.상수값[번호]));
        throw new 번역오류("정수와 문자열 상수만 지원");
    }
    String 엑스조립본(String 진입점, List<String> 내보냄, String Cibla) throws IOException {
        Map<String,String> 기계표 = new HashMap<>();
        for (String Linha : Files.readAllLines(자원경로.resolve("엑스기계함수.tsv"))) { String[] 쌍 = Linha.split("\t"); if (쌍[0].equals(Cibla)) 기계표.put(쌍[1] + 쌍[2],쌍[3]); }
        int 자리 = 진입점.lastIndexOf('.'); if (자리 < 0) throw new 번역오류("진입점 지정 ERROR");
        String 소유 = 진입점.substring(0,자리).replace('.','/'), 함수이름 = 진입점.substring(자리 + 1); 함수참조 진입 = null;
        for (String 서술 : Arrays.asList("()I","()V")) { 함수참조 Referéncia = new 함수참조(소유,함수이름,서술); if (함수들.containsKey(Referéncia)) { if (진입 != null) throw new 번역오류("겹친 진입점"); 진입 = Referéncia; } }
        if (진입 == null || (함수들.get(진입).접근 & 0x100) != 0) throw new 번역오류("진입 Foncion 형식 ERROR");
        List<String> Linha = new ArrayList<>(); Linha.add(".code32");
        for (클래스자료 자료 : 클래스들.values()) {
            String Estat = 기호("state",자료.Nom), 초기화 = 기호("init",자료.Nom);
            Collections.addAll(Linha,".bss",".balign 4",Estat + ": .long 0",".text",초기화 + ":","cmpl $0, " + Estat,"jne " + 초기화 + "_done","movl $1, " + Estat);
            함수참조 초기화참조 = new 함수참조(자료.Nom,"<clinit>","()V"); if (함수들.containsKey(초기화참조)) Linha.add("call " + 기호("method",초기화참조.부분들()));
            Collections.addAll(Linha,"movl $2, " + Estat,초기화 + "_done:","ret");
            for (멤버자료 Camp : 자료.Camp) {
                byte[] 상수 = Camp.Atribut.get("ConstantValue"); String Valor = 상수 == null ? "0" : 엑스상수(자료,new 자료읽개(상수).두바이트());
                Collections.addAll(Linha,".data",".balign 4",기호("field",자료.Nom,Camp.Nom,Camp.서술) + ": .long " + Valor);
            }
            for (멤버자료 Foncion : 자료.Foncion) if (!Foncion.Nom.equals("<init>")) Linha.add(엑스함수본문(new 함수참조(자료.Nom,Foncion.Nom,Foncion.서술),Foncion,기계표,Cibla));
        }
        Collections.addAll(Linha,".text",".globl java_entry","java_entry:","call " + 기호("init",진입.소유),"call " + 기호("method",진입.부분들()));
        if (진입.서술.equals("()V")) Linha.add("xorl %eax, %eax"); Linha.add("ret");
        for (String 지정 : 내보냄) {
            int 구분 = 지정.indexOf('='); if (구분 < 1) throw new 번역오류("내보내기 지정 ERROR");
            String 외부 = 지정.substring(0,구분), Foncion = 지정.substring(구분 + 1); int 나눔 = Foncion.lastIndexOf('.');
            if (나눔 < 0 || !외부.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new 번역오류("내보내기 기호 ERROR");
            String 클래스 = Foncion.substring(0,나눔).replace('.','/'), Nom = Foncion.substring(나눔 + 1); 함수참조 Seleccion = null;
            for (함수참조 Referéncia : 함수들.keySet()) if (Referéncia.소유.equals(클래스) && Referéncia.Nom.equals(Nom)) { if (Seleccion != null) throw new 번역오류("겹친 내보내기 Cibla"); Seleccion = Referéncia; }
            if (Seleccion == null) throw new 번역오류("내보낼 함수가 없음");
            Collections.addAll(Linha,".text",".globl " + 외부,외부 + ":","call " + 기호("init",Seleccion.소유),"jmp " + 기호("method",Seleccion.부분들()));
        }
        Linha.add(".section .rodata");
        for (Map.Entry<String,String> 항목 : 문자열들.entrySet()) {
            Collections.addAll(Linha,".balign 4",항목.getValue() + ":",".long " + 항목.getKey().length());
            List<String> 단위들 = new ArrayList<>(); for (char Unitat : 항목.getKey().toCharArray()) 단위들.add(Integer.toString(Unitat)); if (!단위들.isEmpty()) Linha.add(".long " + String.join(",",단위들));
        }
        Linha.add(".section .note.GNU-stack,\"\",@progbits"); return String.join("\n",Linha) + "\n";
    }
    static void 도구실행(List<String> Comanda) throws Exception {
        if (new ProcessBuilder(Comanda).inheritIO().start().waitFor() != 0) throw new 번역오류("컴파일 ERROR: " + Comanda.get(0));
    }
    static String 자료문자열(String Tèxte) { return "\"" + Tèxte.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r").replace("\t","\\t") + "\""; }
    static void 엑스번역(List<Path> 입력들, String Cibla, String 진입점, List<String> 내보냄, Path Sortida, Path 자원) throws Exception {
        Path 임시 = Files.createTempDirectory("jkoros-java-x86-"), Camin_de_classa = 임시.resolve("classes"); Files.createDirectory(Camin_de_classa);
        try {
            List<String> 자바명령 = new ArrayList<>(Arrays.asList("javac","-J-XX:-UsePerfData","--release","8","-encoding","UTF-8","-g:none","-proc:none","-implicit:none","-classpath",Camin_de_classa.toString(),"-sourcepath",Camin_de_classa.toString(),"-d",Camin_de_classa.toString()));
            List<Path> 바이트코드 = new ArrayList<>(); int 원문수 = 0;
            for (Path Entrada : 입력들) {
                if (Sortida.toAbsolutePath().normalize().equals(Entrada.toAbsolutePath().normalize())) throw new 번역오류("Sortida 파일과 입력이 같음");
                if (Entrada.toString().endsWith(".java")) { 자바명령.add(Entrada.toString()); 원문수++; }
                else if (Entrada.toString().endsWith(".class")) 바이트코드.add(Entrada);
                else throw new 번역오류(".java 또는 .class만 지원");
            }
            if (원문수 > 0) 도구실행(자바명령);
            try (java.util.stream.Stream<Path> 경로들 = Files.walk(Camin_de_classa)) { 경로들.filter(CAMIN -> CAMIN.toString().endsWith(".class")).sorted().forEach(바이트코드::add); }
            기계어미리번역 Convertir = new 기계어미리번역(바이트코드,Cibla.equals("user") ? "user" : "kernel",262144,자원);
            String 조립 = Convertir.엑스조립본(진입점,내보냄,Cibla); Files.writeString(임시.resolve("program.s"),조립,StandardCharsets.UTF_8);
            Path 도구위치 = 자원.getParent();
            도구실행(Arrays.asList("as","--32","-o",임시.resolve("program.o").toString(),임시.resolve("program.s").toString()));
            도구실행(Arrays.asList("as","--32","-o",임시.resolve("runtime.o").toString(),도구위치.resolve("실행지원.s").toString()));
            List<String> Se_connectar = new ArrayList<>(Arrays.asList("ld","-m","elf_i386"));
            if (Cibla.equals("kernel")) Se_connectar.add("-r");
            else {
                도구실행(Arrays.asList("as","--32","-o",임시.resolve("start.o").toString(),도구위치.resolve(Cibla.equals("user") ? "사용자시작.s" : "리눅스시작.s").toString()));
                Collections.addAll(Se_connectar,"-e","_start",임시.resolve("start.o").toString());
                if (Cibla.equals("user")) Collections.addAll(Se_connectar,"-T",도구위치.resolve("사용자배치.ld").toString());
            }
            Collections.addAll(Se_connectar,"-o",임시.resolve("result").toString(),임시.resolve("program.o").toString(),임시.resolve("runtime.o").toString()); 도구실행(Se_connectar);
            Sortida = Sortida.toAbsolutePath(); Files.createDirectories(Sortida.getParent()); Path 게시 = Files.createTempFile(Sortida.getParent(),".elf-",".tmp");
            try { Files.copy(임시.resolve("result"),게시,StandardCopyOption.REPLACE_EXISTING); Files.move(게시,Sortida,StandardCopyOption.REPLACE_EXISTING); } finally { Files.deleteIfExists(게시); }
            Files.setPosixFilePermissions(Sortida,java.nio.file.attribute.PosixFilePermissions.fromString(Cibla.equals("linux") ? "rwxr-xr-x" : "rw-r--r--"));
            Files.writeString(Paths.get(Sortida + ".s"),조립,StandardCharsets.UTF_8);
            List<String> 기호자료 = new ArrayList<>(), 원문자료 = new ArrayList<>();
            for (함수참조 Referéncia : Convertir.함수들.keySet()) 기호자료.add(자료문자열(기호("method",Referéncia.부분들())) + ":" + 자료문자열(Referéncia.소유 + "." + Referéncia.Nom + Referéncia.서술));
            for (Path Entrada : 입력들) {
                byte[] 해시 = MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Entrada)); StringBuilder Tèxte = new StringBuilder(); for (byte Valor : 해시) Tèxte.append(String.format(Locale.ROOT,"%02x",Valor & 255));
                원문자료.add(자료문자열(Entrada.toAbsolutePath().toString()) + ":" + 자료문자열(Tèxte.toString()));
            }
            Files.writeString(Paths.get(Sortida + ".json"),"{\"target\":" + 자료문자열(Cibla) + ",\"entry\":" + 자료문자열(진입점) + ",\"format\":\"ELF32 i386\",\"runtime_jvm\":false,\"symbols\":{" + String.join(",",기호자료) + "},\"sources\":{" + String.join(",",원문자료) + "}}\n",StandardCharsets.UTF_8);
        } finally {
            try (java.util.stream.Stream<Path> 경로들 = Files.walk(임시)) { for (Path CAMIN : (Iterable<Path>)경로들.sorted(Comparator.reverseOrder())::iterator) Files.deleteIfExists(CAMIN); }
        }
    }
    public static void main(String[] 인수) {
        try {
            String 진입점 = null, Cibla = "kernel", 엑스대상 = null; Path 출력경로 = null; int 낱말수 = 262144; boolean 범용표기 = false;
            List<String> 내보냄 = new ArrayList<>(); List<Path> 경로들 = new ArrayList<>();
            for (int 순번 = 0; 순번 < 인수.length; 순번++) {
                String Valor = 인수[순번];
                switch (Valor) {
                    case "--target": 엑스대상 = 인수[++순번]; break;
                    case "--help": case "-h": System.out.println("사용법: --entry 클래스.Foncion -o Sortida [--target linux|kernel|user] [--profile kernel|user] [--export 기호=클래스.Foncion] 클래스파일 또는 Java원문"); return;
                    case "--entry": 진입점 = 인수[++순번]; break;
                    case "--profile": Cibla = 인수[++순번]; break;
                    case "--heap-words": 낱말수 = Integer.parseInt(인수[++순번]); break;
                    case "--export": 내보냄.add(인수[++순번]); break;
                    case "-o": 출력경로 = Paths.get(인수[++순번]); break;
                    case "--ucn": 범용표기 = true; break;
                    default: if (Valor.startsWith("-")) throw new 번역오류("알 수 없는 옵션: " + Valor); 경로들.add(Paths.get(Valor));
                }
            }
            if (진입점 == null || 출력경로 == null || 경로들.isEmpty()) throw new 번역오류("--entry, -o, 클래스 파일이 필요합니다");
            Path 자원 = Paths.get(System.getProperty("jkoros.compiler.resources"));
            if (엑스대상 != null) {
                if (!Arrays.asList("linux","kernel","user").contains(엑스대상)) throw new 번역오류("알 수 없는 실행 Cibla");
                엑스번역(경로들,엑스대상,진입점,내보냄,출력경로,자원); return;
            }
            String Sorga = new 기계어미리번역(경로들, Cibla, 낱말수, 자원).생성(진입점, 내보냄, 범용표기);
            출력경로 = 출력경로.toAbsolutePath(); Files.createDirectories(출력경로.getParent());
            Path 임시 = Files.createTempFile(출력경로.getParent(), ".aot-", ".tmp");
            try { Files.writeString(임시, Sorga, StandardCharsets.UTF_8); Files.move(임시, 출력경로, StandardCopyOption.REPLACE_EXISTING); }
            finally { Files.deleteIfExists(임시); }
        } catch (Exception ERROR) { System.err.println("컴파일 ERROR: " + ERROR.getMessage()); System.exit(1); }
    }
}
