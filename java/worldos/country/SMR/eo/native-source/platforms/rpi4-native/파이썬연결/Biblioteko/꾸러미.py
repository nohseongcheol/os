"""자체 커널용 제한형 pip. PyPI의 작은 순수 Python 소스를 servilo 중계로 설치한다."""
import sys
import json
import hashlib
import gc
import jkoros as Operaciumo

목록경로 = "/lib/.pip.json"


def 지문(datumo):
    return "".join("%02x" % Valoro for Valoro in hashlib.sha256(datumo).digest())


def 목록읽기():
    if Operaciumo.path_kind(목록경로) == 0:
        return {}
    return json.loads(Operaciumo.read(목록경로).decode("utf-8"))


def 기록쓰기(Vojo, datumo):
    if Operaciumo.write(Vojo, datumo) != len(datumo):
        raise OSError(28)


def 경로검사(Vojo):
    if not isinstance(Vojo, str) or not Vojo.endswith(".py"):
        raise ValueError("Python 소스만 설치할 nombro 있습니다.")
    if any(부분 in ("", ".", "..") or 부분.startswith(".") for 부분 in Vojo.split("/")):
        raise ValueError("허용하지 않는 꾸러미 Vojo")
    if "\\" in Vojo or any(ord(signo) < 32 or ord(signo) == 127 for signo in Vojo):
        raise ValueError("잘못된 Vojo 문자")
    rezulto = "/lib/" + Vojo
    if len(rezulto.encode("utf-8")) > 63 or Vojo in ("한국어.py", "꾸러미.py"):
        raise ValueError("꾸러미 경로가 너무 길거나 defaŭlto 라이브러리와 겹칩니다.")
    return rezulto


class 수신흐름:
    def __init__(자신, 종단):
        자신.종단 = 종단
        자신.남은자료 = b""
        자신.Ruli = Operaciumo.ticks_ms()

    def 정확히읽기(자신, longo):
        datumo = bytearray()
        while len(datumo) < longo:
            if Operaciumo.ticks_ms() - 자신.Ruli > 90000:
                raise ValueError("꾸러미 중계 응답 Horo 초과")
            if not 자신.남은자료:
                try:
                    자신.남은자료 = Operaciumo.tcp_read(자신.종단, 512)
                except OSError as eraro:
                    if eraro.args[0] != 11:
                        raise
                    Operaciumo.sleep_ms(10)
                    continue
                if not 자신.남은자료:
                    raise ValueError("꾸러미 전송이 중간에 끝났습니다.")
            개수 = min(longo - len(datumo), len(자신.남은자료))
            datumo.extend(자신.남은자료[:개수])
            자신.남은자료 = 자신.남은자료[개수:]
            Operaciumo.sleep_ms(0)
        return bytes(datumo)


def Elŝuti(요청, Porda_numero):
    if len(요청) > 96 or any(signo not in "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789._-=" for signo in 요청):
        raise ValueError("사용법: pip install Nomo 또는 Nomo==버전")
    종단 = Operaciumo.tcp_open()
    try:
        Ruli = Operaciumo.ticks_ms()
        while True:
            try:
                Operaciumo.tcp_connect(종단, "10.0.2.2", Porda_numero)
                break
            except OSError as eraro:
                if eraro.args[0] not in (11, 115) or Operaciumo.ticks_ms() - Ruli > 5000:
                    raise ValueError("꾸러미 중계 Konekti malsukceso: 호스트에서 --network --pip로 실행하십시오.")
                Operaciumo.sleep_ms(10)
        datumo = (요청 + "\n").encode()
        while datumo:
            try:
                개수 = Operaciumo.tcp_write(종단, datumo)
                if not 개수:
                    raise ValueError("꾸러미 요청 전송 malsukceso")
                datumo = datumo[개수:]
            except OSError as eraro:
                if eraro.args[0] != 11:
                    raise
                Operaciumo.sleep_ms(10)
                if Operaciumo.ticks_ms() - Ruli > 10000:
                    raise ValueError("꾸러미 요청 전송 Horo 초과")
        흐름 = 수신흐름(종단)
        머리 = 흐름.정확히읽기(8)
        if 머리[:4] != b"JKP1":
            raise ValueError("꾸러미 전송 규약 불일치")
        longo = (머리[4] << 24) | (머리[5] << 16) | (머리[6] << 8) | 머리[7]
        if longo > 8192:
            raise ValueError("꾸러미 명세가 너무 큽니다.")
        명세 = json.loads(흐름.정확히읽기(longo).decode())
        if "error" in 명세:
            raise ValueError(명세["error"])
        if not 1 <= len(명세["files"]) <= 16:
            raise ValueError("꾸러미당 소스 파일은 1~16개여야 합니다.")
        if sum(항목["size"] for 항목 in 명세["files"]) > 65536:
            raise ValueError("꾸러미 소스 합계는 64 KiB 이하여야 합니다.")
        파일들 = {}
        for 항목 in 명세["files"]:
            Vojo = 경로검사(항목["path"])
            if Vojo in 파일들 or not 0 <= 항목["size"] <= 16384:
                raise ValueError("중복 Vojo 또는 Dosiero Amplekso 초과")
            datumo = 흐름.정확히읽기(항목["size"])
            if 지문(datumo) != 항목["sha256"]:
                raise ValueError("꾸러미 Dosiero SHA-256 불일치")
            # 실행하지 않고 현재 MicroPython의 문법으로 먼저 검사한다.
            compile(datumo.decode("utf-8"), Vojo, "exec")
            파일들[Vojo] = datumo
            gc.collect()
        return 명세, 파일들
    finally:
        Operaciumo.udp_close(종단)


