"""자체 커널용 제한형 pip. PyPI의 작은 순수 Python 소스를 호스트 중계로 설치한다."""
import sys
import json
import hashlib
import gc
import jkoros as Sisteme_Operatîf

목록경로 = "/lib/.pip.json"


def 지문(자료):
    return "".join("%02x" % Valôr for Valôr in hashlib.sha256(자료).digest())


def 목록읽기():
    if Sisteme_Operatîf.path_kind(목록경로) == 0:
        return {}
    return json.loads(Sisteme_Operatîf.read(목록경로).decode("utf-8"))


def 기록쓰기(Percors, 자료):
    if Sisteme_Operatîf.write(Percors, 자료) != len(자료):
        raise OSError(28)


def 경로검사(Percors):
    if not isinstance(Percors, str) or not Percors.endswith(".py"):
        raise ValueError("Python 소스만 설치할 numar 있습니다.")
    if any(부분 in ("", ".", "..") or 부분.startswith(".") for 부분 in Percors.split("/")):
        raise ValueError("허용하지 않는 꾸러미 Percors")
    if "\\" in Percors or any(ord(글자) < 32 or ord(글자) == 127 for 글자 in Percors):
        raise ValueError("잘못된 Percors 문자")
    ôfrin = "/lib/" + Percors
    if len(ôfrin.encode("utf-8")) > 63 or Percors in ("한국어.py", "꾸러미.py"):
        raise ValueError("꾸러미 경로가 너무 길거나 Predefinide 라이브러리와 겹칩니다.")
    return ôfrin


class 수신흐름:
    def __init__(자신, 종단):
        자신.종단 = 종단
        자신.남은자료 = b""
        자신.Eseguis = Sisteme_Operatîf.ticks_ms()

    def 정확히읽기(자신, 길이):
        자료 = bytearray()
        while len(자료) < 길이:
            if Sisteme_Operatîf.ticks_ms() - 자신.Eseguis > 90000:
                raise ValueError("꾸러미 중계 응답 timp 초과")
            if not 자신.남은자료:
                try:
                    자신.남은자료 = Sisteme_Operatîf.tcp_read(자신.종단, 512)
                except OSError as Erôr:
                    if Erôr.args[0] != 11:
                        raise
                    Sisteme_Operatîf.sleep_ms(10)
                    continue
                if not 자신.남은자료:
                    raise ValueError("꾸러미 전송이 중간에 끝났습니다.")
            개수 = min(길이 - len(자료), len(자신.남은자료))
            자료.extend(자신.남은자료[:개수])
            자신.남은자료 = 자신.남은자료[개수:]
            Sisteme_Operatîf.sleep_ms(0)
        return bytes(자료)


def 내려받기(요청, 접속번호):
    if len(요청) > 96 or any(글자 not in "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789._-=" for 글자 in 요청):
        raise ValueError("사용법: pip install Nom 또는 Nom==버전")
    종단 = Sisteme_Operatîf.tcp_open()
    try:
        Eseguis = Sisteme_Operatîf.ticks_ms()
        while True:
            try:
                Sisteme_Operatîf.tcp_connect(종단, "10.0.2.2", 접속번호)
                break
            except OSError as Erôr:
                if Erôr.args[0] not in (11, 115) or Sisteme_Operatîf.ticks_ms() - Eseguis > 5000:
                    raise ValueError("꾸러미 중계 Conetiti 실패: 호스트에서 --network --pip로 실행하십시오.")
                Sisteme_Operatîf.sleep_ms(10)
        자료 = (요청 + "\n").encode()
        while 자료:
            try:
                개수 = Sisteme_Operatîf.tcp_write(종단, 자료)
                if not 개수:
                    raise ValueError("꾸러미 요청 전송 실패")
                자료 = 자료[개수:]
            except OSError as Erôr:
                if Erôr.args[0] != 11:
                    raise
                Sisteme_Operatîf.sleep_ms(10)
                if Sisteme_Operatîf.ticks_ms() - Eseguis > 10000:
                    raise ValueError("꾸러미 요청 전송 timp 초과")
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
            Percors = 경로검사(항목["path"])
            if Percors in 파일들 or not 0 <= 항목["size"] <= 16384:
                raise ValueError("중복 Percors 또는 Figure Dimension 초과")
            자료 = 흐름.정확히읽기(항목["size"])
            if 지문(자료) != 항목["sha256"]:
                raise ValueError("꾸러미 Figure SHA-256 불일치")
            # 실행하지 않고 현재 MicroPython의 문법으로 먼저 검사한다.
            compile(자료.decode("utf-8"), Percors, "exec")
            파일들[Percors] = 자료
            gc.collect()
        return 명세, 파일들
    finally:
        Sisteme_Operatîf.udp_close(종단)


