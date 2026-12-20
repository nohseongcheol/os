PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/계산

build/계산: 미리번역.sh $(wildcard 자바도구/*) ସାଧାରଣ_ଭାଷା_ରନ୍_ଟାଇମ୍_ସମର୍ଥନ.s 리눅스시작.s ଉଦାହରଣଗୁଡ଼ିକ/계산.java
	sh 미리번역.sh --target linux --entry 계산.ଚଳାନ୍ତୁ -o $@ ଉଦାହରଣଗୁଡ଼ିକ/계산.java

test: all
	$(PYTHON) -m unittest discover -s 시험 -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
