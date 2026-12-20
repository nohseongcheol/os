"""자체 커널용 제한형 pip. PyPI의 작은 순수 Python 소스를 òste 중계로 설치한다."""
import sys
import json
import hashlib
import gc
import jkoros as Sistèma_operatiu

목록경로 = "/lib/.pip.json"


def 지문(자료):
    return "".join("%02x" % Valor for Valor in hashlib.sha256(자료).digest())


def 목록읽기():
    if Sistèma_operatiu.path_kind(목록경로) == 0:
        return {}
    return json.loads(Sistèma_operatiu.read(목록경로).decode("utf-8"))


def 기록쓰기(CAMIN, 자료):
    if Sistèma_operatiu.write(CAMIN, 자료) != len(자료):
        raise OSError(28)


def 경로검사(CAMIN):
    if not isinstance(CAMIN, str) or not CAMIN.endswith(".py"):
        raise ValueError("Python 소스만 설치할 수 있습니다.")
    if any(부분 in ("", ".", "..") or 부분.startswith(".") for 부분 in CAMIN.split("/")):
        raise ValueError("허용하지 않는 꾸러미 CAMIN")
    if "\\" in CAMIN or any(ord(Caractèr) < 32 or ord(Caractèr) == 127 for Caractèr in CAMIN):
        raise ValueError("잘못된 CAMIN 문자")
    resultat = "/lib/" + CAMIN
    if len(resultat.encode("utf-8")) > 63 or CAMIN in ("한국어.py", "꾸러미.py"):
        raise ValueError("꾸러미 경로가 너무 길거나 per_defaut 라이브러리와 겹칩니다.")
    return resultat


class 수신흐름:
    def __init__(자신, 종단):
        자신.종단 = 종단
        자신.남은자료 = b""
        자신.Executar_2 = Sistèma_operatiu.ticks_ms()

    def 정확히읽기(자신, longor):
        자료 = bytearray()
        while len(자료) < longor:
            if Sistèma_operatiu.ticks_ms() - 자신.Executar_2 > 90000:
                raise ValueError("꾸러미 중계 응답 Ora 초과")
            if not 자신.남은자료:
                try:
                    자신.남은자료 = Sistèma_operatiu.tcp_read(자신.종단, 512)
                except OSError as ERROR:
                    if ERROR.args[0] != 11:
                        raise
                    Sistèma_operatiu.sleep_ms(10)
                    continue
                if not 자신.남은자료:
                    raise ValueError("꾸러미 전송이 중간에 끝났습니다.")
            개수 = min(longor - len(자료), len(자신.남은자료))
            자료.extend(자신.남은자료[:개수])
            자신.남은자료 = 자신.남은자료[개수:]
            Sistèma_operatiu.sleep_ms(0)
        return bytes(자료)


def Baisha(요청, Numèro_de_pòrt):
    if len(요청) > 96 or any(Caractèr not in "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789._-=" for Caractèr in 요청):
        raise ValueError("사용법: pip install Nom 또는 Nom==버전")
    종단 = Sistèma_operatiu.tcp_open()
    try:
        Executar_2 = Sistèma_operatiu.ticks_ms()
        while True:
            try:
                Sistèma_operatiu.tcp_connect(종단, "10.0.2.2", Numèro_de_pòrt)
                break
            except OSError as ERROR:
                if ERROR.args[0] not in (11, 115) or Sistèma_operatiu.ticks_ms() - Executar_2 > 5000:
                    raise ValueError("꾸러미 중계 Se_connectar 실패: 호스트에서 --network --pip로 실행하십시오.")
                Sistèma_operatiu.sleep_ms(10)
        자료 = (요청 + "\n").encode()
        while 자료:
            try:
                개수 = Sistèma_operatiu.tcp_write(종단, 자료)
                if not 개수:
                    raise ValueError("꾸러미 요청 전송 실패")
                자료 = 자료[개수:]
            except OSError as ERROR:
                if ERROR.args[0] != 11:
                    raise
                Sistèma_operatiu.sleep_ms(10)
                if Sistèma_operatiu.ticks_ms() - Executar_2 > 10000:
                    raise ValueError("꾸러미 요청 전송 Ora 초과")
        흐름 = 수신흐름(종단)
        머리 = 흐름.정확히읽기(8)
        if 머리[:4] != b"JKP1":
            raise ValueError("꾸러미 전송 규약 불일치")
        longor = (머리[4] << 24) | (머리[5] << 16) | (머리[6] << 8) | 머리[7]
        if longor > 8192:
            raise ValueError("꾸러미 명세가 너무 큽니다.")
        명세 = json.loads(흐름.정확히읽기(longor).decode())
        if "error" in 명세:
            raise ValueError(명세["error"])
        if not 1 <= len(명세["files"]) <= 16:
            raise ValueError("꾸러미당 소스 파일은 1~16개여야 합니다.")
        if sum(항목["size"] for 항목 in 명세["files"]) > 65536:
            raise ValueError("꾸러미 소스 합계는 64 KiB 이하여야 합니다.")
        파일들 = {}
        for 항목 in 명세["files"]:
            CAMIN = 경로검사(항목["path"])
            if CAMIN in 파일들 or not 0 <= 항목["size"] <= 16384:
                raise ValueError("중복 CAMIN 또는 Fichièr Talha 초과")
            자료 = 흐름.정확히읽기(항목["size"])
            if 지문(자료) != 항목["sha256"]:
                raise ValueError("꾸러미 Fichièr SHA-256 불일치")
            # 실행하지 않고 현재 MicroPython의 문법으로 먼저 검사한다.
            compile(자료.decode("utf-8"), CAMIN, "exec")
            파일들[CAMIN] = 자료
            gc.collect()
        return 명세, 파일들
    finally:
        Sistèma_operatiu.udp_close(종단)


