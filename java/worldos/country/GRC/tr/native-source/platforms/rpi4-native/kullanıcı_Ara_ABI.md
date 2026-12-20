# Öz ARM64 kullanıcı_alanı yürütmek_komut ABI v1

이 ABI는 `platforms/rpi4-native`의 제한된 freestanding yürütmek_komut 환경이다. Linux AArch64 ABI나 POSIX 전체 구현이 아니다. **OpenJDK/JRE, CPython, libc, libstdc++는 아직 이식되지 않았다.**

ELF 로더는 dosya 확장자 대신 fiili_veri ELF 헤더를 검사한다. tabanDeğeri Öz ABI와 별도로 `run --linux FILE`에 제한된 Linux ARM64 statik_değer yürütmek_komut dosya 경로를 추가했다. 두 시스템 çağrıYap 번호표를 혼합하지 않는다. [ELF·Linux ABI 매뉴얼](yürütülebilir_ABI.md).

## ELF와 yürütmek_komut 수명

- ELF64 little endian, ET_EXEC, EM_AARCH64, 버전 1, e_flags=0.
- program_f5044b9b 헤더 enBüyükDeğer 16개. PT_LOAD는 Okuma 가능, 4 KiB hizalamak_değer, 페이지 간 iç_içe_yerleştirme_değer 없음, filesz≤memsz, BLD_RESİM ADRES klip 안이어야 한다. W+X는 거부한다.
- 진입점은 dosya 내용이 있는 yürütmek_komut 세그먼트 안의 4바이트 hizalamak_değer 주소다.
- PT_NOTE에 İsim `JKOROS\0`(namesz=7), type=1, descsz=4, 버전 1의 little endian uint32가 필요하다. SDK의 `start.o`birinciİşlenen 넣는다.
- PT_DYNAMIC/PT_INTERP/PT_TLS 등은 거부한다. 동적 재배치·공유 kitaplık·TLS 로더가 없다.
- 커널에 포함한 ELF 묶음을 검증하고 별도 kullanıcı_alanı 메모리에 복사한 BACK_değer EL0로 진입한다. 커널에 함수로 statik_değer 링크해 호출하는 Önceki_öğe `cpp_test`와 다르다.
- 내장 프로그램은 `demo.elf`, `fault.elf`의 8개 korumak_değer sınamalar mod_değer, `network.elf`, Öz Java araçlar, MicroPython이다. 셸의 `load`/`run FILE`로 RAM의 16KiB 이하 ELF도 같은 doğrulamak_5fb2b747 경로로 실행한다.
- `_start`birinciİşlenen `user_start`를 호출하고 `.init_array` → `Start_kullanıcı_program(int)` → `.fini_array` 순서로 실행한 BACK_değer exit 호출을 수행한다. 인수는 çağrıYap 15로 읽으며 표준 argc/argv/envp işlenen_Yığın 배치는 없다.
- 한 번에 한 kullanıcı_alanı 프로그램이 CPU에서 실행된다. 네 터미널에 각 하나씩 devralmak 프로그램을 일시 정지해 보관할 sayı 있다. bilgi_teknolojisi_normal Çıkış_program·özel_durum·zaman_değeri 초과 시 커널에 복귀하고 열린 dosya/소켓을 닫으며 kullanıcı_alanı 페이지 권한을 제거한다.
- statik_değer 생성자와 자동 객체의 RAII 소멸자를 시험했다. `__cxa_atexit`, 표준 C++ özel_durum/RTTI/STL, 일반적인 전역 nesne_değer Çıkış_program 등록은 제공하지 않는다.

## 주소와 korumak_değer

| 가상 ADRES klip | 용도 |
|---|---|
| 0x02000000–0x02bfffff | ELF BLD_RESİM, enBüyükDeğer 12 MiB |
| 0x02c00000–0x02ecffff | brk yığın_değer, enBüyükDeğer 2880 KiB |
| 0x02ed0000–0x02efffff | 미매핑 SMS_aralık/işlenen_Yığın tabanDeğeri korumak_değer SMS_aralık |
| 0x02f00000–0x02ffffff | 1 MiB kullanıcı_alanı işlenen_Yığın |

