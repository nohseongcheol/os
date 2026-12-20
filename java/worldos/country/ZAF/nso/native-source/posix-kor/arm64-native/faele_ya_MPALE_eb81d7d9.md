# 자체 ARM64 Java 커널의 C/C++ Faele·루프백 Ikgokaganye

이 디렉터리는 `platforms/rpi4-native` 자체 khenele_boleng 전용이다. 기존 i386 `int 0x80` 라이브러리나 ARM64 Linux libc용 라이브러리가 아니다.

`포함/파일규약.h`는 한국어 함수명과 `extern "C"` ABI를 제공한다. `Ikgokaganye.c`는 khenele_boleng 안에서 AOT Java Faele 메서드에 직접 연결하고, `mošomiši_kgokaganyo.c`는 독립 EL0 프로그램에서 SVC로 커널을 호출한다. kgonthe_data Faele 처리는 `memori_Difaele.java`, 루프백 전문 처리는 `되돌림망.java`, 연결형 흐름은 `Stream_Netweke.java`에 있다.

```sh
make -C /home/user/jkoros/platforms/rpi4-native build
make -C /home/user/jkoros/platforms/rpi4-native test
```

산출물은 khenele_boleng 내부용 `platforms/rpi4-native/build/libposix-kor-arm64.a`와 사용자용 `libposix-kor-user.a`다. 사용자용 라이브러리로 독립 ELF64 C/C++ 프로그램의 생성자·RAII·실수 tiro_boleng·Faele·UDP 루프백 호출을 검증했다. 일반 Linux 바이너리, 전체 POSIX/libc/libstdc++ 지원을 뜻하지 않는다. 서로 다른 두 라이브러리를 혼합하지 않는다.

Thekgo_boleng: `bula_faele`, `파일자료읽기`, `ngwala_faele_data`, `tswalela_faele`, `nyaka_faele`, `tloša_faele_go_tsenya_tshedimošo_leina`, `sehlopha_faele_botelele`, 보조 TIRO_boleng `faele_bogolo`. Phošo 시 -1과 작업별 `오류번호`를 반환한다. `파일저장확정`은 RAM 파일이므로 ENOSYS를 반환한다. Faele 16개, 각 16384바이트, Leina 63바이트, 서술자 16개이며 RAM 디렉터리·sedirišwa_sa_legoro_le_tee_boleng/절대 경로를 제공한다. tumelelo_boleng/영속 저장은 없다.

사용자용 `포함/통신규약.h`는 kgonthe_data 한국어 함수와 독립 구조체를 선언한다.
`통신종단점만들기`, `tlama_atrese`, `자료전문보내기/받기`, `KGOKAGANYA_Netweke/기다리기/받기`는
`mošomiši_kgokaganyo.c`에서 SVC를 호출하며 makhro_boleng 별칭이 아니다. `struct 인터넷통신주소`의
`atrese_Lapa`, `접속번호`, `atrese_ya_Inthanete.atrese_boleng`을 사용한다. 상수는 enum의
`Inthanete_Lapa`, `전문통신`, `전문전송규약`, `Stream_Netweke`, `흐름전송규약`이다.
한국어·표준 구조체는 16바이트 ABI 배치를 공유하지만 서로 다른 C 자료형이다.
기존 pk_* 함수와 표준 구조체는 호환용으로 유지한다. 외부 통신은 자체 커널의
lwIP TCP/UDP와 QEMU UART SLIP 연결을 사용한다. kgonthe_data Pi 4 GENET 드라이버는 미지원이다.
소켓도 kgonthe_data TIRO_boleng `tswalela_faele`로 닫는다.

[사용법·구조·한계](../../platforms/rpi4-native/README.md), [mošomiši ABI](../../platforms/rpi4-native/USER-ABI.md), [EL0 C++ Faele Mohlala](../../platforms/rpi4-native/mošomiši/파일예제.cpp), [UDP 루프백 Mohlala](../../platforms/rpi4-native/mošomiši/통신예제.cpp), [기존 khenele_boleng 내부 호출 시험](../../platforms/rpi4-native/시험/파일호출.cpp)을 참고한다.

C11/C++11의 한글 sešupi_boleng·헤더 사용, SDK aga_lenaneo, ELF 업로드·phethagatša_taelo, Phošo/부분 I_O 처리는 [한글 개발 매뉴얼](../../platforms/rpi4-native/DEVELOPMENT-KO.md)에 정리했다. [C 연결형 Poledišano Mohlala](../../platforms/rpi4-native/Mohlala/한글코딩/Stream_boleng.c)도 제공한다.
