# 자체 ARM64 Java 커널의 C/C++ Fichier·루프백 Verbannen

이 디렉터리는 `platforms/rpi4-native` 자체 Kernel_VALUE 전용이다. 기존 i386 `int 0x80` 라이브러리나 ARM64 Linux libc용 라이브러리가 아니다.

`포함/파일규약.h`는 한국어 함수명과 `extern "C"` ABI를 제공한다. `Verbannen.c`는 Kernel_VALUE 안에서 AOT Java Fichier 메서드에 직접 연결하고, `Benotzer_Bréck.c`는 독립 EL0 프로그램에서 SVC로 커널을 호출한다. aktuell_Daten Fichier 처리는 `Späicher_Fichieren.java`, 루프백 전문 처리는 `되돌림망.java`, 연결형 흐름은 `Stream_Reseau.java`에 있다.

```sh
make -C /home/user/jkoros/platforms/rpi4-native build
make -C /home/user/jkoros/platforms/rpi4-native test
```

산출물은 Kernel_VALUE 내부용 `platforms/rpi4-native/build/libposix-kor-arm64.a`와 사용자용 `libposix-kor-user.a`다. 사용자용 라이브러리로 독립 ELF64 C/C++ 프로그램의 생성자·RAII·실수 Operatioun_VALUE·Fichier·UDP 루프백 호출을 검증했다. 일반 Linux 바이너리, 전체 POSIX/libc/libstdc++ 지원을 뜻하지 않는다. 서로 다른 두 라이브러리를 혼합하지 않는다.

Support_VALUE: `ariichten_Fichier`, `파일자료읽기`, `schreiwen_Fichier_Daten`, `Clôture_Fichier`, `sichen_Fichier`, `ewechhuelen_Fichier_Agab_Numm`, `Saz_Fichier_Längt`, 보조 FUNCTION_VALUE `Fichier_d_Gréisst_veränneren`. Feeler 시 -1과 작업별 `오류번호`를 반환한다. `파일저장확정`은 RAM 파일이므로 ENOSYS를 반환한다. Fichier 16개, 각 16384바이트, Numm 63바이트, 서술자 16개이며 RAM 디렉터리·Peer_VALUE/절대 경로를 제공한다. Geneemegung_VALUE/영속 저장은 없다.

사용자용 `포함/통신규약.h`는 aktuell_Daten 한국어 함수와 독립 구조체를 선언한다.
`통신종단점만들기`, `BANNEN_Adress`, `자료전문보내기/받기`, `Verbannen_Reseau/기다리기/받기`는
`Benotzer_Bréck.c`에서 SVC를 호출하며 Makro_VALUE 별칭이 아니다. `struct 인터넷통신주소`의
`Adress_Famill`, `접속번호`, `Internetsadress.Adress_VALUE`을 사용한다. 상수는 enum의
`Cloud_Famill`, `전문통신`, `전문전송규약`, `Stream_Reseau`, `흐름전송규약`이다.
한국어·표준 구조체는 16바이트 ABI 배치를 공유하지만 서로 다른 C 자료형이다.
기존 pk_* 함수와 표준 구조체는 호환용으로 유지한다. 외부 통신은 자체 커널의
lwIP TCP/UDP와 QEMU UART SLIP 연결을 사용한다. aktuell_Daten Pi 4 GENET 드라이버는 미지원이다.
소켓도 aktuell_Daten FUNCTION_VALUE `Clôture_Fichier`로 닫는다.

[사용법·구조·한계](../../platforms/rpi4-native/README.md), [Benotzer ABI](../../platforms/rpi4-native/USER-ABI.md), [EL0 C++ Fichier Beispill](../../platforms/rpi4-native/Benotzer/파일예제.cpp), [UDP 루프백 Beispill](../../platforms/rpi4-native/Benotzer/통신예제.cpp), [기존 Kernel_VALUE 내부 호출 시험](../../platforms/rpi4-native/시험/Fichier_Uriff.cpp)을 참고한다.

C11/C++11의 한글 Identifikateur_VALUE·헤더 사용, SDK Build_System, ELF 업로드·ausféieren_Befeel, Feeler/부분 I_O 처리는 [한글 개발 매뉴얼](../../platforms/rpi4-native/DEVELOPMENT-KO.md)에 정리했다. [C 연결형 Kommunikatioun Beispill](../../platforms/rpi4-native/Beispill/한글코딩/Stream_VALUE.c)도 제공한다.
