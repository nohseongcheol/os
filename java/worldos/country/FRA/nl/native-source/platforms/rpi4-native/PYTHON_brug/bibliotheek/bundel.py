"""Eigen 커널용 제한형 pip. PyPI의 작은 순수 Python 소스를 host 중계로 설치한다."""
import sys
import json
import hashlib
import gc
import jkoros as besturingssysteem

Lijst_pad = "/lib/.pip.json"


def vingerafdrukwaarde(gegevens):
    return "".join("%02x" % WAARDE for WAARDE in hashlib.sha256(gegevens).digest())


def leesLijst():
    if besturingssysteem.path_kind(Lijst_pad) == 0:
        return {}
    return json.loads(besturingssysteem.read(Lijst_pad).decode("utf-8"))


def schrijven_LOG(pad, gegevens):
    if besturingssysteem.write(pad, gegevens) != len(gegevens):
        raise OSError(28)


def cheque_pad(pad):
    if not isinstance(pad, str) or not pad.endswith(".py"):
        raise ValueError("Python 소스만 설치할 nummer 있습니다.")
    if any(deelwaarde in ("", ".", "..") or deelwaarde.startswith(".") for deelwaarde in pad.split("/")):
        raise ValueError("허용하지 않는 bundel pad")
    if "\\" in pad or any(ord(teken_WAARDE) < 32 or ord(teken_WAARDE) == 127 for teken_WAARDE in pad):
        raise ValueError("잘못된 pad Tekens")
    resultaat = "/lib/" + pad
    if len(resultaat.encode("utf-8")) > 63 or pad in ("Nederlands.py", "bundel.py"):
        raise ValueError("bundel 경로가 너무 길거나 standaardwaarde 라이브러리와 겹칩니다.")
    return resultaat


class ontvangen_Stream:
    def __init__(eigenWaarde, eindpunt):
        eigenWaarde.eindpunt = eindpunt
        eigenWaarde.resterendeGegevens = b""
        eigenWaarde.starten = besturingssysteem.ticks_ms()

    def leesExact(eigenWaarde, tijdsduur_WAARDE):
        gegevens = bytearray()
        while len(gegevens) < tijdsduur_WAARDE:
            if besturingssysteem.ticks_ms() - eigenWaarde.starten > 90000:
                raise ValueError("bundel doorgiftewaarde reactie TIJD_WAARDE 초과")
            if not eigenWaarde.resterendeGegevens:
                try:
                    eigenWaarde.resterendeGegevens = besturingssysteem.tcp_read(eigenWaarde.eindpunt, 512)
                except OSError as fout:
                    if fout.args[0] != 11:
                        raise
                    besturingssysteem.sleep_ms(10)
                    continue
                if not eigenWaarde.resterendeGegevens:
                    raise ValueError("bundel 전송이 중간에 끝났습니다.")
            item_AANTAL = min(tijdsduur_WAARDE - len(gegevens), len(eigenWaarde.resterendeGegevens))
            gegevens.extend(eigenWaarde.resterendeGegevens[:item_AANTAL])
            eigenWaarde.resterendeGegevens = eigenWaarde.resterendeGegevens[item_AANTAL:]
            besturingssysteem.sleep_ms(0)
        return bytes(gegevens)


