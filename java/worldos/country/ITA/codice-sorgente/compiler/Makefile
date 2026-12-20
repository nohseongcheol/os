PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/Calcolo

build/Calcolo: compilaInAnticipo.sh $(wildcard StrumentiJava/*) CLR_Supporto.s IngressoProcessoLinux.s Esempi/Calcolo.java
	sh compilaInAnticipo.sh --target linux --entry Calcolo.avvia -o $@ Esempi/Calcolo.java

test: all
	$(PYTHON) -m unittest discover -s prove -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
