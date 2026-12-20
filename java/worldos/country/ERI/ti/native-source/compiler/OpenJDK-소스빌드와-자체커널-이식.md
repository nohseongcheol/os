# OpenJDK ምንጪ_ገረብ 빌드와 자체 Java ፍረ_ዋጋ 이식

**소스에서 OpenJDK를 만드는 일과, 그 결과를 자체 커널에서 실행하는 일은 별도다.**
`compiler`에 공식 OpenJDK 빌드를 실행하는 `openjdk-build` 대상을 추가했다.
Java 코드에는 부트 JDK의 javac, HotSpot·네이티브 라이브러리에는 C/C++ 도구를 사용한다.
기존 자체 Java AOT 후단이 Java 전체나 C++ 전체를 처리하게 된 것은 아니다.

## ህነጽ_ምንጪ 경로의 ደራቲ_ዋጋ

| ዕላማ | 입력과 결과 | ተግብር_ትእዛዝ ኩነታት |
|---|---|---|
| `linux`, `kernel`, `user` | 제한된 Java → 자체 x86 AOT → ELF32 | 해당 CPU·자체 ABI |
| `arm64.py` | 제한된 Java class → freestanding C → AArch64 | 자체 ARM64 ፍረ_ዋጋ/ተጠቃሚ ABI |
| `openjdk` | Java 앱 → 기존 OpenJDK를 호출하는 실행기와 `.app` | 일치하는 OS/CPU의 설치된 JVM |
| **`openjdk-build`** | OpenJDK 전체 ምንጪ_ገረብ → 공식 configure/make → JDK ህነጽ_ምስሊ | **ህነጽ_ስርዓት ዕላማ OS/CPU의 ተግብር_ትእዛዝ ዕዮ_ዋጋ_102996da** |