Öz JVM의 Sınıf_değer·nesne_değer 자료를 수용하도록 kullanıcı_alanı 창을 16 MiB로 확장했다. program_f5044b9b 헤더의 İzin_Ver_değer klip, 페이지 izin_değer Denetimler, SDK 링커 betik_değer 및 korumak_değer 시험이 같은 배치를 사용한다. 기존에 brk çalıştır 주소를 상수로 가정한 프로그램은 새 SDK로 yeniden_denemek_değer 빌드한다. 일반 프로그램은 çağrıYap 8로 geçerli_öğe brk를 조회한다.

yürütmek_komut 코드는 EL0 Okuma/실행만, veri·yığın_değer·스택은 EL0 Okuma/쓰기만 허용한다. kalanDeğeri çekirdek_değer RAM·cihaz_değer MMIO에는 EL0 권한을 주지 않는다. 이번 W^X 보장은 **kullanıcı_alanı 페이지에 대한 것**이다. kernel identity map의 전체 izin_değer 분할이나 다중 프로세스 ADRES ADRES_bölge 전환을 구현했다고 의미하지 않는다.

커널은 `-mgeneral-regs-only`로 빌드한다. kullanıcı_alanı C/C++는 FP/SIMD를 허용하고, kullanıcı_alanı giriş_noktası_değer 시 vektör_değer 레지스터와 FPCR/FPSR를 초기화한다. çekirdek_değer 복귀용 callee-saved FP 상태를 보관한다. syscall/IRQ의 C 처리부는 FP 레지스터를 사용하지 않는다. 향후 여러 kullanıcı_alanı 스레드를 전환할 때에는 각 스레드의 전체 FP Bağlam_değer 보존을 별도로 구현해야 한다.

GIC-400의 물리 타이머 IRQ로 약 2초의 yürütmek_komut 기한을 적용한다. SVC 없는 무한 반복도 종료한다. 시스템 çağrıYap çalıştır 시 기한을 검사하지만 EL1 işlem_değer_girdi 중에는 IRQ를 마스킹하므로 긴 metinÇıktısı/ekranıBoya 호출의 종료는 지연될 sayı 있다. 이것은 program_f5044b9b yürütmek_komut 기한이며 일반 선점 스케줄러가 아니다.

## 시스템 çağrıYap

`svc #0`, Dizin x8, bağımsız_değişkenler x0…x5, sonuç x0. 실패는 Negatif_değer hata 번호다. `libposix-kor-user.a`는 이를 -1과 `hata_numarası`로 바꾼다. kullanıcı_alanı 프로그램의 errno는 geçerli_öğe 단일 yürütmek_komut 흐름용이며 pthread TLS가 아니다.

