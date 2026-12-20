# 배포 ສ້າງ_ຮູບ_302bae12 ຮັບ_ຮອງ ບັນທຶກ_ແຖວ

검증일: 2026-09-27 (Asia/Seoul)

ເປົ້າ_ຫມາຍ: `jkoros-rpi4-aarch64-349b52891a471c8e782da597`

이번 배포는 Raspberry Pi 4용 **ARM64 Linux 실행판**이다. 기존 자체 x86 커널을 ARM으로 이식한 결과가 아니다. ຕົວ_ຈິງ_ຂໍ້ມູນ Pi 보드는 연결되어 있지 않아 하드웨어 부팅 성공을 확인하지 못했다.

## 배포물

| ຟາຍ | ຂະ_ຫນາດ(ໄບ_ຄ່າ) | ລາຍລະອຽດ |
|---|---:|---|
| `dist/jkoros-rpi4-system.img.gz` | 1,218,093,871 | ການສໍາເນົາ_ຄ່າ 시스템 ສ້າງ_ຮູບ_302bae12; ເວີຊັນ_ບ່ອນເກັບຂໍ້ມູນ 후 1,475,747,840 ໄບ_ຄ່າ |
| `dist/jkoros-user.img.gz` | 18,761,147 | 빈 ຜູ້ໃຊ້ ຂໍ້ມູນ ສ້າງ_ຮູບ_302bae12; ເວີຊັນ_ບ່ອນເກັບຂໍ້ມູນ 후 4 GiB |
| `dist/openjdk25-jdk-linux-aarch64-musl.tar.gz` | 177,359,476 | 미리 컴파일된 ARM64 JDK |
| `dist/openjdk25-jre-linux-aarch64-musl.tar.gz` | 48,361,058 | ARM64 JRE |
| `dist/한국어자바.jar` | 10,563 | 한국어 보조 API와 Java ພື້ນທີ່ວຽກ |

해시는 [SHA256SUMS](dist/SHA256SUMS)에 기록했다. 두 ການສໍາເນົາ_ຄ່າ ສ້າງ_ຮູບ_302bae12 모두 끝까지 해제하여 원본 이미지의 SHA256과 일치함을 확인했다. [ການສໍາເນົາ_ຄ່າ ຮັບ_ຮອງ ບັນທຶກ_ແຖວ](build/verification/compression.json)

ARM64 게스트에서 직접 확인한 버전은 OpenJDK/Javac 25.0.4, Python 3.14.7, GCC 15.2.0이다. Pi 커널은 6.18.52-0-rpi, QEMU ຮັບ_ຮອງ 커널은 6.18.53-0-virt다. 서명 검증한 Alpine 패키지 501개로 구성했으며, [패키지 ເຂົ້າໃນ_ລາຍຊື່](dist/packages.lock.json)과 [원본 출처](dist/sources.lock.json)를 제공한다.

## 통과한 검사

