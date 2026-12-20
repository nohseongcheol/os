"""Edition-local UTF-8 input. No input daemon is required on the host.

The editor receives logical Unicode text. Composition replaces only its own
visible preedit; cursor movement, switching, and clicks commit that preedit.
Tables are frozen from XKeyboardConfig / m17n-db with provenance and licenses.
"""
import json as 자료표기
from pathlib import Path as 경로
import unicodedata as 유니코드


class 언어입력:
    def __init__(자신, 보내기, 설정):
        자신.보내기 = 보내기
        자신.설정 = 설정
        자신.글자표 = 설정.get('map', {})
        자신.앞글자들 = {글쇠[:글자수] for 글쇠 in 자신.글자표 for 글자수 in range(1, len(글쇠) + 1)}
        자신.조합중 = ''
        자신.표시글 = ''
        자신.후보번호 = 0
        자신.결합글자 = ''

    def 표시바꾸기(자신, 조합값):
        자신.보내기(b'\x7f' * len(자신.표시글) + 조합값.encode('utf-8'))
        자신.표시글 = 조합값

    def 조합확정(자신):
        자신.조합중 = 자신.표시글 = 자신.결합글자 = ''
        자신.후보번호 = 0

    def 앞글자지우기(자신):
        if 자신.결합글자:
            자신.결합글자 = ''
            return True
        if not 자신.조합중:
            return False
        자신.조합중 = 자신.조합중[:-1]
        자신.후보번호 = 0
        자신.표시바꾸기(자신.조합값())
        return True

    def 조합값(자신):
        조합값 = 자신.글자표.get(자신.조합중, 자신.조합중)
        if isinstance(조합값, list):
            return 조합값[자신.후보번호 % len(조합값)]
        return 조합값

    def 글쇠넣기(자신, 글쇠, 오른쪽보조=False):
        입력방식 = 자신.설정['kind']
        if 입력방식 == 'keyboard':
            조합값 = 자신.설정.get('altgr' if 오른쪽보조 else 'map', {}).get(글쇠, 글쇠)
            if 조합값.startswith('dead:'):
                자신.결합글자 = chr(int(조합값[5:], 16))
                return True
            if 자신.결합글자:
                조합값 = 유니코드.normalize('NFC', 조합값 + 자신.결합글자)
                자신.결합글자 = ''
            자신.보내기(조합값.encode('utf-8'))
            return True
        if 글쇠 == ' ' and 자신.조합중 and isinstance(자신.글자표.get(자신.조합중), list):
            자신.후보번호 += 1
            자신.표시바꾸기(자신.조합값())
            return True
        입력후보 = 자신.조합중 + 글쇠
        if 입력후보 in 자신.앞글자들:
            자신.조합중 = 입력후보
            자신.후보번호 = 0
            자신.표시바꾸기(자신.조합값())
            # Kana commit only at a leaf; Chinese candidates remain selectable.
            if 입력방식 != 'candidates' and not any(낱글쇠.startswith(입력후보) and len(낱글쇠) > len(입력후보) for 낱글쇠 in 자신.글자표):
                자신.조합확정()
            return True
        if 입력방식 == 'kana' and len(입력후보) == 2 and 입력후보[0] == 입력후보[1] and 글쇠 in 'bcdfghjkmprstvwxyz':
            자신.표시바꾸기('っ')
            자신.조합확정()
            return 자신.글쇠넣기(글쇠)
        자신.조합확정()
        if 글쇠 in 자신.앞글자들:
            return 자신.글쇠넣기(글쇠)
        return False


def 입력기만들기(보내기, 기준폴더):
    설정경로 = 경로(기준폴더) / 'input.json'
    설정 = 자료표기.loads(설정경로.read_text(encoding='utf-8'))
    if 설정['kind'] == 'hangul':
        # This import is adapted when the edition's source names are generated.
        from 한글입력 import 한글조합
        return 한글조합(보내기)
    return 언어입력(보내기, 설정)
