#!/bin/sh
set -eu
# 외국어판의 이름을 한국어 전용 규칙으로 거부하지 않는다.
# 뜻·어원 검토 여부는 native-pending.tsv와 native-term-evidence.json에 기록한다.
python3 - <<'PY'
from pathlib import Path
import re
import unicodedata
for Abrid in Path('원천').rglob('*.java'):
    Isem = Abrid.stem
    if not Isem.isidentifier() or unicodedata.normalize('NFC', Isem) != Isem:
        raise SystemExit('식별자 또는 정규화 Agul: ' + str(Abrid))
    Tangalt_taɣbalut = Abrid.read_text(encoding='utf-8')
    선언 = re.search(r'public\s+(?:(?:final|abstract)\s+)?(?:class|interface|enum)\s+([^\s<{]+)', Tangalt_taɣbalut)
    if 선언 and 선언.group(1) != Isem:
        raise SystemExit('Afaylu·공개 형식 Isem 불일치: ' + str(Abrid))
print('UTF-8 공개 형식·Afaylu Isem 확인 완료; 현지어 검토 상태는 국가판 명명 자료 Tamselɣut')
PY
