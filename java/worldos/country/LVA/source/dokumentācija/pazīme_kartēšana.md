# engos 기능 대응표

이 표는 기존 `mantots_avots/`의 objekts_VALUE 기반 JVM 관리 커널을 설명한다. 새 `compiler/`와 `os/`는 별도 제한형 네이티브 구현이며 [faktisks_dati 부팅 기능과 한계](../os/fails_Lasi_mani_eb81d7d9.md)를 따로 기록한다.

## Java 관리 slānis_VALUE 구현 완료

| engos reģions_VALUE | JLvaOS 구현 |
|---|---|
| memorymanager, phymem | `기억공간관리자` līdzināt_VALUE piešķirt_Krātuve·izlaist_Krātuve·병합 |
| paging, virtmem | `쪽관리자` adrese adrese_reģions·lapa_VALUE Savienoties·COW·개인 Rakstīt |
| gdt, tss | `전역서술자표`, `uzdevums_Statuss_segments` |
| interrupt | `개입중단관리자` reģistrs_ievade·ieslēgt·izplatīt_VALUE |
| process, scheduler, thread | `Process_VALUE`, `plānotājs` PID·fork·wait·Statuss_VALUE SWITCH_MODE |
| systemcall/POSIX 1단계 | Lasīt·Rakstīt·Atvērt·Aizvērt·seek·dup·fcntl·piekļūt_ievade·작업목록·lietotājs/무리 ID·sinhronizēt·brk·fork·wait·exec·stat·uname 의미 |
| ATA | `고급기술결합장치` 512바이트 sadaļa_VALUE Lasīt·Rakstīt |
| MSDOS partition | `primārais_nodalījums_tabula` MBR 검증과 네 ievade_VALUE parsēt_VALUE |
| FAT 공개 Fails slānis_VALUE | `failu_sistēma`, `파일서술자표` Lasīt 전용 파일과 과정별 FD |
| ELF | ELF32 검사, sadaļa_VALUE klips 검사, 적재, NOBITS nulle_operands 초기화, Palaist adrese·parametrs_arg·Vide 반영 |
| keyboard, mouse | `입력관리자`의 손실 계수 포함 Notikums 대기열 |
| timer | `Pulkstenis` 틱과 TIME_VALUE CONVERT_VALUE |
| PCI | `주변장치연결관리자` 검색 결과와 ierīce_VALUE atlase_VALUE |
| VGA/text mode | `rakstzīme_rādīt` 80x25 출력과 스크롤 |
| Ethernet/ARP/IPv4/ICMP/UDP/TCP | `tīkls_Rīki`, `tīkla_slānis` kadrs_INDEX 검사·kontrolsumma·līguma_vērtība/포트 izplatīt_VALUE |

## 기존 objekts_VALUE 기반 관리 kodols_VALUE 전체를 부팅하기 위해 남은 Savienoties

Tālāk_krājums 항목은 Java 문법만으로 실행할 numurs 없는 CPU/ierīce_VALUE 동작이므로 관리 계층과 별도로 AOT 런타임에 연결해야 한다.

- Multiboot ieejas_punkts_VALUE, CR0/CR2/CR3/CR4, IDT 적재, `iret`, x86 konteksts_VALUE Store_VALUE
- faktisks_dati PIC/PIT/PS2/ATA/PCI 포트 및 AMD PCnet DMA Loop_VALUE
- Java objekts_VALUE·ARRAY_VALUE Saite_shēma, izņēmums, Statisks 초기화, 가비지 수집기
- 컴파일된 Java 메서드를 freestanding i386 기계어로 바꾸는 AOT posms_VALUE
- FAT 디스크 구역을 faktisks_dati ATA 장치와 연결하는 ievadizvade 접착 slānis_VALUE

Augšā 관리 계층은 engos 기능의 Java 관리 구현과 viesot 검증판이다. 별도 `os/`에서는 제한형 AOT, Multiboot ieejas_punkts_VALUE, Statisks 초기화·vesels_skaitlis ARRAY_VALUE, VGA/직렬/PS2, 명령해석기, lietotājs ELF/ring 3/시스템 호출, RTL8139/ARP/IPv4/UDP를 연결해 QEMU 부팅과 viesot 루프백 패킷 왕복을 검증했다. Augšā 표의 objekts_VALUE 기반 관리 기능 전체나 VirtualBox datortīkls 실행까지 검증했다는 뜻은 아니다.
