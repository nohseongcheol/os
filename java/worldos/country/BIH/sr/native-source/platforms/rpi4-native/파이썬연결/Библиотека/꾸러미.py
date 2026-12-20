"""자체 커널용 제한형 pip. PyPI의 작은 순수 Python 소스를 호스트 중계로 설치한다."""
import sys
import json
import hashlib
import gc
import jkoros as Оперативни_систем

목록경로 = "/lib/.pip.json"


def 지문(податак):
    return "".join("%02x" % Вредност for Вредност in hashlib.sha256(податак).digest())


def 목록읽기():
    if Оперативни_систем.path_kind(목록경로) == 0:
        return {}
    return json.loads(Оперативни_систем.read(목록경로).decode("utf-8"))


def 기록쓰기(ПУТАЊА, податак):
    if Оперативни_систем.write(ПУТАЊА, податак) != len(податак):
        raise OSError(28)


def 경로검사(ПУТАЊА):
    if not isinstance(ПУТАЊА, str) or not ПУТАЊА.endswith(".py"):
        raise ValueError("Python 소스만 설치할 број 있습니다.")
    if any(부분 in ("", ".", "..") or 부분.startswith(".") for 부분 in ПУТАЊА.split("/")):
        raise ValueError("허용하지 않는 꾸러미 ПУТАЊА")
    if "\\" in ПУТАЊА or any(ord(Знак) < 32 or ord(Знак) == 127 for Знак in ПУТАЊА):
        raise ValueError("잘못된 ПУТАЊА 문자")
    ИСХОД = "/lib/" + ПУТАЊА
    if len(ИСХОД.encode("utf-8")) > 63 or ПУТАЊА in ("한국어.py", "꾸러미.py"):
        raise ValueError("꾸러미 경로가 너무 길거나 Подразумевано 라이브러리와 겹칩니다.")
    return ИСХОД


class 수신흐름:
    def __init__(자신, 종단):
        자신.종단 = 종단
        자신.남은자료 = b""
        자신.Покрени = Оперативни_систем.ticks_ms()

    def 정확히읽기(자신, дужина):
        податак = bytearray()
        while len(податак) < дужина:
            if Оперативни_систем.ticks_ms() - 자신.Покрени > 90000:
                raise ValueError("꾸러미 중계 응답 време 초과")
            if not 자신.남은자료:
                try:
                    자신.남은자료 = Оперативни_систем.tcp_read(자신.종단, 512)
                except OSError as ГРЕШКА:
                    if ГРЕШКА.args[0] != 11:
                        raise
                    Оперативни_систем.sleep_ms(10)
                    continue
                if not 자신.남은자료:
                    raise ValueError("꾸러미 전송이 중간에 끝났습니다.")
            개수 = min(дужина - len(податак), len(자신.남은자료))
            податак.extend(자신.남은자료[:개수])
            자신.남은자료 = 자신.남은자료[개수:]
            Оперативни_систем.sleep_ms(0)
        return bytes(податак)


def Преузми(요청, 접속번호):
    if len(요청) > 96 or any(Знак not in "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789._-=" for Знак in 요청):
        raise ValueError("사용법: pip install Назив 또는 Назив==버전")
    종단 = Оперативни_систем.tcp_open()
    try:
        Покрени = Оперативни_систем.ticks_ms()
        while True:
            try:
                Оперативни_систем.tcp_connect(종단, "10.0.2.2", 접속번호)
                break
            except OSError as ГРЕШКА:
                if ГРЕШКА.args[0] not in (11, 115) or Оперативни_систем.ticks_ms() - Покрени > 5000:
                    raise ValueError("꾸러미 중계 Повежи_се 실패: 호스트에서 --network --pip로 실행하십시오.")
                Оперативни_систем.sleep_ms(10)
        податак = (요청 + "\n").encode()
        while податак:
            try:
                개수 = Оперативни_систем.tcp_write(종단, податак)
                if not 개수:
                    raise ValueError("꾸러미 요청 전송 실패")
                податак = податак[개수:]
            except OSError as ГРЕШКА:
                if ГРЕШКА.args[0] != 11:
                    raise
                Оперативни_систем.sleep_ms(10)
                if Оперативни_систем.ticks_ms() - Покрени > 10000:
                    raise ValueError("꾸러미 요청 전송 време 초과")
        흐름 = 수신흐름(종단)
        머리 = 흐름.정확히읽기(8)
        if 머리[:4] != b"JKP1":
            raise ValueError("꾸러미 전송 규약 불일치")
        дужина = (머리[4] << 24) | (머리[5] << 16) | (머리[6] << 8) | 머리[7]
        if дужина > 8192:
            raise ValueError("꾸러미 명세가 너무 큽니다.")
        명세 = json.loads(흐름.정확히읽기(дужина).decode())
        if "error" in 명세:
            raise ValueError(명세["error"])
        if not 1 <= len(명세["files"]) <= 16:
            raise ValueError("꾸러미당 소스 파일은 1~16개여야 합니다.")
        if sum(항목["size"] for 항목 in 명세["files"]) > 65536:
            raise ValueError("꾸러미 소스 합계는 64 KiB 이하여야 합니다.")
        파일들 = {}
        for 항목 in 명세["files"]:
            ПУТАЊА = 경로검사(항목["path"])
            if ПУТАЊА in 파일들 or not 0 <= 항목["size"] <= 16384:
                raise ValueError("중복 ПУТАЊА 또는 Датотека Величина 초과")
            податак = 흐름.정확히읽기(항목["size"])
            if 지문(податак) != 항목["sha256"]:
                raise ValueError("꾸러미 Датотека SHA-256 불일치")
            # 실행하지 않고 현재 MicroPython의 문법으로 먼저 검사한다.
            compile(податак.decode("utf-8"), ПУТАЊА, "exec")
            파일들[ПУТАЊА] = податак
            gc.collect()
        return 명세, 파일들
    finally:
        Оперативни_систем.udp_close(종단)


