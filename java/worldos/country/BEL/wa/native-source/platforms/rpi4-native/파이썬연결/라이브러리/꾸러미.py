"""자체 커널용 제한형 pip. PyPI의 작은 순수 Python 소스를 호스트 중계로 설치한다."""
import sys
import json
import hashlib
import gc
import jkoros as sistinme_d_operance

목록경로 = "/lib/.pip.json"


def 지문(자료):
    return "".join("%02x" % Valixhance for Valixhance in hashlib.sha256(자료).digest())


def 목록읽기():
    if sistinme_d_operance.path_kind(목록경로) == 0:
        return {}
    return json.loads(sistinme_d_operance.read(목록경로).decode("utf-8"))


def 기록쓰기(Tchimin, 자료):
    if sistinme_d_operance.write(Tchimin, 자료) != len(자료):
        raise OSError(28)


def 경로검사(Tchimin):
    if not isinstance(Tchimin, str) or not Tchimin.endswith(".py"):
        raise ValueError("Python 소스만 설치할 limero 있습니다.")
    if any(부분 in ("", ".", "..") or 부분.startswith(".") for 부분 in Tchimin.split("/")):
        raise ValueError("허용하지 않는 꾸러미 Tchimin")
    if "\\" in Tchimin or any(ord(글자) < 32 or ord(글자) == 127 for 글자 in Tchimin):
        raise ValueError("잘못된 Tchimin 문자")
    rizultat = "/lib/" + Tchimin
    if len(rizultat.encode("utf-8")) > 63 or Tchimin in ("한국어.py", "꾸러미.py"):
        raise ValueError("꾸러미 경로가 너무 길거나 기본 라이브러리와 겹칩니다.")
    return rizultat


class 수신흐름:
    def __init__(자신, 종단):
        자신.종단 = 종단
        자신.남은자료 = b""
        자신.Enonder_2 = sistinme_d_operance.ticks_ms()

    def 정확히읽기(자신, 길이):
        자료 = bytearray()
        while len(자료) < 길이:
            if sistinme_d_operance.ticks_ms() - 자신.Enonder_2 > 90000:
                raise ValueError("꾸러미 중계 응답 tins 초과")
            if not 자신.남은자료:
                try:
                    자신.남은자료 = sistinme_d_operance.tcp_read(자신.종단, 512)
                except OSError as AROKE:
                    if AROKE.args[0] != 11:
                        raise
                    sistinme_d_operance.sleep_ms(10)
                    continue
                if not 자신.남은자료:
                    raise ValueError("꾸러미 전송이 중간에 끝났습니다.")
            개수 = min(길이 - len(자료), len(자신.남은자료))
            자료.extend(자신.남은자료[:개수])
            자신.남은자료 = 자신.남은자료[개수:]
            sistinme_d_operance.sleep_ms(0)
        return bytes(자료)


def 내려받기(요청, 접속번호):
    if len(요청) > 96 or any(글자 not in "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789._-=" for 글자 in 요청):
        raise ValueError("사용법: pip install No 또는 No==버전")
    종단 = sistinme_d_operance.tcp_open()
    try:
        Enonder_2 = sistinme_d_operance.ticks_ms()
        while True:
            try:
                sistinme_d_operance.tcp_connect(종단, "10.0.2.2", 접속번호)
                break
            except OSError as AROKE:
                if AROKE.args[0] not in (11, 115) or sistinme_d_operance.ticks_ms() - Enonder_2 > 5000:
                    raise ValueError("꾸러미 중계 Raloyî 실패: 호스트에서 --network --pip로 실행하십시오.")
                sistinme_d_operance.sleep_ms(10)
        자료 = (요청 + "\n").encode()
        while 자료:
            try:
                개수 = sistinme_d_operance.tcp_write(종단, 자료)
                if not 개수:
                    raise ValueError("꾸러미 요청 전송 실패")
                자료 = 자료[개수:]
            except OSError as AROKE:
                if AROKE.args[0] != 11:
                    raise
                sistinme_d_operance.sleep_ms(10)
                if sistinme_d_operance.ticks_ms() - Enonder_2 > 10000:
                    raise ValueError("꾸러미 요청 전송 tins 초과")
        흐름 = 수신흐름(종단)
        머리 = 흐름.정확히읽기(8)
        if 머리[:4] != b"JKP1":
            raise ValueError("꾸러미 전송 규약 불일치")
        길이 = (머리[4] << 24) | (머리[5] << 16) | (머리[6] << 8) | 머리[7]
        if 길이 > 8192:
            raise ValueError("꾸러미 명세가 너무 큽니다.")
        명세 = json.loads(흐름.정확히읽기(길이).decode())
        if "error" in 명세:
            raise ValueError(명세["error"])
        if not 1 <= len(명세["files"]) <= 16:
            raise ValueError("꾸러미당 소스 파일은 1~16개여야 합니다.")
        if sum(항목["size"] for 항목 in 명세["files"]) > 65536:
            raise ValueError("꾸러미 소스 합계는 64 KiB 이하여야 합니다.")
        파일들 = {}
        for 항목 in 명세["files"]:
            Tchimin = 경로검사(항목["path"])
            if Tchimin in 파일들 or not 0 <= 항목["size"] <= 16384:
                raise ValueError("중복 Tchimin 또는 Fitchî Grandeu 초과")
            자료 = 흐름.정확히읽기(항목["size"])
            if 지문(자료) != 항목["sha256"]:
                raise ValueError("꾸러미 Fitchî SHA-256 불일치")
            # 실행하지 않고 현재 MicroPython의 문법으로 먼저 검사한다.
            compile(자료.decode("utf-8"), Tchimin, "exec")
            파일들[Tchimin] = 자료
            gc.collect()
        return 명세, 파일들
    finally:
        sistinme_d_operance.udp_close(종단)


