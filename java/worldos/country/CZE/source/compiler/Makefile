PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/kalkulace

build/kalkulace: 미리번역.sh $(wildcard 자바도구/*) CLR_vzpěra.s VstupníBodProcesuLinux.s příklad/kalkulace.java
	sh 미리번역.sh --target linux --entry kalkulace.Spustit_2 -o $@ příklad/kalkulace.java

test: all
	$(PYTHON) -m unittest discover -s zkoušky -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