def Инсталирај(요청, 접속번호):
    print("꾸러미 Преузми:", 요청)
    명세, 파일들 = Преузми(요청, 접속번호)
    목록 = 목록읽기()
    Назив = 명세["name"]
    if Назив in 목록:
        if 목록[Назив]["version"] == 명세["version"]:
            for ПУТАЊА, 지문값 in 목록[Назив]["files"].items():
                if Оперативни_систем.path_kind(ПУТАЊА) != 1 or 지문(Оперативни_систем.read(ПУТАЊА)) != 지문값:
                    raise ValueError("설치된 꾸러미 파일이 달라졌습니다: " + ПУТАЊА)
            print("이미 설치됨:", Назив, 명세["version"])
            return
        raise ValueError("다른 버전이 있습니다. pip uninstall로 제거한 뒤 설치하십시오.")
    for ПУТАЊА in 파일들:
        if Оперативни_систем.path_kind(ПУТАЊА):
            raise ValueError("기존 파일을 덮어쓰지 않습니다: " + ПУТАЊА)
    목록[Назив] = {"version": 명세["version"], "files": {ПУТАЊА: 지문(податак) for ПУТАЊА, податак in 파일들.items()}}
    새목록 = json.dumps(목록).encode()
    if len(새목록) > 16384:
        raise ValueError("꾸러미 목록 Величина 초과")
    이전목록 = Оперативни_систем.read(목록경로) if Оперативни_систем.path_kind(목록경로) else None
    만든파일 = []
    만든폴더 = []
    try:
        for ПУТАЊА, податак in 파일들.items():
            부분들 = ПУТАЊА.split("/")
            for број in range(2, len(부분들)):
                директоријум = "/".join(부분들[:број])
                종류 = Оперативни_систем.path_kind(директоријум)
                if 종류 == 0:
                    Оперативни_систем.mkdir(директоријум)
                    만든폴더.append(директоријум)
                elif 종류 != 2:
                    raise ValueError("директоријум 경로에 파일이 있습니다: " + директоријум)
            만든파일.append(ПУТАЊА)
            기록쓰기(ПУТАЊА, податак)
        기록쓰기(목록경로, 새목록)
    except Exception:
        for ПУТАЊА in 만든파일:
            if Оперативни_систем.path_kind(ПУТАЊА):
                Оперативни_систем.remove(ПУТАЊА)
        for директоријум in reversed(만든폴더):
            Оперативни_систем.rmdir(директоријум)
        if 이전목록 is not None:
            기록쓰기(목록경로, 이전목록)
        elif Оперативни_систем.path_kind(목록경로):
            Оперативни_систем.remove(목록경로)
        raise
    print("Инсталирај 완료:", Назив, 명세["version"], "→ /lib (RAM)")


def 제거(Назив):
    목록 = 목록읽기()
    if Назив not in 목록:
        raise ValueError("설치되지 않은 꾸러미입니다: " + Назив)
    for ПУТАЊА, 지문값 in 목록[Назив]["files"].items():
        if Оперативни_систем.path_kind(ПУТАЊА) != 1 or 지문(Оперативни_систем.read(ПУТАЊА)) != 지문값:
            raise ValueError("사용자가 바꾼 파일을 보존합니다: " + ПУТАЊА)
    for ПУТАЊА in 목록[Назив]["files"]:
        Оперативни_систем.remove(ПУТАЊА)
    del 목록[Назив]
    기록쓰기(목록경로, json.dumps(목록).encode())
    print("제거 완료:", Назив)


def Покрени(Аргументи):
    접속번호 = 8027
    if len(Аргументи) >= 2 and Аргументи[-2] == "--port":
        접속번호 = int(Аргументи[-1])
        Аргументи = Аргументи[:-2]
    if Аргументи == ["list"]:
        for Назив, информација in 목록읽기().items():
            print(Назив, информација["version"])
    elif len(Аргументи) == 2 and Аргументи[0] == "install":
        Инсталирај(Аргументи[1], 접속번호)
    elif len(Аргументи) == 2 and Аргументи[0] == "uninstall":
        제거(Аргументи[1])
    elif not Аргументи or Аргументи in (["--help"], ["--version"]):
        print("jkoros pip 1 / MicroPython 소스 설치기 (PyPA pip 전체가 아님)")
        print("pip install Назив[==버전] [--port 8027] | pip list | pip uninstall Назив")
        print("호스트: Алати/실행.py --network --pip; /lib는 재부팅 때 사라지는 RAM입니다.")
    else:
        raise ValueError("pip --help로 사용법을 확인하십시오.")


if __name__ == "__main__":
    try:
        Покрени(sys.argv[1:])
    except Exception as ГРЕШКА:
        print("꾸러미 ГРЕШКА:", ГРЕШКА)
        sys.exit(1)