def download(aanvraag, poortnummer):
    if len(aanvraag) > 96 or any(teken_WAARDE not in "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789._-=" for teken_WAARDE in aanvraag):
        raise ValueError("사용법: pip install Naam 또는 Naam==버전")
    eindpunt = besturingssysteem.tcp_open()
    try:
        starten = besturingssysteem.ticks_ms()
        while True:
            try:
                besturingssysteem.tcp_connect(eindpunt, "10.0.2.2", poortnummer)
                break
            except OSError as fout:
                if fout.args[0] not in (11, 115) or besturingssysteem.ticks_ms() - starten > 5000:
                    raise ValueError("bundel doorgiftewaarde Verbinden fout_WAARDE: 호스트에서 --network --pip로 실행하십시오.")
                besturingssysteem.sleep_ms(10)
        gegevens = (aanvraag + "\n").encode()
        while gegevens:
            try:
                item_AANTAL = besturingssysteem.tcp_write(eindpunt, gegevens)
                if not item_AANTAL:
                    raise ValueError("bundel aanvraag transfer_WAARDE fout_WAARDE")
                gegevens = gegevens[item_AANTAL:]
            except OSError as fout:
                if fout.args[0] != 11:
                    raise
                besturingssysteem.sleep_ms(10)
                if besturingssysteem.ticks_ms() - starten > 10000:
                    raise ValueError("bundel aanvraag transfer_WAARDE TIJD_WAARDE 초과")
        Stream_WAARDE = ontvangen_Stream(eindpunt)
        kop_WAARDE = Stream_WAARDE.leesExact(8)
        if kop_WAARDE[:4] != b"JKP1":
            raise ValueError("bundel transfer_WAARDE contractwaarde 불일치")
        tijdsduur_WAARDE = (kop_WAARDE[4] << 24) | (kop_WAARDE[5] << 16) | (kop_WAARDE[6] << 8) | kop_WAARDE[7]
        if tijdsduur_WAARDE > 8192:
            raise ValueError("bundel 명세가 너무 큽니다.")
        specificatie = json.loads(Stream_WAARDE.leesExact(tijdsduur_WAARDE).decode())
        if "error" in specificatie:
            raise ValueError(specificatie["error"])
        if not 1 <= len(specificatie["files"]) <= 16:
            raise ValueError("꾸러미당 bron_structuur 파일은 1~16개여야 합니다.")
        if sum(invoer_WAARDE_962f286b["size"] for invoer_WAARDE_962f286b in specificatie["files"]) > 65536:
            raise ValueError("bundel bron_structuur 합계는 64 KiB 이하여야 합니다.")
        bestandsvermeldingen = {}
        for invoer_WAARDE_962f286b in specificatie["files"]:
            pad = cheque_pad(invoer_WAARDE_962f286b["path"])
            if pad in bestandsvermeldingen or not 0 <= invoer_WAARDE_962f286b["size"] <= 16384:
                raise ValueError("중복 pad 또는 bestand Grootte 초과")
            gegevens = Stream_WAARDE.leesExact(invoer_WAARDE_962f286b["size"])
            if vingerafdrukwaarde(gegevens) != invoer_WAARDE_962f286b["sha256"]:
                raise ValueError("bundel bestand SHA-256 불일치")
            # 실행하지 않고 actueel_item MicroPython의 문법으로 먼저 검사한다.
            compile(gegevens.decode("utf-8"), pad, "exec")
            bestandsvermeldingen[pad] = gegevens
            gc.collect()
        return specificatie, bestandsvermeldingen
    finally:
        besturingssysteem.udp_close(eindpunt)


