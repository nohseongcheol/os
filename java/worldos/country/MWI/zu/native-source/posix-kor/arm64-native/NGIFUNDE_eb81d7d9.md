# 자체 ARM64 Java 커널의 C/C++ Ihele·루프백 Xhumanisa

이 디렉터리는 `platforms/rpi4-native` 자체 ikhenela_inani 전용이다. 기존 i386 `int 0x80` 라이브러리나 ARM64 Linux libc용 라이브러리가 아니다.

`포함/파일규약.h`는 Isi_Zulu 함수명과 `extern "C"` ABI를 제공한다. `Xhumanisa.c`는 ikhenela_inani 안에서 AOT Java Ihele 메서드에 직접 연결하고, `umsebenzisi_ibhuloho.c`는 독립 EL0 프로그램에서 SVC로 커널을 호출한다. ulwazi_ngokwenzekile_imininingwane Ihele 처리는 `inkumbulo_Amafayela.java`, 루프백 전문 처리는 `되돌림망.java`, 연결형 흐름은 `Stream_iNethiwekhi.java`에 있다.

```sh
make -C /home/user/jkoros/platforms/rpi4-native build
make -C /home/user/jkoros/platforms/rpi4-native test
```

산출물은 ikhenela_inani 내부용 `platforms/rpi4-native/build/libposix-kor-arm64.a`와 사용자용 `libposix-kor-user.a`다. 사용자용 라이브러리로 독립 ELF64 C/C++ 프로그램의 생성자·RAII·실수 umsebenzi_inani_c96707fb·Ihele·UDP 루프백 호출을 검증했다. 일반 Linux 바이너리, 전체 POSIX/libc/libstdc++ 지원을 뜻하지 않는다. 서로 다른 두 라이브러리를 혼합하지 않는다.

uxhaso_inani: `vula_ifayela`, `파일자료읽기`, `bhala_ifayela_imininingwane`, `vala_ifayela`, `cinga_ifayela`, `khipha_ifayela_okufakwayo_igama`, `isethi_ifayela_ubude`, 보조 umsebenzi_inani `ifayela_linganisa`. Iphutha 시 -1과 작업별 `오류번호`를 반환한다. `파일저장확정`은 RAM 파일이므로 ENOSYS를 반환한다. Ihele 16개, 각 16384바이트, Igama 63바이트, 서술자 16개이며 RAM 디렉터리·untanga_inani/절대 경로를 제공한다. imvume_inani/영속 저장은 없다.

사용자용 `포함/통신규약.h`는 ulwazi_ngokwenzekile_imininingwane Isi_Zulu 함수와 독립 구조체를 선언한다.
`통신종단점만들기`, `i_BIND_ikheli`, `자료전문보내기/받기`, `xhuma_iNethiwekhi/기다리기/받기`는
`umsebenzisi_ibhuloho.c`에서 SVC를 호출하며 imakhro_inani 별칭이 아니다. `struct 인터넷통신주소`의
`ikheli_Umndeni`, `접속번호`, `ikheli_le_inthanethi.ikheli_inani`을 사용한다. 상수는 enum의
`I_cloud_Umndeni`, `전문통신`, `전문전송규약`, `Stream_iNethiwekhi`, `흐름전송규약`이다.
Isi_Zulu·표준 구조체는 16바이트 ABI 배치를 공유하지만 서로 다른 C 자료형이다.
기존 pk_* 함수와 표준 구조체는 호환용으로 유지한다. 외부 통신은 자체 커널의
lwIP TCP/UDP와 QEMU UART SLIP 연결을 사용한다. ulwazi_ngokwenzekile_imininingwane Pi 4 GENET 드라이버는 미지원이다.
소켓도 ulwazi_ngokwenzekile_imininingwane umsebenzi_inani `vala_ifayela`로 닫는다.

[사용법·구조·한계](../../platforms/rpi4-native/README.md), [umsebenzisi ABI](../../platforms/rpi4-native/USER-ABI.md), [EL0 C++ Ihele umzekelo](../../platforms/rpi4-native/umsebenzisi/파일예제.cpp), [UDP 루프백 umzekelo](../../platforms/rpi4-native/umsebenzisi/통신예제.cpp), [기존 ikhenela_inani 내부 호출 시험](../../platforms/rpi4-native/시험/파일호출.cpp)을 참고한다.

C11/C++11의 한글 isivezi_inani·헤더 사용, SDK akha_isistimu, ELF 업로드·yenza_umyalo, Iphutha/부분 i_I_O 처리는 [한글 개발 매뉴얼](../../platforms/rpi4-native/DEVELOPMENT-KO.md)에 정리했다. [C 연결형 Ukuxoxisana umzekelo](../../platforms/rpi4-native/umzekelo/한글코딩/Stream_inani.c)도 제공한다.
