# jkoros posix-kor

**Eigen ARM64 Java 커널용 C++ Verbinden**은 [arm64-native](arm64-native/LEESMIJ_eb81d7d9.md)에 있다. kernel_WAARDE 내부 직접 bestand 호출과 EL0 gebruikersruimte 프로그램의 bestand/UDP 루프백 SVC 호출을 별도 라이브러리로 제공한다. bodemwaarde i386 bibliotheek 및 ARM64 Linux libc와는 doel·ABI가 다르다.

Eigen jkoros 커널에서 실행되는 i386 C 라이브러리와 Nederlands API다. host libc를 연결하지 않고 `int 0x80`으로 werkelijk_gegevens 커널의 bestandsdescriptor·TerminalInEnUitvoer·UDP·Store_WAARDE 계층을 호출한다. `verouderd_bron/`의 host JVM 모형과 별개다.

**현재는 POSIX의 일부 기능을 제공하는 호환 계층이며, POSIX 인증·전체 libc·전체 OpenJDK를 뜻하지 않는다.** implementatie 범위와 제한을 아래에 명시한다. 한국어를 먼저 적용했다. 다른 국가·언어의 번역판은 아직 만들지 않았다.

## 빌드와 Uitvoeren_opdracht

```sh
cd /home/user/jkoros
make posix-kor
make iso
make test-posix
make -C os run-store
```

`run-store`는 `os/build/files.img`eersteOperand 없을 때만 새 전용 파일을 만들고 QEMU IDE eersteElement 장치로 연결한다. 기존 파일을 덮어써서 초기화하지 않는다. 일반 `make run`은 디스크 없이 실행된다. VirtualBox 실행기의 디스크 연결은 변경하지 않았다.

부팅된 jkoros에서:

```text
run posixcheck check
run posixstore
cat stored.txt
edit note.txt
hello from jkoros
.save
sync
```

`Sync: 0`은 연결된 전용 매체에 저장했다는 뜻이다. 디스크가 없거나 Toewijzen_WAARDE 형식이 아니면 `Sync: -19`derdeOperand. 같은 `files.img`로 opnieuw_proberen_WAARDE 부팅하면 laatsteElement synchroniseren 상태를 복원한다. Java 소스와 `.class`도 같은 Store_WAARDE 대상이다. `close`SECONDE_operand 편집기의 `.save`만으로 재부팅 보존을 보장하지 않으므로 Einde_app 전에 `sync`를 실행한다.

## 한국어로 C app_f5044b9b 작성

```c
#include <BestandsABI.h>

int main(int argumentaantal, char **argument_Lijst) {
    (void)argumentaantal;
    (void)argument_Lijst;
    int bestandsdescriptor = open_Bestand("note.txt", lezen_schrijven | MaakAanBijOntbreken, 0600);
    if (bestandsdescriptor < 0) return foutnummer;
    if (schrijven_Bestand_gegevens(bestandsdescriptor, "hello\n", 6) != 6) return 1;
    if (doorvoeren_Files(bestandsdescriptor) < 0) return foutnummer;
    return Sluiten_Bestand(bestandsdescriptor);
}
```

작성 원문은 한글을 그대로 유지한다. `hulpmiddelen/id_omzetten.py`eersteOperand bouwen 복사본의 식별자만 C 표준 UCN 표기로 바꾸어 GCC 7에서도 컴파일되게 한다. tekenreeks_WAARDE, 주석, `#include` 경로는 변환하지 않는다. 이 도구는 C의 모든 voorbewerkBron 표기법을 해석하는 전처리기가 아니며, 프로젝트가 사용하는 일반 토큰과 include 문법을 대상으로 한다.

라이브러리는 `build/libposix-kor.a`, starten 코드는 `build/START_gebruiker_app.o`, genereren 헤더는 `build/broncode/declaraties/`이다. bouwen 옵션과 Verbinden 명령은 [Makefile](Makefile), werkelijk_gegevens 예제는 [BestandsABITest.c](broncode/tests/BestandsABITest.c)와 [datagram_test.c](broncode/tests/datagram_test.c)에 있다. 새 ELF를 OS에 포함하려면 `os/Makefile`의 gebruikersruimte Uitvoeren_opdracht 묶음에 명시적으로 등록한다. 게스트 안에서 C를 컴파일하는 도구는 제공하지 않는다.

