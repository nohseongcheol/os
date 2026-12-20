# VirtualBox Provést_příkaz

```sh
cd ~/jkoros
make vbox
```

별도로 VM을 만들거나 ISO를 연결할 필요가 없다. 처음 실행하면 `os/build/kernel.iso`를 빌드하고 `jkoros operating system`이라는 전용 VM을 만들어 VirtualBox 창으로 부팅한다. `jkoros/os` 안에서도 `make vbox`를 사용할 číslo 있다.

게스트의 `jkoros>` 프롬프트에서 Další_zboží 명령을 입력한다.

```text
help
apps
run hello vbox
```

마지막 명령은 별도 Java ELF를 실행한다. `USER MODE ring 3`, `arg: vbox`, `Exit: 0` výstupní_pozice 후 셸로 돌아오면 정상이다. VGA 화면은 dobrá_zboží ASCII 글꼴만 지원하므로 한글은 `?`로 보이며, 한글 원문은 직렬 기록에서 확인할 číslo 있다.

## Stav_HODNOTA 확인과 zkusit_znovu_HODNOTA Provést_příkaz

```sh
make vbox-status
```

이 명령은 VM Stav_HODNOTA, ISO와 직렬 기록의 절대 경로를 JSON으로 출력한다.

| dobrá_zboží Stav_HODNOTA | `make vbox` Akce |
| --- | --- |
| 아직 생성하지 않음 | ISO BLD_Systém → 전용 VM generovat → spuštění_stroje |
| 종료됨 (`poweroff`, `aborted`) | ISO BLD_Systém → 광학 média_HODNOTA aktualizovat → 새로 spuštění_stroje |
| Provést_příkaz 중 (`running`) | 재빌드·재부팅 없이 dobrá_zboží VM 유지 |
| 일시정지 (`paused`) | 기존 VM pokračovat_spuštění |
| 저장됨 (`saved`) | Předchozí_zboží 직렬 기록을 복사해 보관하고 Store_HODNOTA Stav_HODNOTA pokračovat_spuštění |
| Store_HODNOTA·Spustit_2 등 SWITCH_MODE 중 | 변경하지 않고 작업 완료 후 재실행하도록 안내 |

zdroj_strom 변경을 반영하려면 VM을 종료한 Další_zboží zkusit_znovu_HODNOTA `make vbox`를 실행한다. **Store_HODNOTA 상태를 재개하면 Předchozí_zboží 커널이 Pokračovat 실행되므로 새 빌드를 반영하지 않는다.** 실행기는 강제 종료하거나 Store_HODNOTA 상태를 폐기하지 않는다. VirtualBox 창을 닫을 때 사용자가 전원 끄기를 선택하면 Paměť_data 상태가 사라지므로 보존할 작업이 없는지 먼저 확인한다. 게스트의 `halt`는 CPU만 멈추며 VirtualBox의 전원을 끄는 명령은 아니다.

Okno 없는 실행이 필요하면 VM이 꺼져 있을 때 사용한다.

```sh
make vbox VBOX_TYPE=headless
```

Provést_příkaz 중인 VM에 zkusit_znovu_HODNOTA 명령을 내려도 GUI/headless 방식은 바뀌지 않는다. výchozí_hodnota Název 대신 다른 이름이 필요하면 **최초 generovat 시에만** `VBOX_NAME="원하는 Název"`을 지정하고 이후에도 같은 값을 사용한다.

## 설정과 data 보존

- výchozí_hodnota 설정은 BIOS, Paměť_data 64MiB, CPU 1개, VGA Paměť_data 16MiB, IDE 광학 부팅이다. 가상 하드디스크를 만들지 않는다.
- VM 설정은 `.vbox/machines/`, Obsah_HODNOTA 검사합별 ISO 사본은 `.vbox/media/`, 직렬 기록은 `.vbox/logs/`에 보관한다. `.vbox/state.json`은 전용 VM의 UUID와 vlastník_HODNOTA 표식을 저장한다.
- 꺼진 VM을 부팅할 때 새 직렬 기록을 만든다. Store_HODNOTA Stav_HODNOTA pokračovat_spuštění 전의 기록은 `before-resume-*.log`로 복사한다. Store_HODNOTA Stav_HODNOTA 자체는 삭제하지 않고 VirtualBox가 그대로 재개한다.
- 같은 이름의 다른 VM을 인수하지 않는다. UUID·Nastavení cesta_2·vlastník_HODNOTA 표식을 검사하며, 사용자가 별도로 연결한 디스크나 광학 매체를 자동 교체하지 않는다.
- 기존 ISO 사본과 기록은 자동 삭제하지 않는다. `.vbox`는 Git 제외 대상이다. 용량을 정리할 때도 Provést_příkaz·Store_HODNOTA 상태의 VM이 참조하는 파일과 관리 정보를 임의로 삭제하지 않는다.
- VirtualBox 또는 hostit 드라이버가 없으면 오류를 안내한다. 자동 instalovat_HODNOTA, Správce_HODNOTA oprávnění_HODNOTA Provést_příkaz, mobilní_HODNOTA oprávnění_HODNOTA 변경은 하지 않는다.

## 네트워크 Limit

dobrá_zboží 커널의 RTL8139 드라이버는 QEMU에서 사용한다. VirtualBox의 PCnet/E1000 드라이버는 아직 구현하지 않아 이 실행기는 네트워크 장치를 비활성화한다. 셸과 uživatelský_prostor 프로그램은 실행되지만 UDP 열기는 `-19`로 실패한다. UDP 왕복은 `make run`과 [uživatelský_prostor Provést_příkaz·네트워크 안내](../os/uživatelský_prostor/안내.md)의 절차로 시험한다.

## ověřit_5fb2b747

`make test-vbox`는 가짜 VirtualBox 응답을 사용하여 새 VM generovat, Provést_příkaz·Store_HODNOTA·일시정지·SWITCH_MODE Stav_HODNOTA, Název 충돌, 소유권 불일치, uživatelský_prostor média_HODNOTA chránit_HODNOTA, BLD_Systém selhání_HODNOTA, 중단된 generovat zotavit_Stav, ISO změnit_HODNOTA 감지, cesta_2 chránit_HODNOTA 등을 검사한다. skutečný_data VM을 만들거나 변경하지 않는다.

2026-09-13에 program_Launcher lekce_HODNOTA zkoušky 16개가 통과했다. 별도로 skutečný_data VirtualBox 5.2.42에서 `make vbox`의 VM generovat·GUI spuštění_stroje, `JAVA SELFTEST PASS`, 셸의 `run hello vbox` 실행과 `Exit: 0`, Provést_příkaz 중 재호출 시 재부팅하지 않는 Akce 및 `make vbox-status`를 확인했다. Store_HODNOTA·일시정지 분기는 lekce_HODNOTA 시험으로 검증했다.
