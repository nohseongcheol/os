# jkoros posix-kor

**nativo ARM64 Java 커널용 C++ Connetti**은 [arm64-native](arm64-native/README_eb81d7d9.md)에 있다. kernel_VALORE 내부 직접 file 호출과 EL0 spazio_utente 프로그램의 file/UDP 루프백 SVC 호출을 별도 라이브러리로 제공한다. valoreDelFondo i386 Catalogo 및 ARM64 Linux libc와는 target·ABI가 다르다.

nativo jkoros 커널에서 실행되는 i386 C 라이브러리와 Italiano API다. host libc를 연결하지 않고 `int 0x80`으로 effettivo_dati 커널의 File_descrittore·IngressoUscitaTerminale·UDP·Store_VALORE 계층을 호출한다. `legacy_fonte/`의 host JVM 모형과 별개다.

**현재는 POSIX의 일부 기능을 제공하는 호환 계층이며, POSIX 인증·전체 libc·전체 OpenJDK를 뜻하지 않는다.** implementazione 범위와 제한을 아래에 명시한다. 한국어를 먼저 적용했다. 다른 국가·언어의 번역판은 아직 만들지 않았다.

## 빌드와 Esegui_comando

```sh
cd /home/user/jkoros
make posix-kor
make iso
make test-posix
make -C os run-store
```

`run-store`는 `os/build/files.img`primoOperando 없을 때만 새 전용 파일을 만들고 QEMU IDE primoElemento 장치로 연결한다. 기존 파일을 덮어써서 초기화하지 않는다. 일반 `make run`은 디스크 없이 실행된다. VirtualBox 실행기의 디스크 연결은 변경하지 않았다.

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

`Sync: 0`은 연결된 전용 매체에 저장했다는 뜻이다. 디스크가 없거나 Assegna_VALORE 형식이 아니면 `Sync: -19`terzoOperando. 같은 `files.img`로 retry_VALORE 부팅하면 ultimoElemento sincronizzare 상태를 복원한다. Java 소스와 `.class`도 같은 Store_VALORE 대상이다. `close`SECONDO_operando 편집기의 `.save`만으로 재부팅 보존을 보장하지 않으므로 Esci_app 전에 `sync`를 실행한다.

## 한국어로 C app_f5044b9b 작성

```c
#include <File_ABI.h>

int main(int conteggioDegliArgomenti, char **argomento_elenco) {
    (void)conteggioDegliArgomenti;
    (void)argomento_elenco;
    int File_descrittore = aperto_File("note.txt", in_lettura_scrittura | CreaSeAssente, 0600);
    if (File_descrittore < 0) return numero_errore;
    if (scrivere_File_dati(File_descrittore, "hello\n", 6) != 6) return 1;
    if (commit_File(File_descrittore) < 0) return numero_errore;
    return Chiudi_File(File_descrittore);
}
```

작성 원문은 한글을 그대로 유지한다. `strumenti/identificatore_conversione.py`primoOperando costruire 복사본의 식별자만 C 표준 UCN 표기로 바꾸어 GCC 7에서도 컴파일되게 한다. stringa_VALORE, 주석, `#include` 경로는 변환하지 않는다. 이 도구는 C의 모든 preelaboraSorgente 표기법을 해석하는 전처리기가 아니며, 프로젝트가 사용하는 일반 토큰과 include 문법을 대상으로 한다.

라이브러리는 `build/libposix-kor.a`, avvia 코드는 `build/START_USER_app.o`, generare 헤더는 `build/codiceSorgente/dichiarazioni/`이다. costruire 옵션과 Connetti 명령은 [Makefile](Makefile), effettivo_dati 예제는 [File_ABI_test.c](codiceSorgente/prove/File_ABI_test.c)와 [datagramma_test.c](codiceSorgente/prove/datagramma_test.c)에 있다. 새 ELF를 OS에 포함하려면 `os/Makefile`의 spazio_utente Esegui_comando 묶음에 명시적으로 등록한다. 게스트 안에서 C를 컴파일하는 도구는 제공하지 않는다.

