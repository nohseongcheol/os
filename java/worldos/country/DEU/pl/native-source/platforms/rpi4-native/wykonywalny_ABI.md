# ELF 형식과 Linux Wykonaj_polecenie nazwa_pliku 호환성

**ELF는 확장자가 아니다.** Executable and Linkable Format이라는 바이너리
형식이며, Linux 외의 운영체제도 사용한다. 첫 네 bajt_WARTOŚĆ `7f 45 4c 46`,
ELF Klasa_WARTOŚĆ, CPU Rodzaj_WARTOŚĆ, program_f5044b9b 헤더와 punkt_wejścia_WARTOŚĆ 주소를 읽어서 해석한다.
[ELF ABI 명세](https://gabi.xinuos.com/elf/02-eheader.html)

기존 jkoros 로더도 rzeczywisty_dane ELF64/AArch64 Wykonaj_polecenie 파일을 읽었다. `.elf`는 예제의
이름일 뿐이었다. 다만 **ELF format_WARTOŚĆ 지원과 Linux 시스템 호출 ABI 지원은 별개**다.
기존에는 `JKOROS` ABI note를 가진 własny Wykonaj_polecenie 파일만 허용했고, Linux 바이너리는
호환되지 않았다. ARM64 Linux는 SVC의 x8에 Linux 시스템 호출 번호를 넣는다.
같은 번호를 własny ABI로 해석하면 다른 동작이 되므로 두 경로를 구분한다.
[Linux syscall ABI Opis](https://man7.org/linux/man-pages/man2/syscall.2.html)

## 이번 반영

| wejście_WARTOŚĆ | Wykonaj_polecenie 방법 | wsparcie_WARTOŚĆ obcinać |
|---|---|---|
| własny ABI의 ARM64 ELF | `./인사`, `/작업/인사`, `run 인사` | 확장자 없이 Wykonaj_polecenie; 내용이 ELF이면 `.txt`라는 이름도 동일 |
| Linux ARM64 statyczny_WARTOŚĆ ELF | `run --linux 리눅스인사 한글인수` | Do_dołu 시스템 호출·Adres·Rozmiar 제한을 만족하는 program_f5044b9b |
| 텍스트를 `.elf`로 이름만 zmienić_WARTOŚĆ | Wykonaj_polecenie odrzucić_WARTOŚĆ | 확장자로 Wykonaj_polecenie 파일을 인정하지 않음 |
| x86/x86-64, ARM32 Wykonaj_polecenie nazwa_pliku | Wykonaj_polecenie odrzucić_WARTOŚĆ | AArch64 전용이며 CPU instrukcja_WARTOŚĆ kompilator_narzędzie 없음 |
| 일반 glibc/musl program_f5044b9b, PIE, 공유 biblioteka | 아직 미지원 | 동적 로더·재배치·TLS·mmap·시그널 등 dołączać_wpis 이식 필요 |

własny 바이너리와 JAR의 powłoka 직접 실행은 nazwa_pliku 헤더로 구분한다. `run`은 własny ELF,
`run --linux`는 명시적으로 Linux ABI를 선택한다. Linux 바이너리를 자동으로
własny ABI에 넣지 않으며, własny ABI note가 있는 파일은 Linux 모드에서 거부한다.
bieżący_towar RAM nazwa_pliku 체계에는 Wykonaj_polecenie pozwolenie_WARTOŚĆ 비트와 `chmod`, PATH 검색이 없다.

게스트 C kompilować_źródło 예:

```text
cc 인사.c -o 인사
./인사
run 인사
```

`posix-kor`는 이 własny ABI 경로로 연결한다. 일반 Linux에서 링크한 프로그램에
polski FUNKCJA_WARTOŚĆ 이름을 붙이는 것만으로 własny ABI 호환이 되는 것은 아니다.

## 제한된 Linux ABI

이 기능은 **własny Java jądro_WARTOŚĆ 안의 호환 warstwa_WARTOŚĆ**이며 Linux 커널을 적재하지 않는다.

| Linux 호출 | INDEKS | bieżący_towar 제약 |
|---|---:|---|
| read / write / close / lseek | 63 / 64 / 57 / 62 | RAM 파일과 표준 We_Wy; wejście_WARTOŚĆ 대기는 EAGAIN 가능 |
| openat / unlinkat | 56 / 35 | AT_FDCWD 또는 절대 ścieżka_2; 파일만, 제한된 Flagi |
| ftruncate / fsync | 46 / 82 | RAM nazwa_pliku; fsync가 영속 저장을 의미하지 않음 |
| exit / exit_group | 93 / 94 | bieżący_towar program_f5044b9b wyjść_program |
| brk | 214 | własny przestrzeń_użytkownika sterta_WARTOŚĆ obcinać; awaria_WARTOŚĆ 시 Wstecz_towar break Zwrot_KR |
| clock_gettime | 113 | CLOCK_MONOTONIC만, milisekunda rozdzielczość_WARTOŚĆ |
| getpid / gettid | 172 / 178 | 한 przestrzeń_użytkownika Wykonaj_polecenie 흐름의 identyfikator_WARTOŚĆ |

미지원 번호는 `-ENOSYS`를 반환한다. Linux ABI의 socket, fork/clone/execve,
pthread, mmap, signal, ioctl, fstat, 동적 로더와 일반 libc 초기화는 구현하지
않았다. 기존 własny POSIX/Java 소켓은 별도로 TCP/UDP를 지원한다.

stan_początkowy 스택에는 argc, UTF-8 argv, 빈 envp, AT_PAGESZ/AT_ENTRY/AT_NULL을 넣는다.
입력은 ELF64 little-endian AArch64 **ET_EXEC**, nazwa_pliku 전체 **16 KiB 이하**,
PT_LOAD 주소는 **0x02000000 이상 0x02c00000 미만**이어야 한다.
nazwa_pliku 오프셋과 가상 주소의 페이지 wyrównać_WARTOŚĆ 관계를 검사하며, 서로 페이지를 공유하는
세그먼트와 Zapis·Wykonaj_polecenie 동시 허용은 거부한다. PT_INTERP/PT_DYNAMIC/PT_TLS와
ET_DYN은 아직 받지 않는다.

일반 Linux 바이너리의 wartość_domyślna 적재 Adres 0x00400000은 커널과 겹치므로 아직 받지
않는다. 예제는 GNU 링커의 `-Ttext-segment=0x02000000 -z max-page-size=4096`을
사용한다. 이 파일도 정상적인 Linux ELF이며 같은 파일이 Linux와 własny 커널에서
실행됨을 시험한다. nazwa_pliku 이름이나 헤더만 바꿔 기존 Linux program_f5044b9b 전체를 지원할
수는 없다.

## rzeczywisty_dane 동일 바이너리 비교 testy

```sh
cd /home/user/jkoros/platforms/rpi4-native
make test-elf
```

시험은 `przykład/리눅스ABI/Uruchom_2.S`와 `인사.c`를 Linux AArch64 대상으로 컴파일해,
**JKOROS note가 없는 확장자 없는 Wykonaj_polecenie nazwa_pliku** `build/verification/elf/리눅스인사`를
만든다. 같은 바이트를 Dalej_towar 두 경로로 실행한다.

```sh
qemu-aarch64 build/verification/elf/리눅스인사 한글인수
python3 narzędzia/Wykonaj_Plik.py --linux build/verification/elf/리눅스인사 한글인수
```

첫 명령은 Linux 시스템 호출을 사용하는 Project_korzeń 실행이고, 두 번째는 Linux를
적재하지 않은 raspi4b własny jądro_WARTOŚĆ 실행이다. 한글 argumenty, nazwa_pliku We_Wy, Zegar, wyjść_program,
jądro_WARTOŚĆ Adres dostęp_wpis 거부를 비교한다. FTP로 같은 파일을 올려 실행하는 시험도 있다.
LOG_zapis: `build/verification/elf/report.json`, `readelf.txt`, `serial.log` 및 FTP 보고서.

일반 Linux 프로그램까지 지원하려면 별도 przestrzeń_użytkownika Adres ADRES_region, 더 큰 영속 VFS,
전체 Wykonaj_polecenie inicjuj/auxv, 동적 링커와 재배치, mmap/TLS/시그널/스레드,
시스템 호출 및 libc 호환성을 확장해야 한다. 이번 구현은 첫 제한된 Wykonaj_polecenie 경로다.
