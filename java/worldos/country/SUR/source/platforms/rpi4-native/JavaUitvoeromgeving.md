# Eigen ARM64 JVM 0.4와 Nederlands bibliotheek

Nederlands communicatie·uitzondering 사용법은 [Nederlands Java API](EigenJava/LEESMIJ_eb81d7d9.md), FUNCTIE_WAARDE·variabele_WAARDE·bestand 이름의 변경과 어원 근거는 [naamgeving LEESMIJ_eb81d7d9](naamgeving/LEESMIJ_eb81d7d9.md)를 참고한다.

JAR Uitvoeren_opdracht, extern_WAARDE IPv4 TCP/UDP, 별도 statisch_WAARDE 부분집합 `jaot`와 게스트 C 컴파일은 [FTP·C·JAR·AOT 매뉴얼](BestandsoverdrachtEnCompilatie.md)에 설명한다. bodemwaarde object_WAARDE·Thread·Swing은 JVM 경로의 기능이며 AOT steun_WAARDE 범위와 같지 않다.

이 구현은 **Linux 없이 부팅한 Java AOT 커널의 EL0에서 Uitvoeren_opdracht**한다. JDK/JRE의 거의 모든 기능을 제공하는 단계는 아직 아니다. HotSpot·OpenJDK les_WAARDE bibliotheek 전체를 이식하거나 Java SE 인증/TCK를 통과한 구현도 아니다. 이번 확장은 단일 les_WAARDE·statisch_WAARDE methode_WAARDE 중심이던 실행기를 object_WAARDE·bibliotheek Uitvoeren_opdracht 기반으로 넓힌 것이다.

## 실행과 compileren_bron

```sh
cd /home/user/jkoros/platforms/rpi4-native
make build
# Eigen kernel_WAARDE 안에서 bron_structuur compileren_bron → class Uitvoeren_opdracht, Nederlands API roepAan
python3 hulpmiddelen/Uitvoeren_Bestand.py tests/Javataal/HangulBron.java

# object_WAARDE·uitzondering 등은 host JDK로 Java 8 class를 만든 toestandErna Eigen 커널에서 Uitvoeren_opdracht
mkdir -p build/my-java
javac --release 8 -encoding UTF-8 -cp dist/jkoros-native-korean.jar \
  -d build/my-java tests/Javataal/testHangul.java
python3 hulpmiddelen/Uitvoeren_Bestand.py build/my-java/testHangul.class

# 의존 class 파일은 --include로 함께 transfer_WAARDE
javac --release 8 -encoding UTF-8 -d build/my-java tests/Javataal/testObjecten.java
python3 hulpmiddelen/Uitvoeren_Bestand.py build/my-java/testObjecten.class \
  --include build/my-java/Achtergrond_WAARDE.class --include build/my-java/branch_WAARDE.class \
  --include build/my-java/kanBerekenen.class

make test-jvm
```

`--include DIR`는 그 디렉터리의 class 파일을 재귀적으로 읽어 `패키지.les_WAARDE.class`라는 RAM bestand 이름으로 전송한다. 주 클래스도 패키지가 있다면 `--class-name 패키지.les_WAARDE`를 지정한다. 셸에서는 해당 이름으로 업로드하고 `java 패키지.les_WAARDE`로 실행한다. JVM 0.4는 Main-Class가 있는 16 KiB 이하 JAR도 `java -jar bestand.jar`로 실행한다. JAR 모드에서는 JAR 내부 클래스와 내장 Nederlands 클래스만 찾는다. distributie_WAARDE Nederlands bibliotheek JAR는 host javac의 classpath로 사용하며, 같은 클래스가 gebruikersruimte JVM ELF에도 Lezen 전용 자료로 포함된다. 일반 class 모드에서는 사용자가 같은 이름으로 올린 RAM class를 먼저 읽는다.