OpenJDK는 Java ፋይል 묶음만으로 이루어져 있지 않다. HotSpot VM, JNI ኣላግብ,
ክፍሊ_ዋጋ 라이브러리의 C/C++ 구현, መተግበሪ_ተመዛዚ_መተግበሪ, 모듈 ህነጽ_ምስሊ 및 생성 도구를 함께 빌드한다.
따라서 자체 AOT에 Java 명령을 더하는 것만으로 OpenJDK 전체 빌드가 완성되지는 않는다.
공식 절차는 [OpenJDK ህነጽ_ስርዓት 문서](https://github.com/openjdk/jdk25u/blob/jdk-25.0.4%2B7/doc/building.md)를 따른다.

## ምንጪ_ገረብ ህነጽ_ስርዓት ትእዛዝ

호스트에 해당 OpenJDK 버전이 요구하는 부트 JDK·C/C++ 컴파일러·Autoconf·Make와
개발 헤더를 준비한다. Swing/AWT의 Linux ቤት_ንባብ 빌드에는 X11·ቅርጺ_ፊደል_ዋጋ 등의
개발 라이브러리도 필요하다. 이 도구가 시스템 패키지를 자동으로 설치하지는 않는다.

```sh
cd /home/user/jkoros
python3 compiler/컴파일러.py --target openjdk-build \
  --java-home /መገዲ/부트JDK --jobs 2 \
  -o compiler/build/openjdk-linux /መገዲ/OpenJDK소스
```

`--entry`는 지정하지 않는다. `-o`는 ምንጪ_ገረብ 트리 밖의 전용 ህነጽ_ስርዓት 디렉터리다.
ምንጪ_ገረብ·ህነጽ_ስርዓት·부트 JDK 경로에 공백을 허용하지 않는다. 다른 프로젝트의 비어 있지 않은
디렉터리를 덮어쓰지 않으며, 같은 소스의 관리된 ህነጽ_ስርዓት 디렉터리는 재실행할 ቁጽሪ 있다.

주요 산출물:

- `images/jdk/bin/java`, `images/jdk/bin/javac`
- `images/jdk/lib/server/libjvm.so`, `images/jdk/lib/modules`, JNI ቤት_ንባብ
- `jkoros-openjdk-build.json`: መድረኽ_ዋጋ·ትእዛዝ·ምንጪ_ገረብ 식별 해시·ዕዉት/ፍሽለት_ዋጋ·ABI 검사
- `driver-configure.log`, `images.log`: 단계별 ምዝጉብ_ዋጋ

실패하면 ውጻእ_መተግበሪ 상태가 0이 아니며 보고서의 `passed`도 false다. 예전 이미지가 남아
있더라도 새 ህነጽ_ስርዓት 성공으로 기록하지 않는다. `native_kernel_port_complete`는 false다.
ምንጪ_ገረብ 빌드만으로 자체 ፍረ_ዋጋ ተግብር_ትእዛዝ 시험을 통과한 것으로 처리하지 않는다.

다른 CPU용 Linux JDK를 만들 때는 대상에 맞는 최신 교차 컴파일러와 **ዕላማ libc/헤더/ቤት_ንባብ**가 필요하다.
다음은 그러한 도구를 준비한 환경에서 사용하는 형식이다.

```sh
python3 compiler/컴파일러.py --target openjdk-build \
  --java-home /መገዲ/호스트용부트JDK \
  --openjdk-target aarch64-linux-gnu \
  --cc /교차도구/bin/aarch64-linux-gnu-gcc \
  --cxx /교차도구/bin/aarch64-linux-gnu-g++ \
  --sysroot /መገዲ/ARM64-Linux-sysroot --jobs 2 \
  -o compiler/build/openjdk-aarch64 /መገዲ/OpenJDK소스
```

부트 JDK는 ህነጽ_ስርዓት 호스트에서 실행된다. 교차 ህነጽ_ስርዓት 결과를 호스트에서 실행하지 않는다.
`aarch64-jkoros`를 지정하는 것만으로 새 OS 이식이 생기지 않으므로 현재는 거부한다.
공식 configure 옵션은 `--configure-arg=--옵션`을 반복해 전달한다.

## 현재 작업 공간의 አረጋግፅ ሓበሬታ

분석 기준 소스는 OpenJDK `jdk25u`, 태그 `jdk-25.0.4+7`, 커밋
`0b8bc780f976dab23ec798018fef0b674e885b0c`이다.
[ምንጪ_ገረብ 출처와 다운로드 해시](build/openjdk-port/source.json)를 보관한다.
ህነጽ_ስርዓት 도구는 `build/openjdk-port/host`의 별도 Alpine x86_64 환경에 준비했다.
이 환경은 ህነጽ_ስርዓት 호스트용이며 자체 ፍረ_ዋጋ 이미지에 들어가지 않는다.

이 소스로 `make images`를 완료하고, 생성한 **OpenJDK 25.0.4-internal / Linux x86_64 musl**의
java·javac ተግብር_ትእዛዝ 시험을 통과했다. 기존 컴파일러 회귀 시험과 새 ህነጽ_ስርዓት መገዲ 시험도
총 **25개 통과**했다. 공식 배포 바이너리나 Java SE 호환 인증을 받은 배포판은 아니다.
[통합 አረጋግፅ ምዝጉብ_ሪጋ](build/openjdk-port/verification.json)은 ህነጽ_ስርዓት 산출물과 ተግብር_ትእዛዝ 시험의
java·libjvm 해시가 일치하는지도 확인한 결과다.

[ህነጽ_ስርዓት ምዝጉብ_ሪጋ](build/openjdk-port/linux-x86_64/jkoros-openjdk-build.json)의 `passed`와
[ተግብር_ትእዛዝ 시험](build/openjdk-port/smoke/report.json)을 각각 확인한다.
ተግብር_ትእዛዝ 시험은 새로 빌드한 java/javac로 한글 ምንጪ_ገረብ, long/double, UTF-8 ፋይል,
Thread·Linux 루프백 TCP·Swing 이벤트 처리를 검사한다.
`window_tested: false`인 결과는 ትኽክለኛ_ሓበሬታ JFrame 화면 시험을 뜻하지 않는다.
Linux에서 한 시험이 자체 ፍረ_ዋጋ 시험으로 바뀌는 것은 아니다.

```sh
python3 compiler/test_openjdk_image.py \
  --jdk /실행가능한/빌드결과/images/jdk --output compiler/build/openjdk-port/smoke
```

현재 별도 환경에서 만든 JDK는 **Linux x86_64 musl용**이다. 일반 glibc 호스트에서
경로만 지정해 실행할 ቁጽሪ 없으며, 준비한 musl 환경 또는 일치하는 Linux 환경이 필요하다.
Raspberry Pi용 ARM64 산출물이라고 표시하지 않는다.

준비된 이 작업 공간에서는 다음 단축 명령으로 같은 musl 환경을 사용한다.
ተጠቃሚ·마운트·PID 네임스페이스를 허용하는 호스트에서 실행하며, `build`는 앞의 고정 ምንጪ_ገረብ/전용 환경을 재사용한다. 마운트는 새 네임스페이스 안에서만 생성되고 종료하면 사라진다. 네임스페이스를 사용할 ቁጽሪ 없으면 `openjdk_local.py --proot build` 형식의 느린 대체 경로가 있다.

```sh
python3 compiler/openjdk_local.py build
python3 compiler/openjdk_local.py test
python3 compiler/openjdk_local.py java -version
python3 compiler/openjdk_local.py javac -version
```

`/home/user` 아래에서 호출하면 현재 디렉터리를 유지하므로, 한글 소스도 መዘና_ዋጋ 경로로
컴파일하고 실행할 ቁጽሪ 있다. 예를 들어 앞의 시험에서 생성한 소스를 다시 실행하려면:

```sh
python3 compiler/openjdk_local.py javac -encoding UTF-8 \
  compiler/build/openjdk-port/smoke/자체빌드시험.java
python3 compiler/openjdk_local.py java -Djava.awt.headless=true \
  -cp compiler/build/openjdk-port/smoke 자체빌드시험
```

## 기존 ARM64 OpenJDK를 자체 커널에 복사할 ቁጽሪ 있는가

현재는 실행할 ቁጽሪ 없다. 저장되어 있는 ARM64 OpenJDK 25의 ቀዋሚ_ዋጋ 검사 결과는
[arm64-runtime.json](build/openjdk-port/arm64-runtime.json)에 있다.
검사 도구는 ተግብር_ትእዛዝ 파일을 **실행하지 않고** ELF와 동적 ምልክት·모듈을 읽는다.

```sh
python3 compiler/openjdk_probe.py \
  --jdk platforms/rpi4/build/rootfs/usr/lib/jvm/java-25-openjdk \
  -o compiler/build/openjdk-port/arm64-runtime.json --require-native
```

자체 커널에 직접 적재할 ቁጽሪ 없으면 검사 결과를 저장한 ድሕሪት_ዋጋ **ውጻእ_መተግበሪ 코드 3**을 반환한다.
ELF 호환성 검사는 ትኽክለኛ_ሓበሬታ ፍረ_ዋጋ 로더의 모든 검증을 대체하지 않는다.

| 확인한 ኩነታት | ARM64 OpenJDK | 현재 자체 ፍረ_ዋጋ |
|---|---|---|
| ELF | PIE/공유 ቤት_ንባብ, 동적 재배치 | 고정 ኣድራሻ ET_EXEC, 자체 ABI note |
| መተግበሪ_ተመዛዚ_መተግበሪ | `/lib/ld-musl-aarch64.so.1` 필요 | PT_INTERP/PT_DYNAMIC/PT_TLS 거부 |
| 네이티브 VM | pthread, mmap/mprotect, signal, dlopen 등 호출 | 일부 ፋይል·루프백·GUI SVC와 협력식 세션 |
| ማህደር_ዝኽረት_ሓበሬታ | VM·GC·ክፍሊ_ዋጋ·코드 캐시의 동적 ኣድራሻ 공간 | ተጠቃሚ 영역 16 MiB, ህነጽ_ምስሊ 영역 12 MiB |
| ፋይል | 큰 `lib/modules`, 공유 ቤት_ንባብ 및 ሓበሬታ | RAM ፋይል 하나당 16 KiB, 영속 ከዝን_ዋጋ 없음 |
| Java ክፍሊ_ዋጋ | OpenJDK 25 class 버전 69 | 자체 JVM은 class 45…52 부분집합 |
| Swing | OpenJDK AWT/Java2D/JNI·ቅርጺ_ፊደል_ዋጋ·መስኮት 시스템 | 별도로 구현한 Swing API 부분집합 |

ትኽክለኛ_ሓበሬታ ARM64 이미지의 `libjvm.so`는 19,708,720바이트, `lib/modules`는
146,199,951바이트다. 커널의 현재 제한은
[ELF 로더](../platforms/rpi4-native/ማሽን/ተጠቃሚ.c),
[ኣድራሻ 공간 መግለጺ_ዋጋ](../platforms/rpi4-native/ማሽን/ተጠቃሚ.h),
[RAM ፋይል 구현](../platforms/rpi4-native/ምንጪ/ማህደር_ዝኽረት_ፋይላት.java),
[ተጠቃሚ ABI](../platforms/rpi4-native/USER-ABI.md)에서 확인할 ቁጽሪ 있다.
큰 내장 프로그램을 커널에 묶는 기존 경로는 RAM ፋይል 업로드 제한을 피하지만,
OpenJDK에 필요한 ኣድራሻ 공간·스레드·동적 ኣላግብ 기능까지 제공하지는 않는다.

같은 AArch64 기계어라는 사실만으로 ስርዓት_ስርሒት 호출·ማህደር_ዝኽረት_ሓበሬታ·동적 ኣላግብ 규약까지 맞지는 않는다.
ፋይል መጠን 제한이나 ELF ቅረጽ_ዋጋ 검사만 풀어도 해결되는 문제가 아니다.

## 자체 커널을 유지하면서 이식하는 መድረኽ_ዋጋ

커널을 Java로 작성했다는 사실은 이식의 장애가 아니다. 이미 제공하는 EL0 C/C++ 실행처럼
OpenJDK의 네이티브 VM도 ስርዓት_ስርሒት ABI를 갖춘 ተጠቃሚ 프로그램으로 실행할 ቁጽሪ 있다.

기술적으로는 새 운영체제용 OpenJDK ሃርድዌር_ወደብ 또는 충분한 Linux ተጠቃሚ ABI 호환 계층을
구현하는 방식으로 가능하다. 아래는 현재 코드와 ትኽክለኛ_ሓበሬታ 의존성에 근거한 설계 방향이며,
이미 구현되었다는 목록은 아니다.

1. **ስርዓት_ስርሒት ABI와 libc 기반**: 큰 ፋይል·ኣድራሻ 공간, 페이지 예약/확정/해제와 ሓልው_ዋጋ ለውጥ_ዋጋ,
   표준 ፋይል/ሰዓት 인터페이스, ጌጋ መሐበሪ·C 런타임·ዕላማ sysroot를 구현한다.
2. **ትኽክለኛ_ሓበሬታ 네이티브 스레드와 ኣሳንይ**: pthread에 대응하는 스케줄링·TLS·뮤텍스·ኩነታት 변수,
   원자 ስርሒት_ዋጋ·ማህደር_ዝኽረት_ሓበሬታ ተርታ_ዋጋ·중단/깨우기, 신호/예외 문맥과 가드 페이지를 제공한다.
   현재 vi/Swing의 입력 대기에서 문맥을 보관하는 기능만으로 대체할 ቁጽሪ 없다.
3. **로더와 런타임 수명**: ELF 재배치·공유 ቤት_ንባብ·TLS 또는 이식에 맞는 ቀዋሚ_ዋጋ ኣላግብ,
   JVM 네이티브 ምልክት 해결, 영속 ፋይል 시스템, 일반 프로그램의 2초 제한 재설계를 수행한다.
4. **HotSpot OS ሃርድዌር_ወደብ**: ህነጽ_ስርዓት 시스템과 `src/hotspot/os`, `os_cpu`에 자체 OS/AArch64 경계를
   구현한다. 기존 AArch64 ትእዛዝ 생성기는 재사용할 ቁጽሪ 있지만 OS 종속부를 구현해야 한다.
   첫 ተግብር_ትእዛዝ 목표는 `java -Xint -version`과 작은 HelloWorld다.
5. **ክፍሊ_ዋጋ ቤት_ንባብ·javac**: java.base의 JNI/ፋይል/네트워크/프로세스 연결과 모듈 적재를
   구현한 ድሕሪት_ዋጋ 자체 ፍረ_ዋጋ 안에서 `javac Hello.java`, `java Hello`를 확인한다.
6. **GUI와 외부 네트워크**: AWT/Java2D의 መስኮት·입력·ቅርጺ_ፊደል_ዋጋ 백엔드와 ትኽክለኛ_ሓበሬታ NIC/TCP/IP를
   이식한다. 현재 자체 Swing 부분집합이나 루프백 API가 OpenJDK의 구현을 대신하지 않는다.
7. **አረጋግፅ**: 단계별 OS ABI 시험, OpenJDK jtreg 시험, GUI/한글/네트워크 부하 시험,
   ትኽክለኛ_ሓበሬታ Pi4 검증을 수행한다. 일부 시험 통과를 Java SE 전체 호환 인증으로 표시하지 않는다.

근거가 되는 OpenJDK 코드:
[POSIX ማህደር_ዝኽረት_ሓበሬታ·OS 구현](https://github.com/openjdk/jdk25u/blob/jdk-25.0.4%2B7/src/hotspot/os/posix/os_posix.cpp),
[Linux AArch64 OS 경계](https://github.com/openjdk/jdk25u/blob/jdk-25.0.4%2B7/src/hotspot/os_cpu/linux_aarch64/os_linux_aarch64.cpp),
[Linux 스레드·신호·ማህደር_ዝኽረት_ሓበሬታ መስርሕ_ዋጋ_ምእታው](https://github.com/openjdk/jdk25u/blob/jdk-25.0.4%2B7/src/hotspot/os/linux/os_linux.cpp).

자체 Java AOT 자체를 OpenJDK의 Java 코드 전체를 처리하도록 확장하는 경로도 별도 개발이다.
ነገር_ዋጋ 모델·가상/인터페이스 호출·예외·GC·long/float/double·모든 ተርታ_ዋጋ_ed437109·ኣሳንይ·동적 호출·
ክፍሊ_ዋጋ ኣተስእ/로딩·JNI 경계가 필요하며, HotSpot C/C++ 빌드와 OS 이식은 그 뒤에도 남는다.
