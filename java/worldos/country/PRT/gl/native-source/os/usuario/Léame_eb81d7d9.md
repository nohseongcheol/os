# 셸에서 실행하는 usuario 프로그램과 UDP

게스트에서 일반적인 `main(String[] args)` 형식의 소스를 직접 작성하고 컴파일하려면 [제한형 Java desenvolvemento Ambiente Léame_eb81d7d9](../../documentación/자바개발환경.md)를 참고한다. 아래의 네이티브 ELF 개발과 별도로 `javac FILE.java`, `java CLASS`를 제공한다.

## 바로 executar_comando

hospedar Terminal 1:

```sh
cd /home/user/jkoros
python3 os/Ferramentas/eco_datos.py --port 9000
```

이 서버는 `127.0.0.1`에만 바인딩한다. externo_VALOR 연결을 받도록 방화벽이나 포트 전달을 변경하지 않는다. Ctrl+C로 종료한다.

hospedar Terminal 2:

```sh
cd /home/user/jkoros
make run
```

게스트의 `jkoros>` 프롬프트에 Entrada:

```text
apps
run hello first second
net
run netcheck
run udp 10.0.2.2 9000 hello
run stress 9000
```

- `hello`: 독립 Java ELF 실행과 real_datos CPU permiso_VALOR `ring 3`, Argumentos Saída.
- `netcheck`: porto_VALOR 중복, 잘못된 agarradoira_VALOR/punteiro/duración_VALOR, 비차단 받기와 hora_VALOR 초과 verificar.
- `udp`: IPv4 ENDEREZO·destino_VALOR porto_VALOR·한 Word_VALOR 메시지를 받아 UDP로 보내고 같은 응답을 verificar. `UDP ECHO PASS`, `Exit: 0`이면 éxito.
- `stress`: hospedar `10.0.2.2`의 Asignar_VALOR 창구와 1,023/1,024바이트 데이터그램을 24회 왕복. 수신 Loop_VALOR 경계를 여러 번 지난다.

`make run`/`run-gui`는 `-netdev user,id=net0 -device rtl8139,netdev=net0`을 사용한다. ao_corrente_elemento 주소는 게스트 `10.0.2.15/24`, pasarela_VALOR `10.0.2.2`로 고정돼 있다. QEMU usuario 네트워크의 hospedar acceso_introdución 주소를 사용한 예제다. 다른 네트워크 설정에는 맞춰 수정해야 하며 자동 DHCP는 없다. NIC 없이 실행하려면 `make -C os run NET_ARGS='-net none'`을 사용한다. 이때 apl_f5044b9b 실행은 되지만 UDP 열기는 `-19`로 실패한다.

## 새 Java apl_f5044b9b Anexar_introdución

`exemplo/내프로그램.java`를 Seguinte_elemento 형식으로 만든다. 진입점은 Argumentos 없는 `static int` 또는 `static void` 함수다. 인수는 usuario API로 조회한다.

```java
public final class 내프로그램 {
    public static int Executar_2() {
        usuario.Escritura("My program is running in user mode.\n");
        return 0;
    }
}
```

`os/usuario/apl_f5044b9b.mk`에 추가한다.

```make
APP_NAMES += mine
APP_SOURCE_mine := usuario/exemplo/내프로그램.java
APP_ENTRY_mine := 내프로그램.Executar_2
```

여러 Java 파일을 쓰면 `APP_SOURCE_mine`에 공백으로 모두 나열한다. `usuario/declaración/usuario.java`는 자동으로 함께 컴파일한다.

```sh
cd /home/user/jkoros
make iso
make run
```

새로 부팅한 셸에서 `run mine`을 실행한다. 이미 executar_comando 중인 VM에는 compilar_sistema 결과가 자동 반영되지 않는다. apl_f5044b9b 이름은 ao_corrente_elemento 셸의 ASCII Entrada 제한에 맞춘 1~15자의 소문자 이름이며 Java Clase_VALOR·FUNCIÓN_VALOR·변수에는 한국어를 쓴다. máximo 32개 apl_f5044b9b, 한 executar_comando 파일은 máximo 2MiB다.

독립 ELF만 컴파일할 수도 있다.

```sh
cd /home/user/jkoros
python3 compiler/Compilador.py --target user --entry 인사.Executar_2 \
    -o os/build/apps/hello.elf os/usuario/declaración/usuario.java os/usuario/exemplo/인사.java
```

`--target user`는 **jkoros 전용 ABI**다. Linux 대상과 시스템 호출 번호가 다르므로 hospedar 터미널에서 직접 실행하면 안 된다. `.class`는 별도 `java CLASS` 명령의 soporte_VALOR clip 안에서 실행한다. `.jar`와 일반 Linux executar_comando 파일은 지원하지 않는다.

## usuario 네트워크 API

선언은 `declaración/usuario.java`에 있다. `enviar_datos`/`자료받기`의 `int[]` elemento_elemento 한 개는 byte_VALOR un(0~255)를 나타낸다. 한 데이터그램의 máximo datos 길이는 1,024바이트다.