| 검사 | ຕົວ_ຈິງ_ຂໍ້ມູນ 확인 ເນື້ອໃນ_ຄ່າ_cb0f2404 | ບັນທຶກ_ແຖວ |
|---|---|---|
| ໂຮສ 컴파일러 시험 19개 | 기존 AOT 회귀 시험, `.class` 직접 ຂາເຂົ້າ, OpenJDK ELF ແອັບ_ຕົວເປີດໃຊ້, JAR 의존성, 상속·리플렉션·람다·스레드·리소스, ທາງໂຄຈອນ ຍ້າຍ, ຫຼົ້ມເຫຼວ_ຄ່າ 시 기존 출력 보존 | [compiler-tests.log](build/compiler-tests.log) |
| Pi ສ້າງ_ຮູບ_302bae12 구조 | MBR 경계, FAT 부팅 파티션, Pi 펌웨어, ARM64 ແກນກາງ_ຄ່າ, Pi 4 DTB, initramfs, SquashFS 및 ແຮຊ_ຟາຍ | [image.json](build/verification/image.json) |
| ARM64 JDK/JRE | 아카이브 해시와 ELF 아키텍처 검사, 부팅 후 두 런타임의 ຕົວ_ຈິງ_ຂໍ້ມູນ ປະ_ຕິ_ບັດ_ຄໍາສັ່ງ | [런타임 ບັນທຶກ_ແຖວ](dist/java-runtimes.json), [seed.log](build/verification/seed.log) |
| 첫 부팅 | 읽기 전용 시스템, Java ຟາຍ·ຢູນິໂຄດ_ຄ່າ·ຂໍ້ຍົກເວັ້ນ·ວັດ_ຖຸ_ຄ່າ·스레드·HTTP/TCP·ເດັກ_ນ້ອຍ_ຄ່າ 프로세스, Swing, CJK·아랍어·데바나가리 ຮູບແບບຕົວຫນັງສື_ຄ່າ, Python ຟາຍ·스레드·소켓·가상환경·pip, GCC pthread | [seed.log](build/verification/seed.log) |
| ARM64 ປະ_ຕິ_ບັດ_ຄໍາສັ່ງ ຟາຍ ສ້າງ_167eff27 | 게스트의 javac/GCC로 Java 프로그램을 ELF 실행기로 묶고 JRE를 동봉; 유효한 JAVA_HOME 없이 ປະ_ຕິ_ບັດ_ຄໍາສັ່ງ ຄວາມສໍາເລັດ | [seed.log](build/verification/seed.log) |
| 재부팅 복원 | ຜູ້ໃຊ້ ຂໍ້ມູນ, `/etc` ການຕັ້ງຄ່າ, `/usr/local/bin` ແອັບ_f5044b9b, APK로 설치한 tree, pip 패키지, ຟາຍ 삭제 ລະບົບ_ຂໍ້_ມູນ, 소유권, sudo, Java ປະ_ຕິ_ບັດ_ຄໍາສັ່ງ ຟາຍ 유지 | [restore.log](build/verification/restore.log) |
| ເທັກໂນໂລຢີຂໍ້ມູນຂ່າວສານ_ອອບລາຍ 홈 ຍ້າຍ | 기존 환경을 사용하지 않는 유지보수 부팅에서 `/user` 전체를 새 ext4 이미지에 `cp -a`로 ກ່າຍ_ຄ່າ | [migrate.log](build/verification/migrate.log) |
| ຍ້າຍ 후 부팅 | 새 ຂໍ້ມູນ 이미지로 부팅하여 재부팅 복원 항목을 다시 확인 | [migrated-restore.log](build/verification/migrated-restore.log) |
| 정상 ອອກ_ແອັບ 및 ຂໍ້ມູນ 무결성 | 일반 부팅 3회 모두 OverlayFS/ຂໍ້ມູນ ມືຖື_ຄ່າ 읽기 전용 ສະວິດ_ໂຫມດ ຄວາມສໍາເລັດ; 원본·복사본 ext4의 `e2fsck -fn` ອອກ_ແອັບ ລະຫັດ_ຄ່າ 0 | [원본 검사](build/verification/fsck-original.log), [복사본 검사](build/verification/fsck-migrated.log) |

네 차례 부팅은 모두 QEMU `virt`, ARM64 Cortex-A72 TCG, RAM 2 GiB, vCPU 2개 환경에서 ອອກ_ແອັບ ລະຫັດ_ຄ່າ 0으로 통과했다. [전체 부팅 결과와 ບັນທຶກ_ຄ່າ ແຮຊ_ຟາຍ](build/verification/boot.json)

QEMU 가상 NIC의 DHCP ອີເມວ 취득도 확인했다. HTTP/TCP 시험은 루프백 통신이며 외부 인터넷이나 Pi Wi-Fi의 ຮັບ_ຮອງ 결과로 해석하면 안 된다. Swing은 Xvfb에서 실행했고, [ຫນ້າຈໍ 캡처](build/verification/swing.png)에서 한글·일본어·아랍어·힌디어 문자열이 표시되는 것을 확인했다.

## 구현 범위와 남은 ຮັບ_ຮອງ

### QEMU 그래픽 ປະ_ຕິ_ບັດ_ຄໍາສັ່ງ 보완