| Dizin | çağrıYap | bağımsız_değişkenler |
|---:|---|---|
| 0 | ABI 버전 | 없음, 1 İade_KR |
| 1 | write | fd, buffer, count |
| 2 | read | fd, buffer, count |
| 3 | open | NUL Çıkış_program yol, flags; mode는 저장하지 않음 |
| 4 | close | dosya 또는 루프백 yuva_değer fd |
| 5 | lseek | fd, signed offset, origin |
| 6 | exit | 하위 8비트 Çıkış_program Durum_değer |
| 7 | milisaniye | makine_başlatma sonrakiDurum 32비트 카운터; wrap 가능, POSIX clock_gettime 아님 |
| 8 | brk | 0이면 geçerli_öğe sonlanış, 그 외 새 sonlanış; eşlenenDeğer uzantı_değer 시 새 페이지 başlat |
| 9 | dosya Boyut | fd; fstat ABI 아님 |
| 10 | ftruncate | fd, length |
| 11 | unlink | NUL Çıkış_program yol |
| 12 | fsync | fd; RAM 파일은 ENOSYS |
| 13 | dikdörtgen | x, y, RGB32 değer, width, height |
| 14 | UART bayt_değer | artış_değer 없음은 -1, POSIX read와 별도 yardımcıDeğer çağrıYap |
| 15 | yürütmek_komut bağımsız_değişkenler | index, buffer, capacity; index=UINTPTR_MAX이면 öğe_BAĞ_DEĞ_SAY, 나머지는 UTF-8 süre_değer İade_KR 및 NUL Çıkış_program örnek_değer |
| 16 | devralmak tty | 0: çalıştır/geçerli_öğe SATIR_değer·SÜTUN_değer İade_KR, 1: artış_değer bekle_değer(veri 없음 -11), 2: Çıkış_program, 3: geçerli_öğe Boyut sorgu_değer(상위 16비트 SATIR_değer, 하위 16비트 SÜTUN_değer) |
| 17 | 협력 bekle_değer | milisaniye(0~100); iletişim·FTP를 처리하며 CPU 기한 yenilemek |
| 18 | yol göreviYap | NUL Çıkış_program yol, Eylem(0: Tip_değer, 1: mkdir, 2: rmdir); Tip_değer 0: 없음, 1: dosya, 2: dizin_değer |
| 20 | GUI öğe_değer | Eylem, öğe_değer Dizin, değer 4개; Öz Swing peer 전용 |
| 21 | GUI metin | öğe_değer Dizin, uint32 코드포인트 DİZİ_değer, süre_değer(≤127) |
| 22 | ekran Boyut | x0=0: fiili_veri genişliği, x0=1: fiili_veri boyu; 다른 값은 -EINVAL, ekran 없음은 -ENODEV |
| 32 | socket | domain, type, protocol |
| 33 | bind | fd, sockaddr, address length |
| 34 | sendto | fd, buffer, count, flags, sockaddr, address length |
| 35 | recvfrom | fd, buffer, count, flags, peer sockaddr, length pointer |
| 36 | getsockname | fd, sockaddr, length pointer |
| 37 | connect | 연결형 fd, sockaddr, address length |
| 38 | listen | 연결형 fd, backlog; fiili_veri bekle_değer enBüyükDeğer 4개 |
| 39 | accept | 연결형 fd, 0, 0; peer ADRES 반환은 아직 없음 |

desteklenmiyor 호출은 -ENOSYS이다. 모든 kullanıcı_alanı 포인터와 해당 페이지의 Okuma/Yazma 권한을 확인한다. 파일은 3…18의 프로세스별 서술자를 çekirdek_değer 서술자로 변환한다. 0은 geçerli_öğe 셸의 표준 artış_değer(UART 또는 리다이렉션/파이프), 1은 표준 metinÇıktısı(UART/GUI 또는 리다이렉션/파이프), 2는 UART/GUI tanılamaDeğeri 출력이다. UART에 읽을 자료가 없으면 -EAGAIN, dosya/파이프 artış_değer 끝이면 read가 0을 반환한다. 출력은 dosya/파이프에서 LF를 그대로 유지하고 UART에서만 CRLF로 표시한다. 파이프는 16 KiB 순차 버퍼이며 프로세스 간 동시 파이프/PTY는 아니다. read/write 요청은 65536바이트 이하이며, RAM 파일은 enBüyükDeğer 64개, 각각 16384바이트다. dosya 경로는 geçerli_öğe kabuk 경로에 대한 eş_değer yol 또는 `/`로 시작하는 절대 경로이며 UTF-8 63바이트까지다. 디렉터리 oluşturmak·빈 dizin_değer kaldırmak_girdi·Tip_değer 조회는 çağrıYap 18로도 제공한다. geçerli_öğe yol 변경은 kabuk 내장 cd가 담당한다. 그래픽 요청은 çağrıYap 22로 조회한 fiili_veri ekran Boyut 안의 직사각형만 허용한다. 프레임버퍼 ADRES 자체는 사용자에게 노출하지 않는다.

