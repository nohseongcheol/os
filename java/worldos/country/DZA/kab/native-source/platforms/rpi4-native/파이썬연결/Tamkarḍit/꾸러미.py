"""자체 커널용 제한형 pip. PyPI의 작은 순수 Python 소스를 Asneftaɣ 중계로 설치한다."""
import sys
import json
import hashlib
import gc
import jkoros as Anagraw_n_wammud

목록경로 = "/lib/.pip.json"


def 지문(자료):
    return "".join("%02x" % Azal for Azal in hashlib.sha256(자료).digest())


def 목록읽기():
    if Anagraw_n_wammud.path_kind(목록경로) == 0:
        return {}
    return json.loads(Anagraw_n_wammud.read(목록경로).decode("utf-8"))


def 기록쓰기(Abrid, 자료):
    if Anagraw_n_wammud.write(Abrid, 자료) != len(자료):
        raise OSError(28)


def 경로검사(Abrid):
    if not isinstance(Abrid, str) or not Abrid.endswith(".py"):
        raise ValueError("Python 소스만 설치할 수 있습니다.")
    if any(부분 in ("", ".", "..") or 부분.startswith(".") for 부분 in Abrid.split("/")):
        raise ValueError("허용하지 않는 꾸러미 Abrid")
    if "\\" in Abrid or any(ord(Asekkil) < 32 or ord(Asekkil) == 127 for Asekkil in Abrid):
        raise ValueError("잘못된 Abrid asekkil")
    Agmuḍ = "/lib/" + Abrid
    if len(Agmuḍ.encode("utf-8")) > 63 or Abrid in ("한국어.py", "꾸러미.py"):
        raise ValueError("꾸러미 경로가 너무 길거나 lexṣas 라이브러리와 겹칩니다.")
    return Agmuḍ


class 수신흐름:
    def __init__(자신, 종단):
        자신.종단 = 종단
        자신.남은자료 = b""
        자신.시작 = Anagraw_n_wammud.ticks_ms()

    def 정확히읽기(자신, Tanzagt):
        자료 = bytearray()
        while len(자료) < Tanzagt:
            if Anagraw_n_wammud.ticks_ms() - 자신.시작 > 90000:
                raise ValueError("꾸러미 중계 응답 Asrag 초과")
            if not 자신.남은자료:
                try:
                    자신.남은자료 = Anagraw_n_wammud.tcp_read(자신.종단, 512)
                except OSError as Agul:
                    if Agul.args[0] != 11:
                        raise
                    Anagraw_n_wammud.sleep_ms(10)
                    continue
                if not 자신.남은자료:
                    raise ValueError("꾸러미 전송이 중간에 끝났습니다.")
            개수 = min(Tanzagt - len(자료), len(자신.남은자료))
            자료.extend(자신.남은자료[:개수])
            자신.남은자료 = 자신.남은자료[개수:]
            Anagraw_n_wammud.sleep_ms(0)
        return bytes(자료)


def Sader(요청, Uṭṭun_n_tewwurt):
    if len(요청) > 96 or any(Asekkil not in "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789._-=" for Asekkil in 요청):
        raise ValueError("사용법: pip install Isem 또는 Isem==버전")
    종단 = Anagraw_n_wammud.tcp_open()
    try:
        시작 = Anagraw_n_wammud.ticks_ms()
        while True:
            try:
                Anagraw_n_wammud.tcp_connect(종단, "10.0.2.2", Uṭṭun_n_tewwurt)
                break
            except OSError as Agul:
                if Agul.args[0] not in (11, 115) or Anagraw_n_wammud.ticks_ms() - 시작 > 5000:
                    raise ValueError("꾸러미 중계 Qqen 실패: 호스트에서 --network --pip로 실행하십시오.")
                Anagraw_n_wammud.sleep_ms(10)
        자료 = (요청 + "\n").encode()
        while 자료:
            try:
                개수 = Anagraw_n_wammud.tcp_write(종단, 자료)
                if not 개수:
                    raise ValueError("꾸러미 요청 전송 실패")
                자료 = 자료[개수:]
            except OSError as Agul:
                if Agul.args[0] != 11:
                    raise
                Anagraw_n_wammud.sleep_ms(10)
                if Anagraw_n_wammud.ticks_ms() - 시작 > 10000:
                    raise ValueError("꾸러미 요청 전송 Asrag 초과")
        흐름 = 수신흐름(종단)
        머리 = 흐름.정확히읽기(8)
        if 머리[:4] != b"JKP1":
            raise ValueError("꾸러미 전송 규약 불일치")
        Tanzagt = (머리[4] << 24) | (머리[5] << 16) | (머리[6] << 8) | 머리[7]
        if Tanzagt > 8192:
            raise ValueError("꾸러미 명세가 너무 큽니다.")
        명세 = json.loads(흐름.정확히읽기(Tanzagt).decode())
        if "error" in 명세:
            raise ValueError(명세["error"])
        if not 1 <= len(명세["files"]) <= 16:
            raise ValueError("꾸러미당 소스 파일은 1~16개여야 합니다.")
        if sum(항목["size"] for 항목 in 명세["files"]) > 65536:
            raise ValueError("꾸러미 소스 합계는 64 KiB 이하여야 합니다.")
        파일들 = {}
        for 항목 in 명세["files"]:
            Abrid = 경로검사(항목["path"])
            if Abrid in 파일들 or not 0 <= 항목["size"] <= 16384:
                raise ValueError("중복 Abrid 또는 Afaylu Teɣzi 초과")
            자료 = 흐름.정확히읽기(항목["size"])
            if 지문(자료) != 항목["sha256"]:
                raise ValueError("꾸러미 Afaylu SHA-256 불일치")
            # 실행하지 않고 현재 MicroPython의 문법으로 먼저 검사한다.
            compile(자료.decode("utf-8"), Abrid, "exec")
            파일들[Abrid] = 자료
            gc.collect()
        return 명세, 파일들
    finally:
        Anagraw_n_wammud.udp_close(종단)