게스트 `javac`는 여전히 statisch_WAARDE methode_WAARDE, int/boolean/char/String, toestand·sprint_WAARDE, tekenreeks_WAARDE combineerWaarden, 일부 bestand 스트림 등의 **Eigen 부분집합 compiler**derdeOperand. object_WAARDE aangifte·상속·try/catch·Thread gebruik_WAARDE 소스를 게스트 javac가 bouwAlles 컴파일하는 것은 아니다. bovenwaarde 기능은 `javac --release 8`로 만든 class를 Eigen JVM에서 실행한다. Nederlands API 중 tekstuitvoer·Tekens 스칼라 FUNCTIE_WAARDE·bestand Lezen/쓰기는 게스트 컴파일러에도 연결했다. 다음처럼 전체 이름으로 호출한다.

```java
public class Begroeting {
    public static void main(String[] argumenten) throws Exception {
        Nederlands.Eigen.tekstuitvoer.schrijven_lijn("안녕하세요😀");
        Nederlands.Eigen.tekstuitvoer.schrijven_nummer(Nederlands.Eigen.Tekens.codepoint_AANTAL("HangulTekst😀"));
        Nederlands.Eigen.bestand.Schrijven("Begroeting.txt", "HangulTekst bestand😀");
        Nederlands.Eigen.tekstuitvoer.schrijven_lijn(Nederlands.Eigen.bestand.Lezen("Begroeting.txt"));
    }
}
```

## Eigen JVM에서 구현한 clip

| regio_WAARDE | 제공 clip |
|---|---|
| les_WAARDE | class 버전 45…52, 여러 les_WAARDE 로딩, 인스턴스/statisch_WAARDE veldwaarde, 생성자, 상속, 가상 roepAan, 인터페이스 roepAan, statisch_WAARDE initialiseren |
| WAARDE·opdracht | 32비트 int 계열, boolean/byte/char/short, verwijzen, 1차원 MATRIX_WAARDE, branch·switch·wide, instanceof/checkcast, category-1 operand_stack opdracht |
| uitzondering | 지원하는 표준 uitzondering genereren·throw·catch·finally, methode_WAARDE 경계를 넘는 Vooruit_WAARDE, getMessage; bodemwaarde limietwaarde verwijzen |
| Geheugen_gegevens | 비이동 mark/sweep GC, 빈 regio_WAARDE 병합, operand_stack·statisch_WAARDE veldwaarde·컬렉션·thread_WAARDE·모니터·tekenreeks_WAARDE 상수의 verwijzen behouden_WAARDE |
| tekenreeks_WAARDE | UTF-16, length/charAt/equals/isEmpty/substring/concat/hashCode/toString, String.valueOf(int), StringBuilder의 standaardwaarde genereren·append(int/boolean/char/String)·toString |
| nummer | Integer.parseInt/valueOf/intValue/toString, 작은 Integer 캐시, Math.abs/min/max(int) |
| 표준 tekstuitvoer | System.out/err, PrintStream.print/println의 int/boolean/char/String 및 빈 println |
| MATRIX_WAARDE | int/byte/boolean/char/short/verwijzen MATRIX_WAARDE, tijdsduur_WAARDE·clip Controles, verwijzen MATRIX_WAARDE item_element TYPE_WAARDE Controles, System.arraycopy의 overlapt/clip/item_element TYPE_WAARDE Controles |
| bestand | FileInputStream(String), FileOutputStream(String[,boolean]); read()/read(byte[][,offset,len]), write(int)/write(byte[][,offset,len]), close, tekstuitvoer flush. EOF는 -1 |
| 컬렉션 | ArrayList/List: add(E), get, set, remove(int), size, isEmpty, clear. HashMap/Map: put/get/remove/containsKey/size/isEmpty/clear |
| thread_WAARDE | Thread(), Thread(Runnable), Thread 상속, start/join/isAlive/currentThread/yield; synchronized methode_WAARDE·블록의 재진입·경합·uitzondering 시 versie_Opslag |
| UDP | DatagramSocket의 standaardwaarde/hardware_poort 생성자, send/receive/close/getLocalPort/setSoTimeout; DatagramPacket의 byte[]/tijdsduur_WAARDE genereren 및 ADRES·hardware_poort declaraties genereren, getData/getLength/getAddress/getPort/setLength |
| ADRES | InetAddress.getByName은 localhost/cijfer_WAARDE IPv4 (DNS wordtNietOndersteund), getLoopbackAddress/getHostAddress |
| tekening_WAARDE | Nederlands scherm API가 EL0 SVC를 통해 프레임버퍼에 사각형을 tekening_WAARDE; clip Controles |

