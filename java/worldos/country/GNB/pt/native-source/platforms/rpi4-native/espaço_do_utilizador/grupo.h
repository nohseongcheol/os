#ifndef nativo_grupo_Cabeçalho
#define nativo_grupo_Cabeçalho
#include <stddef.h>
int abrirPacoteJar(const char *Arquivo_entrada_nome);
int lerPacoteJar(const char *Nome, unsigned char *RC_dados, unsigned buffer_capacidade);
const char *classePrincipalDoPacote(void);
#endif