표준 C/POSIX extern_WAARDE Naam `open`, `read`, `write`, `socket`, `errno`, `main`과 헤더 경로는 유지한다. Nederlands 별칭은 같은 함수를 가리킨다. 변수와 implementatie 파일에는 의미를 드러내는 Nederlands 이름을 사용한다. VERTALEN_bron 근거는 [naamgeving 원칙](Naamgevingsbeginselen.md), werkelijk_gegevens 대응은 [용어 대응표](terminologietabel.tsv)에 기록했다.

## 제공하는 기능

| clip | implementatie | actueel_item limietwaarde |
|---|---|---|
| bestand | open/creat/read/write/close/lseek/unlink/ftruncate/fstat/fsync | 루트의 단일 Naam, ASCII 63바이트, 8개 bestand, 파일당 16KiB |
| descriptorvermelding | dup/dup2, F_DUPFD/F_DUPFD_CLOEXEC/F_GETFD/F_SETFD/F_GETFL/F_SETFL | Proces_WAARDE één, maximum 32개; vergrendelen_WAARDE·exec 미구현 |
| I_O Instellingen | O_RDONLY/O_WRONLY/O_RDWR/O_CREAT/O_EXCL/O_TRUNC/O_APPEND/O_NONBLOCK/O_CLOEXEC | 그 밖의 비트는 ENOTSUP; werkelijk_gegevens gebruikersruimte·그룹 toegang_invoer machtiging_WAARDE 검사는 없음 |
| 표준 TerminalInEnUitvoer | 0 Lezen, 1·2 Schrijven, byte_WAARDE les_WAARDE_7c611f50 invoer_WAARDE | terminal Bewerk_WAARDE·termios·시그널 없음, HangulTekst lettertype_WAARDE/입력기 없음 |
| UDP | socket/bind/sendto/recvfrom/getsockname, SO_RCVTIMEO | IPv4 UDP만, 묶인 eindpunt_WAARDE 4개, 전문당 1,024바이트, ontvangen_WAARDE wachten_WAARDE Instellingen maximum 2초 |
| ADRES | htons/ntohs/htonl/ntohl/inet_pton/inet_ntop | IPv4 cijfer_WAARDE 주소만; DNS/IPv6 없음 |
| 작은 C steun_WAARDE | strlen/strcmp/memcpy/memset/memcmp/puts/putchar | 전체 libc·stdio FILE·malloc 없음 |
| Store_WAARDE | JKSTORE1 전용 IDE Store_WAARDE, 두 보존본과 controlesom | FAT/ext bestandssysteem·디렉터리·하드 링크·심볼릭 링크 없음 |
| 게스트 Java | FileInputStream(String).read()/close(), FileOutputStream(String[, boolean]).write(int)/close() | MATRIX_WAARDE I_O·일반 java.io·uitzondering Proces_WAARDE_invoer 없음 |

`dup`으로 복제한 서술자는 bestand 위치와 voegVervolgToe 설정을 공유한다. `FD_CLOEXEC`는 서술자마다 저장한다. `unlink`는 이름만 제거하며, 열린 파일의 내용은 laatsteElement 참조가 닫힐 때까지 접근할 nummer 있다. 빈 위치를 건너뛰어 쓰거나 길이를 늘린 영역은 0으로 읽힌다. bestandsdescriptor 부족으로 실패한 `open`은 파일을 생성하거나 비우지 않는다. C roepAan 실패는 `-1`과 `errno`, 내부 kernel_WAARDE 호출은 negatieveWaarde fout 번호를 반환한다.