컬렉션은 지정한 메서드만 제공하며 iterator/stream/uitlijnen_WAARDE·gebruikersruimte Definitie_WAARDE equals/hashCode 콜백은 없다. 사전의 열쇠는 String/Integer/null 사용을 시험했다. UTF-16 CODE_WAARDE 단위와 Unicode CODE_WAARDE 포인트 수는 구분한다. HangulTekst invoer_WAARDE samenstelling_WAARDE·normaliseren_WAARDE·아랍어 조판·GUI 다국어 글꼴은 이 tekenreeks_WAARDE 지원과 별개다.

예외는 Throwable/Exception/RuntimeException, ArithmeticException, NullPointerException, IndexOutOfBoundsException/ArrayIndexOutOfBoundsException/StringIndexOutOfBoundsException, IllegalArgumentException/NumberFormatException/IllegalThreadStateException, IOException/FileNotFoundException, IllegalStateException, ClassCastException, NegativeArraySizeException, ArrayStoreException, UnknownHostException, SocketTimeoutException의 제한된 genereren·gebied_WAARDE·처리를 제공한다. gebruikersruimte Definitie_WAARDE Throwable 상속, stack trace/cause/suppressed uitzondering, try-with-resources의 addSuppressed, 완전한 initialiseren fout 포장은 아직 없다. 잡히지 않은 예외는 actueel_item 전체 Java 실행을 실패로 끝낸다.

## Nederlands API

독립 패키지 **`Nederlands.Eigen`**를 사용한다. Linux판 `Nederlands.Javataal`eersteOperand 요구하는 NIO/Swing/HTTP API를 Eigen 커널에서 실행할 nummer 있다고 혼동하지 않도록 패키지를 나눴다. 이 라이브러리는 les_WAARDE Naam·methode_WAARDE·argumenten·veldwaarde·bestand 이름에 한국어를 사용한다. 표준 Java les_WAARDE 이름은 호환성을 위해 보존한다.

| les_WAARDE | 공개 기능 | 이름의 의미 |
|---|---|---|
| tekstuitvoer | Schrijven, schrijven_lijn, schrijven_nummer | tekstuitvoer(出力): 내용을 바깥으로 geëxporteerdeWaarde |
| Tekens | tijdsduur_WAARDE, gelijkeTekst, plakken_sms, knippen_WAARDE, parseren_geheel_getal/schrijven_geheel_getal_WAARDE, codepoint_AANTAL, coderen/ontsleutelen_gegevens | Tekens(文字), Encoding_WAARDE(符號): 글의 단위와 그 값을 바이트로 나타내는 regel_WAARDE |
| bestand | Lezen/Schrijven(String Naam), leesByteWaarde/schrijven_byte_WAARDE | 널리 쓰는 gebruikersruimte 용어를 보존; RAM 자료의 Naam |
| invoer_Lijst_f07b3200 | plus, Lezen, VERVANGEN_WAARDE, wissen_invoer, Grootte, informatie_leeg_WAARDE, wissen_Inhoud | invoer_Lijst_f07b3200(目錄): 순서가 있는 invoer_WAARDE_962f286b 모음 |
| woordenlijst | plaatsWaarde, Zoeken_invoer, bestaat, wissen_invoer, Grootte, wissen_Inhoud | woordenlijst(辭典): 찾는 말인 열쇠에 값을 toewijzing_WAARDE |
| voerTaakUit | starten(UitvoerbareTaak), wachtTotGereed(achtergrondwerker), RENDEMENT_taak, leeft | voerTaakUit thread_WAARDE: 한 app_f5044b9b 안의 Uitvoeren_opdracht Stream_WAARDE |
| communicatie | Openen, e_mailen, ontvangen, TIMEOUT, Sluiten | communicatie(通信), datagram(電文), poort_WAARDE: gegevens 교환·메시지·포트의 역할 |
| scherm | rechthoek, wissen_invoer | scherm(畫面): werkelijk_gegevens 그림을 표시하는 면 |
| kernel_WAARDE | milliseconde, rechthoek | Eigen JVM의 고정 native Verbinden; 일반 JNI는 아님 |