```java
int agarradoira_VALOR = usuario.abrir_Rede(0); // 0: 임시 local_Ámbito UDP porto_VALOR 자동 selección_VALOR
int[] datos = new int[32];
datos[0] = 'H'; datos[1] = 'i';
int 보낸길이 = usuario.enviar_datos(agarradoira_VALOR, 0x0a000202, 9000, datos, 2);
int RECIBIDO_duración = usuario.자료받기(agarradoira_VALOR, datos, 1500);
usuario.peche_Rede(agarradoira_VALOR);
```

real_datos 프로그램에서는 Abrir·enviar·받기의 Negativa 반환값을 각각 검사한다. 완성된 예제는 `exemplo/자료통신.java`에 있다. `자료받기`의 agarda_VALOR 시간은 0~2,000밀리초이며 0은 즉시 반환이다. 받은 데이터그램이 배열보다 크면 해당 데이터그램을 버리고 `-90`을 반환한다. 창구당 수신 대기열은 한 개뿐이므로 Anexar_introdución 도착분은 버린다. `보낸주소`와 `보낸창구`로 마지막으로 받은 상대를 조회한다.

| 반환값 | 의미 |
| --- | --- |
| 0 이상 | agarradoira_VALOR·Proceso_VALOR_introdución duración_VALOR·éxito 등 해당 함수의 RESULTANTE |
| -5 | dispositivo_VALOR enviar_VALOR erro_VALOR |
| -9 | 잘못되었거나 닫힌 comunicación agarradoira_VALOR |
| -11 | 비차단 받기에서 도착한 datos 없음 |
| -14 | usuario punteiro/MATRIZ_VALOR clip ERRO |
| -19 | soporte_VALOR NIC 없음 |
| -22 | porto_VALOR/agarda_VALOR hora_VALOR/Argumentos VALOR ERRO |
| -24 | 열린 Rede_porto 4개 한도 |
| -38 | 알 수 없는 시스템 호출 |
| -90 | datos 또는 수신 MATRIZ_VALOR Tamaño 문제 |
| -98 | local_Ámbito porto_VALOR ÍNDICE 중복 |
| -101 | 지원하지 않는 destino_VALOR ENDEREZO |
| -110 | ARP·dispositivo_VALOR·수신 hora_VALOR 초과 |

IP 주소는 상위 바이트부터 표기한 32비트 값이다. `10.0.2.2`는 `0x0a000202`이다. 주소를 반환하는 함수는 codificación_VALOR 있는 Java `int`의 bit_VALOR 패턴을 사용하므로 상위 비트가 1인 정상 IP 주소가 음수로 보일 수 있다. 단순히 모든 API 반환값의 부호를 오류로 판단하면 안 된다.

## executar_comando 경계와 시스템 호출

```text
shell run → JKAP에서 ELF validar·적재 → ring 3 usuario apl_f5044b9b
                                 ↓ int 0x80
                      punteiro 검사 → Java kernel_VALOR API → RTL8139/UDP
                                 ↓ saír_apl·excepción·hora_VALOR 초과
                                shell 복귀
```

시스템 호출 레지스터는 `EAX=ÍNDICE`, `EBX,ECX,EDX,ESI,EDI=Argumentos`, `EAX=RESULTANTE`다. Java 호출 스택 ABI는 컴파일러가 usuario 스텁에서 이 형식으로 바꾼다. C의 POSIX/JNI ABI가 아니다.

| ÍNDICE | 호출 |
| --- | --- |
| 0 | saír_apl(Estado_VALOR CÓDIGO_VALOR) — Executar_2/ERRO 런타임에서 사용 |
| 1 | cadea_VALOR Escritura |
| 2 / 3 | Argumentos elemento_CONTAR / Argumentos cadea_VALOR ENDEREZO |
| 10 | UDP Abrir |
| 11 | UDP enviar(agarradoira_VALOR, IP, destino_VALOR porto_VALOR, MATRIZ_VALOR ENDEREZO, duración_VALOR) |
| 12 | UDP 받기(agarradoira_VALOR, MATRIZ_VALOR ENDEREZO, Límite milisegundo) |
| 13 | UDP Pechar |
| 14 | local_Ámbito IP ENDEREZO |
| 15 / 16 | 마지막 punto_VALOR IP / UDP porto_VALOR |
| 20 | RAM Ficheiro Lectura(Nome int[] ENDEREZO, Saída int[] ENDEREZO) |
| 21 | RAM Ficheiro Escritura(Nome int[] ENDEREZO, Entrada int[] ENDEREZO, byte_VALOR duración_VALOR) |
| 22 | UTF-16 CÓDIGO_VALOR lección_VALOR 문자 Saída(0~65535) |

