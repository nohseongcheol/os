// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.regex.*;

/** Java 클래스 파일에서 독립 ARM64 커널용 C 원문을 만든다. agospiu JDK에서 실행한다. */
public final class 기계어미리번역 {
    static final class 번역오류 extends RuntimeException {
        번역오류(String Descripción) { super(Descripción); }
    }
    static final class 자료읽개 {
        final byte[] 자료;
        int Posición;
        자료읽개(byte[] 입력자료) { 자료 = 입력자료; }
        byte[] Llectura(int llonxitú) {
            if (llonxitú < 0 || llonxitú > 자료.length - Posición) throw new 번역오류("잘린 클래스 또는 Comandu 자료");
            byte[] resultáu = Arrays.copyOfRange(자료, Posición, Posición + llonxitú); Posición += llonxitú; return resultáu;
        }
        int 한바이트() { if (Posición >= 자료.length) throw new 번역오류("잘린 Comandu 자료"); return 자료[Posición++] & 255; }
        int 두바이트() { return (한바이트() << 8) | 한바이트(); }
        int 네바이트() { return (두바이트() << 16) | 두바이트(); }
        int 부호한바이트() { return (byte) 한바이트(); }
        int 부호두바이트() { return (short) 두바이트(); }
    }
    static final class 멤버자료 {
        final int 접근;
        final String Nome, 서술;
        final Map<String, byte[]> Atributu;
        멤버자료(int 접근값, String 이름값, String 서술값, Map<String, byte[]> 속성값) {
            접근 = 접근값; Nome = 이름값; 서술 = 서술값; Atributu = 속성값;
        }
    }
    static final class 함수참조 implements Comparable<함수참조> {
        final String 소유, Nome, 서술;
        함수참조(String 소유값, String 이름값, String 서술값) { 소유 = 소유값; Nome = 이름값; 서술 = 서술값; }
        String[] 부분들() { return new String[]{소유, Nome, 서술}; }
        public int compareTo(함수참조 상대) {
            int 비교값 = 소유.compareTo(상대.소유);
            if (비교값 == 0) 비교값 = Nome.compareTo(상대.Nome);
            return 비교값 == 0 ? 서술.compareTo(상대.서술) : 비교값;
        }
        public boolean equals(Object 상대) { return 상대 instanceof 함수참조 && compareTo((함수참조) 상대) == 0; }
        public int hashCode() { return Objects.hash(소유, Nome, 서술); }
    }
    static final class 클래스자료 {
        final int[] 상수종류;
        final Object[] 상수값;
        final String Nome;
        final List<멤버자료> Campu, Función;
        클래스자료(Path Camín) throws IOException {
            자료읽개 읽개 = new 자료읽개(Files.readAllBytes(Camín));
            if (읽개.네바이트() != 0xcafebabe) throw new 번역오류("Java 클래스 표식이 아님");
            읽개.Llectura(4);
            int 개수 = 읽개.두바이트(); 상수종류 = new int[개수]; 상수값 = new Object[개수];
            for (int 순번 = 1; 순번 < 개수; 순번++) {
                int clas = 읽개.한바이트(); 상수종류[순번] = clas;
                switch (clas) {
                    case 1:
                        int llonxitú = 읽개.두바이트();
                        byte[] 문자자료 = 읽개.Llectura(llonxitú), 길이붙인자료 = new byte[llonxitú + 2];
                        길이붙인자료[0] = (byte)(llonxitú >> 8); 길이붙인자료[1] = (byte)llonxitú;
                        System.arraycopy(문자자료, 0, 길이붙인자료, 2, llonxitú);
                        상수값[순번] = new DataInputStream(new ByteArrayInputStream(길이붙인자료)).readUTF(); break;
                    case 3: 상수값[순번] = 읽개.네바이트(); break;
                    case 4: 읽개.Llectura(4); break;
                    case 5: case 6: 읽개.Llectura(8); 순번++; break;
                    case 7: case 8: case 16: 상수값[순번] = 읽개.두바이트(); break;
                    case 9: case 10: case 11: case 12: case 18:
                        상수값[순번] = new int[]{읽개.두바이트(), 읽개.두바이트()}; break;
                    case 15: 상수값[순번] = new int[]{읽개.한바이트(), 읽개.두바이트()}; break;
                    default: throw new 번역오류("지원하지 않는 상수 clas: " + clas);
                }
            }
            읽개.두바이트(); Nome = 클래스명(읽개.두바이트());
            if (!클래스명(읽개.두바이트()).equals("java/lang/Object") || 읽개.두바이트() != 0)
                throw new 번역오류(Nome + ": 상속 및 인터페이스 미지원");
            Campu = 멤버읽기(읽개); Función = 멤버읽기(읽개); 속성읽기(읽개);
            if (읽개.Posición != 읽개.자료.length) throw new 번역오류("클래스 뒤에 남은 자료");
        }
        String 문자(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] != 1) throw new 번역오류("문자 상수 번호 Fallu");
            return (String) 상수값[번호];
        }
        String 클래스명(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] != 7) throw new 번역오류("클래스 Referencia Fallu");
            return 문자((Integer)상수값[번호]);
        }
        함수참조 Referencia(int 번호) {
            if (번호 < 1 || 번호 >= 상수종류.length || 상수종류[번호] < 9 || 상수종류[번호] > 11) throw new 번역오류("멤버 Referencia Fallu");
            int[] 쌍 = (int[])상수값[번호], 이름쌍 = (int[])상수값[쌍[1]];
            return new 함수참조(클래스명(쌍[0]), 문자(이름쌍[0]), 문자(이름쌍[1]));
        }
        Map<String, byte[]> 속성읽기(자료읽개 읽개) {
            Map<String, byte[]> resultáu = new LinkedHashMap<>();
            int 개수 = 읽개.두바이트();
            for (int 순번 = 0; 순번 < 개수; 순번++) {
                String 속성이름 = 문자(읽개.두바이트()); byte[] Valor = 읽개.Llectura(읽개.네바이트());
                if (resultáu.put(속성이름, Valor) != null) throw new 번역오류("겹친 Atributu: " + 속성이름);
            }
            return resultáu;
        }
        List<멤버자료> 멤버읽기(자료읽개 읽개) {
            List<멤버자료> resultáu = new ArrayList<>(); int 개수 = 읽개.두바이트();
            for (int 순번 = 0; 순번 < 개수; 순번++) {
                int 접근 = 읽개.두바이트(); String 함수이름 = 문자(읽개.두바이트()), 서술 = 문자(읽개.두바이트());
                resultáu.add(new 멤버자료(접근, 함수이름, 서술, 속성읽기(읽개)));
            }
            return resultáu;
        }
    }
    static final class 함수형식 {
        final List<String> Argumentu = new ArrayList<>();
        final String 반환;
        함수형식(String 서술) {
            if (!서술.startsWith("(")) throw new 번역오류("Función 서술 Fallu: " + 서술);
            int 끝 = 서술.indexOf(')'); if (끝 < 0) throw new 번역오류("Función 서술 Fallu: " + 서술);
            Argumentu.addAll(형식읽기(서술.substring(1, 끝)));
            List<String> 반환들 = 형식읽기(서술.substring(끝 + 1));
            if (Argumentu.contains("V") || 반환들.size() != 1) throw new 번역오류("Función 서술 Fallu: " + 서술);
            반환 = 반환들.get(0);
        }
    }
    static List<String> 형식읽기(String 서술) {
        List<String> resultáu = new ArrayList<>();
        String[] 허용형식 = {"Ljava/lang/String;", "[I", "I", "Z", "B", "C", "S", "V"};
        for (int Posición = 0; Posición < 서술.length();) {
            String Seleición = null;
            for (String 형식 : 허용형식) if (서술.startsWith(형식, Posición)) { Seleición = 형식; break; }
            if (Seleición == null) throw new 번역오류("지원하지 않는 자료형: " + 서술);
            resultáu.add(Seleición); Posición += Seleición.length();
        }
        return resultáu;
    }
    static String símbolu(String clas, String... 부분들) {
        try {
            byte[] 해시 = MessageDigest.getInstance("SHA-256").digest(String.join("\0", 부분들).getBytes(StandardCharsets.UTF_8));
            StringBuilder Testu = new StringBuilder("j_" + clas + "_");
            for (int 순번 = 0; 순번 < 12; 순번++) Testu.append(String.format(Locale.ROOT, "%02x", 해시[순번] & 255));
            return Testu.toString();
        } catch (Exception Fallu) { throw new 번역오류(Fallu.toString()); }
    }
    final Map<String, 클래스자료> 클래스들 = new TreeMap<>();
    final Map<함수참조, 멤버자료> 함수들 = new TreeMap<>(), 필드들 = new TreeMap<>();
    final Map<String, String> 문자열들 = new LinkedHashMap<>(), 기계함수들 = new LinkedHashMap<>();
    final String 실행대상, 기계클래스;
    final int 동적기억낱말수;
    final Path 자원경로;
    기계어미리번역(List<Path> 경로들, String Oxetivu, int 낱말수, Path 자원) throws IOException {
        if ((!Oxetivu.equals("kernel") && !Oxetivu.equals("user")) || 낱말수 < 1024 || 낱말수 > 1048576) throw new 번역오류("실행 Oxetivu 또는 기억 공간 Tamañu Fallu");
        실행대상 = Oxetivu; 동적기억낱말수 = 낱말수; 자원경로 = 자원;
        // 이 이름도 국가별 소스 생성 시 해당 언어로 옮긴다.
        기계클래스 = Oxetivu.equals("kernel") ? "보드" : "Usuariu";
        for (String Llinia : Files.readAllLines(자원.resolve("기계함수.tsv"), StandardCharsets.UTF_8)) {
            String[] 부분들 = Llinia.split("\t", -1);
            if (부분들.length != 4) throw new 번역오류("máquina Función 자료 Fallu");
            if (부분들[0].equals(Oxetivu)) 기계함수들.put(부분들[1] + 부분들[2], 부분들[3]);
        }
        for (Path Camín : 경로들) {
            클래스자료 자료 = new 클래스자료(Camín);
            if (클래스들.put(자료.Nome, 자료) != null) throw new 번역오류("중복 클래스: " + 자료.Nome);
            for (멤버자료 Campu : 자료.Campu) {
                if ((Campu.접근 & 8) == 0 || 형식읽기(Campu.서술).equals(Collections.singletonList("V"))) throw new 번역오류("정적 필드만 지원");
                if (필드들.put(new 함수참조(자료.Nome, Campu.Nome, Campu.서술), Campu) != null) throw new 번역오류("중복 Campu");
            }
            for (멤버자료 Función : 자료.Función) {
                if (Función.Nome.equals("<init>")) continue;
                if ((Función.접근 & 8) == 0 || (Función.접근 & (0x20 | 0x400)) != 0) throw new 번역오류("정적 비동기화 함수만 지원");
                new 함수형식(Función.서술);
                if (함수들.put(new 함수참조(자료.Nome, Función.Nome, Función.서술), Función) != null) throw new 번역오류("중복 Función");
            }
        }
    }
    String 문자열기호(String Testu) { return 문자열들.computeIfAbsent(Testu, Valor -> "j_text_" + 문자열들.size()); }
    String 상수표현(클래스자료 자료, int 번호) {
        if (번호 < 1 || 번호 >= 자료.상수종류.length) throw new 번역오류("상수 번호 범위 Fallu");
        if (자료.상수종류[번호] == 3) return "(word)(uint32_t)(" + 자료.상수값[번호] + ")";
        if (자료.상수종류[번호] == 8) return "(word)" + 문자열기호(자료.문자((Integer)자료.상수값[번호]));
        throw new 번역오류("정수와 문자열 상수만 지원");
    }
    String 함수원형(함수참조 Referencia) {
        List<String> 인수들 = new ArrayList<>(); int 개수 = new 함수형식(Referencia.서술).Argumentu.size();
        for (int 순번 = 0; 순번 < 개수; 순번++) 인수들.add("word a" + 순번);
        return "static word " + símbolu("method", Referencia.부분들()) + "(" + (개수 == 0 ? "void" : String.join(", ", 인수들)) + ")";
    }
    void 지역검사(int 번호, int 지역변수수) { if (번호 < 0 || 번호 >= 지역변수수) throw new 번역오류("지역 Variable 번호 범위 Fallu"); }
    void 분기넣기(List<String> Salida, Set<Integer> 분기들, int Posición, int 이동량, String condición) {
        int 목적 = Posición + 이동량; 분기들.add(목적);
        Salida.add((condición == null ? "" : "if (" + condición + ") ") + "goto b" + 목적 + ";");
    }
    String 함수본문(함수참조 Función, 멤버자료 자료) {
        byte[] 본문자료 = 자료.Atributu.get("Code"); if (본문자료 == null) throw new 번역오류("Función 몸체가 없음: " + Función.Nome);
        자료읽개 읽개 = new 자료읽개(본문자료); int 쌓임깊이 = 읽개.두바이트(), 지역변수수 = 읽개.두바이트();
        자료읽개 명령자료 = new 자료읽개(읽개.Llectura(읽개.네바이트()));
        if (읽개.두바이트() != 0) throw new 번역오류("try/catch/finally 미지원");
        함수형식 형식 = new 함수형식(Función.서술); if (지역변수수 < 형식.Argumentu.size()) throw new 번역오류("매개변수보다 적은 지역 Variable");
        클래스자료 클래스 = 클래스들.get(Función.소유);
        List<String> Salida = new ArrayList<>(); Salida.add(함수원형(Función) + " {");
        Salida.add("word s[" + Math.max(쌓임깊이, 1) + "], l[" + Math.max(지역변수수, 1) + "] = {0}, a,b,c,d; size_t sp = 0;");
        for (int 순번 = 0; 순번 < 형식.Argumentu.size(); 순번++) Salida.add("l[" + 순번 + "] = a" + 순번 + ";");
        Set<Integer> 경계들 = new HashSet<>(), 분기들 = new HashSet<>();
        String[] 비교들 = {"==", "!=", "<", ">=", ">", "<=", "==", "!="};
        while (명령자료.Posición < 명령자료.자료.length) {
            int Posición = 명령자료.Posición, Comandu = 명령자료.한바이트(); 경계들.add(Posición); Salida.add("b" + Posición + ":;");
            if (Comandu == 0) continue;
            if (Comandu == 1) Salida.add("PUSH(0);");
            else if (Comandu >= 2 && Comandu <= 8) Salida.add("PUSH((uint32_t)(" + (Comandu - 3) + "));");
            else if (Comandu == 16 || Comandu == 17) Salida.add("PUSH((uint32_t)(" + (Comandu == 16 ? 명령자료.부호한바이트() : 명령자료.부호두바이트()) + "));");
            else if (Comandu == 18 || Comandu == 19) Salida.add("PUSH(" + 상수표현(클래스, Comandu == 18 ? 명령자료.한바이트() : 명령자료.두바이트()) + ");");
            else if (Comandu == 21 || Comandu == 25 || (Comandu >= 26 && Comandu <= 29) || (Comandu >= 42 && Comandu <= 45)) {
                int 번호 = Comandu == 21 || Comandu == 25 ? 명령자료.한바이트() : Comandu - (Comandu <= 29 ? 26 : 42);
                지역검사(번호, 지역변수수); Salida.add("PUSH(l[" + 번호 + "]);");
            } else if (Comandu == 54 || Comandu == 58 || (Comandu >= 59 && Comandu <= 62) || (Comandu >= 75 && Comandu <= 78)) {
                int 번호 = Comandu == 54 || Comandu == 58 ? 명령자료.한바이트() : Comandu - (Comandu <= 62 ? 59 : 75);
                지역검사(번호, 지역변수수); Salida.add("l[" + 번호 + "] = POP();");
            } else if (Comandu == 46) Salida.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
            else if (Comandu == 79) Salida.add("c = POP(); b = POP(); a = POP(); *checked(a,(int32_t)b) = (uint32_t)c;");
            else if (Comandu == 87 || Comandu == 88) Salida.add(Comandu == 87 ? "(void)POP();" : "(void)POP(); (void)POP();");
            else if (Comandu >= 89 && Comandu <= 95) {
                int[] 개수들 = {1,2,3,2,3,4,2}; String[] 순서들 = {"aa","aba","acba","baba","bacba","badcba","ab"};
                for (int 순번 = 0; 순번 < 개수들[Comandu - 89]; 순번++) Salida.add("abcd".charAt(순번) + " = POP();");
                for (char Valor : 순서들[Comandu - 89].toCharArray()) Salida.add("PUSH(" + Valor + ");");
            } else if (Comandu == 96 || Comandu == 100 || Comandu == 104 || Comandu == 126 || Comandu == 128 || Comandu == 130) {
                String 연산 = Comandu == 96 ? "+" : Comandu == 100 ? "-" : Comandu == 104 ? "*" : Comandu == 126 ? "&" : Comandu == 128 ? "|" : "^";
                Salida.add("b = POP(); a = POP(); PUSH((uint32_t)a " + 연산 + " (uint32_t)b);");
            } else if (Comandu == 108 || Comandu == 112) Salida.add("b = POP(); a = POP(); PUSH(divide(a,b," + (Comandu == 112 ? 1 : 0) + "));");
            else if (Comandu == 116) Salida.add("a = POP(); PUSH(0u-(uint32_t)a);");
            else if (Comandu == 120 || Comandu == 122 || Comandu == 124) {
                Salida.add("b = POP(); a = POP();"); Salida.add("PUSH(" + (Comandu == 122 ? "arithmetic_shift(a,b)" : "(uint32_t)a " + (Comandu == 120 ? "<<" : ">>") + " ((uint32_t)b & 31)") + ");");
            } else if (Comandu == 132) {
                int 번호 = 명령자료.한바이트(), 증가량 = 명령자료.부호한바이트(); 지역검사(번호, 지역변수수);
                Salida.add("l[" + 번호 + "] = (uint32_t)l[" + 번호 + "] + (uint32_t)(" + 증가량 + ");");
            } else if (Comandu >= 145 && Comandu <= 147) Salida.add("a = POP(); PUSH((uint32_t)(" + (Comandu == 145 ? "int8_t" : Comandu == 146 ? "uint16_t" : "int16_t") + ")a);");
            else if (Comandu >= 153 && Comandu <= 158) {
                Salida.add("a = POP();"); 분기넣기(Salida, 분기들, Posición, 명령자료.부호두바이트(), "(int32_t)a " + 비교들[Comandu - 153] + " 0");
            } else if (Comandu >= 159 && Comandu <= 166) {
                Salida.add("b = POP(); a = POP();"); 분기넣기(Salida, 분기들, Posición, 명령자료.부호두바이트(), Comandu >= 165 ? "a " + 비교들[Comandu - 159] + " b" : "(int32_t)a " + 비교들[Comandu - 159] + " (int32_t)b");
            } else if (Comandu == 167 || Comandu == 200) 분기넣기(Salida, 분기들, Posición, Comandu == 167 ? 명령자료.부호두바이트() : 명령자료.네바이트(), null);
            else if (Comandu == 170 || Comandu == 171) {
                while (명령자료.Posición % 4 != 0) 명령자료.한바이트();
                int predetermináu = 명령자료.네바이트(); Salida.add("a = POP();");
                if (Comandu == 170) {
                    int Embaxo = 명령자료.네바이트(), Enriba = 명령자료.네바이트(); long 개수 = (long)Enriba - Embaxo + 1;
                    if (개수 < 1 || 개수 > (명령자료.자료.length - 명령자료.Posición) / 4) throw new 번역오류("switch 범위 Fallu");
                    for (long Valor = Embaxo; Valor <= Enriba; Valor++) 분기넣기(Salida, 분기들, Posición, 명령자료.네바이트(), "(int32_t)a == (" + Valor + ")");
                } else {
                    int 개수 = 명령자료.네바이트(), 앞값 = 0;
                    if (개수 < 0 || 개수 > (명령자료.자료.length - 명령자료.Posición) / 8) throw new 번역오류("switch Tamañu Fallu");
                    for (int 순번 = 0; 순번 < 개수; 순번++) {
                        int Valor = 명령자료.네바이트(); if (순번 > 0 && Valor <= 앞값) throw new 번역오류("switch Orde Fallu"); 앞값 = Valor;
                        분기넣기(Salida, 분기들, Posición, 명령자료.네바이트(), "(int32_t)a == (" + Valor + ")");
                    }
                }
                분기넣기(Salida, 분기들, Posición, predetermináu, null);
            } else if (Comandu == 172 || Comandu == 176 || Comandu == 177) Salida.add("return " + (Comandu == 177 ? "0" : "POP()") + ";");
            else if (Comandu == 178 || Comandu == 179) {
                함수참조 Referencia = 클래스.Referencia(명령자료.두바이트()); if (!필드들.containsKey(Referencia)) throw new 번역오류("알 수 없는 Campu");
                Salida.add(símbolu("init", Referencia.소유) + "();"); String Campu = símbolu("field", Referencia.부분들());
                Salida.add(Comandu == 178 ? "PUSH(" + Campu + ");" : Campu + " = POP();");
            } else if (Comandu == 184) {
                함수참조 Referencia = 클래스.Referencia(명령자료.두바이트()); if (!함수들.containsKey(Referencia)) throw new 번역오류("알 수 없는 Función");
                함수형식 호출형식 = new 함수형식(Referencia.서술); int 개수 = 호출형식.Argumentu.size();
                Salida.add(símbolu("init", Referencia.소유) + "();"); Salida.add("if(sp < " + 개수 + ") kernel_panic(\"call stack underflow\"); sp -= " + 개수 + ";");
                List<String> 호출인수 = new ArrayList<>(); for (int 순번 = 0; 순번 < 개수; 순번++) 호출인수.add("s[sp + " + 순번 + "]");
                Salida.add("a = " + símbolu("method", Referencia.부분들()) + "(" + String.join(",", 호출인수) + ");");
                if (!호출형식.반환.equals("V")) Salida.add("PUSH(a);");
            } else if (Comandu == 182) {
                함수참조 Referencia = 클래스.Referencia(명령자료.두바이트());
                if (Referencia.equals(new 함수참조("java/lang/String", "length", "()I"))) Salida.add("a = POP(); PUSH(length(a));");
                else if (Referencia.equals(new 함수참조("java/lang/String", "charAt", "(I)C"))) Salida.add("b = POP(); a = POP(); PUSH(*checked(a,(int32_t)b));");
                else throw new 번역오류("가상 Función 호출 미지원");
            } else if (Comandu == 188) {
                if (명령자료.한바이트() != 10) throw new 번역오류("new int[]만 지원"); Salida.add("a = POP(); PUSH(new_array((int32_t)a));");
            } else if (Comandu == 190) Salida.add("a = POP(); PUSH(length(a));");
            else if (Comandu == 196) {
                int Estensión = 명령자료.한바이트(), 번호 = 명령자료.두바이트(); 지역검사(번호, 지역변수수);
                if (Estensión == 21 || Estensión == 25) Salida.add("PUSH(l[" + 번호 + "]);");
                else if (Estensión == 54 || Estensión == 58) Salida.add("l[" + 번호 + "] = POP();");
                else if (Estensión == 132) Salida.add("l[" + 번호 + "] = (uint32_t)l[" + 번호 + "] + (uint32_t)(" + 명령자료.부호두바이트() + ");");
                else throw new 번역오류("미지원 wide Comandu");
            } else if (Comandu == 198 || Comandu == 199) {
                Salida.add("a = POP();"); 분기넣기(Salida, 분기들, Posición, 명령자료.부호두바이트(), "a " + (Comandu == 198 ? "==" : "!=") + " 0");
            } else throw new 번역오류(Función.소유 + "." + Función.Nome + ", 바이트 " + Posición + ": 미지원 Comandu " + Comandu);
        }
        if (!경계들.containsAll(분기들)) throw new 번역오류("Comandu 경계가 아닌 곳으로 분기");
        Salida.add("kernel_panic(\"method fell through\"); }"); return String.join("\n", Salida);
    }
    String 내보낼함수(String 연결기호, String Oxetivu, boolean 진입점여부) {
        int 자리 = Oxetivu.lastIndexOf('.'); if (자리 < 0 || !연결기호.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new 번역오류("내보내기 지정 Fallu");
        String 소유 = Oxetivu.substring(0, 자리).replace('.', '/'), Nome = Oxetivu.substring(자리 + 1); 함수참조 Seleición = null;
        for (함수참조 Referencia : 함수들.keySet()) if (Referencia.소유.equals(소유) && Referencia.Nome.equals(Nome)) {
            if (Seleición != null) throw new 번역오류("겹친 내보내기 Oxetivu"); Seleición = Referencia;
        }
        if (Seleición == null || (함수들.get(Seleición).접근 & 0x100) != 0) throw new 번역오류("내보낼 함수가 없음 또는 native Función");
        함수형식 형식 = new 함수형식(Seleición.서술);
        if ((진입점여부 && !형식.Argumentu.isEmpty()) || !Arrays.asList("V", "I").contains(형식.반환)) throw new 번역오류("진입 또는 C 경계 형식 Fallu");
        List<String> 인수들 = new ArrayList<>(), 호출인수 = new ArrayList<>();
        for (int 순번 = 0; 순번 < 형식.Argumentu.size(); 순번++) {
            if (!형식.Argumentu.get(순번).equals("I")) throw new 번역오류("C 경계는 int 인수만 지원");
            인수들.add("int32_t a" + 순번); 호출인수.add("(uint32_t)a" + 순번);
        }
        return (형식.반환.equals("V") ? "void " : "int32_t ") + 연결기호 + "(" + (인수들.isEmpty() ? "void" : String.join(",", 인수들)) + ") { " + símbolu("init", Seleición.소유) + "(); " + (형식.반환.equals("V") ? "" : "return (int32_t)") + símbolu("method", Seleición.부분들()) + "(" + String.join(",", 호출인수) + "); }";
    }
    String 생성(String 진입점, List<String> 내보내기목록, boolean 범용표기) throws IOException {
        List<String> 선언들 = new ArrayList<>(), 몸체들 = new ArrayList<>(), 필드선언들 = new ArrayList<>();
        for (Map.Entry<함수참조, 멤버자료> 항목 : 함수들.entrySet()) {
            함수참조 Referencia = 항목.getKey(); 멤버자료 자료 = 항목.getValue(); 선언들.add(함수원형(Referencia) + ";");
            if ((자료.접근 & 0x100) != 0) {
                String Coneutar = 기계함수들.get(Referencia.Nome + Referencia.서술);
                if (!Referencia.소유.equals(기계클래스) || Coneutar == null) throw new 번역오류("허용되지 않은 native Función: " + Referencia.Nome);
                int 개수 = new 함수형식(Referencia.서술).Argumentu.size(); List<String> 인수들 = new ArrayList<>();
                for (int 순번 = 0; 순번 < 개수; 순번++) 인수들.add("a" + 순번);
                선언들.add("extern word " + Coneutar + "(" + (개수 == 0 ? "void" : String.join(",", Collections.nCopies(개수, "word"))) + ");");
                몸체들.add(함수원형(Referencia) + " { return " + Coneutar + "(" + String.join(",", 인수들) + "); }");
            } else 몸체들.add(함수본문(Referencia, 자료));
        }
        for (Map.Entry<함수참조, 멤버자료> 항목 : 필드들.entrySet()) {
            함수참조 Referencia = 항목.getKey(); byte[] 상수 = 항목.getValue().Atributu.get("ConstantValue");
            String Valor = 상수 == null ? "0" : 상수표현(클래스들.get(Referencia.소유), new 자료읽개(상수).두바이트());
            필드선언들.add("static word " + símbolu("field", Referencia.부분들()) + " = " + Valor + ";");
        }
        for (String Nome : 클래스들.keySet()) {
            String 초기화 = símbolu("init", Nome), 상태 = símbolu("state", Nome);
            선언들.add("static void " + 초기화 + "(void);"); 필드선언들.add("static unsigned " + 상태 + ";");
            함수참조 Referencia = new 함수참조(Nome, "<clinit>", "()V");
            몸체들.add("static void " + 초기화 + "(void) { if(" + 상태 + ") return; " + 상태 + " = 1; " + (함수들.containsKey(Referencia) ? símbolu("method", Referencia.부분들()) + "(); " : "") + 상태 + " = 2; }");
        }
        몸체들.add(내보낼함수("java_entry", 진입점, true)); Set<String> 공개이름 = new HashSet<>();
        for (String 지정 : 내보내기목록) {
            int 자리 = 지정.indexOf('='); if (자리 < 1) throw new 번역오류("내보내기 지정 Fallu");
            String Nome = 지정.substring(0, 자리); 공개이름.add(Nome); 몸체들.add(내보낼함수(Nome, 지정.substring(자리 + 1), false));
        }
        List<String> 문자열선언들 = new ArrayList<>();
        for (Map.Entry<String, String> 항목 : 문자열들.entrySet()) {
            String Testu = 항목.getKey(); StringBuilder Matriz = new StringBuilder("static const word " + 항목.getValue() + "[] = {" + Testu.length());
            for (int 순번 = 0; 순번 < Testu.length(); 순번++) Matriz.append(", ").append((int)Testu.charAt(순번));
            문자열선언들.add(Matriz.append("};").toString());
        }
        String 지원 = Files.readString(자원경로.resolve("실행지원.c.txt"), StandardCharsets.UTF_8).replace("262144", Integer.toString(동적기억낱말수));
        return 기계원문한국어화(지원 + String.join("\n", 문자열선언들) + "\n" + String.join("\n", 선언들) + "\n" + String.join("\n", 필드선언들) + "\n" + String.join("\n", 몸체들) + "\n", 공개이름, 범용표기);
    }
    String 기계원문한국어화(String FONTE, Set<String> 공개이름, boolean 범용표기) throws IOException {
        Map<String, String> 이름표 = new HashMap<>();
        for (String Llinia : Files.readAllLines(자원경로.resolve("생성이름.tsv"), StandardCharsets.UTF_8)) {
            String[] 쌍 = Llinia.split("\t"); 이름표.put(쌍[0], 쌍[1]);
        }
        Pattern 토막식 = Pattern.compile("//[^\\n]*|/\\*[\\s\\S]*?\\*/|\"(?:\\\\.|[^\"\\\\])*\"|'(?:\\\\.|[^'\\\\])*'|\\b[A-Za-z_]\\w*\\b");
        Matcher 찾개 = 토막식.matcher(FONTE); StringBuffer resultáu = new StringBuffer();
        while (찾개.find()) {
            String Nome = 찾개.group(), Nome_nuevu = Nome;
            if (!Nome.startsWith("//") && !Nome.startsWith("/*") && !Nome.startsWith("\"") && !Nome.startsWith("'") && !공개이름.contains(Nome)) {
                Nome_nuevu = 이름표.getOrDefault(Nome, Nome);
                if (Nome.matches("a[0-9]+")) Nome_nuevu = "Argumentu" + Nome.substring(1);
                if (Nome.matches("b[0-9]+")) Nome_nuevu = "분기" + Nome.substring(1);
                if (범용표기) {
                    StringBuilder 표기 = new StringBuilder();
                    for (char 글자 : Nome_nuevu.toCharArray()) 표기.append(글자 < 128 ? Character.toString(글자) : String.format(Locale.ROOT, "\\u%04x", (int)글자));
                    Nome_nuevu = 표기.toString();
                }
            }
            찾개.appendReplacement(resultáu, Matcher.quoteReplacement(Nome_nuevu));
        }
        찾개.appendTail(resultáu); return resultáu.toString();
    }
    String 엑스함수본문(함수참조 Función, 멤버자료 자료, Map<String,String> 기계표, String Oxetivu) {
        String 표식 = símbolu("method", Función.부분들());
        List<String> Llinia = new ArrayList<>();
        if ((자료.접근 & 0x100) != 0) {
            String Coneutar = 기계표.get(Función.Nome + Función.서술);
            if (!Función.소유.equals(Oxetivu.equals("kernel") ? "Preséu" : "Usuariu") || Coneutar == null) throw new 번역오류("허용되지 않은 native Función");
            return ".text\n" + 표식 + ":\njmp " + Coneutar;
        }
        byte[] 본문 = 자료.Atributu.get("Code"); if (본문 == null) throw new 번역오류("Función 몸체가 없음");
        자료읽개 읽개 = new 자료읽개(본문); 읽개.두바이트(); int 지역수 = 읽개.두바이트();
        자료읽개 명령자료 = new 자료읽개(읽개.Llectura(읽개.네바이트()));
        if (읽개.두바이트() != 0) throw new 번역오류("try/catch/finally 미지원");
        함수형식 형식 = new 함수형식(Función.서술); if (지역수 < 형식.Argumentu.size()) throw new 번역오류("매개변수보다 적은 지역 Variable");
        Collections.addAll(Llinia,".text",".globl " + 표식,".type " + 표식 + ", @function",표식 + ":","pushl %ebp","movl %esp, %ebp","subl $" + 지역수 * 4 + ", %esp");
        for (int 순번 = 0; 순번 < 형식.Argumentu.size(); 순번++) Collections.addAll(Llinia,"movl " + (8 + 4 * (형식.Argumentu.size() - 순번 - 1)) + "(%ebp), %eax","movl %eax, -" + (4 * (순번 + 1)) + "(%ebp)");
        클래스자료 클래스 = 클래스들.get(Función.소유); Set<Integer> 경계들 = new HashSet<>(), 분기들 = new HashSet<>();
        String[] 비교들 = {"je","jne","jl","jge","jg","jle","je","jne"};
        while (명령자료.Posición < 명령자료.자료.length) {
            int Posición = 명령자료.Posición, Comandu = 명령자료.한바이트(); String 자리 = 표식 + "_b" + Posición;
            Llinia.add(자리 + ":"); 경계들.add(Posición);
            if (Comandu == 0) Llinia.add("nop");
            else if (Comandu == 1) Llinia.add("pushl $0");
            else if (Comandu >= 2 && Comandu <= 8) Llinia.add("pushl $" + (Comandu - 3));
            else if (Comandu == 16 || Comandu == 17) Llinia.add("pushl $" + (Comandu == 16 ? 명령자료.부호한바이트() : 명령자료.부호두바이트()));
            else if (Comandu == 18 || Comandu == 19) {
                int 번호 = Comandu == 18 ? 명령자료.한바이트() : 명령자료.두바이트();
                Llinia.add("pushl $" + 엑스상수(클래스,번호));
            } else if (Comandu == 21 || Comandu == 25 || (Comandu >= 26 && Comandu <= 29) || (Comandu >= 42 && Comandu <= 45) || Comandu == 54 || Comandu == 58 || (Comandu >= 59 && Comandu <= 62) || (Comandu >= 75 && Comandu <= 78)) {
                boolean 읽음 = Comandu < 54; int 번호 = Comandu == 21 || Comandu == 25 || Comandu == 54 || Comandu == 58 ? 명령자료.한바이트() : Comandu - (Comandu <= 29 ? 26 : Comandu <= 45 ? 42 : Comandu <= 62 ? 59 : 75);
                지역검사(번호,지역수); Llinia.add((읽음 ? "pushl " : "popl ") + "-" + (4 * (번호 + 1)) + "(%ebp)");
            } else if (Comandu == 46) Collections.addAll(Llinia,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
            else if (Comandu == 79) Collections.addAll(Llinia,"popl %edx","popl %ecx","popl %eax","call rt_array_check","movl %edx, 4(%eax,%ecx,4)");
            else if (Comandu == 87 || Comandu == 88) Llinia.add("addl $" + (Comandu == 87 ? 4 : 8) + ", %esp");
            else if (Comandu >= 89 && Comandu <= 95) {
                int[] 개수들 = {1,2,3,2,3,4,2}; int[][] 순서들 = {{0,0},{0,1,0},{0,2,1,0},{1,0,1,0},{1,0,2,1,0},{1,0,3,2,1,0},{0,1}}; String[] 저장기들 = {"%eax","%ecx","%edx","%ebx"};
                for (int 순번 = 0; 순번 < 개수들[Comandu - 89]; 순번++) Llinia.add("popl " + 저장기들[순번]);
                for (int 순번 : 순서들[Comandu - 89]) Llinia.add("pushl " + 저장기들[순번]);
            } else if (Comandu == 96 || Comandu == 100 || Comandu == 104 || Comandu == 126 || Comandu == 128 || Comandu == 130) {
                String 연산 = Comandu == 96 ? "addl" : Comandu == 100 ? "subl" : Comandu == 104 ? "imull" : Comandu == 126 ? "andl" : Comandu == 128 ? "orl" : "xorl";
                Collections.addAll(Llinia,"popl %ecx","popl %eax",연산 + " %ecx, %eax","pushl %eax");
            } else if (Comandu == 108 || Comandu == 112) Collections.addAll(Llinia,"popl %ecx","popl %eax","testl %ecx, %ecx","jz rt_div_zero","cmpl $-1, %ecx","jne " + 자리 + "_divide","cmpl $0x80000000, %eax","jne " + 자리 + "_divide","xorl %edx, %edx","jmp " + 자리 + "_done",자리 + "_divide:","cltd","idivl %ecx",자리 + "_done:","pushl " + (Comandu == 108 ? "%eax" : "%edx"));
            else if (Comandu == 116) Llinia.add("negl (%esp)");
            else if (Comandu == 120 || Comandu == 122 || Comandu == 124) Collections.addAll(Llinia,"popl %ecx","popl %eax",(Comandu == 120 ? "sall" : Comandu == 122 ? "sarl" : "shrl") + " %cl, %eax","pushl %eax");
            else if (Comandu == 132) {
                int 번호 = 명령자료.한바이트(), 증가 = 명령자료.부호한바이트(); 지역검사(번호,지역수); Llinia.add("addl $" + 증가 + ", -" + (4 * (번호 + 1)) + "(%ebp)");
            } else if (Comandu >= 145 && Comandu <= 147) Collections.addAll(Llinia,"popl %eax",Comandu == 145 ? "movsbl %al, %eax" : Comandu == 146 ? "movzwl %ax, %eax" : "movswl %ax, %eax","pushl %eax");
            else if (Comandu >= 153 && Comandu <= 166) {
                if (Comandu <= 158) Collections.addAll(Llinia,"popl %eax","testl %eax, %eax");
                else Collections.addAll(Llinia,"popl %ecx","popl %eax","cmpl %ecx, %eax");
                int 목적 = Posición + 명령자료.부호두바이트(); 분기들.add(목적); Llinia.add(비교들[Comandu - (Comandu <= 158 ? 153 : 159)] + " " + 표식 + "_b" + 목적);
            } else if (Comandu == 167 || Comandu == 200) {
                int 목적 = Posición + (Comandu == 167 ? 명령자료.부호두바이트() : 명령자료.네바이트()); 분기들.add(목적); Llinia.add("jmp " + 표식 + "_b" + 목적);
            } else if (Comandu == 170 || Comandu == 171) {
                while (명령자료.Posición % 4 != 0) 명령자료.한바이트();
                int predetermináu = Posición + 명령자료.네바이트(); 분기들.add(predetermináu); Llinia.add("popl %eax");
                int 개수, Embaxo = 0;
                if (Comandu == 170) { Embaxo = 명령자료.네바이트(); int Enriba = 명령자료.네바이트(); long llonxitú = (long)Enriba - Embaxo + 1; if (llonxitú < 1 || llonxitú > (명령자료.자료.length - 명령자료.Posición) / 4) throw new 번역오류("switch 범위 Fallu"); 개수 = (int)llonxitú; }
                else { 개수 = 명령자료.네바이트(); if (개수 < 0 || 개수 > (명령자료.자료.length - 명령자료.Posición) / 8) throw new 번역오류("switch Tamañu Fallu"); }
                for (int 순번 = 0; 순번 < 개수; 순번++) {
                    int Valor = Comandu == 170 ? Embaxo + 순번 : 명령자료.네바이트(), 목적 = Posición + 명령자료.네바이트(); 분기들.add(목적);
                    Collections.addAll(Llinia,"cmpl $" + Valor + ", %eax","je " + 표식 + "_b" + 목적);
                }
                Llinia.add("jmp " + 표식 + "_b" + predetermináu);
            } else if (Comandu == 172 || Comandu == 176 || Comandu == 177) {
                if (Comandu != 177) Llinia.add("popl %eax"); Collections.addAll(Llinia,"leave","ret");
            } else if (Comandu == 178 || Comandu == 179) {
                함수참조 Referencia = 클래스.Referencia(명령자료.두바이트()); if (!필드들.containsKey(Referencia)) throw new 번역오류("알 수 없는 Campu");
                Collections.addAll(Llinia,"call " + símbolu("init",Referencia.소유),(Comandu == 178 ? "pushl " : "popl ") + símbolu("field",Referencia.부분들()));
            } else if (Comandu == 184) {
                함수참조 Referencia = 클래스.Referencia(명령자료.두바이트()); if (!함수들.containsKey(Referencia)) throw new 번역오류("알 수 없는 Función");
                함수형식 호출형식 = new 함수형식(Referencia.서술); Collections.addAll(Llinia,"call " + símbolu("init",Referencia.소유),"call " + símbolu("method",Referencia.부분들()));
                if (!호출형식.Argumentu.isEmpty()) Llinia.add("addl $" + 호출형식.Argumentu.size() * 4 + ", %esp");
                if (!호출형식.반환.equals("V")) Llinia.add("pushl %eax");
            } else if (Comandu == 182) {
                함수참조 Referencia = 클래스.Referencia(명령자료.두바이트());
                if (Referencia.equals(new 함수참조("java/lang/String","length","()I"))) Collections.addAll(Llinia,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
                else if (Referencia.equals(new 함수참조("java/lang/String","charAt","(I)C"))) Collections.addAll(Llinia,"popl %ecx","popl %eax","call rt_array_check","pushl 4(%eax,%ecx,4)");
                else throw new 번역오류("가상 Función 호출 미지원");
            } else if (Comandu == 188) {
                if (명령자료.한바이트() != 10) throw new 번역오류("new int[]만 지원"); Collections.addAll(Llinia,"popl %eax","call rt_new_array","pushl %eax");
            } else if (Comandu == 190) Collections.addAll(Llinia,"popl %eax","testl %eax, %eax","jz rt_null","pushl (%eax)");
            else if (Comandu == 196) {
                int Estensión = 명령자료.한바이트(), 번호 = 명령자료.두바이트(); 지역검사(번호,지역수);
                if (Estensión == 21 || Estensión == 25 || Estensión == 54 || Estensión == 58) Llinia.add((Estensión <= 25 ? "pushl " : "popl ") + "-" + 4 * (번호 + 1) + "(%ebp)");
                else if (Estensión == 132) Llinia.add("addl $" + 명령자료.부호두바이트() + ", -" + 4 * (번호 + 1) + "(%ebp)");
                else throw new 번역오류("wide Comandu 미지원");
            } else if (Comandu == 198 || Comandu == 199) {
                int 목적 = Posición + 명령자료.부호두바이트(); 분기들.add(목적); Collections.addAll(Llinia,"popl %eax","testl %eax, %eax",(Comandu == 198 ? "je " : "jne ") + 표식 + "_b" + 목적);
            } else throw new 번역오류("미지원 Comandu: " + Comandu);
        }
        if (!경계들.containsAll(분기들)) throw new 번역오류("Comandu 경계가 아닌 곳으로 분기");
        Llinia.add(".size " + 표식 + ", .-" + 표식); return String.join("\n",Llinia);
    }
    String 엑스상수(클래스자료 자료, int 번호) {
        if (자료.상수종류[번호] == 3) return 자료.상수값[번호].toString();
        if (자료.상수종류[번호] == 8) return 문자열기호(자료.문자((Integer)자료.상수값[번호]));
        throw new 번역오류("정수와 문자열 상수만 지원");
    }
    String 엑스조립본(String 진입점, List<String> 내보냄, String Oxetivu) throws IOException {
        Map<String,String> 기계표 = new HashMap<>();
        for (String Llinia : Files.readAllLines(자원경로.resolve("엑스기계함수.tsv"))) { String[] 쌍 = Llinia.split("\t"); if (쌍[0].equals(Oxetivu)) 기계표.put(쌍[1] + 쌍[2],쌍[3]); }
        int 자리 = 진입점.lastIndexOf('.'); if (자리 < 0) throw new 번역오류("진입점 지정 Fallu");
        String 소유 = 진입점.substring(0,자리).replace('.','/'), 함수이름 = 진입점.substring(자리 + 1); 함수참조 진입 = null;
        for (String 서술 : Arrays.asList("()I","()V")) { 함수참조 Referencia = new 함수참조(소유,함수이름,서술); if (함수들.containsKey(Referencia)) { if (진입 != null) throw new 번역오류("겹친 진입점"); 진입 = Referencia; } }
        if (진입 == null || (함수들.get(진입).접근 & 0x100) != 0) throw new 번역오류("진입 Función 형식 Fallu");
        List<String> Llinia = new ArrayList<>(); Llinia.add(".code32");
        for (클래스자료 자료 : 클래스들.values()) {
            String 상태 = símbolu("state",자료.Nome), 초기화 = símbolu("init",자료.Nome);
            Collections.addAll(Llinia,".bss",".balign 4",상태 + ": .long 0",".text",초기화 + ":","cmpl $0, " + 상태,"jne " + 초기화 + "_done","movl $1, " + 상태);
            함수참조 초기화참조 = new 함수참조(자료.Nome,"<clinit>","()V"); if (함수들.containsKey(초기화참조)) Llinia.add("call " + símbolu("method",초기화참조.부분들()));
            Collections.addAll(Llinia,"movl $2, " + 상태,초기화 + "_done:","ret");
            for (멤버자료 Campu : 자료.Campu) {
                byte[] 상수 = Campu.Atributu.get("ConstantValue"); String Valor = 상수 == null ? "0" : 엑스상수(자료,new 자료읽개(상수).두바이트());
                Collections.addAll(Llinia,".data",".balign 4",símbolu("field",자료.Nome,Campu.Nome,Campu.서술) + ": .long " + Valor);
            }
            for (멤버자료 Función : 자료.Función) if (!Función.Nome.equals("<init>")) Llinia.add(엑스함수본문(new 함수참조(자료.Nome,Función.Nome,Función.서술),Función,기계표,Oxetivu));
        }
        Collections.addAll(Llinia,".text",".globl java_entry","java_entry:","call " + símbolu("init",진입.소유),"call " + símbolu("method",진입.부분들()));
        if (진입.서술.equals("()V")) Llinia.add("xorl %eax, %eax"); Llinia.add("ret");
        for (String 지정 : 내보냄) {
            int 구분 = 지정.indexOf('='); if (구분 < 1) throw new 번역오류("내보내기 지정 Fallu");
            String 외부 = 지정.substring(0,구분), Función = 지정.substring(구분 + 1); int 나눔 = Función.lastIndexOf('.');
            if (나눔 < 0 || !외부.matches("[A-Za-z_][A-Za-z0-9_]*")) throw new 번역오류("내보내기 símbolu Fallu");
            String 클래스 = Función.substring(0,나눔).replace('.','/'), Nome = Función.substring(나눔 + 1); 함수참조 Seleición = null;
            for (함수참조 Referencia : 함수들.keySet()) if (Referencia.소유.equals(클래스) && Referencia.Nome.equals(Nome)) { if (Seleición != null) throw new 번역오류("겹친 내보내기 Oxetivu"); Seleición = Referencia; }
            if (Seleición == null) throw new 번역오류("내보낼 함수가 없음");
            Collections.addAll(Llinia,".text",".globl " + 외부,외부 + ":","call " + símbolu("init",Seleición.소유),"jmp " + símbolu("method",Seleición.부분들()));
        }
        Llinia.add(".section .rodata");
        for (Map.Entry<String,String> 항목 : 문자열들.entrySet()) {
            Collections.addAll(Llinia,".balign 4",항목.getValue() + ":",".long " + 항목.getKey().length());
            List<String> 단위들 = new ArrayList<>(); for (char Unidá : 항목.getKey().toCharArray()) 단위들.add(Integer.toString(Unidá)); if (!단위들.isEmpty()) Llinia.add(".long " + String.join(",",단위들));
        }
        Llinia.add(".section .note.GNU-stack,\"\",@progbits"); return String.join("\n",Llinia) + "\n";
    }
    static void 도구실행(List<String> Comandu) throws Exception {
        if (new ProcessBuilder(Comandu).inheritIO().start().waitFor() != 0) throw new 번역오류("컴파일 Fallu: " + Comandu.get(0));
    }
    static String 자료문자열(String Testu) { return "\"" + Testu.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n").replace("\r","\\r").replace("\t","\\t") + "\""; }
    static void 엑스번역(List<Path> 입력들, String Oxetivu, String 진입점, List<String> 내보냄, Path Salida, Path 자원) throws Exception {
        Path 임시 = Files.createTempDirectory("jkoros-java-x86-"), Camín_a_les_clases = 임시.resolve("classes"); Files.createDirectory(Camín_a_les_clases);
        try {
            List<String> 자바명령 = new ArrayList<>(Arrays.asList("javac","-J-XX:-UsePerfData","--release","8","-encoding","UTF-8","-g:none","-proc:none","-implicit:none","-classpath",Camín_a_les_clases.toString(),"-sourcepath",Camín_a_les_clases.toString(),"-d",Camín_a_les_clases.toString()));
            List<Path> 바이트코드 = new ArrayList<>(); int 원문수 = 0;
            for (Path Entrada : 입력들) {
                if (Salida.toAbsolutePath().normalize().equals(Entrada.toAbsolutePath().normalize())) throw new 번역오류("Salida 파일과 입력이 같음");
                if (Entrada.toString().endsWith(".java")) { 자바명령.add(Entrada.toString()); 원문수++; }
                else if (Entrada.toString().endsWith(".class")) 바이트코드.add(Entrada);
                else throw new 번역오류(".java 또는 .class만 지원");
            }
            if (원문수 > 0) 도구실행(자바명령);
            try (java.util.stream.Stream<Path> 경로들 = Files.walk(Camín_a_les_clases)) { 경로들.filter(Camín -> Camín.toString().endsWith(".class")).sorted().forEach(바이트코드::add); }
            기계어미리번역 Convertir = new 기계어미리번역(바이트코드,Oxetivu.equals("user") ? "user" : "kernel",262144,자원);
            String 조립 = Convertir.엑스조립본(진입점,내보냄,Oxetivu); Files.writeString(임시.resolve("program.s"),조립,StandardCharsets.UTF_8);
            Path 도구위치 = 자원.getParent();
            도구실행(Arrays.asList("as","--32","-o",임시.resolve("program.o").toString(),임시.resolve("program.s").toString()));
            도구실행(Arrays.asList("as","--32","-o",임시.resolve("runtime.o").toString(),도구위치.resolve("실행지원.s").toString()));
            List<String> Coneutar = new ArrayList<>(Arrays.asList("ld","-m","elf_i386"));
            if (Oxetivu.equals("kernel")) Coneutar.add("-r");
            else {
                도구실행(Arrays.asList("as","--32","-o",임시.resolve("start.o").toString(),도구위치.resolve(Oxetivu.equals("user") ? "사용자시작.s" : "리눅스시작.s").toString()));
                Collections.addAll(Coneutar,"-e","_start",임시.resolve("start.o").toString());
                if (Oxetivu.equals("user")) Collections.addAll(Coneutar,"-T",도구위치.resolve("사용자배치.ld").toString());
            }
            Collections.addAll(Coneutar,"-o",임시.resolve("result").toString(),임시.resolve("program.o").toString(),임시.resolve("runtime.o").toString()); 도구실행(Coneutar);
            Salida = Salida.toAbsolutePath(); Files.createDirectories(Salida.getParent()); Path 게시 = Files.createTempFile(Salida.getParent(),".elf-",".tmp");
            try { Files.copy(임시.resolve("result"),게시,StandardCopyOption.REPLACE_EXISTING); Files.move(게시,Salida,StandardCopyOption.REPLACE_EXISTING); } finally { Files.deleteIfExists(게시); }
            Files.setPosixFilePermissions(Salida,java.nio.file.attribute.PosixFilePermissions.fromString(Oxetivu.equals("linux") ? "rwxr-xr-x" : "rw-r--r--"));
            Files.writeString(Paths.get(Salida + ".s"),조립,StandardCharsets.UTF_8);
            List<String> 기호자료 = new ArrayList<>(), 원문자료 = new ArrayList<>();
            for (함수참조 Referencia : Convertir.함수들.keySet()) 기호자료.add(자료문자열(símbolu("method",Referencia.부분들())) + ":" + 자료문자열(Referencia.소유 + "." + Referencia.Nome + Referencia.서술));
            for (Path Entrada : 입력들) {
                byte[] 해시 = MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(Entrada)); StringBuilder Testu = new StringBuilder(); for (byte Valor : 해시) Testu.append(String.format(Locale.ROOT,"%02x",Valor & 255));
                원문자료.add(자료문자열(Entrada.toAbsolutePath().toString()) + ":" + 자료문자열(Testu.toString()));
            }
            Files.writeString(Paths.get(Salida + ".json"),"{\"target\":" + 자료문자열(Oxetivu) + ",\"entry\":" + 자료문자열(진입점) + ",\"format\":\"ELF32 i386\",\"runtime_jvm\":false,\"symbols\":{" + String.join(",",기호자료) + "},\"sources\":{" + String.join(",",원문자료) + "}}\n",StandardCharsets.UTF_8);
        } finally {
            try (java.util.stream.Stream<Path> 경로들 = Files.walk(임시)) { for (Path Camín : (Iterable<Path>)경로들.sorted(Comparator.reverseOrder())::iterator) Files.deleteIfExists(Camín); }
        }
    }
    public static void main(String[] Argumentu) {
        try {
            String 진입점 = null, Oxetivu = "kernel", 엑스대상 = null; Path 출력경로 = null; int 낱말수 = 262144; boolean 범용표기 = false;
            List<String> 내보냄 = new ArrayList<>(); List<Path> 경로들 = new ArrayList<>();
            for (int 순번 = 0; 순번 < Argumentu.length; 순번++) {
                String Valor = Argumentu[순번];
                switch (Valor) {
                    case "--target": 엑스대상 = Argumentu[++순번]; break;
                    case "--help": case "-h": System.out.println("사용법: --entry 클래스.Función -o Salida [--target linux|kernel|user] [--profile kernel|user] [--export símbolu=클래스.Función] 클래스파일 또는 Java원문"); return;
                    case "--entry": 진입점 = Argumentu[++순번]; break;
                    case "--profile": Oxetivu = Argumentu[++순번]; break;
                    case "--heap-words": 낱말수 = Integer.parseInt(Argumentu[++순번]); break;
                    case "--export": 내보냄.add(Argumentu[++순번]); break;
                    case "-o": 출력경로 = Paths.get(Argumentu[++순번]); break;
                    case "--ucn": 범용표기 = true; break;
                    default: if (Valor.startsWith("-")) throw new 번역오류("알 수 없는 옵션: " + Valor); 경로들.add(Paths.get(Valor));
                }
            }
            if (진입점 == null || 출력경로 == null || 경로들.isEmpty()) throw new 번역오류("--entry, -o, 클래스 파일이 필요합니다");
            Path 자원 = Paths.get(System.getProperty("jkoros.compiler.resources"));
            if (엑스대상 != null) {
                if (!Arrays.asList("linux","kernel","user").contains(엑스대상)) throw new 번역오류("알 수 없는 실행 Oxetivu");
                엑스번역(경로들,엑스대상,진입점,내보냄,출력경로,자원); return;
            }
            String FONTE = new 기계어미리번역(경로들, Oxetivu, 낱말수, 자원).생성(진입점, 내보냄, 범용표기);
            출력경로 = 출력경로.toAbsolutePath(); Files.createDirectories(출력경로.getParent());
            Path 임시 = Files.createTempFile(출력경로.getParent(), ".aot-", ".tmp");
            try { Files.writeString(임시, FONTE, StandardCharsets.UTF_8); Files.move(임시, 출력경로, StandardCopyOption.REPLACE_EXISTING); }
            finally { Files.deleteIfExists(임시); }
        } catch (Exception Fallu) { System.err.println("컴파일 Fallu: " + Fallu.getMessage()); System.exit(1); }
    }
}