def installeren_WAARDE(aanvraag, poortnummer):
    print("bundel download:", aanvraag)
    specificatie, bestandsvermeldingen = download(aanvraag, poortnummer)
    invoer_Lijst_f07b3200 = leesLijst()
    Naam = specificatie["name"]
    if Naam in invoer_Lijst_f07b3200:
        if invoer_Lijst_f07b3200[Naam]["version"] == specificatie["version"]:
            for pad, vingerafdrukgegevens in invoer_Lijst_f07b3200[Naam]["files"].items():
                if besturingssysteem.path_kind(pad) != 1 or vingerafdrukwaarde(besturingssysteem.read(pad)) != vingerafdrukgegevens:
                    raise ValueError("설치된 bundel 파일이 달라졌습니다: " + pad)
            print("이미 설치됨:", Naam, specificatie["version"])
            return
        raise ValueError("다른 버전이 있습니다. pip uninstall로 제거한 BACK_WAARDE 설치하십시오.")
    for pad in bestandsvermeldingen:
        if besturingssysteem.path_kind(pad):
            raise ValueError("기존 파일을 덮어쓰지 않습니다: " + pad)
    invoer_Lijst_f07b3200[Naam] = {"version": specificatie["version"], "files": {pad: vingerafdrukwaarde(gegevens) for pad, gegevens in bestandsvermeldingen.items()}}
    nieuweLijst = json.dumps(invoer_Lijst_f07b3200).encode()
    if len(nieuweLijst) > 16384:
        raise ValueError("bundel invoer_Lijst_f07b3200 Grootte 초과")
    Vorige_Lijst = besturingssysteem.read(Lijst_pad) if besturingssysteem.path_kind(Lijst_pad) else None
    aangemaaktBestand = []
    aangemaakteMap = []
    try:
        for pad, gegevens in bestandsvermeldingen.items():
            onderdelen = pad.split("/")
            for nummer in range(2, len(onderdelen)):
                map_WAARDE = "/".join(onderdelen[:nummer])
                soort_WAARDE = besturingssysteem.path_kind(map_WAARDE)
                if soort_WAARDE == 0:
                    besturingssysteem.mkdir(map_WAARDE)
                    aangemaakteMap.append(map_WAARDE)
                elif soort_WAARDE != 2:
                    raise ValueError("map_WAARDE 경로에 파일이 있습니다: " + map_WAARDE)
            aangemaaktBestand.append(pad)
            schrijven_LOG(pad, gegevens)
        schrijven_LOG(Lijst_pad, nieuweLijst)
    except Exception:
        for pad in aangemaaktBestand:
            if besturingssysteem.path_kind(pad):
                besturingssysteem.remove(pad)
        for map_WAARDE in reversed(aangemaakteMap):
            besturingssysteem.rmdir(map_WAARDE)
        if Vorige_Lijst is not None:
            schrijven_LOG(Lijst_pad, Vorige_Lijst)
        elif besturingssysteem.path_kind(Lijst_pad):
            besturingssysteem.remove(Lijst_pad)
        raise
    print("installeren_WAARDE isVoltooid:", Naam, specificatie["version"], "→ /lib (RAM)")


def verwijderen_invoer(Naam):
    invoer_Lijst_f07b3200 = leesLijst()
    if Naam not in invoer_Lijst_f07b3200:
        raise ValueError("설치되지 않은 꾸러미입니다: " + Naam)
    for pad, vingerafdrukgegevens in invoer_Lijst_f07b3200[Naam]["files"].items():
        if besturingssysteem.path_kind(pad) != 1 or vingerafdrukwaarde(besturingssysteem.read(pad)) != vingerafdrukgegevens:
            raise ValueError("사용자가 바꾼 파일을 보존합니다: " + pad)
    for pad in invoer_Lijst_f07b3200[Naam]["files"]:
        besturingssysteem.remove(pad)
    del invoer_Lijst_f07b3200[Naam]
    schrijven_LOG(Lijst_pad, json.dumps(invoer_Lijst_f07b3200).encode())
    print("verwijderen_invoer isVoltooid:", Naam)


def starten(argumenten):
    poortnummer = 8027
    if len(argumenten) >= 2 and argumenten[-2] == "--port":
        poortnummer = int(argumenten[-1])
        argumenten = argumenten[:-2]
    if argumenten == ["list"]:
        for Naam, msinfo32_exe in leesLijst().items():
            print(Naam, msinfo32_exe["version"])
    elif len(argumenten) == 2 and argumenten[0] == "install":
        installeren_WAARDE(argumenten[1], poortnummer)
    elif len(argumenten) == 2 and argumenten[0] == "uninstall":
        verwijderen_invoer(argumenten[1])
    elif not argumenten or argumenten in (["--help"], ["--version"]):
        print("jkoros pip 1 / MicroPython bron_structuur 설치기 (PyPA pip 전체가 아님)")
        print("pip install Naam[==버전] [--port 8027] | pip list | pip uninstall Naam")
        print("host: hulpmiddelen/Uitvoeren_opdracht.py --network --pip; /lib는 재부팅 때 사라지는 RAM입니다.")
    else:
        raise ValueError("pip --help로 사용법을 확인하십시오.")


if __name__ == "__main__":
    try:
        starten(sys.argv[1:])
    except Exception as fout:
        print("bundel fout:", fout)
        sys.exit(1)
