# OpenJDK pūtake_rākau 빌드와 자체 Java kākano_uara_0611a8a8 이식

**소스에서 OpenJDK를 만드는 일과, 그 결과를 자체 커널에서 실행하는 일은 별도다.**
`compiler`에 공식 OpenJDK 빌드를 실행하는 `openjdk-build` 대상을 추가했다.
Java 코드에는 부트 JDK의 javac, HotSpot·네이티브 라이브러리에는 C/C++ 도구를 사용한다.
기존 자체 Java AOT 후단이 Java 전체나 C++ 전체를 처리하게 된 것은 아니다.

## hanga_pūtake 경로의 pūwehe_uara

| ūnga | 입력과 mēhua | kawe_tono here |
|---|---|---|
| `linux`, `kernel`, `user` | 제한된 Java → 자체 x86 AOT → ELF32 | 해당 CPU·자체 ABI |
| `arm64.py` | 제한된 Java class → freestanding C → AArch64 | 자체 ARM64 kākano_uara_0611a8a8/kaiwhakamahi ABI |
| `openjdk` | Java 앱 → 기존 OpenJDK를 호출하는 실행기와 `.app` | 일치하는 OS/CPU의 설치된 JVM |
| **`openjdk-build`** | OpenJDK 전체 pūtake_rākau → 공식 configure/make → JDK hanga_IMAGE | **hanga_pūnaha ūnga OS/CPU의 kawe_tono kēhi_uara** |

