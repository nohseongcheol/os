PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/kalkylering

build/kalkylering: 미리번역.sh $(wildcard 자바도구/*) CLR_stöd.s StartpunktFörLinuxprocess.s exempel/kalkylering.java
	sh 미리번역.sh --target linux --entry kalkylering.Kör -o $@ exempel/kalkylering.java

test: all
	$(PYTHON) -m unittest discover -s tester -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