이 명명은 actueel_item 기능을 설명하는 용어 선택이다. 기존 한국어에 없던 역사적 어원을 만들어 주장하지 않는다. bestandsnaam_sms·식별자는 UTF-8 소스로 보관한다. `Tekens.ontsleutelen_gegevens`는 잘못된 UTF-8에 IllegalArgumentException을 던지며, `coderen`는 짝이 없는 서로게이트를 `?`로 바꾼다. `bestand.Lezen`는 엄격한 UTF-8 복호화를 적용한다. scherm 색은 `빨강 | (초록 << 8) | (파랑 << 16)` 형식이다.

## Uitvoeren_opdracht 제한과 남은 voerTaakUit

- 동시에 적재하는 class maximum 16개(Nederlands les_WAARDE declaraties), class당 16 KiB·constante_WAARDE 풀 511항목, 전체 methode_WAARDE/veldwaarde 각각 512개. methode_WAARDE CODE_WAARDE 8 KiB, lokaal_scope variabele_WAARDE·피연산자 operand_stack 각각 128슬롯, argumenten maximum 16개(this declaraties).
- VM 가닥은 main declaraties **실행당 maximum 4개**, 가닥당 roepAan nestingsdiepte 32. 100개 명령마다 Uitvoeren_opdracht 대상을 바꾼다. 네이티브 roepAan 도중에는 전환하지 않는다. pthread/SMP/OS 스레드가 아니며 Thread.sleep/interrupt/daemon/우선순위, Object.wait/notify, java.util.concurrent는 없다.
- object_WAARDE 힙은 32768개의 32비트 슬롯이다. 런타임의 AOT 배열은 werkelijk_gegevens 메모리에서 64비트 슬롯을 사용한다. GC가 있어도 대형 bestand·대형 tekenreeks_WAARDE·객체가 이 제한을 넘을 nummer 있다.
- 실행은 50만 bytecodeInstructies opdracht 및 커널의 약 2초 EL0 기한으로 제한된다. Swing의 invoer_WAARDE 대기는 기한을 갱신하고 Venster switch_MODUS 시 중단·재개한다. 일반 server_WAARDE·계산의 무제한 실행은 아직 없다. wordtNietOndersteund opdracht·bron_WAARDE 부족은 명시적인 오류로 종료한다.
- RAM bestand maximum 64개, 파일당 16384바이트, pad UTF-8 63바이트. RAM 디렉터리와 peer_WAARDE/절대 경로를 제공하며 영속 저장은 아직 없다. 내장 Nederlands class는 RAM bestand 슬롯을 소비하지 않는다. 셸의 `cd`로 정한 actueel_item 경로에서 bron_structuur·les_WAARDE·gegevens 파일을 읽는다.
- UDP는 Java 루프백 및 lwIP/SLIP를 통한 extern_WAARDE IPv4를 제공한다. werkelijk_gegevens GENET/Wi-Fi/DNS/TLS/HTTP 전체는 없다. datagram 512바이트, socket_WAARDE 8개, 소켓당 큐 4개. receive는 VM 가닥을 양보하며 대기하고 setSoTimeout을 적용하지만 전체 Uitvoeren_opdracht 기한은 여전히 적용된다.
- long/float/double, invokedynamic/람다, enum/annotation, 다차원 MATRIX_WAARDE, 완전한 MATRIX_WAARDE 공변성·인터페이스 laag_WAARDE Controles, Reflection/JNI/JIT, NIO/ZIP API/Charset 전체, 보안/Versleutelen_gegevens/국제화 전체, 전체 AWT/Swing/JavaFX는 미지원이다. Swing의 별도 steun_WAARDE 부분집합은 bodemwaarde 및 ontwikkeling 매뉴얼을 참고한다. les_WAARDE bestand 전체 검증기·toegang_invoer machtiging_WAARDE/보호된 멤버 검사는 아직 완전하지 않다. 손상된 입력은 EL0 beschermen_WAARDE grens_WAARDE 내에서 종료되도록 한다.

