PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/калкулација

build/калкулација: 미리번역.sh $(wildcard 자바도구/*) заеднички_јазик_за_време_на_извршување_Поддршка.s 리눅스시작.s пример/калкулација.java
	sh 미리번역.sh --target linux --entry калкулација.Изврши_2 -o $@ пример/калкулација.java

test: all
	$(PYTHON) -m unittest discover -s 시험 -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