OpenJDK는 Java Kōnae 묶음만으로 이루어져 있지 않다. HotSpot VM, JNI TŪHONO,
tauaha_uara 라이브러리의 C/C++ 구현, kaupapa_pūwhiri_taupānga, kōwae_uara hanga_IMAGE 및 waihanga 도구를 함께 빌드한다.
따라서 자체 AOT에 Java 명령을 더하는 것만으로 OpenJDK 전체 빌드가 완성되지는 않는다.
공식 절차는 [OpenJDK hanga_pūnaha mauhanga](https://github.com/openjdk/jdk25u/blob/jdk-25.0.4%2B7/doc/building.md)를 따른다.

## pūtake_rākau hanga_pūnaha tono

호스트에 해당 OpenJDK 버전이 요구하는 부트 JDK·C/C++ 컴파일러·Autoconf·Make와
whakapakaritanga 헤더를 준비한다. Swing/AWT의 Linux puna 빌드에는 X11·momotuhi_uara 등의
whakapakaritanga 라이브러리도 필요하다. 이 도구가 시스템 패키지를 자동으로 설치하지는 않는다.

```sh
cd /home/user/jkoros
python3 compiler/컴파일러.py --target openjdk-build \
  --java-home /ara/부트JDK --jobs 2 \
  -o compiler/build/openjdk-linux /ara/OpenJDK소스
```

`--entry`는 지정하지 않는다. `-o`는 pūtake_rākau 트리 밖의 전용 hanga_pūnaha 디렉터리다.
pūtake_rākau·hanga_pūnaha·부트 JDK 경로에 공백을 허용하지 않는다. 다른 프로젝트의 비어 있지 않은
디렉터리를 덮어쓰지 않으며, 같은 소스의 관리된 hanga_pūnaha 디렉터리는 재실행할 수 있다.

주요 산출물:

- `images/jdk/bin/java`, `images/jdk/bin/javac`
- `images/jdk/lib/server/libjvm.so`, `images/jdk/lib/modules`, JNI puna
- `jkoros-openjdk-build.json`: atamira_uara·tono·pūtake_rākau 식별 hash_kōnae·angitu/rahunga_uara·ABI 검사
- `driver-configure.log`, `images.log`: 단계별 LOG_uara

실패하면 Putaatu_kaupapa 상태가 0이 아니며 보고서의 `passed`도 false다. 예전 이미지가 남아
있더라도 새 hanga_pūnaha 성공으로 기록하지 않는다. `native_kernel_port_complete`는 false다.
pūtake_rākau 빌드만으로 자체 kākano_uara_0611a8a8 kawe_tono 시험을 통과한 것으로 처리하지 않는다.

다른 CPU용 Linux JDK를 만들 때는 대상에 맞는 최신 교차 컴파일러와 **ūnga libc/헤더/puna**가 필요하다.
다음은 그러한 도구를 준비한 환경에서 사용하는 형식이다.

```sh
python3 compiler/컴파일러.py --target openjdk-build \
  --java-home /ara/호스트용부트JDK \
  --openjdk-target aarch64-linux-gnu \
  --cc /교차도구/bin/aarch64-linux-gnu-gcc \
  --cxx /교차도구/bin/aarch64-linux-gnu-g++ \
  --sysroot /ara/ARM64-Linux-sysroot --jobs 2 \
  -o compiler/build/openjdk-aarch64 /ara/OpenJDK소스
```

부트 JDK는 hanga_pūnaha 호스트에서 실행된다. 교차 hanga_pūnaha 결과를 호스트에서 실행하지 않는다.
`aarch64-jkoros`를 지정하는 것만으로 새 OS 이식이 생기지 않으므로 현재는 거부한다.
공식 configure 옵션은 `--configure-arg=--옵션`을 반복해 전달한다.

## 현재 작업 공간의 whakamana raraunga

분석 whakaatu_pūtake 소스는 OpenJDK `jdk25u`, 태그 `jdk-25.0.4+7`, 커밋
`0b8bc780f976dab23ec798018fef0b674e885b0c`이다.
[pūtake_rākau 출처와 다운로드 hash_kōnae](build/openjdk-port/source.json)를 보관한다.
hanga_pūnaha 도구는 `build/openjdk-port/host`의 별도 Alpine x86_64 환경에 준비했다.
이 환경은 hanga_pūnaha 호스트용이며 자체 kākano_uara_0611a8a8 이미지에 들어가지 않는다.

이 소스로 `make images`를 완료하고, 생성한 **OpenJDK 25.0.4-internal / Linux x86_64 musl**의
java·javac kawe_tono 시험을 통과했다. 기존 컴파일러 회귀 시험과 새 hanga_pūnaha ara 시험도
총 **25개 whakawhiti_uara**했다. 공식 배포 바이너리나 Java SE 호환 인증을 받은 배포판은 아니다.
[통합 whakamana LOG_RECORD](build/openjdk-port/verification.json)은 hanga_pūnaha 산출물과 kawe_tono 시험의
java·libjvm 해시가 일치하는지도 확인한 결과다.

[hanga_pūnaha LOG_RECORD](build/openjdk-port/linux-x86_64/jkoros-openjdk-build.json)의 `passed`와
[kawe_tono 시험](build/openjdk-port/smoke/report.json)을 각각 확인한다.
kawe_tono 시험은 새로 빌드한 java/javac로 한글 pūtake_rākau, long/double, UTF-8 Kōnae,
Thread·Linux 루프백 TCP·Swing 이벤트 처리를 검사한다.
`window_tested: false`인 결과는 tūturu_raraunga JFrame mata 시험을 뜻하지 않는다.
Linux에서 한 시험이 자체 kākano_uara_0611a8a8 시험으로 바뀌는 것은 아니다.

```sh
python3 compiler/test_openjdk_image.py \
  --jdk /실행가능한/빌드결과/images/jdk --output compiler/build/openjdk-port/smoke
```

현재 별도 환경에서 만든 JDK는 **Linux x86_64 musl용**이다. 일반 glibc 호스트에서
경로만 지정해 실행할 수 없으며, 준비한 musl 환경 또는 일치하는 Linux 환경이 필요하다.
Raspberry Pi용 ARM64 산출물이라고 표시하지 않는다.

준비된 이 작업 공간에서는 Panuku_tuemi 단축 명령으로 같은 musl 환경을 사용한다.
kaiwhakamahi·마운트·PID 네임스페이스를 허용하는 호스트에서 실행하며, `build`는 앞의 고정 pūtake_rākau/전용 환경을 재사용한다. 마운트는 새 네임스페이스 안에서만 생성되고 종료하면 사라진다. 네임스페이스를 사용할 수 없으면 `openjdk_local.py --proot build` 형식의 느린 대체 경로가 있다.

```sh
python3 compiler/openjdk_local.py build
python3 compiler/openjdk_local.py test
python3 compiler/openjdk_local.py java -version
python3 compiler/openjdk_local.py javac -version
```

`/home/user` 아래에서 호출하면 현재 디렉터리를 유지하므로, 한글 소스도 hoa_uara 경로로
컴파일하고 실행할 수 있다. 예를 들어 앞의 시험에서 생성한 소스를 다시 실행하려면:

```sh
python3 compiler/openjdk_local.py javac -encoding UTF-8 \
  compiler/build/openjdk-port/smoke/자체빌드시험.java
python3 compiler/openjdk_local.py java -Djava.awt.headless=true \
  -cp compiler/build/openjdk-port/smoke 자체빌드시험
```

## 기존 ARM64 OpenJDK를 자체 커널에 복사할 수 있는가

현재는 실행할 수 없다. 저장되어 있는 ARM64 OpenJDK 25의 pateko_uara 검사 결과는
[arm64-runtime.json](build/openjdk-port/arm64-runtime.json)에 있다.
검사 도구는 kawe_tono 파일을 **실행하지 않고** ELF와 동적 tohu·모듈을 읽는다.

```sh
python3 compiler/openjdk_probe.py \
  --jdk platforms/rpi4/build/rootfs/usr/lib/jvm/java-25-openjdk \
  -o compiler/build/openjdk-port/arm64-runtime.json --require-native
```

자체 커널에 직접 적재할 수 없으면 검사 결과를 저장한 Hoki_uara **Putaatu_kaupapa CODE_uara 3**을 반환한다.
ELF 호환성 검사는 tūturu_raraunga kākano_uara_0611a8a8 로더의 모든 검증을 대체하지 않는다.

| 확인한 here | ARM64 OpenJDK | 현재 자체 kākano_uara_0611a8a8 |
|---|---|---|
| ELF | PIE/공유 puna, 동적 재배치 | 고정 ADDRESS ET_EXEC, 자체 ABI note |
| kaupapa_pūwhiri_taupānga | `/lib/ld-musl-aarch64.so.1` 필요 | PT_INTERP/PT_DYNAMIC/PT_TLS 거부 |
| 네이티브 VM | pthread, mmap/mprotect, signal, dlopen 등 호출 | 일부 Kōnae·루프백·GUI SVC와 협력식 세션 |
| Pūmahara_raraunga | VM·GC·tauaha_uara·CODE_uara 캐시의 동적 ADDRESS 공간 | kaiwhakamahi 영역 16 MiB, hanga_IMAGE 영역 12 MiB |
| Kōnae | 큰 `lib/modules`, 공유 puna 및 raraunga | RAM Kōnae 하나당 16 KiB, 영속 Store_uara 없음 |
| Java tauaha_uara | OpenJDK 25 class 버전 69 | 자체 JVM은 class 45…52 부분집합 |
| Swing | OpenJDK AWT/Java2D/JNI·momotuhi_uara·matapihi 시스템 | 별도로 구현한 Swing API 부분집합 |

tūturu_raraunga ARM64 이미지의 `libjvm.so`는 19,708,720바이트, `lib/modules`는
146,199,951바이트다. 커널의 현재 제한은
[ELF 로더](../platforms/rpi4-native/mīhini/kaiwhakamahi.c),
[ADDRESS 공간 Whakamāramatanga_uara](../platforms/rpi4-native/mīhini/kaiwhakamahi.h),
[RAM Kōnae 구현](../platforms/rpi4-native/pūtake/Pūmahara_Ngā_Kōnae.java),
[kaiwhakamahi ABI](../platforms/rpi4-native/USER-ABI.md)에서 확인할 수 있다.
큰 내장 프로그램을 커널에 묶는 기존 경로는 RAM Kōnae 업로드 제한을 피하지만,
OpenJDK에 필요한 ADDRESS 공간·스레드·동적 TŪHONO 기능까지 제공하지는 않는다.

같은 AArch64 기계어라는 사실만으로 pūnaha_mahi 호출·Pūmahara_raraunga·동적 TŪHONO 규약까지 맞지는 않는다.
Kōnae rahi 제한이나 ELF hōputu_uara 검사만 풀어도 해결되는 문제가 아니다.

## 자체 커널을 유지하면서 이식하는 atamira_uara

커널을 Java로 작성했다는 사실은 이식의 장애가 아니다. 이미 제공하는 EL0 C/C++ 실행처럼
OpenJDK의 네이티브 VM도 pūnaha_mahi ABI를 갖춘 kaiwhakamahi 프로그램으로 실행할 수 있다.

기술적으로는 새 운영체제용 OpenJDK 포트 또는 충분한 Linux kaiwhakamahi ABI 호환 계층을
구현하는 방식으로 가능하다. 아래는 현재 코드와 tūturu_raraunga 의존성에 근거한 설계 방향이며,
이미 구현되었다는 목록은 아니다.

1. **pūnaha_mahi ABI와 libc 기반**: 큰 Kōnae·ADDRESS 공간, 페이지 예약/확정/해제와 pare_uara huri_uara,
   표준 Kōnae/Karaka 인터페이스, Pōhēhē INDEX·C 런타임·ūnga sysroot를 구현한다.
2. **tūturu_raraunga 네이티브 스레드와 tukutahi**: pthread에 대응하는 스케줄링·TLS·뮤텍스·here 변수,
   원자 mahi_uara·Pūmahara_raraunga whakaraupapa_uara·중단/깨우기, 신호/예외 문맥과 가드 페이지를 제공한다.
   현재 vi/Swing의 kōkuhunga 대기에서 문맥을 보관하는 기능만으로 대체할 수 없다.
3. **로더와 런타임 수명**: ELF 재배치·공유 puna·TLS 또는 이식에 맞는 pateko_uara TŪHONO,
   JVM 네이티브 tohu 해결, 영속 Kōnae 시스템, 일반 프로그램의 2초 제한 재설계를 수행한다.
4. **HotSpot OS 포트**: hanga_pūnaha 시스템과 `src/hotspot/os`, `os_cpu`에 자체 OS/AArch64 경계를
   구현한다. 기존 AArch64 tono 생성기는 재사용할 수 있지만 OS 종속부를 구현해야 한다.
   첫 kawe_tono 목표는 `java -Xint -version`과 작은 HelloWorld다.
5. **tauaha_uara puna·javac**: java.base의 JNI/Kōnae/네트워크/프로세스 연결과 kōwae_uara 적재를
   구현한 Hoki_uara 자체 kākano_uara_0611a8a8 안에서 `javac Hello.java`, `java Hello`를 확인한다.
6. **GUI와 외부 네트워크**: AWT/Java2D의 matapihi·kōkuhunga·momotuhi_uara 백엔드와 tūturu_raraunga NIC/TCP/IP를
   이식한다. 현재 자체 Swing 부분집합이나 루프백 API가 OpenJDK의 구현을 대신하지 않는다.
7. **whakamana**: 단계별 OS ABI 시험, OpenJDK jtreg 시험, GUI/한글/네트워크 부하 시험,
   tūturu_raraunga Pi4 검증을 수행한다. 일부 시험 통과를 Java SE 전체 호환 인증으로 표시하지 않는다.

근거가 되는 OpenJDK CODE_uara:
[POSIX Pūmahara_raraunga·OS 구현](https://github.com/openjdk/jdk25u/blob/jdk-25.0.4%2B7/src/hotspot/os/posix/os_posix.cpp),
[Linux AArch64 OS kotinga](https://github.com/openjdk/jdk25u/blob/jdk-25.0.4%2B7/src/hotspot/os_cpu/linux_aarch64/os_linux_aarch64.cpp),
[Linux 스레드·신호·Pūmahara_raraunga Hātepe_uara_tāurunga](https://github.com/openjdk/jdk25u/blob/jdk-25.0.4%2B7/src/hotspot/os/linux/os_linux.cpp).

자체 Java AOT 자체를 OpenJDK의 Java CODE_uara 전체를 처리하도록 확장하는 경로도 별도 개발이다.
ahanoa_uara 모델·가상/인터페이스 호출·예외·GC·long/float/double·모든 HUĀNGA_uara·tukutahi·동적 호출·
tauaha_uara arawhiti/로딩·JNI 경계가 필요하며, HotSpot C/C++ 빌드와 OS 이식은 그 뒤에도 남는다.
