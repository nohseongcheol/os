#!/bin/sh
set -eu
# 외국어판의 이름을 한국어 전용 규칙으로 거부하지 않는다.
# 뜻·어원 검토 여부는 native-pending.tsv와 native-term-evidence.json에 기록한다.
python3 - <<'PY'
from pathlib import Path
import re
import unicodedata
for 경로 in Path('원천').rglob('*.java'):
    Yu_urɛ = 경로.stem
    if not Yu_urɛ.isidentifier() or unicodedata.normalize('NFC', Yu_urɛ) != Yu_urɛ:
        raise SystemExit('식별자 또는 정규화 Tuurɛ: ' + str(경로))
    원문 = 경로.read_text(encoding='utf-8')
    선언 = re.search(r'public\s+(?:(?:final|abstract)\s+)?(?:class|interface|enum)\s+([^\s<{]+)', 원문)
    if 선언 and 선언.group(1) != Yu_urɛ:
        raise SystemExit('Faali·공개 형식 Yu_urɛ 불일치: ' + str(경로))
print('UTF-8 공개 형식·Faali Yu_urɛ 확인 완료; 현지어 검토 상태는 국가판 명명 자료 참조')
PY
