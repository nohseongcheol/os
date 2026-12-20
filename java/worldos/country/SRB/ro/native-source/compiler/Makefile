PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/sămădaș

build/sămădaș: 미리번역.sh $(wildcard 자바도구/*) CLR_suport.s IntrareProcesLinux.s exemplu/sămădaș.java
	sh 미리번역.sh --target linux --entry sămădaș.Pornește -o $@ exemplu/sămădaș.java

test: all
	$(PYTHON) -m unittest discover -s Teste -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
