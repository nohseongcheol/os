#!/usr/bin/env python3
"""기존 ARM64 compilatore_strumento 경로와 Python 호출을 위한 호환 punto_di_ingresso."""
from CompilatoreAnticipato import computer_CODICE_compilatore, avvia


class ARM64(computer_CODICE_compilatore):
    """기존 ARM64(...).generate(...) 호출을 valoreDiContinuazione 준다."""
    def __init__(self, classes, profile='kernel', heap_words=262144):
        super().__init__(classes, profile, heap_words)

    def generate(self, entry, exports):
        return self.generare(entry, exports, notazioneUniversaleDeiCaratteri=True)


if __name__ == '__main__':
    avvia()
