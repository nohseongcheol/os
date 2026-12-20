# 자체 ARM64 Java 커널의 C/C++ iFayili·루프백 Nxulumanisa

이 디렉터리는 `platforms/rpi4-native` 자체 ikheneli_ixabiso 전용이다. 기존 i386 `int 0x80` 라이브러리나 ARM64 Linux libc용 라이브러리가 아니다.

`포함/파일규약.h`는 isiXhosa 함수명과 `extern "C"` ABI를 제공한다. `Nxulumanisa.c`는 ikheneli_ixabiso 안에서 AOT Java iFayili 메서드에 직접 연결하고, `umsebenzisi_ibhulorho.c`는 독립 EL0 프로그램에서 SVC로 커널을 호출한다. eyona_yenzekileyo_iingcombolo iFayili 처리는 `imemori_Iifayile.java`, 루프백 전문 처리는 `되돌림망.java`, 연결형 흐름은 `Stream_Inethiwekhi.java`에 있다.

```sh
make -C /home/user/jkoros/platforms/rpi4-native build
make -C /home/user/jkoros/platforms/rpi4-native test
```

산출물은 ikheneli_ixabiso 내부용 `platforms/rpi4-native/build/libposix-kor-arm64.a`와 사용자용 `libposix-kor-user.a`다. 사용자용 라이브러리로 독립 ELF64 C/C++ 프로그램의 생성자·RAII·실수 isibalo_ixabiso·iFayili·UDP 루프백 호출을 검증했다. 일반 Linux 바이너리, 전체 POSIX/libc/libstdc++ 지원을 뜻하지 않는다. 서로 다른 두 라이브러리를 혼합하지 않는다.

inkxaso_ixabiso: `vula_ifayile`, `파일자료읽기`, `bhala_ifayile_iingcombolo`, `vala_ifayile`, `khangela_ifayile`, `shenxisa_ifayile_ufako_nkcukacha_igama`, `isethi_ifayile_ubude`, 보조 INKQUBO_ixabiso `ifayile_isayizi`. Impazamo 시 -1과 작업별 `오류번호`를 반환한다. `파일저장확정`은 RAM 파일이므로 ENOSYS를 반환한다. iFayili 16개, 각 16384바이트, Igama 63바이트, 서술자 16개이며 RAM 디렉터리·untanga_ixabiso/절대 경로를 제공한다. imvume_ixabiso/영속 저장은 없다.

사용자용 `포함/통신규약.h`는 eyona_yenzekileyo_iingcombolo isiXhosa 함수와 독립 구조체를 선언한다.
`통신종단점만들기`, `BOPHELELA_idilesi`, `자료전문보내기/받기`, `I_Connect_Inethiwekhi/기다리기/받기`는
`umsebenzisi_ibhulorho.c`에서 SVC를 호출하며 imakhro_ixabiso 별칭이 아니다. `struct 인터넷통신주소`의
`idilesi_Usapho`, `접속번호`, `idilesi_yeintanethi.idilesi_ixabiso`을 사용한다. 상수는 enum의
`ilifu_Usapho`, `전문통신`, `전문전송규약`, `Stream_Inethiwekhi`, `흐름전송규약`이다.
isiXhosa·표준 구조체는 16바이트 ABI 배치를 공유하지만 서로 다른 C 자료형이다.
기존 pk_* 함수와 표준 구조체는 호환용으로 유지한다. 외부 통신은 자체 커널의
lwIP TCP/UDP와 QEMU UART SLIP 연결을 사용한다. eyona_yenzekileyo_iingcombolo Pi 4 GENET 드라이버는 미지원이다.
소켓도 eyona_yenzekileyo_iingcombolo INKQUBO_ixabiso `vala_ifayile`로 닫는다.

[사용법·구조·한계](../../platforms/rpi4-native/README.md), [umsebenzisi ABI](../../platforms/rpi4-native/USER-ABI.md), [EL0 C++ iFayili umzekelo](../../platforms/rpi4-native/umsebenzisi/파일예제.cpp), [UDP 루프백 umzekelo](../../platforms/rpi4-native/umsebenzisi/통신예제.cpp), [기존 ikheneli_ixabiso 내부 호출 시험](../../platforms/rpi4-native/시험/파일호출.cpp)을 참고한다.

C11/C++11의 한글 isalathisi_ixabiso·헤더 사용, SDK yakha_inkqubo, ELF 업로드·ukwenza_umyalelo, Impazamo/부분 i_I_O 처리는 [한글 개발 매뉴얼](../../platforms/rpi4-native/DEVELOPMENT-KO.md)에 정리했다. [C 연결형 Unxibelelwano umzekelo](../../platforms/rpi4-native/umzekelo/한글코딩/Stream_ixabiso.c)도 제공한다.