`fstat`는 이 프로젝트 전용 48바이트 구조체에 soort_WAARDE·Grootte·링크 nummer·toekenning_machtiging bit_WAARDE 등을 반환한다. POSIX의 전체 TIJD_WAARDE 속성은 아직 제공하지 않는다. 다른 운영체제의 `struct stat` 또는 Linux 바이너리 ABI와 호환되지 않는다. `O_CLOEXEC`는 기록할 nummer 있지만 actueel_item exec 기능은 없다. 성공하는 FUNCTIE_WAARDE 이름만으로 전체 POSIX 의미가 구현되었다고 간주하면 안 된다.

UDP는 QEMU RTL8139의 werkelijk_gegevens host 왕복을 지원한다. 짧은 ontvangen_WAARDE 버퍼에는 앞부분을 복사하고 restNaDeling 전문을 버린다. 빈 전문도 송수신한다. `SO_RCVTIMEO` 또는 비차단 수신의 gegevens 없음은 `EAGAIN`이다. TCP를 요청하면 `EPROTONOSUPPORT`를 반환한다. 루프백·브로드캐스트·멀티캐스트·연결형 socket_WAARDE·listen/accept는 아직 없다. 기존 AOT Java UDP 손잡이는 이 POSIX 서술자와 별개이므로 서로 섞어 닫지 않는다.

모든 gebruikersruimte 프로그램에는 기존 약 3초 Uitvoeren_opdracht 상한이 적용된다. `errno`는 actueel_item 단일 Proces_WAARDE·단일 스레드 변수다. JDK 전체, Swing/AWT/JavaFX, TCP/DNS/HTTP/TLS, 스레드·GC·JIT·동적 연결은 아직 구현하지 않았다. 전체 Java SE Uitvoeren_opdracht 환경을 만들려면 해당 kernel_WAARDE 기반과 런타임 이식을 gaDoorMetVerwerking 진행하거나 별도 Linux grondslag Uitvoeren_opdracht 방식을 결정해야 한다.

## Store_WAARDE 형식과 valideren

매체는 512바이트 sectie_WAARDE 2,048개(1MiB)derdeOperand. sectie_WAARDE 0의 `JKSTORE1` id_WAARDE·Grootte·opmaak_WAARDE 번호가 bouwAlles 맞는 장치만 Schrijven 대상으로 삼는다. sectie_WAARDE 1과 260에서 각각 259구역짜리 보존본이 시작한다. 각 보존본은 isVoltooid kop_WAARDE 1구역, bestand opzoektabel 2구역, bestand gegevens 256구역으로 구성된다.

`fsync`와 `sync`는 이름이 남아 있는 모든 파일의 actueel_item 상태를 저장한다. 반대편 보존본을 무효화한 BACK_WAARDE bestand 표와 자료를 쓰고 ATA 캐시 비우기를 실행한다. 마지막에 generatie_WAARDE 번호와 FNV-1a 검사합을 가진 isVoltooid 머리를 기록하고 opnieuw_proberen_WAARDE 캐시를 비운다. machineopstart 시 검사합과 표가 유효한 가장 recent_WAARDE 세대를 선택한다. 검사합은 우발적인 손상을 Zoeken_invoer 위한 것이며 암호학적 무결성 검증은 아니다. werkelijk_gegevens mobiel_WAARDE 전원 차단 시험은 하지 않았다.

복원된 bestand 목록은 machineopstart 이미지의 standaardwaarde voorbeeld/`JAVA_FILES` 목록을 대체한다. 새 예제를 이미지에 추가해도 기존 Store_WAARDE 매체를 연결하면 저장된 목록이 우선한다. 동기화하지 않은 변경은 재부팅 toestandErna 사라진다.

`make test-posix`는 Nederlands id_WAARDE CONVERTEREN_WAARDE, ELF/ISO의 werkelijk_gegevens C ABI roepAan, 공유 positie, 삭제된 파일의 수명, bestand/descriptorvermelding 고갈, wijzer fout, 표준 invoer_WAARDE, UDP, `fsync`, 재부팅, 손상된 recentsteWaarde 보존본의 회피, 다른 형식의 Media_WAARDE 비변경, 게스트 Java bestand 처리와 OpenJDK 교차 실행을 확인한다. 기록은 `os/build/taak_test.json`, `Bewaartest.json`, `JavaBestandstest.json`이다.
