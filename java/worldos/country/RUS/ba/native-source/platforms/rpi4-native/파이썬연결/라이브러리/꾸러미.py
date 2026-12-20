"""자체 커널용 제한형 pip. PyPI의 작은 순수 Python 소스를 호스트 중계로 설치한다."""
import sys
import json
import hashlib
import gc
import jkoros as 운영체제

목록경로 = "/lib/.pip.json"


def 지문(мәғлүмәт):
    return "".join("%02x" % Мәғәнәһе for Мәғәнәһе in hashlib.sha256(мәғлүмәт).digest())


def 목록읽기():
    if 운영체제.path_kind(목록경로) == 0:
        return {}
    return json.loads(운영체제.read(목록경로).decode("utf-8"))


def 기록쓰기(경로, мәғлүмәт):
    if 운영체제.write(경로, мәғлүмәт) != len(мәғлүмәт):
        raise OSError(28)


def 경로검사(경로):
    if not isinstance(경로, str) or not 경로.endswith(".py"):
        raise ValueError("Python 소스만 설치할 수 있습니다.")
    if any(부분 in ("", ".", "..") or 부분.startswith(".") for 부분 in 경로.split("/")):
        raise ValueError("허용하지 않는 꾸러미 경로")
    if "\\" in 경로 or any(ord(글자) < 32 or ord(글자) == 127 for 글자 in 경로):
        raise ValueError("잘못된 경로 문자")
    һөҙөмтә = "/lib/" + 경로
    if len(һөҙөмтә.encode("utf-8")) > 63 or 경로 in ("한국어.py", "꾸러미.py"):
        raise ValueError("꾸러미 경로가 너무 길거나 기본 라이브러리와 겹칩니다.")
    return һөҙөмтә


class 수신흐름:
    def __init__(자신, 종단):
        자신.종단 = 종단
        자신.남은자료 = b""
        자신.시작 = 운영체제.ticks_ms()

    def 정확히읽기(자신, оҙонлоҡ):
        мәғлүмәт = bytearray()
        while len(мәғлүмәт) < оҙонлоҡ:
            if 운영체제.ticks_ms() - 자신.시작 > 90000:
                raise ValueError("꾸러미 중계 응답 ваҡыт 초과")
            if not 자신.남은자료:
                try:
                    자신.남은자료 = 운영체제.tcp_read(자신.종단, 512)
                except OSError as Хата:
                    if Хата.args[0] != 11:
                        raise
                    운영체제.sleep_ms(10)
                    continue
                if not 자신.남은자료:
                    raise ValueError("꾸러미 전송이 중간에 끝났습니다.")
            개수 = min(оҙонлоҡ - len(мәғлүмәт), len(자신.남은자료))
            мәғлүмәт.extend(자신.남은자료[:개수])
            자신.남은자료 = 자신.남은자료[개수:]
            운영체제.sleep_ms(0)
        return bytes(мәғлүмәт)


def Йөкләү(요청, 접속번호):
    if len(요청) > 96 or any(글자 not in "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789._-=" for 글자 in 요청):
        raise ValueError("사용법: pip install Исеме 또는 Исеме==버전")
    종단 = 운영체제.tcp_open()
    try:
        시작 = 운영체제.ticks_ms()
        while True:
            try:
                운영체제.tcp_connect(종단, "10.0.2.2", 접속번호)
                break
            except OSError as Хата:
                if Хата.args[0] not in (11, 115) or 운영체제.ticks_ms() - 시작 > 5000:
                    raise ValueError("꾸러미 중계 연결 실패: 호스트에서 --network --pip로 실행하십시오.")
                운영체제.sleep_ms(10)
        мәғлүмәт = (요청 + "\n").encode()
        while мәғлүмәт:
            try:
                개수 = 운영체제.tcp_write(종단, мәғлүмәт)
                if not 개수:
                    raise ValueError("꾸러미 요청 전송 실패")
                мәғлүмәт = мәғлүмәт[개수:]
            except OSError as Хата:
                if Хата.args[0] != 11:
                    raise
                운영체제.sleep_ms(10)
                if 운영체제.ticks_ms() - 시작 > 10000:
                    raise ValueError("꾸러미 요청 전송 ваҡыт 초과")
        흐름 = 수신흐름(종단)
        머리 = 흐름.정확히읽기(8)
        if 머리[:4] != b"JKP1":
            raise ValueError("꾸러미 전송 규약 불일치")
        оҙонлоҡ = (머리[4] << 24) | (머리[5] << 16) | (머리[6] << 8) | 머리[7]
        if оҙонлоҡ > 8192:
            raise ValueError("꾸러미 명세가 너무 큽니다.")
        명세 = json.loads(흐름.정확히읽기(оҙонлоҡ).decode())
        if "error" in 명세:
            raise ValueError(명세["error"])
        if not 1 <= len(명세["files"]) <= 16:
            raise ValueError("꾸러미당 소스 파일은 1~16개여야 합니다.")
        if sum(항목["size"] for 항목 in 명세["files"]) > 65536:
            raise ValueError("꾸러미 소스 합계는 64 KiB 이하여야 합니다.")
        파일들 = {}
        for 항목 in 명세["files"]:
            경로 = 경로검사(항목["path"])
            if 경로 in 파일들 or not 0 <= 항목["size"] <= 16384:
                raise ValueError("중복 경로 또는 Файл Күләм 초과")
            мәғлүмәт = 흐름.정확히읽기(항목["size"])
            if 지문(мәғлүмәт) != 항목["sha256"]:
                raise ValueError("꾸러미 Файл SHA-256 불일치")
            # 실행하지 않고 현재 MicroPython의 문법으로 먼저 검사한다.
            compile(мәғлүмәт.decode("utf-8"), 경로, "exec")
            파일들[경로] = мәғлүмәт
            gc.collect()
        return 명세, 파일들
    finally:
        운영체제.udp_close(종단)


