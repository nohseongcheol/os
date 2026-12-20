# distribuzione_VALORE BLD_foto convalidare LOG_riga

검증일: 2026-09-27 (Asia/Seoul)

target: `jkoros-rpi4-aarch64-349b52891a471c8e782da597`

이번 배포는 Raspberry Pi 4용 **ARM64 Linux 실행판**이다. 기존 nativo x86 커널을 ARM으로 이식한 결과가 아니다. effettivo_dati Pi 보드는 연결되어 있지 않아 hardware_VALORE avvio_macchina 성공을 확인하지 못했다.

## 배포물

| file | Dimensione(byte_VALORE) | Descrizione |
|---|---:|---|
| `dist/jkoros-rpi4-system.img.gz` | 1,218,093,871 | Archivio_VALORE 시스템 BLD_foto; release_Memoria statoSuccessivo 1,475,747,840 byte_VALORE |
| `dist/jkoros-user.img.gz` | 18,761,147 | 빈 spazio_utente dati BLD_foto; release_Memoria statoSuccessivo 4 GiB |
| `dist/openjdk25-jdk-linux-aarch64-musl.tar.gz` | 177,359,476 | 미리 컴파일된 ARM64 JDK |
| `dist/openjdk25-jre-linux-aarch64-musl.tar.gz` | 48,361,058 | ARM64 JRE |
| `dist/JavaLocalizzato.jar` | 10,563 | Italiano valoreAusiliario API와 Java area_di_lavoro |

해시는 [SHA256SUMS](dist/SHA256SUMS)에 기록했다. 두 Archivio_VALORE BLD_foto compilaTutto 끝까지 해제하여 originale 이미지의 SHA256과 일치함을 확인했다. [Archivio_VALORE convalidare LOG_riga](build/verification/compression.json)

ARM64 게스트에서 직접 확인한 버전은 OpenJDK/Javac 25.0.4, Python 3.14.7, GCC 15.2.0이다. Pi 커널은 6.18.52-0-rpi, QEMU convalidare 커널은 6.18.53-0-virt다. 서명 검증한 Alpine 패키지 501개로 구성했으며, [패키지 voce_elenco](dist/packages.lock.json)과 [originale origine_VALORE](dist/sources.lock.json)를 제공한다.

## 통과한 Verifiche

| Verifiche | effettivo_dati verificare Contenuto_VALORE | LOG_riga |
|---|---|---|
| host compilatore prove 19개 | 기존 AOT 회귀 prove, `.class` 직접 input_VALORE, OpenJDK ELF app_Launcher, JAR dipendenze, 상속·리플렉션·람다·스레드·리소스, percorso spostare_VALORE, errore_VALORE 시 기존 uscitaTesto 보존 | [compiler-tests.log](build/compiler-tests.log) |
| Pi BLD_foto architettura | MBR limite_VALORE, FAT avvio_macchina 파티션, Pi 펌웨어, ARM64 kernel_VALORE, Pi 4 DTB, initramfs, SquashFS 및 hash_File | [image.json](build/verification/image.json) |
| ARM64 JDK/JRE | 아카이브 해시와 ELF 아키텍처 Verifiche, avvio_macchina statoSuccessivo 두 런타임의 effettivo_dati Esegui_comando | [런타임 LOG_riga](dist/java-runtimes.json), [seed.log](build/verification/seed.log) |
| primoElemento avvio_macchina | Lettura 전용 시스템, Java file·corrispondeAllaCostanteUTF8·eccezione·oggetto_VALORE·스레드·HTTP/TCP·figlio_VALORE 프로세스, Swing, CJK·아랍어·데바나가리 tipo_di_carattere_VALORE, Python file·스레드·socket_VALORE·가상환경·pip, GCC pthread | [seed.log](build/verification/seed.log) |
| ARM64 Esegui_comando file generare | 게스트의 javac/GCC로 Java 프로그램을 ELF 실행기로 묶고 JRE를 동봉; 유효한 JAVA_HOME 없이 Esegui_comando successo | [seed.log](build/verification/seed.log) |
| 재부팅 복원 | spazio_utente dati, `/etc` Impostazioni, `/usr/local/bin` app_f5044b9b, APK로 설치한 tree, pip 패키지, file 삭제 msinfo32_exe, 소유권, sudo, Java Esegui_comando file mantenere_VALORE | [restore.log](build/verification/restore.log) |
| reparto_IT_Offline 홈 spostare_VALORE | 기존 환경을 사용하지 않는 유지보수 부팅에서 `/user` 전체를 새 ext4 이미지에 `cp -a`로 copiare_VALORE | [migrate.log](build/verification/migrate.log) |
| spostare_VALORE statoSuccessivo avvio_macchina | 새 dati 이미지로 부팅하여 재부팅 복원 항목을 retry_VALORE verificare | [migrated-restore.log](build/verification/migrated-restore.log) |
| reparto_IT_normale Esci_app 및 dati 무결성 | 일반 avvio_macchina 3회 compilaTutto OverlayFS/dati cellulare_VALORE Lettura 전용 SWITCH_MODA successo; originale·valoreCopiato ext4의 `e2fsck -fn` Esci_app CODICE_VALORE 0 | [originale Verifiche](build/verification/fsck-original.log), [valoreCopiato Verifiche](build/verification/fsck-migrated.log) |

