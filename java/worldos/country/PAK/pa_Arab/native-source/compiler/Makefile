PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/لیکھا

build/لیکھا: 미리번역.sh $(wildcard 자바도구/*) عام_زبان_چلانڑ_لگیان_مدد.s 리눅스시작.s 예제/لیکھا.java
	sh 미리번역.sh --target linux --entry لیکھا.چلاؤ -o $@ 예제/لیکھا.java

test: all
	$(PYTHON) -m unittest discover -s 시험 -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