표준 C/POSIX esterno_VALORE Nome `open`, `read`, `write`, `socket`, `errno`, `main`과 헤더 경로는 유지한다. Italiano 별칭은 같은 함수를 가리킨다. 변수와 implementazione 파일에는 의미를 드러내는 Italiano 이름을 사용한다. TRADUCI_fonte 근거는 [Denominazione 원칙](CriteriDiDenominazione.md), effettivo_dati 대응은 [용어 대응표](terminologia_mapping.tsv)에 기록했다.

## 제공하는 기능

| ritagliare | implementazione | Regolari_articolo valoreLimite |
|---|---|---|
| file | open/creat/read/write/close/lseek/unlink/ftruncate/fstat/fsync | 루트의 단일 Nome, ASCII 63바이트, 8개 file, 파일당 16KiB |
| descrittore_voce | dup/dup2, F_DUPFD/F_DUPFD_CLOEXEC/F_GETFD/F_SETFD/F_GETFL/F_SETFL | Processi_VALORE uno, massimo 32개; blocco_VALORE_978a15a5·exec 미구현 |
| I_O Impostazioni | O_RDONLY/O_WRONLY/O_RDWR/O_CREAT/O_EXCL/O_TRUNC/O_APPEND/O_NONBLOCK/O_CLOEXEC | 그 밖의 비트는 ENOTSUP; effettivo_dati spazio_utente·그룹 accesso_voce privilegio_VALORE 검사는 없음 |
| 표준 IngressoUscitaTerminale | 0 Lettura, 1·2 Scrittura, byte_VALORE unità_VALORE input_VALORE | terminale Modifica_VALORE·termios·시그널 없음, testoInHangul tipo_di_carattere_VALORE/입력기 없음 |
| UDP | socket/bind/sendto/recvfrom/getsockname, SO_RCVTIMEO | IPv4 UDP만, 묶인 endpoint_VALORE 4개, 전문당 1,024바이트, ricevere_VALORE aspetta_VALORE Impostazioni massimo 2초 |
| e_mail | htons/ntohs/htonl/ntohl/inet_pton/inet_ntop | IPv4 cifra_VALORE 주소만; DNS/IPv6 없음 |
| 작은 C Supporto_VALORE | strlen/strcmp/memcpy/memset/memcmp/puts/putchar | 전체 libc·stdio FILE·malloc 없음 |
| Store_VALORE | JKSTORE1 전용 IDE Store_VALORE, 두 보존본과 checksum | FAT/ext file_system·디렉터리·하드 링크·심볼릭 링크 없음 |
| 게스트 Java | FileInputStream(String).read()/close(), FileOutputStream(String[, boolean]).write(int)/close() | array_VALORE I_O·일반 java.io·eccezione Processi_VALORE_voce 없음 |

`dup`으로 복제한 서술자는 file 위치와 scriviContinuazione 설정을 공유한다. `FD_CLOEXEC`는 서술자마다 저장한다. `unlink`는 이름만 제거하며, 열린 파일의 내용은 ultimoElemento 참조가 닫힐 때까지 접근할 numero 있다. 빈 위치를 건너뛰어 쓰거나 길이를 늘린 영역은 0으로 읽힌다. File_descrittore 부족으로 실패한 `open`은 파일을 생성하거나 비우지 않는다. C invocaRoutine 실패는 `-1`과 `errno`, 내부 kernel_VALORE 호출은 negativo_VALORE errore 번호를 반환한다.

`fstat`는 이 프로젝트 전용 48바이트 구조체에 Kind_VALORE·Dimensione·링크 numero·concessione_privilegio bit_VALORE 등을 반환한다. POSIX의 전체 valore 속성은 아직 제공하지 않는다. 다른 운영체제의 `struct stat` 또는 Linux 바이너리 ABI와 호환되지 않는다. `O_CLOEXEC`는 기록할 numero 있지만 Regolari_articolo exec 기능은 없다. 성공하는 FUNZIONE_VALORE 이름만으로 전체 POSIX 의미가 구현되었다고 간주하면 안 된다.