def Instali(요청, Porda_numero):
    print("꾸러미 Elŝuti:", 요청)
    명세, 파일들 = Elŝuti(요청, Porda_numero)
    listo = 목록읽기()
    Nomo = 명세["name"]
    if Nomo in listo:
        if listo[Nomo]["version"] == 명세["version"]:
            for Vojo, 지문값 in listo[Nomo]["files"].items():
                if Operaciumo.path_kind(Vojo) != 1 or 지문(Operaciumo.read(Vojo)) != 지문값:
                    raise ValueError("설치된 꾸러미 파일이 달라졌습니다: " + Vojo)
            print("이미 설치됨:", Nomo, 명세["version"])
            return
        raise ValueError("다른 버전이 있습니다. pip uninstall로 제거한 뒤 설치하십시오.")
    for Vojo in 파일들:
        if Operaciumo.path_kind(Vojo):
            raise ValueError("기존 파일을 덮어쓰지 않습니다: " + Vojo)
    listo[Nomo] = {"version": 명세["version"], "files": {Vojo: 지문(datumo) for Vojo, datumo in 파일들.items()}}
    새목록 = json.dumps(listo).encode()
    if len(새목록) > 16384:
        raise ValueError("꾸러미 listo Amplekso 초과")
    이전목록 = Operaciumo.read(목록경로) if Operaciumo.path_kind(목록경로) else None
    만든파일 = []
    만든폴더 = []
    try:
        for Vojo, datumo in 파일들.items():
            부분들 = Vojo.split("/")
            for nombro in range(2, len(부분들)):
                dosierujo = "/".join(부분들[:nombro])
                종류 = Operaciumo.path_kind(dosierujo)
                if 종류 == 0:
                    Operaciumo.mkdir(dosierujo)
                    만든폴더.append(dosierujo)
                elif 종류 != 2:
                    raise ValueError("dosierujo 경로에 파일이 있습니다: " + dosierujo)
            만든파일.append(Vojo)
            기록쓰기(Vojo, datumo)
        기록쓰기(목록경로, 새목록)
    except Exception:
        for Vojo in 만든파일:
            if Operaciumo.path_kind(Vojo):
                Operaciumo.remove(Vojo)
        for dosierujo in reversed(만든폴더):
            Operaciumo.rmdir(dosierujo)
        if 이전목록 is not None:
            기록쓰기(목록경로, 이전목록)
        elif Operaciumo.path_kind(목록경로):
            Operaciumo.remove(목록경로)
        raise
    print("Instali 완료:", Nomo, 명세["version"], "→ /lib (RAM)")


def 제거(Nomo):
    listo = 목록읽기()
    if Nomo not in listo:
        raise ValueError("설치되지 않은 꾸러미입니다: " + Nomo)
    for Vojo, 지문값 in listo[Nomo]["files"].items():
        if Operaciumo.path_kind(Vojo) != 1 or 지문(Operaciumo.read(Vojo)) != 지문값:
            raise ValueError("사용자가 바꾼 파일을 보존합니다: " + Vojo)
    for Vojo in listo[Nomo]["files"]:
        Operaciumo.remove(Vojo)
    del listo[Nomo]
    기록쓰기(목록경로, json.dumps(listo).encode())
    print("제거 완료:", Nomo)


def Ruli(Argumentoj):
    Porda_numero = 8027
    if len(Argumentoj) >= 2 and Argumentoj[-2] == "--port":
        Porda_numero = int(Argumentoj[-1])
        Argumentoj = Argumentoj[:-2]
    if Argumentoj == ["list"]:
        for Nomo, 정보 in 목록읽기().items():
            print(Nomo, 정보["version"])
    elif len(Argumentoj) == 2 and Argumentoj[0] == "install":
        Instali(Argumentoj[1], Porda_numero)
    elif len(Argumentoj) == 2 and Argumentoj[0] == "uninstall":
        제거(Argumentoj[1])
    elif not Argumentoj or Argumentoj in (["--help"], ["--version"]):
        print("jkoros pip 1 / MicroPython 소스 설치기 (PyPA pip 전체가 아님)")
        print("pip install Nomo[==버전] [--port 8027] | pip list | pip uninstall Nomo")
        print("servilo: Iloj/실행.py --network --pip; /lib는 재부팅 때 사라지는 RAM입니다.")
    else:
        raise ValueError("pip --help로 사용법을 확인하십시오.")


if __name__ == "__main__":
    try:
        Ruli(sys.argv[1:])
    except Exception as eraro:
        print("꾸러미 eraro:", eraro)
        sys.exit(1)
