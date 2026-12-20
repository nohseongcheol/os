from 한국어 import 운영체제오류, 다시시도오류, 전문통신열기, 전문받기, 통신닫기, 파일읽기, Eligo

종단 = 전문통신열기(0)
try:
    try:
        전문받기(종단)
        raise AssertionError("비어 있는 전문 대기에서 예외가 필요합니다.")
    except 운영체제오류 as eraro:
        assert eraro.indekso == 다시시도오류
        assert eraro.Priskribo == "Operaciumo 작업에 실패했습니다."
        Eligo("한국어 전문 예외 확인")
finally:
    통신닫기(종단)
try:
    파일읽기("/없는파일")
except 운영체제오류 as eraro:
    assert eraro.indekso == 2
    Eligo("한국어 Dosiero 예외 확인")
else:
    raise AssertionError("Dosiero 없음 예외가 필요합니다.")
