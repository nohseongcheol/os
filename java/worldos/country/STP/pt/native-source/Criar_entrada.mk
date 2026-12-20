CompiladorJava ?= javac
lançadorJava ?= java
herdado_fonte_Arquivos := $(shell find herdado_fonte -type f -name '*.java' | sort)
aula_saída_Diretório := resultado/aula_VALOR
marcaDeConclusão := $(aula_saída_Diretório)/.estáConcluído

.PHONY: compilarTudo Verificações host verificarHangul TIRAR_BLD BLD_foto

compilarTudo: Verificações

$(marcaDeConclusão): $(herdado_fonte_Arquivos)
	mkdir -p $(aula_saída_Diretório)
	$(CompiladorJava) -encoding UTF-8 -Xlint:all -Werror -d $(aula_saída_Diretório) $(herdado_fonte_Arquivos)
	touch $(marcaDeConclusão)

verificarHangul:
	@sh ferramentas/verificarNomesEmHangul.sh

Verificações: verificarHangul $(marcaDeConclusão)
	$(lançadorJava) -ea -cp $(aula_saída_Diretório) São_Tomé_e_Príncipe.JStpOS.testes.testarConjuntoCompleto

host: Verificações
	$(lançadorJava) -cp $(aula_saída_Diretório) São_Tomé_e_Príncipe.JStpOS.host.host_inicialização

# 별도 os/의 제한형 Java 네이티브 커널을 빌드한다.
# 기존 herdado_fonte/의 objeto_VALOR RotinasDeBase 관리 kernel_VALOR 전체를 AOT 변환하는 대상은 아니다.
BLD_foto:
	$(MAKE) -C os iso

TIRAR_BLD:
	rm -rf resultado
