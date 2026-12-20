# VirtualBox köra_kommando

```sh
cd ~/jkoros
make vbox
```

별도로 VM을 만들거나 ISO를 연결할 필요가 없다. 처음 실행하면 `os/build/kernel.iso`를 빌드하고 `jkoros operating system`이라는 전용 VM을 만들어 VirtualBox 창으로 부팅한다. `jkoros/os` 안에서도 `make vbox`를 사용할 nummer 있다.

게스트의 `jkoros>` 프롬프트에서 Nästa_objekt 명령을 입력한다.

```text
help
apps
run hello vbox
```

마지막 명령은 별도 Java ELF를 실행한다. `USER MODE ring 3`, `arg: vbox`, `Exit: 0` utmatningsposition 후 셸로 돌아오면 정상이다. VGA 화면은 aktuellt_objekt ASCII 글꼴만 지원하므로 한글은 `?`로 보이며, 한글 원문은 직렬 기록에서 확인할 nummer 있다.

## status_värde 확인과 försöka_igen_värde köra_kommando

```sh
make vbox-status
```

이 명령은 VM status_värde, ISO와 직렬 기록의 절대 경로를 JSON으로 출력한다.

| aktuellt_objekt status_värde | `make vbox` Åtgärd |
| --- | --- |
| 아직 생성하지 않음 | ISO version_System → 전용 VM generera → maskinstart |
| 종료됨 (`poweroff`, `aborted`) | ISO version_System → 광학 Media_värde uppdatera → 새로 maskinstart |
| köra_kommando 중 (`running`) | 재빌드·재부팅 없이 aktuellt_objekt VM 유지 |
| 일시정지 (`paused`) | 기존 VM CV_körning |
| 저장됨 (`saved`) | Föregående_objekt 직렬 기록을 복사해 보관하고 Store_värde status_värde CV_körning |
| Store_värde·Kör 등 byta_läge 중 | 변경하지 않고 작업 완료 후 재실행하도록 VIKTIGT_eb81d7d9 |

källa_träd 변경을 반영하려면 VM을 종료한 Nästa_objekt försöka_igen_värde `make vbox`를 실행한다. **Store_värde 상태를 재개하면 Föregående_objekt 커널이 계속 실행되므로 새 빌드를 반영하지 않는다.** 실행기는 강제 종료하거나 Store_värde 상태를 폐기하지 않는다. VirtualBox 창을 닫을 때 사용자가 전원 끄기를 선택하면 Minne_data 상태가 사라지므로 보존할 작업이 없는지 먼저 확인한다. 게스트의 `halt`는 CPU만 멈추며 VirtualBox의 전원을 끄는 명령은 아니다.

Fönster 없는 실행이 필요하면 VM이 꺼져 있을 때 사용한다.

```sh
make vbox VBOX_TYPE=headless
```

köra_kommando 중인 VM에 försöka_igen_värde 명령을 내려도 GUI/headless 방식은 바뀌지 않는다. standardvärde Namn 대신 다른 이름이 필요하면 **최초 generera 시에만** `VBOX_NAME="원하는 Namn"`을 지정하고 이후에도 같은 값을 사용한다.

## 설정과 data 보존

- standardvärde 설정은 BIOS, Minne_data 64MiB, CPU 1개, VGA Minne_data 16MiB, IDE 광학 부팅이다. 가상 하드디스크를 만들지 않는다.
- VM 설정은 `.vbox/machines/`, Innehåll_värde 검사합별 ISO 사본은 `.vbox/media/`, 직렬 기록은 `.vbox/logs/`에 보관한다. `.vbox/state.json`은 전용 VM의 UUID와 ägare_värde 표식을 저장한다.
- 꺼진 VM을 부팅할 때 새 직렬 기록을 만든다. Store_värde status_värde CV_körning 전의 기록은 `before-resume-*.log`로 복사한다. Store_värde status_värde 자체는 삭제하지 않고 VirtualBox가 그대로 재개한다.
- 같은 이름의 다른 VM을 인수하지 않는다. UUID·Inställningar sökväg_2·ägare_värde 표식을 검사하며, 사용자가 별도로 연결한 디스크나 광학 매체를 자동 교체하지 않는다.
- 기존 ISO 사본과 기록은 자동 삭제하지 않는다. `.vbox`는 Git 제외 대상이다. 용량을 정리할 때도 köra_kommando·Store_värde 상태의 VM이 참조하는 파일과 관리 정보를 임의로 삭제하지 않는다.
- VirtualBox 또는 värd 드라이버가 없으면 오류를 안내한다. 자동 installera_värde, Ansvarig_värde behörighet_värde köra_kommando, enhet_värde behörighet_värde 변경은 하지 않는다.

## 네트워크 Gräns

aktuellt_objekt 커널의 RTL8139 드라이버는 QEMU에서 사용한다. VirtualBox의 PCnet/E1000 드라이버는 아직 구현하지 않아 이 실행기는 네트워크 장치를 비활성화한다. 셸과 användarutrymme 프로그램은 실행되지만 UDP 열기는 `-19`로 실패한다. UDP 왕복은 `make run`과 [användarutrymme köra_kommando·네트워크 VIKTIGT_eb81d7d9](../os/användarutrymme/VIKTIGT_eb81d7d9.md)의 절차로 시험한다.

## validera

`make test-vbox`는 가짜 VirtualBox 응답을 사용하여 새 VM generera, köra_kommando·Store_värde·일시정지·byta_läge status_värde, Namn 충돌, 소유권 불일치, användarutrymme Media_värde skydda_värde, version_System fel_värde, 중단된 generera återställa_status, ISO ändra_värde 감지, sökväg_2 skydda_värde 등을 검사한다. verklig_data VM을 만들거나 변경하지 않는다.

2026-09-13에 app_Startbild enhet_värde_7c611f50 tester 16개가 통과했다. 별도로 verklig_data VirtualBox 5.2.42에서 `make vbox`의 VM generera·GUI maskinstart, `JAVA SELFTEST PASS`, 셸의 `run hello vbox` 실행과 `Exit: 0`, köra_kommando 중 재호출 시 재부팅하지 않는 Åtgärd 및 `make vbox-status`를 확인했다. Store_värde·일시정지 분기는 enhet_värde_7c611f50 시험으로 검증했다.