전체 OpenJDK를 목표로 하려면 다음은 별도의 주요 implementatie 단계다: 완전한 JVM WAARDE/valideren/les_WAARDE 로더와 uitzondering 모델 → 영속 VFS·mmap·Klok·원자 operatie_WAARDE·werkelijk_gegevens 스레드/synchroniseren ABI → OpenJDK java.base 및 native bibliotheek overzetting → mobiel_WAARDE 네트워크·TCP/IP → Venster 시스템/lettertype_WAARDE/입력기·java.desktop → Java SE 호환성 tests. actueel_item Eigen JVM의 일부 메서드를 더하는 것으로 이 작업이 완료되지는 않는다.

## valideren

`hulpmiddelen/test_JVM.py`는 같은 Java 8 class 파일의 출력을 host OpenJDK `-Xverify:all`과 QEMU raspi4b Eigen 커널에서 비교한다. object_WAARDE/상속/인터페이스·switch·MATRIX_WAARDE, uitzondering/finally, 컬렉션/GC, Thread/vergrendelen_WAARDE, Nederlands UTF-8/bestand/컬렉션, werkelijk_gegevens UDP 루프백/TIJD_WAARDE 초과, 게스트 HangulTekst bron_structuur compileren_bron, MATRIX_WAARDE TYPE_WAARDE/kopiëren_WAARDE/bestand grens_WAARDE·HangulTekst 패키지의 9개 비교 시험과 잘못된 class 버전/잘린 bestand weigeren_WAARDE 시험을 실행한다. UDP Taken_wortel 실행에는 host 루프백 socket_WAARDE 권한이 필요하다.

`hulpmiddelen/testOpstarten.py`는 kernel_WAARDE beschermen_WAARDE/회귀 시험과 별도로 Nederlands Java scherm API가 werkelijk_gegevens 픽셀을 그렸는지도 QMP scherm 캡처로 검사한다. 보고서는 `build/verification/jvm/report.json`, `build/verification/report.json`이며 시험한 kernel8.img의 SHA-256을 기록한다. werkelijk_gegevens Pi4 hardware_WAARDE machineopstart 시험과 전체 JDK 호환성 tests 결과는 아니다.


## JVM 0.3: 네트워크와 GUI extensie_WAARDE

`Socket`/`ServerSocket` genereren·Verbinden·accept·양방향 InputStream/OutputStream·close·EOF·TIJD_WAARDE 제한과 UTF-8 `String.getBytes`를 추가했다. JVM 0.4에서는 extern_WAARDE cijfer_WAARDE IPv4 TCP도 lwIP/SLIP에 연결했다. 연결형 beëindigen_punt 16개, Java 루프백 버퍼 1024바이트, extern_WAARDE TCP 버퍼 4096바이트다. DNS·TLS는 없다.

`JFrame`, `JPanel`, `JLabel`, `JButton`, `JTextField`, `ActionListener`, `ActionEvent`, `SwingUtilities.invokeLater`의 문서화한 부분집합을 네이티브 GUI에 연결했다. `setLayout(null)`과 명시적 좌표를 사용한다. 전체 OpenJDK Swing 또는 Java SE 호환 구현은 아니다. interactief 이벤트 대기는 Uitvoeren_opdracht 기한을 갱신하고 terminal switch_MODUS 시 프로세스 상태를 Store_WAARDE·복원한다. 이벤트 콜백 자체는 기존 bytecodeInstructies/CPU 기한을 따른다.

Nederlands `Venster`, `schermelement`, `verbinding_transport` 클래스를 distributie_WAARDE JAR와 Eigen JVM 내장 자원에 추가했다. 상세 methode_WAARDE·limietwaarde·bron_structuur·업로드 방법: [HangulTekst ontwikkeling 매뉴얼](ontwikkeling_guide.md).