ເທີມີນໍ 전용 실행에서 `인사.java`가 Swing 창을 만들 때 발생한 `HeadlessException`을 해결하기 위해 `make run`과 `make run-console`을 추가했다. 그래픽 실행은 bochs 가상 GPU, USB 키보드·태블릿, Xorg, 로컬 VNC를 사용한다. QEMU 전용 initramfs가 필요한 드라이버를 기존 루트 파일시스템에서 로딩한다. 배포 시스템 이미지와 base-id는 변경하지 않아 기존 ຜູ້ໃຊ້ ຂໍ້ມູນ 이미지를 ສືບຕໍ່ 사용할 수 있다.

ຕົວ_ຈິງ_ຂໍ້ມູນ Xorg/VNC 화면에서 한국어 Java ພື້ນທີ່ວຽກ, Swing 시험 ວິນໂດ, 기존 이미지의 `인사.java` 창을 표시했다. VNC를 통한 USB 마우스 클릭과 키보드 입력이 Swing 이벤트로 전달되는 것도 확인했다. ອອກ_ແອັບ 시 시스템 OverlayFS와 ຂໍ້ມູນ 파일시스템의 읽기 전용 전환을 확인했다. 이번 시험은 Xvfb를 사용하지 않는다.

- [그래픽 시험 ມາດຕະການ](build/verification/desktop.json)
- [그래픽 시험 ບັນທຶກ_ຄ່າ](build/verification/desktop.log)
- [키보드·마우스 시험 ຫນ້າຈໍ](build/verification/desktop-input.png)
- [인사 ຕົວຢ່າງ ຫນ້າຈໍ](build/verification/desktop-greeting.png)
- [수정한 ຕົວຢ່າງ 원문의 ຫນ້າຈໍ 없는 ປະ_ຕິ_ບັດ_ຄໍາສັ່ງ ມາດຕະການ](build/verification/headless-example.log)

ແຫຼ່ງທີ່ມາ 예제에는 `GraphicsEnvironment.isHeadless()` 분기를 추가했다. 화면이 없는 환경에서는 ຟາຍ·문자·스레드 기능을 실행하고 안내를 출력한다. ຜູ້ໃຊ້ 홈의 기존 원문을 자동 교체하지는 않는다. 향후 ສ້າງ_ຮູບ_302bae12 빌드에는 udev의 `add` 이벤트를 명시적으로 발생시키는 수정도 반영된다.

### 한글 ຂາເຂົ້າ·ຮູບແບບຕົວຫນັງສື_ຄ່າ 보완

`make test-korean`으로 ຕົວ_ຈິງ_ຂໍ້ມູນ Xorg/VNC 화면의 Swing 입력창과 xterm에서 Ctrl+Space ສະວິດ_ໂຫມດ 및 두벌식 ກະແຈ_ຄ່າ 입력을 시험했다. 양쪽에서 `한글 ຂາເຂົ້າ`을 조합했고 UTF-8 파일의 내용과 일치했다. 시험은 별도 ຜູ້ໃຊ້ ຂໍ້ມູນ 이미지에서 실행했으며 정상 ອອກ_ແອັບ 시 두 파일시스템의 읽기 전용 전환을 확인했다.

ເທີມີນໍ ຮູບແບບຕົວຫນັງສື_ຄ່າ 진단에서 영문 DejaVu Sans Mono와 한글 Noto Sans Mono CJK KR의 ຕົວ_ຈິງ_ຂໍ້ມູນ ຟາຍ 로딩을 확인했다. 한글용으로 요청한 글꼴이 영문 전용 글꼴로 대체되던 Fontconfig 규칙의 우선순위도 수정했다. ຫນ້າຈໍ 캡처에서 한글·영문 ລາຍການ_ຄ່າ, Java 작업마당의 확대된 글꼴과 안티앨리어싱을 확인했다.

수정은 QEMU 전용 initramfs를 통해 ຜູ້ໃຊ້ 시스템 변경분에 적용하며 배포 ຄ່າທີ່ກໍານົດໄວ້ແລ້ວ 이미지와 base-id는 유지한다. 기존 ຟາຍ 백업, 동일 수정의 ສະປຣິນ_ຄ່າ 적용 방지, 손상된 ປັບປຸງ ຟາຍ 및 다른 base-id ປະຕິເສດ_ຄ່າ, ຜູ້ໃຊ້ 입력기 ການຕັ້ງຄ່າ 병합에 대한 ໂຮສ 시험 4개도 통과했다. 원래 ຜູ້ໃຊ້ ຂໍ້ມູນ ສ້າງ_ຮູບ_302bae12 `build/manual-user.img`는 시험에 사용하지 않았다.

