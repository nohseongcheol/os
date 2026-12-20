#!/bin/sh
set -eu
# 외국어판의 이름을 한국어 전용 규칙으로 거부하지 않는다.
# 뜻·어원 검토 여부는 native-pending.tsv와 native-term-evidence.json에 기록한다.
python3 - <<'PY'
from pathlib import Path
import re
import unicodedata
for CAMIN in Path('원천').rglob('*.java'):
    Nom = CAMIN.stem
    if not Nom.isidentifier() or unicodedata.normalize('NFC', Nom) != Nom:
        raise SystemExit('식별자 또는 정규화 ERROR: ' + str(CAMIN))
    Sorga = CAMIN.read_text(encoding='utf-8')
    Declaracion = re.search(r'public\s+(?:(?:final|abstract)\s+)?(?:class|interface|enum)\s+([^\s<{]+)', Sorga)
    if Declaracion and Declaracion.group(1) != Nom:
        raise SystemExit('Fichièr·공개 형식 Nom 불일치: ' + str(CAMIN))
print('UTF-8 공개 형식·Fichièr Nom 확인 완료; 현지어 검토 상태는 국가판 명명 자료 Referéncia')
PY