Ficheiro API는 `usuario.파일읽기(int[] Nome, int[] datos)`와 `usuario.escribir_Ficheiro(int[] Nome, int[] datos, int duración_VALOR)`다. 이름은 ASCII CÓDIGO_VALOR MATRIZ_VALOR(máximo 64칸, 0 saír_apl 또는 MATRIZ_VALOR 끝), datos elemento_elemento 하나는 한 바이트다. 반환값은 읽거나 쓴 길이이며 Ficheiro 없음 `-2`, punteiro ERRO `-14`, Nome/duración_VALOR ERRO `-22`, Ficheiro 슬롯 부족 `-28`, Tamaño 초과 `-90`을 반환한다. 쓰기는 validar 후 Ficheiro 전체를 대체한다. `usuario.escribir_carácter_VALOR(int)`는 문자를 단말에 출력한다. Java 프로그램의 일반 `java.io` 구현은 아니다.

`실행권한()`은 시스템 호출이 아니라 usuario 모드에서 CS의 하위 비트를 직접 읽으므로 real_datos executar_comando 권한을 확인한다. kernel_VALOR 포트 접근용 `dispositivo_VALOR` native 함수는 usuario obxectivo_VALOR 컴파일에서 거부한다. ELF에 직접 특권 명령을 넣더라도 CPU가 차단한다.

## 범위와 Límite

- 한 번에 한 프로그램만 실행하며 완료 후 셸로 돌아온다. 백그라운드 executar_comando, 파이프, 프로세스 간 통신은 없다. executar_comando 파일은 커널의 Lectura 전용 JKAP 묶음에서 적재한다. datos 파일에는 주기억 파일체계와 전용 IDE 보존 형식이 있다.
- usuario 가상 ENDEREZO `0x04000000..0x043fffff`를 물리 8~12MiB에 연결한다. executar_comando 영상은 frontal_VALOR 2MiB, 인수는 `0x04300000`부터, 스택은 영역 끝에서 시작한다. kernel_VALOR identity 페이지는 supervisor 전용이다.
- 실행마다 4MiB usuario 영역을 비우고 Ficheiro 구역을 복사해 BSS·MATRIZ_VALOR 영역을 초기화한다. usuario GC는 없지만 saír_apl 후 Seguinte_elemento executar_comando 때 영역을 재사용한다. 인수는 공백으로 분리한 máximo 16개이며 Cita/이스케이프 파싱은 없다.
- usuario 페이지의 CÓDIGO_VALOR/datos 분리 Lectura 전용 Configuración, NX, 스택 guard, ASLR은 아직 없다. 커널과 usuario Memoria_datos·포트 permiso_VALOR 경계를 구현한 초기판이지 보안 인증된 샌드박스는 아니다.
- PIT 100Hz로 약 3초 executar_comando 상한을 두며 hora_VALOR 초과는 `Exit: 124`다. usuario CPU 예외는 `128 + excepción ÍNDICE`(페이지 ERRO 142, 특권 위반 141), Java MATRIZ_VALOR/계산 오류는 101~105다. kernel_VALOR 오류까지 복구하는 구조는 아니다.
- 네트워크는 PCI bus 0/function 0의 RTL8139, estático_VALOR IPv4, ARP, UDP만 지원한다. NIC는 폴링하고 송신은 동기식이다. IPv4 단편 재조립·TCP·DNS·DHCP·IPv6·HTTP·TLS·일반 `java.net`은 미지원이다. IPv4 UDP suma_de_comprobación 0은 규약에 따라 허용하고, 그 외 UDP/IP 검사합과 길이는 검증한다.
- usuario executar_comando·네트워크·protexer_VALOR fronteira 전체 시험은 QEMU에서 수행했다. VirtualBox에서도 `make vbox`로 부팅과 `run hello vbox`의 ring 3 executar_comando·정상 종료를 확인했다. VirtualBox PCnet/E1000용 드라이버는 없어 그 환경의 네트워크는 지원하지 않는다.

## validar 근거

`make test`는 Compilador 14개 시험, Java 패킷 condición 2,201개 검사, 기존 shell ELF/ISO 부팅 시험, usuario ELF/real_datos UDP/protexer_VALOR fronteira 시험을 실행한다. 네트워크 시험은 루프백 서버가 받은 자료의 duración_VALOR·해시까지 `os/build/사용자통신시험.json`에 기록한다. 시험용 손상된 ELF·특권 Orde·무한 sprint_VALOR 프로그램은 임시 묶음에만 넣으며 배포용 `apps` 목록에는 넣지 않는다.

참고한 일차 datos: [Intel 시스템 프로그래밍 명세](https://www.intel.com/content/www/us/en/developer/articles/technical/intel-sdm.html), [QEMU RTL8139 구현](https://github.com/qemu/qemu/blob/master/hw/net/rtl8139.c), [QEMU 네트워크 Léame_eb81d7d9](https://www.qemu.org/docs/master/system/devices/net.html), [IPv4 RFC 791](https://www.rfc-editor.org/rfc/rfc791), [ARP RFC 826](https://www.rfc-editor.org/rfc/rfc826), [UDP RFC 768](https://www.rfc-editor.org/rfc/rfc768).