- [한글 ຂາເຂົ້າ·ຮູບແບບຕົວຫນັງສື_ຄ່າ 시험 ມາດຕະການ](build/verification/korean.json)
- [ຂາເຂົ້າ·ຕົວ_ຈິງ_ຂໍ້ມູນ ຮູບແບບຕົວຫນັງສື_ຄ່າ 로딩 ບັນທຶກ_ຄ່າ](build/verification/korean.log)
- [Swing·ເທີມີນໍ 한글 ຫນ້າຈໍ](build/verification/korean-desktop.png)
- [Java ພື້ນທີ່ວຽກ ຮູບແບບຕົວຫນັງສື_ຄ່າ ຫນ້າຈໍ](build/verification/korean-workbench.png)
- [ການຕັ້ງຄ່າ 보존 시험](build/verification/desktop-update-tests.log)

### 남은 ຄ_ລິບ

- 새 ສ້າງ_ແຫຼ່ງທີ່ມາ ເປົ້າ_ຫມາຍ `openjdk`는 **네이티브 ແອັບ_ຕົວເປີດໃຊ້ + JVM/JRE** 방식이다. 모든 Java 바이트코드를 JVM 없이 기계어로 변환하는 범용 AOT 컴파일러는 구현하지 않았다. 기존 x86 AOT의 ການຮອງຮັບ_ຄ່າ 범위는 여전히 제한적이다.
- ປະ_ຕິ_ບັດ_ຄໍາສັ່ງ 프로그램에는 main ເຂົ້າໃນ_ຈຸດ, 호환 ປະເພດສິ່ງຂອງ_ຄ່າ 버전과 의존 JAR/JNI가 필요하다. 개별 상용 ແອັບ_f5044b9b, 모든 Java ໂມດູນ_ຄ່າ, 모든 문자권을 시험한 것은 아니다.
- 한국어 Java 라이브러리는 ຟາຍ·문자·ການຕິດຕໍ່·스레드·Swing을 위한 보조 API이며 JDK 전체 API의 한국어 번역판은 아니다.
- Pi 4 전용 펌웨어·ແກນກາງ_ຄ່າ·ມືຖື_ຄ່າ 트리는 이미지에 들어 있지만 ຕົວ_ຈິງ_ຂໍ້ມູນ SD 부팅, HDMI/KMS, USB, Wi-Fi, 물리 키보드의 한글 입력은 실기 확인이 남아 있다. QEMU는 Pi 장치를 에뮬레이션하는 시험이 아니다.
- ຜູ້ໃຊ້ ກຸ່ມຂໍ້ມູນ_ຄ່າ 이동은 동일 시스템 ສ້າງ_ຮູບ_302bae12 ຕົວ_ກໍາ_ນົດ_ຄ່າ, ARM64, `/home/user`, UID 1000을 전제로 한다. ອອກ_ແອັບ 후 소유권·ການອະນຸຍາດ_ຄ່າ·링크·ສ່ວນຂະຫຍາຍ_ຄ່າ ຄຸນສົມບັດ_ຄ່າ·삭제 정보를 보존하여 복사해야 한다. 다른 OS 버전으로의 자동 이관은 제공하지 않는다.

ຕິດຕັ້ງ_ຄ່າ·ກ່າຍ_ຄ່າ 절차는 [README.md](README.md), ສ້າງ_ແຫຼ່ງທີ່ມາ 방식은 [OpenJDK ປະ_ຕິ_ບັດ_ຄໍາສັ່ງ ຟາຍ ຂໍ້ແນະນໍາການໃຊ້_eb81d7d9](../../compiler/OpenJDK-실행파일.md)를 따른다. ສ້າງ_ຮູບ_302bae12 파일만 생성했으며 ຕົວ_ຈິງ_ຂໍ້ມູນ SD 카드나 USB 디스크에 기록하지 않았다.
