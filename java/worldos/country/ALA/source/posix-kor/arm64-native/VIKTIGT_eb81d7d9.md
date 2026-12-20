# eget ARM64 Java 커널의 C/C++ filnamn·루프백 Anslut

이 디렉터리는 `platforms/rpi4-native` eget kärna_värde 전용이다. 기존 i386 `int 0x80` 라이브러리나 ARM64 Linux libc용 라이브러리가 아니다.

`deklarationer/파일규약.h`는 Svenska 함수명과 `extern "C"` ABI를 제공한다. `Anslut.c`는 kärna_värde 안에서 AOT Java filnamn 메서드에 직접 연결하고, `användare_brygga.c`는 독립 EL0 프로그램에서 SVC로 커널을 호출한다. verklig_data filnamn 처리는 `Minne_Filer.java`, 루프백 datagram 처리는 `loopback_nätverk.java`, 연결형 흐름은 `flöde_nätverk.java`에 있다.

```sh
make -C /home/user/jkoros/platforms/rpi4-native build
make -C /home/user/jkoros/platforms/rpi4-native test
```

산출물은 kärna_värde 내부용 `platforms/rpi4-native/build/libposix-kor-arm64.a`와 사용자용 `libposix-kor-user.a`다. 사용자용 라이브러리로 독립 ELF64 C/C++ 프로그램의 생성자·RAII·flyttal_värde åtgärd_värde·filnamn·UDP 루프백 호출을 검증했다. 일반 Linux 바이너리, 전체 POSIX/libc/libstdc++ 지원을 뜻하지 않는다. 서로 다른 두 라이브러리를 혼합하지 않는다.

stöd_värde: `skapa_fil`, `läsa_fil_data`, `skriva_fil_data`, `Stäng_fil`, `söka_fil`, `ta_bort_fil_post_namn`, `uppsättning_fil_längd`, 보조 FUNKTION_värde `filstorlek`. fel 시 -1과 작업별 `felnummer`를 반환한다. `incheckning_Files`은 RAM 파일이므로 ENOSYS를 반환한다. filnamn 16개, 각 16384바이트, Namn 63바이트, 서술자 16개이며 RAM 디렉터리·peer_värde/절대 경로를 제공한다. behörighet_värde/영속 저장은 없다.

사용자용 `deklarationer/통신규약.h`는 verklig_data Svenska 함수와 독립 구조체를 선언한다.
`Skapa_deltagare`, `BIND_ADRESS`, `skicka_datagram_data/få`, `ANSLUT_nätverk/기다리기/få`는
`användare_brygga.c`에서 SVC를 호출하며 makro_värde 별칭이 아니다. `struct nät_socket_ADRESS`의
`ADRESS_serie`, `portnummer`, `Internetadress.ADRESS_värde`을 사용한다. 상수는 enum의
`nät_serie`, `datagramsocket`, `datagram_protokoll`, `flöde_nätverk`, `flöde_transportprotokoll`이다.
Svenska·표준 구조체는 16바이트 ABI 배치를 공유하지만 서로 다른 C 자료형이다.
기존 pk_* 함수와 표준 구조체는 호환용으로 유지한다. extern_värde 통신은 eget 커널의
lwIP TCP/UDP와 QEMU UART SLIP 연결을 사용한다. verklig_data Pi 4 GENET 드라이버는 미지원이다.
소켓도 verklig_data FUNKTION_värde `Stäng_fil`로 닫는다.

[사용법·arkitektur·한계](../../platforms/rpi4-native/README.md), [användarutrymme ABI](../../platforms/rpi4-native/USER-ABI.md), [EL0 C++ filnamn exempel](../../platforms/rpi4-native/användarutrymme/Filexempel.cpp), [UDP 루프백 exempel](../../platforms/rpi4-native/användarutrymme/통신예제.cpp), [기존 kärna_värde 내부 호출 tester](../../platforms/rpi4-native/tester/fil_Samtal.cpp)을 참고한다.

C11/C++11의 한글 identifierare_värde·헤더 använda_värde, SDK version_System, ELF 업로드·köra_kommando, fel/부분 indata_utleverans 처리는 [한글 utveckling 매뉴얼](../../platforms/rpi4-native/DEVELOPMENT-KO.md)에 정리했다. [C 연결형 kommunikation exempel](../../platforms/rpi4-native/exempel/한글코딩/flöde_värde.c)도 제공한다.
