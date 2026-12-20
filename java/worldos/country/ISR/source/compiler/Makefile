PYTHON ?= python3
.PHONY: all test openjdk-build-local openjdk-test-local
all: build/חישוב

build/חישוב: 미리번역.sh $(wildcard 자바도구/*) זמן_ריצה_תמך.s נקודת_כניסה_לתהליך_לינוקס.s דוגמאות/חישוב.java
	sh 미리번역.sh --target linux --entry חישוב.הפעלה -o $@ דוגמאות/חישוב.java

test: all
	$(PYTHON) -m unittest discover -s בדיקות -p 'test_*.py' -v

openjdk-build-local:
	$(PYTHON) openjdk_local.py build

openjdk-test-local:
	$(PYTHON) openjdk_local.py test

.PHONY: clean
clean:
	rm -rf -- build
