# engos 기능 대응표

이 표는 기존 `verouderd_bron/`의 object_WAARDE grondslag JVM 관리 커널을 설명한다. 새 `compiler/`와 `os/`는 별도 제한형 네이티브 구현이며 [werkelijk_gegevens machineopstart 기능과 grenswaarde](../os/LEESMIJ_eb81d7d9.md)를 따로 기록한다.

## Java 관리 laag_WAARDE implementatie isVoltooid

| engos regio_WAARDE | JCuwOS implementatie |
|---|---|
| memorymanager, phymem | `Geheugen_Manager` uitlijnen_WAARDE toewijzen_Opslag·versie_Opslag·병합 |
| paging, virtmem | `Paginabeheer` ADRES ADRES_regio·page_WAARDE Verbinden·COW·개인 Schrijven |
| gdt, tss | `GlobaleDescriptortabel`, `taak_Status_segment` |
| interrupt | `IRQ_Manager` register_invoer·inschakelen·verdelen_WAARDE |
| process, scheduler, thread | `Proces_WAARDE`, `Planner` PID·fork·wait·Status_WAARDE switch_MODUS |
| systemcall/POSIX 1단계 | Lezen·Schrijven·Openen·Sluiten·seek·dup·fcntl·toegang_invoer·작업목록·gebruikersruimte/무리 ID·synchroniseren·brk·fork·wait·exec·stat·uname 의미 |
| ATA | `ATAInterface` 512바이트 sectie_WAARDE Lezen·Schrijven |
| MSDOS partition | `primaire_partitie_tabel` MBR 검증과 네 invoer_WAARDE_962f286b parseren_WAARDE |
| FAT 공개 bestand laag_WAARDE | `bestandssysteem`, `tabelMetBestandsdescriptoren` Lezen 전용 파일과 과정별 FD |
| ELF | ELF32 Controles, sectie_WAARDE clip Controles, 적재, NOBITS nul_operand initialiseren, starten ADRES·parameter_argument·omgeving 반영 |
| keyboard, mouse | `invoer_Manager`의 손실 계수 declaraties Gebeurtenis 대기열 |
| timer | `Klok` 틱과 TIJD_WAARDE CONVERTEREN_WAARDE |
| PCI | `accessoire_bus_Manager` 검색 결과와 mobiel_WAARDE selectie_WAARDE |
| VGA/text mode | `teken_weergeven` 80x25 출력과 스크롤 |
| Ethernet/ARP/IPv4/ICMP/UDP/TCP | `net_Hulpprogramma_s`, `netwerklaag` frame_INDEX Controles·controlesom·contractwaarde/hardware_poort verdelen_WAARDE |

## 기존 object_WAARDE grondslag 관리 kernel_WAARDE 전체를 부팅하기 위해 남은 Verbinden

Volgende_item 항목은 Java 문법만으로 실행할 nummer 없는 CPU/mobiel_WAARDE 동작이므로 관리 계층과 별도로 AOT 런타임에 연결해야 한다.

- Multiboot beginpunt_WAARDE, CR0/CR2/CR3/CR4, IDT 적재, `iret`, x86 context_WAARDE Store_WAARDE
- werkelijk_gegevens PIC/PIT/PS2/ATA/PCI hardware_poort 및 AMD PCnet DMA lus_WAARDE
- Java object_WAARDE·MATRIX_WAARDE koppelindeling, uitzondering, statisch_WAARDE initialiseren, 가비지 수집기
- 컴파일된 Java 메서드를 freestanding i386 기계어로 바꾸는 AOT fase_WAARDE
- FAT 디스크 구역을 werkelijk_gegevens ATA 장치와 연결하는 I_O 접착 laag_WAARDE

bovenwaarde 관리 계층은 engos 기능의 Java 관리 구현과 host 검증판이다. 별도 `os/`에서는 제한형 AOT, Multiboot beginpunt_WAARDE, statisch_WAARDE initialiseren·geheel_getal MATRIX_WAARDE, VGA/seriëleWaarde/PS2, Opdrachtvertolker, gebruikersruimte ELF/ring 3/시스템 roepAan, RTL8139/ARP/IPv4/UDP를 연결해 QEMU 부팅과 host 루프백 패킷 왕복을 검증했다. bovenwaarde 표의 object_WAARDE grondslag 관리 기능 전체나 VirtualBox 네트워크 실행까지 검증했다는 뜻은 아니다.
