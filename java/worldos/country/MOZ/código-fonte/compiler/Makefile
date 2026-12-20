PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/Cálculo

build/Cálculo: compilarAntecipadamente.sh $(wildcard FerramentasJava/*) SuporteExecução.s EntradaDoProcessoLinux.s Exemplos/Cálculo.java
	sh compilarAntecipadamente.sh --target linux --entry Cálculo.iniciar -o $@ Exemplos/Cálculo.java

test: all
	$(PYTHON) -m unittest discover -s testes -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
