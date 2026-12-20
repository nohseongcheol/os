# jkoros posix-kor

**Öz ARM64 Java 커널용 C++ Bağlan**은 [arm64-native](arm64-native/BeniOku.md)에 있다. çekirdek_değer 내부 직접 dosya 호출과 EL0 kullanıcı_alanı 프로그램의 dosya/UDP 루프백 SVC 호출을 별도 라이브러리로 제공한다. tabanDeğeri i386 kitaplık 및 ARM64 Linux libc와는 hedef·ABI가 다르다.

Öz jkoros 커널에서 실행되는 i386 C 라이브러리와 Türkçe API다. konak libc를 연결하지 않고 `int 0x80`으로 fiili_veri 커널의 Dosya_tanımlayıcı·UçbirimGirdiÇıktısı·UDP·depo_değer 계층을 호출한다. `eski_kaynak/`의 konak JVM 모형과 별개다.

**현재는 POSIX의 일부 기능을 제공하는 호환 계층이며, POSIX 인증·전체 libc·전체 OpenJDK를 뜻하지 않는다.** gerçekleme 범위와 제한을 아래에 명시한다. 한국어를 먼저 적용했다. 다른 국가·언어의 번역판은 아직 만들지 않았다.

## 빌드와 yürütmek_komut

```sh
cd /home/user/jkoros
make posix-kor
make iso
make test-posix
make -C os run-store
```

`run-store`는 `os/build/files.img`birinciİşlenen 없을 때만 새 전용 파일을 만들고 QEMU IDE ilkÖge 장치로 연결한다. 기존 파일을 덮어써서 초기화하지 않는다. 일반 `make run`은 디스크 없이 실행된다. VirtualBox 실행기의 디스크 연결은 변경하지 않았다.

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

`Sync: 0`은 연결된 전용 매체에 저장했다는 뜻이다. 디스크가 없거나 Ata_değer 형식이 아니면 `Sync: -19`üçüncüİşlenen. 같은 `files.img`로 yeniden_denemek_değer 부팅하면 sonÖge eşitlemek 상태를 복원한다. Java 소스와 `.class`도 같은 depo_değer 대상이다. `close`SANİYE_işlenen 편집기의 `.save`만으로 재부팅 보존을 보장하지 않으므로 Çıkış_program 전에 `sync`를 실행한다.

## 한국어로 C program_f5044b9b 작성

```c
#include <Dosya_ABI.h>

int main(int argümanAdedi, char **bağımsız_değişken_Liste) {
    (void)argümanAdedi;
    (void)bağımsız_değişken_Liste;
    int Dosya_tanımlayıcı = açık_Dosya("note.txt", R_W | YoksaOluştur, 0600);
    if (Dosya_tanımlayıcı < 0) return hata_numarası;
    if (yazma_Dosya_veri(Dosya_tanımlayıcı, "hello\n", 6) != 6) return 1;
    if (commit_Dosyalar(Dosya_tanımlayıcı) < 0) return hata_numarası;
    return Kapat_Dosya(Dosya_tanımlayıcı);
}
```

작성 원문은 한글을 그대로 유지한다. `araçlar/tanımlayıcı_dönüştürme.py`birinciİşlenen oluştur 복사본의 식별자만 C 표준 UCN 표기로 바꾸어 GCC 7에서도 컴파일되게 한다. dize_değer, 주석, `#include` 경로는 변환하지 않는다. 이 도구는 C의 모든 kaynağıÖnİşle 표기법을 해석하는 전처리기가 아니며, 프로젝트가 사용하는 일반 토큰과 include 문법을 대상으로 한다.

라이브러리는 `build/libposix-kor.a`, çalıştır 코드는 `build/Start_kullanıcı_program.o`, oluşturmak 헤더는 `build/kaynakKod/bildirimler/`이다. oluştur 옵션과 Bağlan 명령은 [Makefile](Makefile), fiili_veri 예제는 [Dosya_ABI_test.c](kaynakKod/sınamalar/Dosya_ABI_test.c)와 [veri_birimi_test.c](kaynakKod/sınamalar/veri_birimi_test.c)에 있다. 새 ELF를 OS에 포함하려면 `os/Makefile`의 kullanıcı_alanı yürütmek_komut 묶음에 명시적으로 등록한다. 게스트 안에서 C를 컴파일하는 도구는 제공하지 않는다.

