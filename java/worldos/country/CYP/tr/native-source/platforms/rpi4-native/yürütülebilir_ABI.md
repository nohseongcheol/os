# ELF 형식과 Linux yürütmek_komut dosya 호환성

**ELF는 확장자가 아니다.** Executable and Linkable Format이라는 바이너리
형식이며, Linux 외의 운영체제도 사용한다. ilkÖge 네 bayt_değer `7f 45 4c 46`,
ELF Sınıf_değer, CPU Tip_değer, program_f5044b9b 헤더와 giriş_noktası_değer 주소를 읽어서 해석한다.
[ELF ABI belirtim](https://gabi.xinuos.com/elf/02-eheader.html)

기존 jkoros 로더도 fiili_veri ELF64/AArch64 yürütmek_komut 파일을 읽었다. `.elf`는 예제의
이름일 뿐이었다. 다만 **ELF biçim_değer 지원과 Linux 시스템 çağrıYap ABI 지원은 별개**üçüncüİşlenen.
기존에는 `JKOROS` ABI note를 가진 Öz yürütmek_komut 파일만 허용했고, Linux 바이너리는
호환되지 않았다. ARM64 Linux는 SVC의 x8에 Linux 시스템 çağrıYap 번호를 넣는다.
같은 번호를 Öz ABI로 해석하면 다른 동작이 되므로 두 경로를 구분한다.
[Linux syscall ABI Açıklama](https://man7.org/linux/man-pages/man2/syscall.2.html)

## 이번 반영

| artış_değer | yürütmek_komut 방법 | Destek_değer klip |
|---|---|---|
| Öz ABI의 ARM64 ELF | `./Selamlama`, `/göreviYap/Selamlama`, `run Selamlama` | 확장자 없이 yürütmek_komut; 내용이 ELF이면 `.txt`라는 이름도 동일 |
| Linux ARM64 statik_değer ELF | `run --linux 리눅스인사 한글인수` | tabanDeğeri 시스템 çağrıYap·ADRES·Boyut 제한을 만족하는 program_f5044b9b |
| 텍스트를 `.elf`로 이름만 değiştirmek_değer | yürütmek_komut reddetmek_değer | 확장자로 yürütmek_komut 파일을 인정하지 않음 |
| x86/x86-64, ARM32 yürütmek_komut dosya | yürütmek_komut reddetmek_değer | AArch64 전용이며 CPU komutDeğeri derleyici_araç 없음 |
| 일반 glibc/musl program_f5044b9b, PIE, 공유 kitaplık | 아직 desteklenmiyor | 동적 로더·재배치·TLS·mmap·시그널 등 Ekleme_girdi Taşıma gerekenDeğer |

Öz 바이너리와 JAR의 kabuk 직접 실행은 dosya 헤더로 구분한다. `run`은 Öz ELF,
`run --linux`는 명시적으로 Linux ABI를 선택한다. Linux 바이너리를 자동으로
Öz ABI에 넣지 않으며, Öz ABI note가 있는 파일은 Linux 모드에서 거부한다.
geçerli_öğe RAM dosya 체계에는 yürütmek_komut izin_değer 비트와 `chmod`, PATH 검색이 없다.

게스트 C derlemek_kaynak 예:

```text
cc Selamlama.c -o Selamlama
./Selamlama
run Selamlama
```

`posix-kor`는 이 Öz ABI 경로로 연결한다. 일반 Linux에서 링크한 프로그램에
Türkçe işlev_değer 이름을 붙이는 것만으로 Öz ABI 호환이 되는 것은 아니다.

## 제한된 Linux ABI

이 기능은 **Öz Java çekirdek_değer 안의 호환 katman_değer_e65604ef**이며 Linux 커널을 적재하지 않는다.

| Linux çağrıYap | Dizin | geçerli_öğe 제약 |
|---|---:|---|
| read / write / close / lseek | 63 / 64 / 57 / 62 | RAM 파일과 표준 G_Ç; artış_değer 대기는 EAGAIN 가능 |
| openat / unlinkat | 56 / 35 | AT_FDCWD 또는 절대 yol; 파일만, 제한된 Bayraklar |
| ftruncate / fsync | 46 / 82 | RAM dosya; fsync가 영속 저장을 의미하지 않음 |
| exit / exit_group | 93 / 94 | geçerli_öğe program_f5044b9b Çıkış_program |
| brk | 214 | Öz kullanıcı_alanı yığın_değer klip; hata_değer 시 Önceki_öğe break İade_KR |
| clock_gettime | 113 | CLOCK_MONOTONIC만, milisaniye çözme_değer |
| getpid / gettid | 172 / 178 | 한 kullanıcı_alanı yürütmek_komut 흐름의 tanımlayıcı_değer |

desteklenmiyor 번호는 `-ENOSYS`를 반환한다. Linux ABI의 socket, fork/clone/execve,
pthread, mmap, signal, ioctl, fstat, 동적 로더와 일반 libc 초기화는 구현하지
않았다. 기존 Öz POSIX/Java 소켓은 별도로 TCP/UDP를 지원한다.

başlangıç_durumu 스택에는 argc, UTF-8 argv, 빈 envp, AT_PAGESZ/AT_ENTRY/AT_NULL을 넣는다.
입력은 ELF64 little-endian AArch64 **ET_EXEC**, dosya 전체 **16 KiB 이하**,
PT_LOAD 주소는 **0x02000000 이상 0x02c00000 미만**이어야 한다.
dosya 오프셋과 가상 주소의 페이지 hizalamak_değer 관계를 검사하며, 서로 페이지를 공유하는
세그먼트와 Yazma·yürütmek_komut 동시 허용은 거부한다. PT_INTERP/PT_DYNAMIC/PT_TLS와
ET_DYN은 아직 받지 않는다.

일반 Linux 바이너리의 varsayılan_değer 적재 ADRES 0x00400000은 커널과 겹치므로 아직 받지
않는다. 예제는 GNU 링커의 `-Ttext-segment=0x02000000 -z max-page-size=4096`을
사용한다. 이 파일도 정상적인 Linux ELF이며 같은 파일이 Linux와 Öz 커널에서
실행됨을 시험한다. dosya 이름이나 헤더만 바꿔 기존 Linux program_f5044b9b 전체를 지원할
수는 없다.

## fiili_veri 동일 바이너리 비교 sınamalar

```sh
cd /home/user/jkoros/platforms/rpi4-native
make test-elf
```

시험은 `örnek/LinuxÇağrıArayüzü/çalıştır.S`와 `Selamlama.c`를 Linux AArch64 대상으로 컴파일해,
**JKOROS note가 없는 확장자 없는 yürütmek_komut dosya** `build/verification/elf/리눅스인사`를
만든다. 같은 바이트를 Sonraki_öğe 두 경로로 실행한다.

```sh
qemu-aarch64 build/verification/elf/리눅스인사 한글인수
python3 araçlar/yürütmek_Dosya.py --linux build/verification/elf/리눅스인사 한글인수
```

ilkÖge 명령은 Linux 시스템 호출을 사용하는 işlem_kök 실행이고, 두 번째는 Linux를
적재하지 않은 raspi4b Öz çekirdek_değer 실행이다. hangılMetni bağımsız_değişkenler, dosya G_Ç, Saat, Çıkış_program,
çekirdek_değer ADRES erişim_girdi 거부를 비교한다. FTP로 같은 파일을 올려 실행하는 시험도 있다.
LOG_KAYIT: `build/verification/elf/report.json`, `readelf.txt`, `serial.log` 및 FTP 보고서.

일반 Linux 프로그램까지 지원하려면 별도 kullanıcı_alanı ADRES ADRES_bölge, 더 큰 영속 VFS,
전체 yürütmek_komut başlat/auxv, 동적 링커와 재배치, mmap/TLS/시그널/스레드,
시스템 çağrıYap 및 libc 호환성을 확장해야 한다. 이번 구현은 ilkÖge 제한된 yürütmek_komut 경로다.