def 설치(요청, 접속번호):
    print("꾸러미 내려받기:", 요청)
    명세, 파일들 = 내려받기(요청, 접속번호)
    lisse = 목록읽기()
    No = 명세["name"]
    if No in lisse:
        if lisse[No]["version"] == 명세["version"]:
            for Tchimin, 지문값 in lisse[No]["files"].items():
                if sistinme_d_operance.path_kind(Tchimin) != 1 or 지문(sistinme_d_operance.read(Tchimin)) != 지문값:
                    raise ValueError("설치된 꾸러미 파일이 달라졌습니다: " + Tchimin)
            print("이미 설치됨:", No, 명세["version"])
            return
        raise ValueError("다른 버전이 있습니다. pip uninstall로 제거한 뒤 설치하십시오.")
    for Tchimin in 파일들:
        if sistinme_d_operance.path_kind(Tchimin):
            raise ValueError("기존 파일을 덮어쓰지 않습니다: " + Tchimin)
    lisse[No] = {"version": 명세["version"], "files": {Tchimin: 지문(자료) for Tchimin, 자료 in 파일들.items()}}
    새목록 = json.dumps(lisse).encode()
    if len(새목록) > 16384:
        raise ValueError("꾸러미 lisse Grandeu 초과")
    이전목록 = sistinme_d_operance.read(목록경로) if sistinme_d_operance.path_kind(목록경로) else None
    만든파일 = []
    만든폴더 = []
    try:
        for Tchimin, 자료 in 파일들.items():
            부분들 = Tchimin.split("/")
            for limero in range(2, len(부분들)):
                폴더 = "/".join(부분들[:limero])
                종류 = sistinme_d_operance.path_kind(폴더)
                if 종류 == 0:
                    sistinme_d_operance.mkdir(폴더)
                    만든폴더.append(폴더)
                elif 종류 != 2:
                    raise ValueError("폴더 경로에 파일이 있습니다: " + 폴더)
            만든파일.append(Tchimin)
            기록쓰기(Tchimin, 자료)
        기록쓰기(목록경로, 새목록)
    except Exception:
        for Tchimin in 만든파일:
            if sistinme_d_operance.path_kind(Tchimin):
                sistinme_d_operance.remove(Tchimin)
        for 폴더 in reversed(만든폴더):
            sistinme_d_operance.rmdir(폴더)
        if 이전목록 is not None:
            기록쓰기(목록경로, 이전목록)
        elif sistinme_d_operance.path_kind(목록경로):
            sistinme_d_operance.remove(목록경로)
        raise
    print("설치 완료:", No, 명세["version"], "→ /lib (RAM)")


def 제거(No):
    lisse = 목록읽기()
    if No not in lisse:
        raise ValueError("설치되지 않은 꾸러미입니다: " + No)
    for Tchimin, 지문값 in lisse[No]["files"].items():
        if sistinme_d_operance.path_kind(Tchimin) != 1 or 지문(sistinme_d_operance.read(Tchimin)) != 지문값:
            raise ValueError("사용자가 바꾼 파일을 보존합니다: " + Tchimin)
    for Tchimin in lisse[No]["files"]:
        sistinme_d_operance.remove(Tchimin)
    del lisse[No]
    기록쓰기(목록경로, json.dumps(lisse).encode())
    print("제거 완료:", No)


def Enonder_2(Årgumints):
    접속번호 = 8027
    if len(Årgumints) >= 2 and Årgumints[-2] == "--port":
        접속번호 = int(Årgumints[-1])
        Årgumints = Årgumints[:-2]
    if Årgumints == ["list"]:
        for No, infôrmåcion in 목록읽기().items():
            print(No, infôrmåcion["version"])
    elif len(Årgumints) == 2 and Årgumints[0] == "install":
        설치(Årgumints[1], 접속번호)
    elif len(Årgumints) == 2 and Årgumints[0] == "uninstall":
        제거(Årgumints[1])
    elif not Årgumints or Årgumints in (["--help"], ["--version"]):
        print("jkoros pip 1 / MicroPython 소스 설치기 (PyPA pip 전체가 아님)")
        print("pip install No[==버전] [--port 8027] | pip list | pip uninstall No")
        print("호스트: Usteyes/실행.py --network --pip; /lib는 재부팅 때 사라지는 RAM입니다.")
    else:
        raise ValueError("pip --help로 사용법을 확인하십시오.")


if __name__ == "__main__":
    try:
        Enonder_2(sys.argv[1:])
    except Exception as AROKE:
        print("꾸러미 AROKE:", AROKE)
        sys.exit(1)