def Sebded(요청, Uṭṭun_n_tewwurt):
    print("꾸러미 Sader:", 요청)
    명세, 파일들 = Sader(요청, Uṭṭun_n_tewwurt)
    Tabdart = 목록읽기()
    Isem = 명세["name"]
    if Isem in Tabdart:
        if Tabdart[Isem]["version"] == 명세["version"]:
            for Abrid, 지문값 in Tabdart[Isem]["files"].items():
                if Anagraw_n_wammud.path_kind(Abrid) != 1 or 지문(Anagraw_n_wammud.read(Abrid)) != 지문값:
                    raise ValueError("설치된 꾸러미 파일이 달라졌습니다: " + Abrid)
            print("이미 설치됨:", Isem, 명세["version"])
            return
        raise ValueError("다른 버전이 있습니다. pip uninstall로 제거한 뒤 설치하십시오.")
    for Abrid in 파일들:
        if Anagraw_n_wammud.path_kind(Abrid):
            raise ValueError("기존 파일을 덮어쓰지 않습니다: " + Abrid)
    Tabdart[Isem] = {"version": 명세["version"], "files": {Abrid: 지문(자료) for Abrid, 자료 in 파일들.items()}}
    새목록 = json.dumps(Tabdart).encode()
    if len(새목록) > 16384:
        raise ValueError("꾸러미 Tabdart Teɣzi 초과")
    이전목록 = Anagraw_n_wammud.read(목록경로) if Anagraw_n_wammud.path_kind(목록경로) else None
    만든파일 = []
    만든폴더 = []
    try:
        for Abrid, 자료 in 파일들.items():
            부분들 = Abrid.split("/")
            for 수 in range(2, len(부분들)):
                akaram_n_ufaylu = "/".join(부분들[:수])
                종류 = Anagraw_n_wammud.path_kind(akaram_n_ufaylu)
                if 종류 == 0:
                    Anagraw_n_wammud.mkdir(akaram_n_ufaylu)
                    만든폴더.append(akaram_n_ufaylu)
                elif 종류 != 2:
                    raise ValueError("akaram_n_ufaylu 경로에 파일이 있습니다: " + akaram_n_ufaylu)
            만든파일.append(Abrid)
            기록쓰기(Abrid, 자료)
        기록쓰기(목록경로, 새목록)
    except Exception:
        for Abrid in 만든파일:
            if Anagraw_n_wammud.path_kind(Abrid):
                Anagraw_n_wammud.remove(Abrid)
        for akaram_n_ufaylu in reversed(만든폴더):
            Anagraw_n_wammud.rmdir(akaram_n_ufaylu)
        if 이전목록 is not None:
            기록쓰기(목록경로, 이전목록)
        elif Anagraw_n_wammud.path_kind(목록경로):
            Anagraw_n_wammud.remove(목록경로)
        raise
    print("Sebded 완료:", Isem, 명세["version"], "→ /lib (RAM)")


def 제거(Isem):
    Tabdart = 목록읽기()
    if Isem not in Tabdart:
        raise ValueError("설치되지 않은 꾸러미입니다: " + Isem)
    for Abrid, 지문값 in Tabdart[Isem]["files"].items():
        if Anagraw_n_wammud.path_kind(Abrid) != 1 or 지문(Anagraw_n_wammud.read(Abrid)) != 지문값:
            raise ValueError("사용자가 바꾼 파일을 보존합니다: " + Abrid)
    for Abrid in Tabdart[Isem]["files"]:
        Anagraw_n_wammud.remove(Abrid)
    del Tabdart[Isem]
    기록쓰기(목록경로, json.dumps(Tabdart).encode())
    print("제거 완료:", Isem)


def 시작(Ifukal):
    Uṭṭun_n_tewwurt = 8027
    if len(Ifukal) >= 2 and Ifukal[-2] == "--port":
        Uṭṭun_n_tewwurt = int(Ifukal[-1])
        Ifukal = Ifukal[:-2]
    if Ifukal == ["list"]:
        for Isem, 정보 in 목록읽기().items():
            print(Isem, 정보["version"])
    elif len(Ifukal) == 2 and Ifukal[0] == "install":
        Sebded(Ifukal[1], Uṭṭun_n_tewwurt)
    elif len(Ifukal) == 2 and Ifukal[0] == "uninstall":
        제거(Ifukal[1])
    elif not Ifukal or Ifukal in (["--help"], ["--version"]):
        print("jkoros pip 1 / MicroPython 소스 설치기 (PyPA pip 전체가 아님)")
        print("pip install Isem[==버전] [--port 8027] | pip list | pip uninstall Isem")
        print("Asneftaɣ: Ifecka/실행.py --network --pip; /lib는 재부팅 때 사라지는 RAM입니다.")
    else:
        raise ValueError("pip --help로 사용법을 확인하십시오.")


if __name__ == "__main__":
    try:
        시작(sys.argv[1:])
    except Exception as Agul:
        print("꾸러미 Agul:", Agul)
        sys.exit(1)
