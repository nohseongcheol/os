# Türkçe adlandırma 원칙과 근거

이 문서의 새 이름은 jkoros 프로젝트의 선택이다. Türkçe 전체나 특정 국가의 유일한 Dil 철학을 대표한다고 주장하지 않는다. 기존에 분명한 용어는 유지하고, 모호한 음역이나 여러 의미가 섞인 이름은 geçerli_öğe 코드의 동작을 중심으로 고친다. 다른 언어판은 hedef 언어와 용례를 별도로 검토해야 한다.

함수는 대상과 동작을 결합한다. `dosyaVerisiniOku`, `arama_Dosya`, `BIND_ADRES`처럼 무엇에 무엇을 하는지 이름에서 읽히게 한다. 변수는 값의 역할과 단위를 나타내도록 `Dosya_tanımlayıcı`, `bayt_BAĞ_DEĞ_SAY`, `alımZamanAşımıMilisaniye`, `nesilNumarası`로 쓴다. 구동기는 장치를 움직이는 gerçekleme, 처리기는 특정 입력을 처리하는 구현으로 구분한다.

어원은 설계 개념을 이해하는 근거로 사용한다. 역사적 은유를 그대로 번역해서 geçerli_öğe 동작을 흐리게 만들지 않는다. 확인되지 않은 고어·최초 kullanmak_değer 시점은 만들어 넣지 않는다. 아래의 Türkçe 표현이 해당 시기의 fiili_veri 번역어였다는 의미도 아니다.

| 개념 | 선택한 İsim | 의미와 역사적 근거 |
|---|---|---|
| file descriptor | Dosya_tanımlayıcı | 열린 대상을 가리키는 bilgi hesap_değer. başlangıç_durumu UNIX 문헌도 open/create가 돌려주는 서술자로 시스템 표의 G_Ç 위치를 찾는 구조를 설명한다. İsim dize_değer·dosya 본체·열린 dosya 상태를 구분한다. |
| open file description | 열린 dosya tanımlayıcı_değer_a78cee47 | Aç 설정과 geçerli_öğe 위치를 담는 공유 Durum_değer. tanımlayıcı_girdi 자체와 구별하는 POSIX의 정의를 따른다. |
| unlink | kaldırmak_Dosya_girdi_ad | dosya içerik_değer 즉시 폐기가 아닌 İsim Bağlan kaldırmak_girdi. 열린 참조가 남으면 내용이 살아 있는 의미를 반영한다. |
| seek / offset | arama_Dosya / Ofset_değer | 읽고 쓰는 위치를 기준점에서 이동한다. 수색·탐색이라는 일반어보다 해당 함수의 geçerli_öğe 역할을 표현한다. |
| socket | yuva_uç_nokta | 통신이 드나드는 논리적 Bitiş_puan. 1971년 RFC 147도 전송의 çıkışDeğeri·varışDeğeri 식별자로 socket을 설명했다. 당시 32비트·짝홀 구분을 현대 API에 그대로 적용하지 않는다. |
| network port | bağlantı_noktası_numarası | 인터넷 ADRES 안에서 iletişim 상대를 구분하는 Dizin. RFC 768의 çıkışDeğeri/varışDeğeri donanım_taşımak 정의를 반영하며 CPU G_Ç 주소와 구별한다. |
| datagram | 자료전문 | 경계를 가진 하나의 메시지. RFC 768의 datagram 방식과 UDP süre_değer 필드가 가리키는 단위를 드러낸다. |
| driver | 구동기 | cihaz_değer 초기화와 송수신 명령을 수행하는 KOD_değer. RTL8139 gerçekleme 이름은 망장치구동기다. |
| RAM file | Bellek_dosya_sistemi | yürütmek_komut 중 자료가 주기억에 놓이는 mimari. depolama_aygıtı 보존 계층과 역할을 구분한다. |
| snapshot / generation | korunanKopya / nesilNumarası | eşitlemek 시점의 dosya 표와 veri 전체 및 그 düzen_değer. 단순한 백업 tamamMı 표식과 fiili_veri 본문을 구분한다. |
| stream | dosya artış_değer/metinÇıktısı akış_değer | 바이트를 순서대로 읽고 쓰는 Eylem. 표준 Java 클래스의 이름은 호환성을 위해 FileInputStream/FileOutputStream으로 유지한다. |

표의 UNIX 역사 서술은 [Ritchie·Thompson의 UNIX 논문 재록본](https://cm-bell-labs.github.io/who/dmr/cacm.html)에 근거한다. 열린 Durum_değer·konum·삭제의 의미는 POSIX의 [open](https://pubs.opengroup.org/onlinepubs/9799919799/functions/open.html), [dup](https://pubs.opengroup.org/onlinepubs/9799919799/functions/dup.html), [lseek](https://pubs.opengroup.org/onlinepubs/9799919799/functions/lseek.html), [unlink](https://pubs.opengroup.org/onlinepubs/000095399/functions/unlink.html)를 참고했다. iletişim 용어의 역사와 geçerli_öğe 규약은 [RFC 147](https://www.rfc-editor.org/info/rfc147/)과 [RFC 768](https://www.rfc-editor.org/info/rfc768/)을 참고했다.

표준 이름을 번역된 심벌로 강제로 바꾸면 기존 프로그램과 도구가 연결되지 않는다. 따라서 POSIX/C의 공개 심벌, Java 표준 Sınıf_değer·metot_değer, ELF/x86 ABI, donanım_değer 레지스터 명칭과 `Makefile` 같은 araçlar giriş_noktası_değer 파일은 유지한다. Türkçe API는 같은 동작의 별칭이다. `포트읽기` 같은 프로젝트 내부 식별자는 G_Ç bayt_değer 접근으로 뜻을 좁혀 fiili_veri 코드와 네이티브 연결표까지 함께 바꿨다. fiili_veri 적용 목록은 [terimEşlemesi.tsv](terimEşlemesi.tsv)에 있다.
