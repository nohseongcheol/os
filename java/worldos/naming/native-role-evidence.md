# 자체 커널판에 남은 한국어 이름

국가 코드와 언어 태그를 함께 사용한다. 같은 언어 안에 지역 차이가 있을 때에는 해당 국가의 표기를 따를 수 있다. 예를 들어 브라질 포르투갈어판은 등록된 가상 머신에 `registradas`를 쓰고, 포르투갈 대표판은 `registadas`를 쓴다. 아루바 파피아멘토어판의 `Documentonan`과 `Pruebanan`에는 현지에서 쓰는 문서·시험 어휘와 복수형을 사용했다. [아루바 정부의 문서 및 시험 안내](https://www.gobierno.aw/registracion-pa-prueba-di-naturalisacion)

## 기능과 이름

| 원래 이름 | 구현에서 확인한 기능 | 적용 범위 |
|---|---|---|
| `가상상자` | 등록된 VirtualBox VM의 상태를 조회하고 실행·재개하는 Python 도구 | 모듈 파일, 테스트 import, Makefile, 사용 문서 |
| `등록목록` | VirtualBox의 목록 출력을 읽어 등록된 VM 이름과 UUID를 추출하는 함수 | 관리 도구와 호출부 |
| `읽은값` | 문자열을 해석해 얻은 값 | 해당 이름을 사용하는 변수 |
| `리눅스시작.s` | i386 Linux 프로세스의 진입점에서 Java 코드를 호출하고 종료 상태를 전달하는 어셈블리 파일 | 파일명 및 빌드 참조 |
| `빈칸` | JSON 판독 위치를 다음 공백이 아닌 문자까지 전진시키는 메서드 | 국가판 Java 실행기 |
| `계산` | 파일 바이트를 순서대로 입력받는 SHA-256 계산 객체 | 국가판 Java 실행기 |
| `부분` | 경로 안전성을 검사할 때 순회하는 경로 구성 요소 | 국가판 Java 실행기 |

그리스어 `εντολή`는 고대 그리스어 ἐντολή에서 이어진 지시·명령을 가리킨다. 외부 명령을 실행하는 도구의 이름과 그 명령의 출력을 읽는 실행기 메서드의 이름을 구분하는 데 썼다. [현대 그리스어 사전](https://www.greek-language.gr/greekLang/modern_greek/tools/lexica/search.html?lq=εντολή)

페르시아어 `فرمان`은 데흐호다 사전에 명령의 뜻으로 실려 있으며, 이 사전은 팔라비어와 고대 페르시아어의 형태도 기록한다. `خواندن_خروجی_فرمان`은 명령의 출력을 읽어 반환하는 현대 기능명이다. [데흐호다 사전](https://vajehyab.com/dehkhoda/فرمان)

포르투갈어 `comando`는 `comandar`에서 역성된 명사로, `comandar`는 프랑스어 `commander`에서 왔다. 실행기에서는 명령 출력과 예상 파일 해시를 서로 다른 이름으로 표현한다. [Priberam의 comando](https://dicionario.priberam.org/comando) · [comandar](https://dicionario.priberam.org/comandar)

아일랜드어 `ordú`의 명령 용례는 Ó Dónaill의 1977년 사전에서 확인할 수 있다. `léighAschurOrdaithe`는 명령의 출력을 읽는 동작을 나타낸다. [Foclóir Gaeilge–Béarla](https://www.teanglann.ie/en/fgb/ord%C3%BA)

일반 화면·파일 용어는 동작의 의미가 일치하는 GTK·MediaWiki 번역 및 프로젝트가 기록한 개념별 어휘를 사용한다. 언어별 원자료와 메시지 키는 [화면 용어 자료](desktop-terms.json)와 [편집기 용어 자료](editor-terms.json)에 있다. 다른 언어에서 빌려온 기술어의 철자만으로 역사적 어원을 단정하지 않는다. 새 복합어와 원어민 감수의 진행 상태는 판별 `native-term-evidence.json`에서 확인할 수 있다.

러시아어판의 기계 심벌명 파일에는 이름을 뜻하는 단어의 복수형 `Имена`를 사용했다. 파스메르의 어원사전은 고대 러시아어와 고대 교회 슬라브어에 이 명사의 선행 형태가 있음을 기록한다. [파스메르 어원사전의 имя](https://terminy.info/russian-language/etymological-dictionary-fasmer/imya)

미얀마어판에서는 실행 전에 코드를 컴파일하는 도구를 `ကြိုတင်ပြုစု`, 유선 네트워크를 `ကြိုးသုံးကွန်ရက်`으로 적었다. [미얀마어 경로 명칭](../native/inputs/burmese-native-paths.tsv)과 [포르투갈어·이탈리아어·러시아어 경로 명칭](../native/inputs/native-path-roles.tsv)에 현재 기능별 제안을 기록했다.

미얀마어 `စက်အဆင့်လုပ်ဆောင်ချက်များ`는 기계 수준에서 동작하는 함수들을 가리킨다. 첫 단어 `စက်`은 오늘날 기계나 엔진을 뜻한다. Mathias Jenny는 그 말이 바퀴나 원을 뜻한 팔리어 *cakka*에서 왔다고 설명한다. 이탈리아어 `leggiElencoMacchineRegistrate`에서는 등록된 가상 머신의 목록을 읽는 기능에 맞춰 `elenco`를 썼다. Treccani는 이 명사를 후기 라틴어 *elenchus*와 그리스어 *ἔλεγχος*에 연결한다. [미얀마어 어휘 연구](https://www.burmalibrary.org/docs21/Language/Jenny-2015-Foreign_influence_in_the_Burmese_language-en.pdf#page=7) · [Treccani의 elenco](https://www.treccani.it/vocabolario/elenco/)

같은 외부 명령 실행 함수에도 서로 다른 어휘의 역사가 드러난다. 헝가리어 `parancsVégrehajtása`의 명사 `parancs`는 슬라브계 동사 `parancsol`에서 생겼고, 스와힐리어 `tekelezaAmri`의 `amri`는 아랍어에서 들어온 말이다. 언어별 자료에는 어원, 현대의 단어 형성, 기술 용례 중 무엇을 확인했는지 함께 적었다. [헝가리어 어원사전](https://uesz.nytud.hu/index.html?uuid=c6c245c1-7c44-1014-a8d2-ae24c20aeb7e) · [Kamusi 스와힐리어 사전](https://somabiblia.com/wp-content/uploads/2014/03/kamusi-swahili-english.pdf#page=24) · [언어별 근거](../native/inputs/term-evidence.json)

작업 도구를 모은 폴더, 파일 이름 변수, 취소 동작에는 MediaWiki 1.44.0의 각 언어판에서 같은 역할의 `toolbox`, `filename`, `cancel` 항목을 확인했다. 로캘이 정확히 일치하는 항목만 수집했다. 아루바판의 `Hermentnan`, `Cancela`에는 현지 철자를 사용한다. [언어별 원자료와 배포본 체크섬](native-tool-terms.json) · [아루바의 도구 용례](https://www.gobierno.aw/sueldo-app-awo-disponibel-den-cuater-idioma) · [취소 용례](https://www.gobierno.aw/cambia-revoca-of-cancela-clase-di-marca)

아루바의 도구 폴더 `Hermentnan`의 단수형 `herment`를 스페인어 `herramienta`와 연결한 음운 연구가 있다. 같은 판의 VirtualBox 도구에서는 외부 명령을 실행하는 함수에 `ehecutaInstruccion`, 해석해 읽은 값을 담는 변수에 `balorLesa`를 사용한다. [파피아멘토어 어형 연구](https://ojs.ual.es/ojs/index.php/KASP/article/download/10341/8454/39452#page=9) · [아루바 정부의 ehecuta 용례](https://www.gobierno.aw/departamento-di-legislacion-y-asunto-huridico-dwjz-0) · [balor 용례](https://www.gobierno.aw/importacion-di-mercancia-ora-di-biaha)

## 판별 확인 방법

[변경 전 국가·언어판 목록](../verification/korean-names-before.tsv)의 각 행은 한 자체 커널판이다. `registered_korean_identifiers`는 변경 전 미번역 표의 이름 수이고, 나머지 두 수치는 해당 판이 추적하던 파일명과 폴더 구성 요소의 서로 다른 한글 이름 수다. 국가 대표판과 동일 국가의 개별 언어판을 각각 센다.

[변경 후 소스 검사](../verification/korean-names-after.tsv)는 Linux 기반 Java판과 자체 커널판을 구분한다. `korean_identifiers`는 해당 판 코드에서 읽은 서로 다른 한글 식별자 수이고, 파일명·폴더명 열도 각각 중복을 제거했다. Java·C 계열과 Python에서는 주석·문자열을 분리해 코드 이름을 센다. Make와 셸에서는 선언·변수 참조, 어셈블리에서는 소스 심벌을 확인한다. 한국어판은 언어 태그 `ko`로 찾을 수 있다.

`python3 tools/inventory_korean_names.py 결과.tsv`로 현재 소스에서 표를 다시 만들 수 있다. `python3 tools/apply_residual_names.py --report /tmp/예정.jsonl`은 독립판별 변경을 미리 계산하며, `--apply`를 추가하면 추적된 원본의 해시를 대조하고 소스와 참조를 함께 갱신한다. 자원과 Java 실행기 안에서 같은 이름이 서로 다른 역할을 할 때는 실행기에만 적용한 제안을 [별도 명칭표](../native/inputs/launcher-local-roles.tsv)에 기록했다.

## 남은 이름의 용례와 어원 확인

2026년 12월 14일에 자체 커널 1,827판의 배포 파일 958,944개를 대조했다. 이전 조사에서 한글 이름이 있던 비한국어판 1,389판 중 156판에서 한글 식별자·파일명·폴더명이 모두 없어졌다. 아랍어 60판, 러시아어 26판, 포르투갈어 24판, 이탈리아어 18판, 네덜란드어 15판, 튀르키예어 13판이다. 대상 판별로 중복을 제거해 합산하면 한글 식별자는 246,939개, 파일명은 13,824개, 폴더명은 5,137개 줄었다. 남은 1,233판 가운데 1,058판에는 기능 이름을 일부 반영했다. 169판에서 이번에 바뀐 역할명은 Java·Python의 표기뿐이다. 나머지 6판은 언어가 미지정(`und`)이다.

[판별 전후 비교](../verification/dictionary-name-changes.tsv)에서 국가 대표판과 같은 국가의 다른 언어판을 각각 확인할 수 있다. [실제 소스 검사](../verification/dictionary-names-after.tsv)는 배포 목록에 든 파일의 SHA-256을 대조하고 식별자·파일명·폴더명을 센다. 판별로 중복을 제거하므로 같은 이름이 여러 파일에 있어도 한 번만 센다. [집계와 시험 근거](../verification/dictionary-localization.json)에서 검사 범위를, [잔여 용어표](../verification/dictionary-remaining-roles.tsv)에서 이름별로 해당하는 판 수와 실제 경로 예시를 확인할 수 있다.

포르투갈어의 `pilha`와 네덜란드어의 `stapel`은 나중에 저장한 값을 먼저 꺼내는 스택을 가리킨다. 네덜란드어의 `leesGeheugen`은 메모리를 읽는 함수다. 네덜란드어 어원사전은 명사 `geheugen`을 ‘기억하다’라는 동사에서 설명한다. 이탈리아어 `registroDiControlloDelSistema`는 ARM의 시스템 제어 레지스터를 가리킨다. 이탈리아어·아랍어·러시아어를 포함한 기능별 표에는 동작, 상태, 저장된 값을 각각 구별해 이름을 붙였다. [포르투갈 공군 디지털 전자 교재](https://crfa.emfa.pt/paginas/emafa1673002654_disponibilidade1672927223_aamfes1671536171_802crfa2021/ficheiros/Documentos/Compendios/Categoria%20B2/electronica_digital_2.pdf#page=96) · [에인트호번 공과대학](https://pure.tue.nl/ws/portalfiles/portal/73062921/313014_Deel_1.pdf#page=12) · [네덜란드어 어원사전](https://www.ensie.nl/etymologisch-woordenboek/geheugen) · [Treccani의 레지스터 설명](https://www.treccani.it/enciclopedia/registro_%28Dizionario-delle-Scienze-Fisiche%29/)

우간다 아촐리어의 수량 `aryo`와 순서 `me aryo`는 따로 확인했다. 식별자에서는 어절 경계에 밑줄을 쓴다. 캐나다 플레인스크리어판의 기수 `ᐯᔭᐠ`과 `ᓃᓱ`는 어민스킨 크리 네이션의 교육 자료에 사용된 음절문자 표기다. 언어 코드에 문자가 따로 지정되지 않은 녹색·흰색 몽어판에서 채택한 RPA 철자는 출처와 함께 표시한다. [아촐리어 교재](https://www.yojik.eu/languages/PeaceCorps/Acholi/Acholi%20Language%20Manual%20June%202009.pdf#page=83) · [어민스킨 크리 네이션](https://ermineskin.ca/wp-content/uploads/2020/05/9-May-7-2020.pdf#page=4) · [몽어 표기 자료](https://arhiiv.eki.ee/knab/lat/kblhmn2.pdf)

[언어·역할별 사전 자료](native-dictionary-terms.json)의 각 항목에는 실제 표기와 출처 키가 있다. 어원이 확인된 단어에는 선행 언어·형태·관계가 들어 있다. 재구형 앞의 별표는 비교언어학적 재구를 나타낸다. 예를 들어 POLLEX는 하와이어 `inoa`와 마오리어 `ingoa`를 폴리네시아조어의 같은 재구형 아래 기록한다. 배포판의 명칭표에서 626개 언어·문자 조합의 기능별 현지 표기 15,783건이 자료와 일치했다. 이 중 353개 언어·문자 조합의 2,970건에는 어원이나 이전 형태의 근거도 있다. 같은 언어·기능·표기는 여러 국가판에서 써도 한 건으로 센다. 새 함수명은 현재 구현에 붙인 프로젝트 번역어다. 독립판의 `native-term-evidence.json`에서도 실제 채택한 단어·출처를 확인할 수 있다. [POLLEX](https://pollex.eva.mpg.de/entry/higoa/) · [오스트로네시아어 비교사전](https://acd.clld.org/) · [세계 차용어 데이터베이스](https://wold.clld.org/)

CLDR 48, Wikidata의 고정 판번호, 영어·프랑스어 위키낱말사전의 뜻별 항목, PanLex의 의미 번호, GTK·GLib·Nautilus·GNOME Builder·LibreOffice의 번역 문맥을 사용했다. GTK 계열과 LibreOffice에서는 영어 원문과 한국어 번역이 가리키는 기능을 먼저 확인한 뒤 같은 메시지의 현지 번역을 사용했다. 여러 언어에서 같은 철자를 쓰는 개발언어 이름은 별도 출처로 표시했다. `파이썬`이 Python 시험 폴더를, `자바`가 Java 패키지를 가리킬 때에는 현지 용례를 우선하고 개발언어의 공식 이름을 함께 사용한다. [Unicode CLDR](https://cldr.unicode.org/) · [PanLex 의미 자료](https://huggingface.co/datasets/cointegrated/panlex-meanings/tree/0422f0e60f39a5ed9306ee637555789fdc5b5837) · [Python 이름의 유래](https://docs.python.org/3/faq/general.html#why-is-it-called-python) · [Java 언어 명세](https://docs.oracle.com/javase/specs/jls/se21/html/index.html)

소스에서 사용자 실행 틀의 저장된 스택 포인터와 JVM 상수 풀에서 UTF-8 데이터를 대조하는 함수를 확인했다. 포르투갈어판에서는 이 두 역할을 각각 `ponteiroDaPilha`와 `correspondeÀConstanteUTF8`로 적는다. 빌드 도구가 Newlib 헤더, Uzlib 소스, POSIX 소스 경로를 읽는 곳도 해당 경로의 용도가 드러나게 했다. 이전 표기와 새 표기를 [기능별 정정표](../native/inputs/kernel-role-corrections.tsv)에 기록했다.

모질라 Common Voice에서 같은 영어·한국어 메시지를 확인하고 커널 역할과 대조했다. 예를 들어 부르키나파소 줄라어판의 닫기 동작에는 프로젝트의 현지 메시지 `Ka datugu`를 써서 `Ka_datugu`로 표기했다. [줄라어 메시지 원본](https://github.com/common-voice/common-voice/blob/d15442953b85ff96132351786332eaa4b6b75f49/web/locales/common-voice/dyu/pages/profile/info.ftl) · [Common Voice 번역 안내](https://common-voice.github.io/common-voice-docs/en/languages/localization/)

튀르키예어판의 저장된 스택 포인터를 가리키는 이름은 `yığınİşaretçisi`다. 현지 마이크로프로세서 수업에서는 이 용어를 스택의 맨 위를 가리키는 레지스터에 쓴다. Nişanyan은 `yığın`을 고대 튀르크어에서 ‘모으다’를 뜻한 `yıġ-`에 접미사 `+In`이 붙은 말로 설명한다. [마이크로프로세서 용어집](https://sercankulcu.github.io/files/microprocessors/sozluk.html) · [Nişanyan 어원사전](https://www.nisanyansozluk.com/kelime/y%C4%B1%C4%9F%C4%B1n) · [튀르키예어 역할별 번역](../native/inputs/turkish-kernel-roles.tsv)

엘살바도르 카카오페라어 `tímisa`와 `búrru`는 카카오페라 현지 교재를 인용한 엘살바도르 대학교 자료의 ‘하나’·‘둘’ 표기다. 북부 동크리어와 스왐피 크리어의 음절문자는 각 공동체 교재에서 따로 확인했다. 인도 메와리어판에는 NIRMAAN Society 사전의 카파산 지역 표기를 적용했다. 단어와 출처 쪽수는 [공동체별 용례](../native/inputs/kernel-community-terms.tsv)에 있다. [엘살바도르 대학교](https://repositorio.ues.edu.sv/bitstreams/309978b3-46b5-41f6-9256-28747a4f089d/download#page=218) · [북부 동크리어 문법](https://eastcree.org/cree/en/grammar/northern-dialect/nouns/inflections-number/) · [메와리어 사전](https://www.eternalmewar.in/documents/mewari_dictionary.pdf#page=227)

한 낱말을 입력해 완성되는지를 확인하는 파이썬 시험과 프로그래밍 언어별 예제를 호출하는 시험 함수에는 각각 해당 언어의 ‘낱말’, ‘언어’ 표기를 썼다. 함수의 `test_` 접두사와 현지어를 합친 이름은 독립판의 `test_names`에 기록되며, 어휘의 원출처도 함께 제공된다. [Python unittest의 시험 이름 규칙](https://docs.python.org/3/library/unittest.html#unittest.TestLoader.testMethodPrefix)

러시아어·우크라이나어·벨라루스어·불가리아어의 사전 표제어에는 발음을 안내하는 강세 기호가 실리기도 한다. 인용 표기에는 원문을 보존하고, 코드에서는 해당 강세 기호를 뺐다. 예를 들어 러시아어 사전 표기 `второ́й`의 코드 이름은 `второй`다. 철자를 이루는 `й`, `ё`, `ў`, `ѝ`는 보존한다. 같은 철자로 합쳐지는 항목은 실제 역할을 확인해 따로 명명했다. [러시아어 정서법 사전](https://gramota.ru/biblioteka/slovari/russkij-orfograficheskij-slovar/udarenie-proiznoshenie) · [벨라루스 문어 사전 서문](https://verbum.by/tsblm2022?section=preface) · [우크라이나어 강세 표기](https://zno.if.ua/?p=1421) · [불가리아 과학아카데미 언어연구소](https://ibl.bas.bg/ezikovispravki/vaprosi/prenasyane-na-dumi-na-nov-red-7/2135)

JVM이 메서드의 `Code.max_stack`을 읽은 다음, 값을 넣을 때마다 현재 깊이와 비교하는 코드를 확인했다. 그 상한 변수와 피연산자 스택의 값 배열·타입 배열을 포르투갈어·이탈리아어·아랍어·러시아어·네덜란드어·튀르키예어에서 구분했다. 아랍어 기수에는 일반 표기 `واحد`, `اثنان`을 쓰고 서수에도 일상 철자를 적용해 `ثَانٍ`을 `ثان`으로 적었다. [JVM 클래스 파일 명세 4.7.3절](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html#jvms-4.7.3) · [킹사우드 대학교 수 표현 교재](https://faculty.ksu.edu.sa/sites/default/files/lmhrt_lktby_140_rb.pdf#page=160) · [아랍어 서수의 일치](https://learning.aljazeera.net/tr/node/707)
