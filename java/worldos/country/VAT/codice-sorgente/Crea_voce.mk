CompilatoreJava ?= javac
lanciatoreJava ?= java
legacy_fonte_File := $(shell find legacy_fonte -type f -name '*.java' | sort)
Corso_output_elenco := risultato/Corso_VALORE
indicatoreDiCompletamento := $(Corso_output_elenco)/.èCompletato

.PHONY: compilaTutto Verifiche host controllaHangul LIBERA_BLD BLD_foto

compilaTutto: Verifiche

$(indicatoreDiCompletamento): $(legacy_fonte_File)
	mkdir -p $(Corso_output_elenco)
	$(CompilatoreJava) -encoding UTF-8 -Xlint:all -Werror -d $(Corso_output_elenco) $(legacy_fonte_File)
	touch $(indicatoreDiCompletamento)

controllaHangul:
	@sh strumenti/verificaNomiHangul.sh

Verifiche: controllaHangul $(indicatoreDiCompletamento)
	$(lanciatoreJava) -ea -cp $(Corso_output_elenco) Città_del_Vaticano.JVatOS.prove.verificaSuiteCompleta

host: Verifiche
	$(lanciatoreJava) -cp $(Corso_output_elenco) Città_del_Vaticano.JVatOS.host.host_avvio

# 별도 os/의 제한형 Java 네이티브 커널을 빌드한다.
# 기존 legacy_fonte/의 oggetto_VALORE RoutineDiBase 관리 kernel_VALORE 전체를 AOT 변환하는 대상은 아니다.
BLD_foto:
	$(MAKE) -C os iso

LIBERA_BLD:
	rm -rf risultato