표준 C/POSIX dış_değer İsim `open`, `read`, `write`, `socket`, `errno`, `main`과 헤더 경로는 유지한다. Türkçe 별칭은 같은 함수를 가리킨다. 변수와 gerçekleme 파일에는 의미를 드러내는 Türkçe 이름을 사용한다. çevir_kaynak 근거는 [adlandırma 원칙](Adlandırmaİlkeleri.md), fiili_veri 대응은 [용어 대응표](terimEşlemesi.tsv)에 기록했다.

## 제공하는 기능

| klip | gerçekleme | geçerli_öğe sınırDeğeri |
|---|---|---|
| dosya | open/creat/read/write/close/lseek/unlink/ftruncate/fstat/fsync | 루트의 단일 İsim, ASCII 63바이트, 8개 dosya, 파일당 16KiB |
| tanımlayıcı_girdi | dup/dup2, F_DUPFD/F_DUPFD_CLOEXEC/F_GETFD/F_SETFD/F_GETFL/F_SETFL | işlem_değer bir, enBüyükDeğer 32개; kilit_değer·exec 미구현 |
| G_Ç Ayarlar | O_RDONLY/O_WRONLY/O_RDWR/O_CREAT/O_EXCL/O_TRUNC/O_APPEND/O_NONBLOCK/O_CLOEXEC | 그 밖의 비트는 ENOTSUP; fiili_veri kullanıcı_alanı·그룹 erişim_girdi izin_değer 검사는 없음 |
| 표준 UçbirimGirdiÇıktısı | 0 Okuma, 1·2 Yazma, bayt_değer ders_değer artış_değer | uçbirim Düzenle_değer·termios·시그널 없음, hangılMetni yazı_tipi_değer/입력기 없음 |
| UDP | socket/bind/sendto/recvfrom/getsockname, SO_RCVTIMEO | IPv4 UDP만, 묶인 uç_nokta_değer 4개, 전문당 1,024바이트, almak_değer bekle_değer Ayarlar enBüyükDeğer 2초 |
| ADRES | htons/ntohs/htonl/ntohl/inet_pton/inet_ntop | IPv4 rakam_değer 주소만; DNS/IPv6 없음 |
| 작은 C Destek_değer | strlen/strcmp/memcpy/memset/memcmp/puts/putchar | 전체 libc·stdio FILE·malloc 없음 |
| depo_değer | JKSTORE1 전용 IDE depo_değer, 두 보존본과 sağlama_toplamı | FAT/ext dosya_sistemi·디렉터리·하드 링크·심볼릭 링크 없음 |
| 게스트 Java | FileInputStream(String).read()/close(), FileOutputStream(String[, boolean]).write(int)/close() | DİZİ_değer G_Ç·일반 java.io·özel_durum işlem_değer_girdi 없음 |

`dup`으로 복제한 서술자는 dosya 위치와 devamBaytıEkle 설정을 공유한다. `FD_CLOEXEC`는 서술자마다 저장한다. `unlink`는 이름만 제거하며, 열린 파일의 내용은 sonÖge 참조가 닫힐 때까지 접근할 sayı 있다. 빈 위치를 건너뛰어 쓰거나 길이를 늘린 영역은 0으로 읽힌다. Dosya_tanımlayıcı 부족으로 실패한 `open`은 파일을 생성하거나 비우지 않는다. C çağrıYap 실패는 `-1`과 `errno`, 내부 çekirdek_değer 호출은 Negatif_değer hata 번호를 반환한다.

