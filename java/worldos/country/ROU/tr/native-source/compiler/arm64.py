#!/usr/bin/env python3
"""기존 ARM64 derleyici_araç 경로와 Python 호출을 위한 호환 giriş_noktası."""
from ÖncedenDerleyici import makine_KOD_derleyici, çalıştır


class ARM64(makine_KOD_derleyici):
    """기존 ARM64(...).generate(...) 호출을 sonrakiBaytDeğeri 준다."""
    def __init__(self, classes, profile='kernel', heap_words=262144):
        super().__init__(classes, profile, heap_words)

    def generate(self, entry, exports):
        return self.oluşturmak(entry, exports, evrenselKarakterGösterimi=True)


if __name__ == '__main__':
    çalıştır()
