PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/ψηφοφορία

build/ψηφοφορία: 미리번역.sh $(wildcard 자바도구/*) 실행지원.s 리눅스시작.s παράδειγμα/ψηφοφορία.java
	sh 미리번역.sh --target linux --entry ψηφοφορία.시작 -o $@ παράδειγμα/ψηφοφορία.java

test: all
	$(PYTHON) -m unittest discover -s 시험 -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