UDP는 QEMU RTL8139의 effettivo_dati host 왕복을 지원한다. 짧은 ricevere_VALORE 버퍼에는 앞부분을 복사하고 valoreDelResto 전문을 버린다. 빈 전문도 송수신한다. `SO_RCVTIMEO` 또는 비차단 수신의 dati 없음은 `EAGAIN`이다. TCP를 요청하면 `EPROTONOSUPPORT`를 반환한다. 루프백·브로드캐스트·멀티캐스트·연결형 socket_VALORE·listen/accept는 아직 없다. 기존 AOT Java UDP 손잡이는 이 POSIX 서술자와 별개이므로 서로 섞어 닫지 않는다.

모든 spazio_utente 프로그램에는 기존 약 3초 Esegui_comando 상한이 적용된다. `errno`는 Regolari_articolo 단일 Processi_VALORE·단일 스레드 변수다. JDK 전체, Swing/AWT/JavaFX, TCP/DNS/HTTP/TLS, 스레드·GC·JIT·동적 연결은 아직 구현하지 않았다. 전체 Java SE Esegui_comando 환경을 만들려면 해당 kernel_VALORE 기반과 런타임 이식을 continuaElaborazione 진행하거나 별도 Linux RoutineDiBase Esegui_comando 방식을 결정해야 한다.

## Store_VALORE 형식과 convalidare

매체는 512바이트 sezione_VALORE 2,048개(1MiB)terzoOperando. sezione_VALORE 0의 `JKSTORE1` identificatore_VALORE·Dimensione·formato_VALORE 번호가 compilaTutto 맞는 장치만 Scrittura 대상으로 삼는다. sezione_VALORE 1과 260에서 각각 259구역짜리 보존본이 시작한다. 각 보존본은 èCompletato intestazione_VALORE 1구역, file tabella_di_ricerca 2구역, file dati 256구역으로 구성된다.

`fsync`와 `sync`는 이름이 남아 있는 모든 파일의 Regolari_articolo 상태를 저장한다. 반대편 보존본을 무효화한 BACK_VALORE file 표와 자료를 쓰고 ATA 캐시 비우기를 실행한다. 마지막에 generazione_VALORE 번호와 FNV-1a 검사합을 가진 èCompletato 머리를 기록하고 retry_VALORE 캐시를 비운다. avvio_macchina 시 검사합과 표가 유효한 가장 recenti_VALORE 세대를 선택한다. 검사합은 우발적인 손상을 TROVA_voce 위한 것이며 암호학적 무결성 검증은 아니다. effettivo_dati cellulare_VALORE 전원 차단 시험은 하지 않았다.

복원된 file 목록은 avvio_macchina 이미지의 valore_predefinito Esempi/`JAVA_FILES` 목록을 대체한다. 새 예제를 이미지에 추가해도 기존 Store_VALORE 매체를 연결하면 저장된 목록이 우선한다. 동기화하지 않은 변경은 재부팅 statoSuccessivo 사라진다.

`make test-posix`는 Italiano identificatore_VALORE CONVERTI_VALORE, ELF/ISO의 effettivo_dati C ABI invocaRoutine, 공유 posizione, 삭제된 파일의 수명, file/descrittore_voce 고갈, puntatore errore, 표준 input_VALORE, UDP, `fsync`, 재부팅, 손상된 valorePiùRecente 보존본의 회피, 다른 형식의 supporti_VALORE 비변경, 게스트 Java file 처리와 OpenJDK 교차 실행을 확인한다. 기록은 `os/build/caso_test.json`, `VerificaPersistenza.json`, `VerificaFileJava.json`이다.