힙의 페이지 ders_değer 축소·재확장에서 yeniden_denemek_değer 노출하는 페이지는 0으로 만든다. 같은 페이지 안에서 brk만 줄였다 늘리는 경우에는 해당 페이지 내용이 남을 sayı 있다. malloc/free나 mmap/mprotect의 구현은 아니다.

인수는 enBüyükDeğer 8개·각 255바이트다. 잘못된 번호는 -EINVAL, 작은 버퍼는 -ENAMETOOLONG, Yazma 불가능한 포인터는 -EFAULT다. `run FILE [ARGS]`는 파일명을 bağımsız_değişkenler 0으로 포함한다. `javac`/`java`/`python`은 komutDeğeri 자체를 제외한 토큰을 전달한다. 인수는 çekirdek_değer değeriKoru 자료를 kullanıcı_alanı 버퍼로 복사하며 çekirdek_değer 포인터를 반환하지 않는다.

## UDP 루프백의 계약

바깥 IPv4는 lwIP/SLIP로 확장했다. 기존 fd/구조체/işaretçi Denetimler 규약을 유지하며 0.0.0.0 또는 10.0.2.15에 bind한 끝점을 바깥 통신에 연결한다. 127.0.0.1에 명시적으로 bind한 UDP는 루프백에 한정한다. dış_değer TCP connect는 비차단 -EINPROGRESS(-115)를 반환할 sayı 있으므로 같은 주소로 재시도하여 완료를 확인한다. [yürütmek_komut/sınırDeğeri](DosyaAktarımıVeDerleme.md).

`bulut_Aile`, `veri_birimi_yuvası`, devir_protokol 0/`veri_birimi_protokol`을 허용한다. `struct bulut_yuva_ADRES`는 16바이트이며 주소갈래는 cihaz_değer dizi_değer, 접속번호와 İnternet_adresi.주소값은 ağ_değer 차례다. 호환용 pk_sockaddr_in도 같은 배치지만 독립 자료형이다. Türkçe 함수는 직접 SVC를 호출하는 fiili_veri 함수이며 표준 이름으로 치환하는 매크로가 아니다. konak Linux 헤더를 섞지 않는다.

- 목적지는 127.0.0.1만 İzin_Ver_değer. bind는 0.0.0.0 또는 127.0.0.1, port=0이면 49152…65535에서 빈 창구를 고른다.
- 미바인드 소켓의 ilkÖge 전송은 geçiciDeğer 창구를 바인드한다. 같은 창구의 중복 bind는 EADDRINUSE.
- enBüyükDeğer 8개 yuva_değer, 각 큐 4개, 전문은 0…512바이트. 빈 전문도 소비된다.
- almak_değer 버퍼가 작으면 복사할 부분만 반환하고 전문의 나머지는 버린다. peer ADRES/창구를 반환한다.
- flags는 geçerli_öğe 0만 Destek_değer. 비차단 수신의 빈 큐 및 göndermek_değer hedef 큐 포화는 EAGAIN이다.
- hedef taşımak_değer 없음은 ECONNREFUSED, 512바이트 초과는 EMSGSIZE, 루프백에 명시적으로 바인드한 UDP의 dış_değer IP는 ENETUNREACH, UDP 소켓에 잘못된 규약을 지정하면 EPROTONOSUPPORT. SOCK_STREAM은 별도 연결형 루프백에서 제공한다.
- dış_değer IPv4 TCP/UDP 헤더·체크섬·재전송은 lwIP가 처리한다. fiili_veri GENET/Wi-Fi NIC, poll/select, setsockopt는 아직 없다. 연결형 루프백의 connect/listen/accept는 tabanDeğeri uzantı_değer ABI로 제공한다.

## 커널로 돌아오는 sonuç