`fstat`는 이 프로젝트 전용 48바이트 구조체에 Tip_değer·Boyut·링크 sayı·izin_verme_izin bit_değer 등을 반환한다. POSIX의 전체 zaman_değeri 속성은 아직 제공하지 않는다. 다른 운영체제의 `struct stat` 또는 Linux 바이너리 ABI와 호환되지 않는다. `O_CLOEXEC`는 기록할 sayı 있지만 geçerli_öğe exec 기능은 없다. 성공하는 işlev_değer 이름만으로 전체 POSIX 의미가 구현되었다고 간주하면 안 된다.

UDP는 QEMU RTL8139의 fiili_veri konak 왕복을 지원한다. 짧은 almak_değer 버퍼에는 앞부분을 복사하고 kalanDeğeri 전문을 버린다. 빈 전문도 송수신한다. `SO_RCVTIMEO` 또는 비차단 수신의 veri 없음은 `EAGAIN`이다. TCP를 요청하면 `EPROTONOSUPPORT`를 반환한다. 루프백·브로드캐스트·멀티캐스트·연결형 yuva_değer·listen/accept는 아직 없다. 기존 AOT Java UDP 손잡이는 이 POSIX 서술자와 별개이므로 서로 섞어 닫지 않는다.

모든 kullanıcı_alanı 프로그램에는 기존 약 3초 yürütmek_komut 상한이 적용된다. `errno`는 geçerli_öğe 단일 işlem_değer·단일 스레드 변수다. JDK 전체, Swing/AWT/JavaFX, TCP/DNS/HTTP/TLS, 스레드·GC·JIT·동적 연결은 아직 구현하지 않았다. 전체 Java SE yürütmek_komut 환경을 만들려면 해당 çekirdek_değer 기반과 런타임 이식을 işlemeyiSürdür 진행하거나 별도 Linux temel yürütmek_komut 방식을 결정해야 한다.

## depo_değer 형식과 doğrulamak_5fb2b747

매체는 512바이트 bölüm_değer_366e0bfa 2,048개(1MiB)üçüncüİşlenen. bölüm_değer_366e0bfa 0의 `JKSTORE1` tanımlayıcı_değer·Boyut·biçim_değer 번호가 tümünüDerle 맞는 장치만 Yazma 대상으로 삼는다. bölüm_değer_366e0bfa 1과 260에서 각각 259구역짜리 보존본이 시작한다. 각 보존본은 tamamMı başDeğeri 1구역, dosya arama_tablosu 2구역, dosya veri 256구역으로 구성된다.

`fsync`와 `sync`는 이름이 남아 있는 모든 파일의 geçerli_öğe 상태를 저장한다. 반대편 보존본을 무효화한 BACK_değer dosya 표와 자료를 쓰고 ATA 캐시 비우기를 실행한다. 마지막에 nesilDeğeri 번호와 FNV-1a 검사합을 가진 tamamMı 머리를 기록하고 yeniden_denemek_değer 캐시를 비운다. makine_başlatma 시 검사합과 표가 유효한 가장 en_son_değer 세대를 선택한다. 검사합은 우발적인 손상을 BUL_girdi 위한 것이며 암호학적 무결성 검증은 아니다. fiili_veri cihaz_değer 전원 차단 시험은 하지 않았다.

복원된 dosya 목록은 makine_başlatma 이미지의 varsayılan_değer örnek/`JAVA_FILES` 목록을 대체한다. 새 예제를 이미지에 추가해도 기존 depo_değer 매체를 연결하면 저장된 목록이 우선한다. 동기화하지 않은 변경은 재부팅 sonrakiDurum 사라진다.

`make test-posix`는 Türkçe tanımlayıcı_değer ÇEVİR_değer, ELF/ISO의 fiili_veri C ABI çağrıYap, 공유 konum, 삭제된 파일의 수명, dosya/tanımlayıcı_girdi 고갈, işaretçi hata, 표준 artış_değer, UDP, `fsync`, 재부팅, 손상된 enSonDeğer 보존본의 회피, 다른 형식의 Medya_değer 비변경, 게스트 Java dosya 처리와 OpenJDK 교차 실행을 확인한다. 기록은 `os/build/iş_test.json`, `KorumaSınaması.json`, `JavaDosyaSınaması.json`이다.
