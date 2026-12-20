#!/usr/bin/env python3
"""기존 ARM64 compiler_hulpmiddel 경로와 Python 호출을 위한 호환 beginpunt."""
from Voorafcompiler import machine_CODE_compiler, starten


class ARM64(machine_CODE_compiler):
    """기존 ARM64(...).generate(...) 호출을 vervolgwaarde 준다."""
    def __init__(self, classes, profile='kernel', heap_words=262144):
        super().__init__(classes, profile, heap_words)

    def generate(self, entry, exports):
        return self.genereren(entry, exports, universeleTekenweergave=True)


if __name__ == '__main__':
    starten()