네 SEQUENZA_VALORE 부팅은 compilaTutto QEMU `virt`, ARM64 Cortex-A72 TCG, RAM 2 GiB, vCPU 2개 환경에서 Esci_app CODICE_VALORE 0으로 통과했다. [전체 avvio_macchina 결과와 LOG_VALORE hash_File](build/verification/boot.json)

QEMU 가상 NIC의 DHCP e_mail 취득도 확인했다. HTTP/TCP 시험은 루프백 통신이며 esterno_VALORE 인터넷이나 Pi Wi-Fi의 convalidare 결과로 해석하면 안 된다. Swing은 Xvfb에서 실행했고, [schermata 캡처](build/verification/swing.png)에서 testoInHangul·일본어·아랍어·힌디어 문자열이 표시되는 것을 확인했다.

## implementazione 범위와 남은 convalidare

### QEMU 그래픽 Esegui_comando 보완

terminale 전용 실행에서 `messaggio_di_saluto_ae353e94.java`primoOperando Swing 창을 만들 때 발생한 `HeadlessException`을 해결하기 위해 `make run`과 `make run-console`을 추가했다. 그래픽 실행은 bochs 가상 GPU, USB 키보드·태블릿, Xorg, 로컬 VNC를 사용한다. QEMU 전용 initramfs가 필요한 드라이버를 기존 루트 파일시스템에서 로딩한다. distribuzione_VALORE 시스템 이미지와 base-id는 변경하지 않아 기존 spazio_utente dati 이미지를 continuaElaborazione 사용할 numero 있다.

effettivo_dati Xorg/VNC 화면에서 Italiano Java area_di_lavoro, Swing prove Finestra, 기존 이미지의 `messaggio_di_saluto_ae353e94.java` 창을 표시했다. VNC를 통한 USB 마우스 클릭과 키보드 입력이 Swing 이벤트로 전달되는 것도 확인했다. Esci_app 시 시스템 OverlayFS와 dati 파일시스템의 Lettura 전용 전환을 확인했다. 이번 시험은 Xvfb를 사용하지 않는다.

- [그래픽 prove risultato](build/verification/desktop.json)
- [그래픽 prove LOG_VALORE](build/verification/desktop.log)
- [키보드·마우스 prove schermata](build/verification/desktop-input.png)
- [messaggio_di_saluto_ae353e94 Esempi schermata](build/verification/desktop-greeting.png)
- [수정한 Esempi 원문의 schermata 없는 Esegui_comando risultato](build/verification/headless-example.log)

codiceSorgente 예제에는 `GraphicsEnvironment.isHeadless()` 분기를 추가했다. 화면이 없는 환경에서는 file·Caratteri·스레드 기능을 실행하고 안내를 출력한다. spazio_utente 홈의 기존 원문을 자동 교체하지는 않는다. 향후 BLD_foto 빌드에는 udev의 `add` 이벤트를 명시적으로 발생시키는 수정도 반영된다.

### testoInHangul input_VALORE·tipo_di_carattere_VALORE 보완

