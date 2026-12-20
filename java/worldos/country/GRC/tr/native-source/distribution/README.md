# dış_değer 배포용 압축과 복원

Ubuntu x86_64에서 프로젝트 루트의 `./pack.sh`를 실행한다.
`dist/jkoros-source.tar.xz`, 체크섬 dosya, 독립 yürütmek_komut 가능한 `dist/unpack.sh`birinciİşlenen 생성된다.
asıl 캐시, kaynak_ağaç, kullanıcı_alanı 디스크는 삭제하거나 변경하지 않는다. 압축파일은 2 GB를
넘으면 생성에 실패한다. metinÇıktısı 경로는 `./pack.sh /yol/jkoros-source.tar.xz`로 지정한다.

다른 Ubuntu PC에 압축파일, `.sha256`, `unpack.sh`를 함께 전달한 BACK_değer 실행한다.

```sh
./unpack.sh jkoros-source.tar.xz /원하는/새/yol/jkoros
make -C /원하는/새/yol/jkoros all korean-java iso
make -C /원하는/새/yol/jkoros rpi-native-image
make -C /원하는/새/yol/jkoros rpi-image
```

varsayılan_değer 동작은 Arşiv_değer sürüm_Depolama sonrakiDurum bağımlılıklar 자동 다운로드와 준비까지다. Ubuntu oluştur 도구가
없으면 `sudo apt-get`으로 설치하며 yönetici_değer 암호가 필요할 sayı 있다. dış_değer 소스의
SHA-256을 확인하고 ARM64 SDK/Linux yürütmek_komut ortam, konak 도구와 JRE를 준비한다.
새 폴더의 위치를 기준으로 실행하므로 `/home/user` 경로를 만들 필요가 없다.

Öz ARM64 커널만 개발한다면 `--profile native`로 GUI/Linux yürütmek_komut ortam 준비를
생략할 sayı 있다. oluştur 도구가 이미 설치되어 있으면 `--no-host-install`을 추가한다.
`--no-prepare`는 다운로드하지 않고 소스만 검사할 때 쓰는 명시적 선택이다.

Hazırlan 도중 네트워크 오류가 나면 풀린 폴더에서 `./unpack.sh --prepare`를 yeniden_denemek_değer 실행한다.
기존 metinÇıktısı dizin_değer 위에는 압축을 풀지 않는다. 개인 değeriDeğiştir 파일을 덮어쓰지 않으며,
복원 hedef 파일의 내용이 beklenenDeğerler 해시와 다르면 중단한다.

압축에서 `build`, `dist`, `sonuç`, `.vbox`, Python 캐시, LOG_değer, kullanıcı_alanı 디스크와
cxn_e05f319b 키를 제외한다. Alpine 패키지 캐시는 외부에서 필요한 패키지만 yeniden_denemek_değer 받는다.
libassh, BearSSL, lwIP, uzlib, MicroPython 중 고정 URL/해시로 복구할 sayı 있는 원본은
제외하지만 로컬 değeriDeğiştir 파일은 포함한다. 정확한 재다운로드 주소를 고정하지 못한
TinyCC 스냅샷, Öz yazı_tipi_değer, 프로젝트 소스와 라이선스 고지는 포함한다.

인터넷과 Ubuntu 패키지 depo_kök 및 Alpine 3.24 depo_kök 접근이 필요하다.
Alpine 저장소의 kullanmak_değer 가능한 패키지 버전을 받아 fiili_veri 버전을 kilit_değer 파일에 기록한다.
패키지 다운로드 후의 göreviYap 폴더와 oluştur 산출물은 2 GB를 넘을 sayı 있다.
OpenJDK Öz 소스의 별도 실험 빌드는 기존 derleyici 안내에 따라 소스를 준비한다.

`PORTABLE_DOWNLOAD_CACHE=/캐시/dizin_değer`를 지정하면 SHA-256을 파일명으로 하는
검증된 다운로드 파일을 먼저 사용한다. 캐시에 없는 항목은 자동 다운로드한다.
değeriDışla 목록과 Arşiv_değer 크기는 `dist/jkoros-source.tar.xz.report.json`에 기록된다.
