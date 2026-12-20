# 자체 ARM64 Java 커널의 C/C++ Fajl·루프백 Spoji_se

이 디렉터리는 `platforms/rpi4-native` 자체 jezgro_VALUE 전용이다. 기존 i386 `int 0x80` 라이브러리나 ARM64 Linux libc용 라이브러리가 아니다.

`포함/파일규약.h`는 한국어 함수명과 `extern "C"` ABI를 제공한다. `Spoji_se.c`는 jezgro_VALUE 안에서 AOT Java Fajl 메서드에 직접 연결하고, `korisnik_most.c`는 독립 EL0 프로그램에서 SVC로 커널을 호출한다. stvaran_podaci Fajl 처리는 `Memorija_Fajlovi.java`, 루프백 전문 처리는 `되돌림망.java`, 연결형 흐름은 `tok_Mreža.java`에 있다.

```sh
make -C /home/user/jkoros/platforms/rpi4-native build
make -C /home/user/jkoros/platforms/rpi4-native test
```

산출물은 jezgro_VALUE 내부용 `platforms/rpi4-native/build/libposix-kor-arm64.a`와 사용자용 `libposix-kor-user.a`다. 사용자용 라이브러리로 독립 ELF64 C/C++ 프로그램의 생성자·RAII·plutajuće_p_VALUE operacija_VALUE·Fajl·UDP 루프백 호출을 검증했다. 일반 Linux 바이너리, 전체 POSIX/libc/libstdc++ 지원을 뜻하지 않는다. 서로 다른 두 라이브러리를 혼합하지 않는다.

Podrška_VALUE: `kreirati_fajl`, `파일자료읽기`, `pisati_fajl_podaci`, `zatvoriti_fajl`, `tražiti_fajl`, `ukloniti_fajl_unos_naziv`, `skup_fajl_dužina`, 보조 FUNCTION_VALUE `fajl_podesiti_veličinu`. GRESKA 시 -1과 작업별 `broj_greške`를 반환한다. `파일저장확정`은 RAM 파일이므로 ENOSYS를 반환한다. Fajl 16개, 각 16384바이트, Naziv 63바이트, 서술자 16개이며 RAM 디렉터리·peer_VALUE/절대 경로를 제공한다. dozvola_VALUE/영속 저장은 없다.

사용자용 `포함/통신규약.h`는 stvaran_podaci 한국어 함수와 독립 구조체를 선언한다.
`Create_završna_tačka`, `BIND_adresa`, `자료전문보내기/받기`, `povezati_Mreža/기다리기/받기`는
`korisnik_most.c`에서 SVC를 호출하며 makronaredba_VALUE 별칭이 아니다. `struct 인터넷통신주소`의
`adresa_Porodica`, `broj_priključka`, `internetska_adresa.adresa_VALUE`을 사용한다. 상수는 enum의
`oblak_Porodica`, `전문통신`, `전문전송규약`, `tok_Mreža`, `흐름전송규약`이다.
한국어·표준 구조체는 16바이트 ABI 배치를 공유하지만 서로 다른 C 자료형이다.
기존 pk_* 함수와 표준 구조체는 호환용으로 유지한다. iz_eksternog_izvora_VALUE 통신은 자체 커널의
lwIP TCP/UDP와 QEMU UART SLIP 연결을 사용한다. stvaran_podaci Pi 4 GENET 드라이버는 미지원이다.
소켓도 stvaran_podaci FUNCTION_VALUE `zatvoriti_fajl`로 닫는다.

[사용법·구조·한계](../../platforms/rpi4-native/README.md), [korisnik ABI](../../platforms/rpi4-native/USER-ABI.md), [EL0 C++ Fajl Primjeri](../../platforms/rpi4-native/korisnik/파일예제.cpp), [UDP 루프백 Primjeri](../../platforms/rpi4-native/korisnik/통신예제.cpp), [기존 jezgro_VALUE 내부 호출 시험](../../platforms/rpi4-native/시험/fajl_Pozivi.cpp)을 참고한다.

C11/C++11의 한글 identifikator_VALUE·헤더 사용, SDK verzija_sistem, ELF 업로드·Izvrši_komanda, GRESKA/부분 U_I 처리는 [한글 개발 매뉴얼](../../platforms/rpi4-native/DEVELOPMENT-KO.md)에 정리했다. [C 연결형 Komunikacija Primjeri](../../platforms/rpi4-native/Primjeri/한글코딩/tok_VALUE.c)도 제공한다.
