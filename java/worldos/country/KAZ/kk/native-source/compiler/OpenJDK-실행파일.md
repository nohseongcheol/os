# 일반 Java 클래스의 орындау_пәрмен Файл жасау_енгізу

OpenJDK 자체를 소스에서 만드는 기능은 [OpenJDK көз_дарақ 빌드와 자체 ядро_мән 이식](OpenJDK-소스빌드와-자체커널-이식.md)의 `openjdk-build` 대상이다. Төменнен `openjdk` 대상은 Java 응용프로그램 포장 기능이다.

`--target openjdk`는 OpenJDK로 실행하는 네이티브 ELF 실행기와 `.app` деректер 폴더를 만든다. Java 바이트코드를 모두 기계어로 미리 변환하는 AOT는 아니다. нысан_мән·상속·인터페이스·ерекшелік·스레드·리플렉션·람다·표준 라이브러리는 설치된 OpenJDK가 실행하며, 필요한 코드는 JVM의 JIT가 기계어로 컴파일한다.

```sh
python3 compiler/компилятор.py --target openjdk --entry мысал.Main \
  -o build/бағдарлама_f5044b9b build/classes
./build/бағдарлама_f5044b9b "Алға_мән Аргументтер"
```

Pi 실행판에서는 같은 도구가 `jclassc` 명령으로 설치된다.

```sh
jclassc --target openjdk --entry Main -o бағдарлама_f5044b9b Main.java
jclassc --target openjdk --entry Main -o бағдарлама_f5044b9b Main.class
jclassc --target openjdk --entry Main --classpath helper.jar -o бағдарлама_f5044b9b app.jar
jclassc --target openjdk --entry Main --bundle-runtime /usr/lib/jvm/java-25-jre \
  -o бағдарлама_f5044b9b classes
```

입력은 `.java`, `.class`, `.jar`/`.zip`, 또는 컴파일된 클래스와 리소스가 있는 디렉터리다. қосу_енгізу 의존성은 `--classpath`를 반복해서 지정한다. 개별 `.class` 입력은 Файл 내부의 оқу_мән 이름을 읽어 올바른 패키지 경로에 배치한다. 내부 оқу_мән·다른 оқу_мән·리소스까지 포함하려면 оқу_мән 디렉터리를 전달한다. Неден 입력은 `javac`로 컴파일한 후 포함한다.

орындау_пәрмен Файл `бағдарлама_f5044b9b`과 `бағдарлама_f5044b9b.app`를 **함께** 이동한다. ток_элемент 작업 폴더와 관계없이 자신의 경로를 기준으로 자료를 찾는다. операциялық_жүйе·CPU는 빌드한 실행기와 일치해야 한다. `--cc`로 C 컴파일러를 지정할 수 있으며, Pi에서는 әдепкі_мән GCC가 ARM64 실행기를 만든다. 번들 런타임을 지정하지 않으면 `JAVA_HOME/bin/java` 또는 PATH의 `java`를 사용한다.

орындау_пәрмен 가능한 응용프로그램은 `public static void main(String[])` енгізу_ұпай_мән 클래스가 필요하다. кітапхана·인터페이스·`module-info.class` 하나만으로 орындау_пәрмен 프로그램이 되지는 않는다. оқу_мән 버전을 지원하는 JDK, сыртқы_мән JAR, JNI 네이티브 кітапхана, 사용 장치와 권한은 해당 프로그램의 요구사항에 맞춰 제공해야 한다. модуль_мән Жол_2·қосу_енгізу JVM 설정이 필요한 응용프로그램은 별도 орындау_пәрмен 설정이 필요하다. `JDK_JAVA_OPTIONS`로 JVM 옵션을 전달할 수 있다. 모든 сыртқы_мән Java 응용프로그램을 개별 검증했다는 뜻은 아니다.

기존 `linux`, `kernel`, `user` 대상은 제한형 x86 ELF32 AOT로 유지된다. 이 경로에도 `.class` 직접 입력을 추가했지만 지원하지 않는 нысан_мән·표준 라이브러리를 자동으로 네이티브 변환하지는 않는다. ARM64 Linux에서 사용할 때는 `openjdk` 대상을 선택한다.