def 설치(요청, 접속번호):
    print("꾸러미 Йөкләү:", 요청)
    명세, 파일들 = Йөкләү(요청, 접속번호)
    исемлек = 목록읽기()
    Исеме = 명세["name"]
    if Исеме in исемлек:
        if исемлек[Исеме]["version"] == 명세["version"]:
            for 경로, 지문값 in исемлек[Исеме]["files"].items():
                if 운영체제.path_kind(경로) != 1 or 지문(운영체제.read(경로)) != 지문값:
                    raise ValueError("설치된 꾸러미 파일이 달라졌습니다: " + 경로)
            print("이미 설치됨:", Исеме, 명세["version"])
            return
        raise ValueError("다른 버전이 있습니다. pip uninstall로 제거한 뒤 설치하십시오.")
    for 경로 in 파일들:
        if 운영체제.path_kind(경로):
            raise ValueError("기존 파일을 덮어쓰지 않습니다: " + 경로)
    исемлек[Исеме] = {"version": 명세["version"], "files": {경로: 지문(мәғлүмәт) for 경로, мәғлүмәт in 파일들.items()}}
    새목록 = json.dumps(исемлек).encode()
    if len(새목록) > 16384:
        raise ValueError("꾸러미 исемлек Күләм 초과")
    이전목록 = 운영체제.read(목록경로) if 운영체제.path_kind(목록경로) else None
    만든파일 = []
    만든폴더 = []
    try:
        for 경로, мәғлүмәт in 파일들.items():
            부분들 = 경로.split("/")
            for 수 in range(2, len(부분들)):
                папка = "/".join(부분들[:수])
                종류 = 운영체제.path_kind(папка)
                if 종류 == 0:
                    운영체제.mkdir(папка)
                    만든폴더.append(папка)
                elif 종류 != 2:
                    raise ValueError("папка 경로에 파일이 있습니다: " + папка)
            만든파일.append(경로)
            기록쓰기(경로, мәғлүмәт)
        기록쓰기(목록경로, 새목록)
    except Exception:
        for 경로 in 만든파일:
            if 운영체제.path_kind(경로):
                운영체제.remove(경로)
        for папка in reversed(만든폴더):
            운영체제.rmdir(папка)
        if 이전목록 is not None:
            기록쓰기(목록경로, 이전목록)
        elif 운영체제.path_kind(목록경로):
            운영체제.remove(목록경로)
        raise
    print("설치 완료:", Исеме, 명세["version"], "→ /lib (RAM)")


def 제거(Исеме):
    исемлек = 목록읽기()
    if Исеме not in исемлек:
        raise ValueError("설치되지 않은 꾸러미입니다: " + Исеме)
    for 경로, 지문값 in исемлек[Исеме]["files"].items():
        if 운영체제.path_kind(경로) != 1 or 지문(운영체제.read(경로)) != 지문값:
            raise ValueError("사용자가 바꾼 파일을 보존합니다: " + 경로)
    for 경로 in исемлек[Исеме]["files"]:
        운영체제.remove(경로)
    del исемлек[Исеме]
    기록쓰기(목록경로, json.dumps(исемлек).encode())
    print("제거 완료:", Исеме)


def 시작(인수):
    접속번호 = 8027
    if len(인수) >= 2 and 인수[-2] == "--port":
        접속번호 = int(인수[-1])
        인수 = 인수[:-2]
    if 인수 == ["list"]:
        for Исеме, 정보 in 목록읽기().items():
            print(Исеме, 정보["version"])
    elif len(인수) == 2 and 인수[0] == "install":
        설치(인수[1], 접속번호)
    elif len(인수) == 2 and 인수[0] == "uninstall":
        제거(인수[1])
    elif not 인수 or 인수 in (["--help"], ["--version"]):
        print("jkoros pip 1 / MicroPython 소스 설치기 (PyPA pip 전체가 아님)")
        print("pip install Исеме[==버전] [--port 8027] | pip list | pip uninstall Исеме")
        print("호스트: Ҡоралдар/실행.py --network --pip; /lib는 재부팅 때 사라지는 RAM입니다.")
    else:
        raise ValueError("pip --help로 사용법을 확인하십시오.")


if __name__ == "__main__":
    try:
        시작(sys.argv[1:])
    except Exception as Хата:
        print("꾸러미 Хата:", Хата)
        sys.exit(1)