## Nederlands 객체의 직접 Uitvoeren_opdracht

`Venster`, `Etiket`, `tekstveld`, `knop`, `gebeurtenis_wachtrij`, `Actie_kennisgeving`, `achtergrondwerker`은
표준 GUI/Thread 객체를 보관하는 래퍼가 아니다. Eigen JVM의 object_WAARDE genereren,
opmaak_WAARDE Controles, scherm roepAan, Gebeurtenis 큐, thread_WAARDE 스케줄러에 Nederlands 계약을 직접 구현했다.
표준 `javax.swing`·`Thread` 코드의 Uitvoeren_opdracht 경로도 유지한다.
Nederlands 단추와 표준 JButton은 서로 다른 형식이며, 해당 instanceof 검사도 검증한다.

Eigen 실행기의 Nederlands 진입점은 `public static void starten()`이다.
표준 `main(String[])`도 지원하며 twee derdeOperand 있으면 Nederlands 진입점을 우선한다.
명령행 인수는 `Argumenten.item_AANTAL()`와 `Argumenten.tekst(rangindex)`으로 읽는다.
`example/java`의 다섯 예제는 이 규약을 사용한다. statisch_WAARDE bestand 예제는 게스트
javac로도 컴파일하며, GUI/thread_WAARDE 소스는 host `javac --release 8`을 사용한다.
직접 GUI/thread_WAARDE API는 Eigen JVM 전용이다. 기존 OpenJDK 비교 시험과 별도로
Nederlands 가닥의 Uitvoeren_opdracht·wachten_WAARDE·중복 starten weigeren_WAARDE, GUI Gebeurtenis oorsprong_WAARDE·INDEX·콜백을 검사한다.
전체 JDK 번역이나 모든 API의 jaot 지원을 뜻하지 않는다.

methode_WAARDE 이름은 바이트코드에서도 유지된다. 이름과 참조를 같이 수정하면
Nederlands 클래스도 실행되지만, tekenreeks_WAARDE 리터럴·표준 bibliotheek 재정의·native
Verbinden·진입점은 각각 컴파일러와 실행기의 계약을 맞춰야 한다.
[상세 계약과 voorbeeld](EigenJava/LEESMIJ_eb81d7d9.md)를 참고한다.

## terminal deelwaarde vernieuwen

verplaatsen_WAARDE_83b651b8·Grootte 변경은 새 Venster 영역과 Vorige_item 자리에서 드러난 띠만 합성한다.
1920×32 pixel(240 KiB)의 tijdelijkeWaarde 그림에서 배경·겹친 Venster·teken_WAARDE·GUI를 먼저
완성하고, actueel_item weergeven_WAARDE 메모리와 비교하여 달라진 화소만 기록한다.
32줄보다 큰 영역은 여러 띠로 처리하므로 전체 프레임을 원자적으로
교체하거나 수직 동기에 맞추는 방식은 아니다. 전체 배경을 먼저 지우는
중간 화면은 표시하지 않는다. 좌표가 같으면 opnieuw_proberen_WAARDE 그리지 않는다.

`make test-redraw`는 werkelijk_gegevens C Paint_scherm 코드를 호스트의 Geheugen_gegevens 화면에 연결해
verplaatsen_WAARDE_83b651b8 80회·Grootte wijzigen_WAARDE 40회·겹친 Venster 4개를 전체 합성 결과와 pixel 단위로 대조한다.
regio_WAARDE 밖 gebruikersruimte tekening_WAARDE, 동일 pixel 무기록, wijzer 밑그림, werkelijk_gegevens scherm invoerregel 간격을
검사한다. 이 시험의 시간은 host CPU 측정이며 Pi 4/QEMU 속도로 해석하지 않는다.
`make test-resize`는 QEMU/VNC의 640×480 및 1920×1080에서 links hoekwaarde slepen_WAARDE,
HangulTekst invoer_WAARDE·vi 미저장 Inhoud_WAARDE·독립 Venster 크기를 검사한다.