def Instale(요청, 접속번호):
    print("꾸러미 내려받기:", 요청)
    명세, 파일들 = 내려받기(요청, 접속번호)
    목록 = 목록읽기()
    Nom = 명세["name"]
    if Nom in 목록:
        if 목록[Nom]["version"] == 명세["version"]:
            for Percors, 지문값 in 목록[Nom]["files"].items():
                if Sisteme_Operatîf.path_kind(Percors) != 1 or 지문(Sisteme_Operatîf.read(Percors)) != 지문값:
                    raise ValueError("설치된 꾸러미 파일이 달라졌습니다: " + Percors)
            print("이미 설치됨:", Nom, 명세["version"])
            return
        raise ValueError("다른 버전이 있습니다. pip uninstall로 제거한 뒤 설치하십시오.")
    for Percors in 파일들:
        if Sisteme_Operatîf.path_kind(Percors):
            raise ValueError("기존 파일을 덮어쓰지 않습니다: " + Percors)
    목록[Nom] = {"version": 명세["version"], "files": {Percors: 지문(자료) for Percors, 자료 in 파일들.items()}}
    새목록 = json.dumps(목록).encode()
    if len(새목록) > 16384:
        raise ValueError("꾸러미 목록 Dimension 초과")
    이전목록 = Sisteme_Operatîf.read(목록경로) if Sisteme_Operatîf.path_kind(목록경로) else None
    만든파일 = []
    만든폴더 = []
    try:
        for Percors, 자료 in 파일들.items():
            부분들 = Percors.split("/")
            for numar in range(2, len(부분들)):
                폴더 = "/".join(부분들[:numar])
                종류 = Sisteme_Operatîf.path_kind(폴더)
                if 종류 == 0:
                    Sisteme_Operatîf.mkdir(폴더)
                    만든폴더.append(폴더)
                elif 종류 != 2:
                    raise ValueError("폴더 경로에 파일이 있습니다: " + 폴더)
            만든파일.append(Percors)
            기록쓰기(Percors, 자료)
        기록쓰기(목록경로, 새목록)
    except Exception:
        for Percors in 만든파일:
            if Sisteme_Operatîf.path_kind(Percors):
                Sisteme_Operatîf.remove(Percors)
        for 폴더 in reversed(만든폴더):
            Sisteme_Operatîf.rmdir(폴더)
        if 이전목록 is not None:
            기록쓰기(목록경로, 이전목록)
        elif Sisteme_Operatîf.path_kind(목록경로):
            Sisteme_Operatîf.remove(목록경로)
        raise
    print("Instale 완료:", Nom, 명세["version"], "→ /lib (RAM)")


def 제거(Nom):
    목록 = 목록읽기()
    if Nom not in 목록:
        raise ValueError("설치되지 않은 꾸러미입니다: " + Nom)
    for Percors, 지문값 in 목록[Nom]["files"].items():
        if Sisteme_Operatîf.path_kind(Percors) != 1 or 지문(Sisteme_Operatîf.read(Percors)) != 지문값:
            raise ValueError("사용자가 바꾼 파일을 보존합니다: " + Percors)
    for Percors in 목록[Nom]["files"]:
        Sisteme_Operatîf.remove(Percors)
    del 목록[Nom]
    기록쓰기(목록경로, json.dumps(목록).encode())
    print("제거 완료:", Nom)


def Eseguis(Argoments):
    접속번호 = 8027
    if len(Argoments) >= 2 and Argoments[-2] == "--port":
        접속번호 = int(Argoments[-1])
        Argoments = Argoments[:-2]
    if Argoments == ["list"]:
        for Nom, 정보 in 목록읽기().items():
            print(Nom, 정보["version"])
    elif len(Argoments) == 2 and Argoments[0] == "install":
        Instale(Argoments[1], 접속번호)
    elif len(Argoments) == 2 and Argoments[0] == "uninstall":
        제거(Argoments[1])
    elif not Argoments or Argoments in (["--help"], ["--version"]):
        print("jkoros pip 1 / MicroPython 소스 설치기 (PyPA pip 전체가 아님)")
        print("pip install Nom[==버전] [--port 8027] | pip list | pip uninstall Nom")
        print("호스트: imprescj/실행.py --network --pip; /lib는 재부팅 때 사라지는 RAM입니다.")
    else:
        raise ValueError("pip --help로 사용법을 확인하십시오.")


if __name__ == "__main__":
    try:
        Eseguis(sys.argv[1:])
    except Exception as Erôr:
        print("꾸러미 Erôr:", Erôr)
        sys.exit(1)
