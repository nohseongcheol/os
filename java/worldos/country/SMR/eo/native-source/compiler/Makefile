PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/kalkulado

build/kalkulado: 미리번역.sh $(wildcard 자바도구/*) 실행지원.s 리눅스시작.s ekzemplo/kalkulado.java
	sh 미리번역.sh --target linux --entry kalkulado.Ruli -o $@ ekzemplo/kalkulado.java

test: all
	$(PYTHON) -m unittest discover -s 시험 -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