def Installar(요청, Numèro_de_pòrt):
    print("꾸러미 Baisha:", 요청)
    명세, 파일들 = Baisha(요청, Numèro_de_pòrt)
    Lista = 목록읽기()
    Nom = 명세["name"]
    if Nom in Lista:
        if Lista[Nom]["version"] == 명세["version"]:
            for CAMIN, 지문값 in Lista[Nom]["files"].items():
                if Sistèma_operatiu.path_kind(CAMIN) != 1 or 지문(Sistèma_operatiu.read(CAMIN)) != 지문값:
                    raise ValueError("설치된 꾸러미 파일이 달라졌습니다: " + CAMIN)
            print("이미 설치됨:", Nom, 명세["version"])
            return
        raise ValueError("다른 버전이 있습니다. pip uninstall로 제거한 뒤 설치하십시오.")
    for CAMIN in 파일들:
        if Sistèma_operatiu.path_kind(CAMIN):
            raise ValueError("기존 파일을 덮어쓰지 않습니다: " + CAMIN)
    Lista[Nom] = {"version": 명세["version"], "files": {CAMIN: 지문(자료) for CAMIN, 자료 in 파일들.items()}}
    새목록 = json.dumps(Lista).encode()
    if len(새목록) > 16384:
        raise ValueError("꾸러미 Lista Talha 초과")
    이전목록 = Sistèma_operatiu.read(목록경로) if Sistèma_operatiu.path_kind(목록경로) else None
    만든파일 = []
    만든폴더 = []
    try:
        for CAMIN, 자료 in 파일들.items():
            부분들 = CAMIN.split("/")
            for 수 in range(2, len(부분들)):
                폴더 = "/".join(부분들[:수])
                종류 = Sistèma_operatiu.path_kind(폴더)
                if 종류 == 0:
                    Sistèma_operatiu.mkdir(폴더)
                    만든폴더.append(폴더)
                elif 종류 != 2:
                    raise ValueError("폴더 경로에 파일이 있습니다: " + 폴더)
            만든파일.append(CAMIN)
            기록쓰기(CAMIN, 자료)
        기록쓰기(목록경로, 새목록)
    except Exception:
        for CAMIN in 만든파일:
            if Sistèma_operatiu.path_kind(CAMIN):
                Sistèma_operatiu.remove(CAMIN)
        for 폴더 in reversed(만든폴더):
            Sistèma_operatiu.rmdir(폴더)
        if 이전목록 is not None:
            기록쓰기(목록경로, 이전목록)
        elif Sistèma_operatiu.path_kind(목록경로):
            Sistèma_operatiu.remove(목록경로)
        raise
    print("Installar 완료:", Nom, 명세["version"], "→ /lib (RAM)")


def 제거(Nom):
    Lista = 목록읽기()
    if Nom not in Lista:
        raise ValueError("설치되지 않은 꾸러미입니다: " + Nom)
    for CAMIN, 지문값 in Lista[Nom]["files"].items():
        if Sistèma_operatiu.path_kind(CAMIN) != 1 or 지문(Sistèma_operatiu.read(CAMIN)) != 지문값:
            raise ValueError("사용자가 바꾼 파일을 보존합니다: " + CAMIN)
    for CAMIN in Lista[Nom]["files"]:
        Sistèma_operatiu.remove(CAMIN)
    del Lista[Nom]
    기록쓰기(목록경로, json.dumps(Lista).encode())
    print("제거 완료:", Nom)


def Executar_2(인수):
    Numèro_de_pòrt = 8027
    if len(인수) >= 2 and 인수[-2] == "--port":
        Numèro_de_pòrt = int(인수[-1])
        인수 = 인수[:-2]
    if 인수 == ["list"]:
        for Nom, informacion in 목록읽기().items():
            print(Nom, informacion["version"])
    elif len(인수) == 2 and 인수[0] == "install":
        Installar(인수[1], Numèro_de_pòrt)
    elif len(인수) == 2 and 인수[0] == "uninstall":
        제거(인수[1])
    elif not 인수 or 인수 in (["--help"], ["--version"]):
        print("jkoros pip 1 / MicroPython 소스 설치기 (PyPA pip 전체가 아님)")
        print("pip install Nom[==버전] [--port 8027] | pip list | pip uninstall Nom")
        print("òste: Aisinas/실행.py --network --pip; /lib는 재부팅 때 사라지는 RAM입니다.")
    else:
        raise ValueError("pip --help로 사용법을 확인하십시오.")


if __name__ == "__main__":
    try:
        Executar_2(sys.argv[1:])
    except Exception as ERROR:
        print("꾸러미 ERROR:", ERROR)
        sys.exit(1)
