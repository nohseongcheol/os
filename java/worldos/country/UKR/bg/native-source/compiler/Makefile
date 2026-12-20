PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/изчисление

build/изчисление: 미리번역.sh $(wildcard 자바도구/*) обща_езикова_среда_Поддръжка.s ВходнаТочкаНаПроцесВLinux.s пример/изчисление.java
	sh 미리번역.sh --target linux --entry изчисление.Стартиране -o $@ пример/изчисление.java

test: all
	$(PYTHON) -m unittest discover -s Тестове -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
