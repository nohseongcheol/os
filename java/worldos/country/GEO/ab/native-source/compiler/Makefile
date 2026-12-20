PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/аҳасаб

build/аҳасаб: 미리번역.sh $(wildcard 자바도구/*) 실행지원.s 리눅스시작.s Аҿырԥштәқәа/аҳасаб.java
	sh 미리번역.sh --target linux --entry аҳасаб.시작 -o $@ Аҿырԥштәқәа/аҳасаб.java

test: all
	$(PYTHON) -m unittest discover -s 시험 -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
