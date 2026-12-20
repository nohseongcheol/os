# 일반 Java 클래스의 yürütmek_komut dosya açmak_girdi

OpenJDK 자체를 소스에서 만드는 기능은 [OpenJDK kaynak_ağaç 빌드와 Öz çekirdek_değer Taşıma](OpenJDK-kaynak_BLD_VE-yerel_çekirdek-Taşıma.md)의 `openjdk-build` 대상이다. tabanDeğeri `openjdk` 대상은 Java 응용프로그램 포장 기능이다.

`--target openjdk`는 OpenJDK로 실행하는 네이티브 ELF 실행기와 `.app` veri 폴더를 만든다. Java 바이트코드를 tümünüDerle 기계어로 미리 변환하는 AOT는 아니다. nesne_değer·상속·인터페이스·özel_durum·스레드·리플렉션·람다·표준 라이브러리는 설치된 OpenJDK가 실행하며, 필요한 코드는 JVM의 JIT가 기계어로 컴파일한다.

```sh
python3 compiler/derleyici.py --target openjdk --entry örnek.Main \
  -o build/program_f5044b9b build/classes
./build/program_f5044b9b "İleri_değer bağımsız_değişkenler"
```

Pi 실행판에서는 같은 도구가 `jclassc` 명령으로 설치된다.

```sh
jclassc --target openjdk --entry Main -o program_f5044b9b Main.java
jclassc --target openjdk --entry Main -o program_f5044b9b Main.class
jclassc --target openjdk --entry Main --classpath helper.jar -o program_f5044b9b app.jar
jclassc --target openjdk --entry Main --bundle-runtime /usr/lib/jvm/java-25-jre \
  -o program_f5044b9b classes
```

입력은 `.java`, `.class`, `.jar`/`.zip`, 또는 컴파일된 클래스와 리소스가 있는 디렉터리다. Ekleme_girdi 의존성은 `--classpath`를 반복해서 지정한다. 개별 `.class` 입력은 dosya 내부의 Sınıf_değer 이름을 읽어 올바른 패키지 경로에 배치한다. 내부 Sınıf_değer·다른 Sınıf_değer·리소스까지 포함하려면 Sınıf_değer 디렉터리를 전달한다. kaynakKod 입력은 `javac`로 컴파일한 sonrakiDurum 포함한다.

yürütmek_komut dosya `program_f5044b9b`과 `program_f5044b9b.app`를 **함께** 이동한다. geçerli_öğe göreviYap 폴더와 관계없이 자신의 경로를 기준으로 자료를 찾는다. işletim_sistemi·CPU는 빌드한 실행기와 일치해야 한다. `--cc`로 C 컴파일러를 지정할 sayı 있으며, Pi에서는 varsayılan_değer GCC가 ARM64 실행기를 만든다. 번들 런타임을 지정하지 않으면 `JAVA_HOME/bin/java` 또는 PATH의 `java`를 사용한다.

yürütmek_komut 가능한 응용프로그램은 `public static void main(String[])` giriş_noktası_değer 클래스가 필요하다. kitaplık·인터페이스·`module-info.class` 하나만으로 yürütmek_komut 프로그램이 되지는 않는다. Sınıf_değer 버전을 지원하는 JDK, dış_değer JAR, JNI 네이티브 kitaplık, kullanmak_değer 장치와 권한은 해당 프로그램의 요구사항에 맞춰 제공해야 한다. modül_değer yol·Ekleme_girdi JVM 설정이 필요한 응용프로그램은 별도 yürütmek_komut 설정이 필요하다. `JDK_JAVA_OPTIONS`로 JVM 옵션을 전달할 sayı 있다. 모든 dış_değer Java 응용프로그램을 개별 검증했다는 뜻은 아니다.

기존 `linux`, `kernel`, `user` 대상은 제한형 x86 ELF32 AOT로 유지된다. 이 경로에도 `.class` 직접 입력을 추가했지만 지원하지 않는 nesne_değer·표준 라이브러리를 자동으로 네이티브 변환하지는 않는다. ARM64 Linux에서 사용할 때는 `openjdk` 대상을 선택한다.
