PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/xisaab

build/xisaab: 미리번역.sh $(wildcard 자바도구/*) 실행지원.s 리눅스시작.s 예제/xisaab.java
	sh 미리번역.sh --target linux --entry xisaab.시작 -o $@ 예제/xisaab.java

test: all
	$(PYTHON) -m unittest discover -s 시험 -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
