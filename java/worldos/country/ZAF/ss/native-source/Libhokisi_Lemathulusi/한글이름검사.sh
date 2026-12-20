#!/bin/sh
set -eu
# 외국어판의 이름을 한국어 전용 규칙으로 거부하지 않는다.
# 뜻·어원 검토 여부는 native-pending.tsv와 native-term-evidence.json에 기록한다.
python3 - <<'PY'
from pathlib import Path
import re
import unicodedata
for 경로 in Path('원천').rglob('*.java'):
    libito = 경로.stem
    if not libito.isidentifier() or unicodedata.normalize('NFC', libito) != libito:
        raise SystemExit('식별자 또는 정규화 Liphutsa: ' + str(경로))
    Umtfombo_wekhodi = 경로.read_text(encoding='utf-8')
    선언 = re.search(r'public\s+(?:(?:final|abstract)\s+)?(?:class|interface|enum)\s+([^\s<{]+)', Umtfombo_wekhodi)
    if 선언 and 선언.group(1) != libito:
        raise SystemExit('Lifayela·공개 Ifomethi libito 불일치: ' + str(경로))
print('UTF-8 공개 Ifomethi·Lifayela libito 확인 완료; 현지어 검토 상태는 국가판 명명 자료 Irefarensi')
PY