`make test-korean`으로 effettivo_dati Xorg/VNC 화면의 Swing 입력창과 xterm에서 Ctrl+Space SWITCH_MODA 및 두벌식 tasto_VALORE 입력을 시험했다. 양쪽에서 `testoInHangul input_VALORE`을 조합했고 UTF-8 파일의 내용과 일치했다. 시험은 별도 spazio_utente dati 이미지에서 실행했으며 reparto_IT_normale Esci_app 시 두 파일시스템의 Lettura 전용 전환을 확인했다.

terminale tipo_di_carattere_VALORE 진단에서 영문 DejaVu Sans Mono와 testoInHangul Noto Sans Mono CJK KR의 effettivo_dati file 로딩을 확인했다. 한글용으로 요청한 글꼴이 영문 전용 글꼴로 대체되던 Fontconfig 규칙의 우선순위도 수정했다. schermata 캡처에서 testoInHangul·영문 mostrare_VALORE, Java 작업마당의 확대된 글꼴과 안티앨리어싱을 확인했다.

수정은 QEMU 전용 initramfs를 통해 spazio_utente 시스템 변경분에 적용하며 distribuzione_VALORE valore_predefinito 이미지와 base-id는 유지한다. 기존 file 백업, 동일 수정의 sprint_VALORE 적용 방지, 손상된 modificaValore file 및 다른 base-id rifiutare_VALORE, spazio_utente 입력기 Impostazioni 병합에 대한 host prove 4개도 통과했다. 원래 spazio_utente dati BLD_foto `build/manual-user.img`는 시험에 사용하지 않았다.

- [testoInHangul input_VALORE·tipo_di_carattere_VALORE prove risultato](build/verification/korean.json)
- [input_VALORE·effettivo_dati tipo_di_carattere_VALORE 로딩 LOG_VALORE](build/verification/korean.log)
- [Swing·terminale testoInHangul schermata](build/verification/korean-desktop.png)
- [Java area_di_lavoro tipo_di_carattere_VALORE schermata](build/verification/korean-workbench.png)
- [Impostazioni 보존 prove](build/verification/desktop-update-tests.log)

### 남은 ritagliare

- 새 compilare_fonte target `openjdk`는 **네이티브 app_Launcher + JVM/JRE** 방식이다. 모든 Java 바이트코드를 JVM 없이 기계어로 변환하는 범용 AOT 컴파일러는 구현하지 않았다. 기존 x86 AOT의 Supporto_VALORE 범위는 여전히 제한적이다.
- Esegui_comando 프로그램에는 main punto_di_ingresso, 호환 Corso_VALORE 버전과 의존 JAR/JNI가 필요하다. 개별 상용 app_f5044b9b, 모든 Java modulo_VALORE, 모든 문자권을 시험한 것은 아니다.
- Italiano Java 라이브러리는 file·Caratteri·comunicazione·스레드·Swing을 위한 valoreAusiliario API이며 JDK 전체 API의 Italiano 번역판은 아니다.
- Pi 4 전용 펌웨어·kernel_VALORE·cellulare_VALORE 트리는 이미지에 들어 있지만 effettivo_dati SD avvio_macchina, HDMI/KMS, USB, Wi-Fi, 물리 키보드의 testoInHangul 입력은 실기 확인이 남아 있다. QEMU는 Pi 장치를 에뮬레이션하는 시험이 아니다.
- spazio_utente elenco_VALORE 이동은 동일 시스템 BLD_foto identificatore_VALORE, ARM64, `/home/user`, UID 1000을 전제로 한다. Esci_app statoSuccessivo 소유권·privilegio_VALORE·링크·estensione_VALORE valore_dell_attributo·삭제 정보를 보존하여 복사해야 한다. 다른 OS 버전으로의 자동 이관은 제공하지 않는다.

installare_VALORE·copiare_VALORE 절차는 [README.md](README.md), compilare_fonte 방식은 [OpenJDK Esegui_comando file README_eb81d7d9](../../compiler/OpenJDK-eseguibile.md)를 따른다. BLD_foto 파일만 생성했으며 effettivo_dati SD 카드나 USB 디스크에 기록하지 않았다.
