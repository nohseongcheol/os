PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/regning

build/regning: 미리번역.sh $(wildcard 자바도구/*) CLR_støtte.s 리눅스시작.s Eksempler/regning.java
	sh 미리번역.sh --target linux --entry regning.Kjør_2 -o $@ Eksempler/regning.java

test: all
	$(PYTHON) -m unittest discover -s 시험 -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
