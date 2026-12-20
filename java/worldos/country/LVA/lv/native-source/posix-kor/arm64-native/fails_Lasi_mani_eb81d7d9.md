# savs ARM64 Java 커널의 C/C++ Fails·루프백 Savienoties

이 디렉터리는 `platforms/rpi4-native` savs kodols_VALUE 전용이다. 기존 i386 `int 0x80` 라이브러리나 ARM64 Linux libc용 라이브러리가 아니다.

`포함/파일규약.h`는 Latviešu 함수명과 `extern "C"` ABI를 제공한다. `Savienoties.c`는 kodols_VALUE 안에서 AOT Java Fails 메서드에 직접 연결하고, `lietotājs_tilts.c`는 독립 EL0 프로그램에서 SVC로 커널을 호출한다. faktisks_dati Fails 처리는 `atmiņa_Faili.java`, 루프백 datogramma 처리는 `atgriezeniskā_cilpa_tīkls.java`, 연결형 흐름은 `Stream_tīkls.java`에 있다.

```sh
make -C /home/user/jkoros/platforms/rpi4-native build
make -C /home/user/jkoros/platforms/rpi4-native test
```

산출물은 kodols_VALUE 내부용 `platforms/rpi4-native/build/libposix-kor-arm64.a`와 사용자용 `libposix-kor-user.a`다. 사용자용 라이브러리로 독립 ELF64 C/C++ 프로그램의 생성자·RAII·peldošs_p_VALUE operācija_VALUE·Fails·UDP 루프백 호출을 검증했다. 일반 Linux 바이너리, 전체 POSIX/libc/libstdc++ 지원을 뜻하지 않는다. 서로 다른 두 라이브러리를 혼합하지 않는다.

Atbalsts_VALUE: `atvērt_Fails`, `파일자료읽기`, `rakstīšana_Fails_dati`, `Aizvērt_Fails`, `meklēt_Fails`, `noņemt_Fails_ievade_nosaukums`, `파일길이정하기`, 보조 FUNCTION_VALUE `faila_lielums`. Kļūda 시 -1과 작업별 `kļūdas_numurs`를 반환한다. `izpilde_failu_krātuve`은 RAM 파일이므로 ENOSYS를 반환한다. Fails 16개, 각 16384바이트, Nosaukums 63바이트, 서술자 16개이며 RAM 디렉터리·vienranga_VALUE/절대 경로를 제공한다. atļauja_VALUE/영속 저장은 없다.

사용자용 `포함/통신규약.h`는 faktisks_dati Latviešu 함수와 독립 구조체를 선언한다.
`atvērt_dalībnieks`, `BIND_adrese`, `sūtīt_datogramma_dati/saņemt`, `saziņa_tīkls/기다리기/saņemt`는
`lietotājs_tilts.c`에서 SVC를 호출하며 makro_VALUE 별칭이 아니다. `struct 인터넷통신주소`의
`adrese_saime`, `porta_numurs`, `interneta_adrese.adrese_VALUE`을 사용한다. 상수는 enum의
`mākonis_saime`, `datogrammas_ligzda`, `datogramma_protokols`, `Stream_tīkls`, `Stream_transporta_protokols`이다.
Latviešu·표준 구조체는 16바이트 ABI 배치를 공유하지만 서로 다른 C 자료형이다.
기존 pk_* 함수와 표준 구조체는 호환용으로 유지한다. ārējs_VALUE 통신은 savs 커널의
lwIP TCP/UDP와 QEMU UART SLIP 연결을 사용한다. faktisks_dati Pi 4 GENET 드라이버는 미지원이다.
소켓도 faktisks_dati FUNCTION_VALUE `Aizvērt_Fails`로 닫는다.

[사용법·구조·한계](../../platforms/rpi4-native/README.md), [lietotājs ABI](../../platforms/rpi4-native/USER-ABI.md), [EL0 C++ Fails piemērs](../../platforms/rpi4-native/lietotājs/DatnesPiemērs.cpp), [UDP 루프백 piemērs](../../platforms/rpi4-native/lietotājs/통신예제.cpp), [기존 kodols_VALUE 내부 호출 시험](../../platforms/rpi4-native/시험/Fails_Zvani.cpp)을 참고한다.

C11/C++11의 한글 identifikators_VALUE·헤더 lietot_VALUE, SDK būvējums_sistēma, ELF 업로드·Izpildīt_komanda, Kļūda/부분 ievadizvade 처리는 [한글 attīstība 매뉴얼](../../platforms/rpi4-native/DEVELOPMENT-KO.md)에 정리했다. [C 연결형 sakars piemērs](../../platforms/rpi4-native/piemērs/한글코딩/Stream_VALUE.c)도 제공한다.