Java의 `Pano.çalıştırma_kullanıcı_program(index)`는 bilgi_teknolojisi_normal exit Durum_değer 0…255 또는 Sonraki_öğe 값을 받는다. GUI는 실패를 표시하고 셸을 유지한다.

| değer | 의미 |
|---:|---|
| -8 | ELF/ABI/ADRES/izin_değer doğrulamak_5fb2b747 hata_değer |
| -16 | kullanıcı_alanı program_f5044b9b iç_içe_yerleştirme_değer yürütmek_komut reddetmek_değer |
| -22 | 등록되지 않은 program_f5044b9b Dizin |
| -1001 | kullanıcı_alanı veri erişim_girdi özel_durum |
| -1002 | kullanıcı_alanı komutDeğeri erişim_girdi özel_durum |
| -1003 | 특권/desteklenmiyor komut 등 kullanıcı_alanı özel_durum |
| -1004 | kullanıcı_alanı yürütmek_komut 기한 초과 |
| -1005 | devralmak kullanıcı_alanı program_f5044b9b 일시 yürütmeyiDurdur; çekirdek_değer kabuk 전용 sonuç |

이는 완성된 POSIX signal/wait 상태가 아닌 geçerli_öğe Öz 실행기의 tanılamaDeğeri 규약이다.


## 여러 터미널의 kullanıcı_alanı Bağlam_değer

devralmak tty/GUI 대기를 명시적으로 시작한 프로그램은 artış_değer 대기에서 약 2초 기한을 갱신한다. bekle_değer 없이 무한 반복하면 타이머로 종료한다. 파이프/리다이렉션/복합 komut/스크립트에서 devralmak 시작은 -ENOTSUP로 거부한다. vi와 Swing의 이벤트 루프가 이 API를 사용한다.

다른 창으로 전환하면 Sonraki_öğe bekle_değer SVC에서 EL0 문맥을 저장하고 해당 SVC를 재실행할 위치에서 재개한다. x0…x30, SP/PC/PSTATE, v0…v31, FPCR/FPSR, eşlenenDeğer·yığın_değer·yürütmek_komut bağımsız_değişkenler·dosya/yuva_değer 소유권을 보관한다. 스냅샷은 çekirdek_değer 전용 물리 ADRES 0x04000000…0x07ffffff(네 yuva_değer_ff41a4f1 ×16 MiB)에 저장한다. geçerli_öğe Aktif EL0 ADRES 창은 종전 0x02000000…0x02ffffff를 사용한다. 스냅샷 저장소는 EL0에서 접근할 sayı 없다. fork/exec/wait, SMP 또는 일반 선점형 프로세스 스케줄러의 구현은 아니다.

SVC 40은 소유한 연결형 소켓의 eş_değer donanım_taşımak 번호를 반환한다(Öz JVM용 bilgi sorgu_değer).

연결형 루프백 fd는 40…55, UDP fd는 32…39다. Çıkış_program/uçbirim X 닫기에서 해당 프로그램의 dosya·소켓을 회수한다. 연결형 읽기의 veri 없음은 -EAGAIN, 상대가 닫고 버퍼도 비면 0, 상대가 닫힌 BACK_değer 쓰기는 -EPIPE다. 쓰기는 짧게 완료될 sayı 있다. 큐 용량은 끝점마다 1024바이트이고 한 시스템 호출은 enBüyükDeğer 512바이트를 옮긴다. ana_değer 리스너를 닫으면 아직 accept하지 않은 연결도 회수한다. dış_değer 연결은 lwIP TCP를 사용하며 dış_değer almak_değer 버퍼는 4096바이트다. fiili_veri GENET NIC 드라이버는 없다.

협력 bekle_değer(17)는 일반 선점형 sleep/scheduler 구현이 아니다. 호출마다 enBüyükDeğer 100 ms 동안 통신을 처리하고 kullanıcı_alanı yürütmek_komut 기한을 갱신한다. paket_iş 설치기의 비차단 TCP 대기에 사용한다.
