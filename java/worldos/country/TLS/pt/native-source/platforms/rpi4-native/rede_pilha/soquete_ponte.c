#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
/* Preserve the deterministic Java loopback endpoints; route external IPv4 to lwIP. */
#include "rede_pilha.h"
extern int32_t criarSocketDeDatagramaLocal(int32_t,int32_t,int32_t), associarDatagramaLocal(int32_t,int32_t,int32_t);
extern int32_t enviarDatagramaLocal(int32_t,int32_t,int32_t,int32_t), receberDatagramaLocal(int32_t,int32_t);
extern int32_t portaDoDatagramaLocal(int32_t), endereçoDoDatagramaLocal(int32_t), parDoDatagramaLocal(int32_t), fecharDatagramaLocal(int32_t);
extern int32_t gravarNaRedeJava(int32_t,int32_t),lerDaRedeJava(int32_t);
extern int32_t criarFluxoLocal(void),associarFluxoLocal(int32_t,int32_t,int32_t),escutarFluxoLocal(int32_t,int32_t);
extern int32_t ligarFluxoLocal(int32_t,int32_t,int32_t),aceitarFluxoLocal(int32_t),lerDoFluxoLocal(int32_t,int32_t),escreverNoFluxoLocal(int32_t,int32_t);
extern int32_t portaDoFluxoLocal(int32_t),parDoFluxoLocal(int32_t),fecharFluxoLocal(int32_t);
static int externo[24];
static int qualquerEndereço[24], escutaDupla[24], UDP_externo_par[8], limite_email[8];
static int externo_número(int identificador_de_arquivo) { return identificador_de_arquivo>=32 && identificador_de_arquivo<56 ? externo[identificador_de_arquivo-32]-1 : -1; }
static int colar_SMS(int identificador_de_arquivo,int TIPO_área) {
    if(identificador_de_arquivo<32||identificador_de_arquivo>=56)return -9;int Anterior_item=externo_número(identificador_de_arquivo);if(Anterior_item>=0)return Anterior_item;
    int item_CONT_NÚM=Criar_soquete_empresa(TIPO_área);if(item_CONT_NÚM>=0)externo[identificador_de_arquivo-32]=item_CONT_NÚM+1;return item_CONT_NÚM;
}
int32_t criarSocketJava(int32_t primeiroValor,int32_t SEGUNDO_VALOR,int32_t ponto_de_código){return criarSocketDeDatagramaLocal(primeiroValor,SEGUNDO_VALOR,ponto_de_código);}
int32_t associarSocketJava(int32_t identificador_de_arquivo,int32_t endereço_na_Internet,int32_t número_da_porta){
    if(endereço_na_Internet==0x7f000001)return associarDatagramaLocal(identificador_de_arquivo,endereço_na_Internet,número_da_porta);
    if(endereço_na_Internet!=0&&endereço_na_Internet!=leitura_rede_Status(0,0))return -99;
    int valorDevolvido=associarDatagramaLocal(identificador_de_arquivo,0,número_da_porta);if(valorDevolvido<0)return valorDevolvido;
    int item_CONT_NÚM=colar_SMS(identificador_de_arquivo,2);if(item_CONT_NÚM<0)return item_CONT_NÚM;valorDevolvido=NET_BIND(item_CONT_NÚM,leitura_rede_Status(0,0),portaDoDatagramaLocal(identificador_de_arquivo));if(!valorDevolvido)limite_email[identificador_de_arquivo-32]=endereço_na_Internet;return valorDevolvido;
}
int32_t enviarPelaRedeJava(int32_t identificador_de_arquivo,int32_t endereço_na_Internet,int32_t número_da_porta,int32_t Tamanho){
    if(endereço_na_Internet==0x7f000001)return enviarDatagramaLocal(identificador_de_arquivo,endereço_na_Internet,número_da_porta,Tamanho);
    if(Tamanho<0||Tamanho>512)return -90;if(número_da_porta<1||número_da_porta>65535)return -22;
    if(portaDoDatagramaLocal(identificador_de_arquivo)<0)return -9;
    if(endereçoDoDatagramaLocal(identificador_de_arquivo)==0x7f000001)return -101;
    int item_CONT_NÚM=externo_número(identificador_de_arquivo);if(item_CONT_NÚM<0){int valorDevolvido=0;if(portaDoDatagramaLocal(identificador_de_arquivo)==0)valorDevolvido=associarDatagramaLocal(identificador_de_arquivo,0,0);if(valorDevolvido<0)return valorDevolvido;item_CONT_NÚM=colar_SMS(identificador_de_arquivo,2);if(item_CONT_NÚM<0)return item_CONT_NÚM;valorDevolvido=NET_BIND(item_CONT_NÚM,leitura_rede_Status(0,0),portaDoDatagramaLocal(identificador_de_arquivo));if(valorDevolvido<0)return valorDevolvido;}
    unsigned char dados[512];for(int índiceOrdinal=0;índiceOrdinal<Tamanho;índiceOrdinal++)dados[índiceOrdinal]=lerDaRedeJava(índiceOrdinal);return enviar_datagrama(item_CONT_NÚM,dados,Tamanho,endereço_na_Internet,número_da_porta);
}
int32_t receberNaRedeJava(int32_t identificador_de_arquivo,int32_t Tamanho){
    int item_CONT_NÚM=externo_número(identificador_de_arquivo);if(item_CONT_NÚM<0)return receberDatagramaLocal(identificador_de_arquivo,Tamanho);if(Tamanho<0||Tamanho>512)return -22;
    int local=receberDatagramaLocal(identificador_de_arquivo,Tamanho);if(local!=-11){UDP_externo_par[identificador_de_arquivo-32]=0;return local;}
    unsigned char dados[512];int valorDevolvido=receber_datagrama(item_CONT_NÚM,dados,Tamanho);if(valorDevolvido>=0)UDP_externo_par[identificador_de_arquivo-32]=1;for(int índiceOrdinal=0;índiceOrdinal<valorDevolvido;índiceOrdinal++)gravarNaRedeJava(índiceOrdinal,dados[índiceOrdinal]);return valorDevolvido;
}
int32_t portaDaRedeJava(int32_t identificador_de_arquivo){int item_CONT_NÚM=externo_número(identificador_de_arquivo);return item_CONT_NÚM<0?portaDoDatagramaLocal(identificador_de_arquivo):(int32_t)rede_número_da_porta(item_CONT_NÚM);}
int32_t endereçoDaRedeJava(int32_t identificador_de_arquivo){return externo_número(identificador_de_arquivo)<0?endereçoDoDatagramaLocal(identificador_de_arquivo):limite_email[identificador_de_arquivo-32];}
int32_t parDaRedeJava(int32_t identificador_de_arquivo){int item_CONT_NÚM=externo_número(identificador_de_arquivo);return item_CONT_NÚM<0||!UDP_externo_par[identificador_de_arquivo-32]?parDoDatagramaLocal(identificador_de_arquivo):(int32_t)par_número_da_porta(item_CONT_NÚM);}
int32_t destinoRemotoJava(int32_t identificador_de_arquivo){int item_CONT_NÚM=externo_número(identificador_de_arquivo);return item_CONT_NÚM<0||!UDP_externo_par[identificador_de_arquivo-32]?0x7f000001:(int32_t)NET_par_email(item_CONT_NÚM);}
int32_t fecharRedeJava(int32_t identificador_de_arquivo){int item_CONT_NÚM=externo_número(identificador_de_arquivo);if(item_CONT_NÚM>=0){Close_rede(item_CONT_NÚM);externo[identificador_de_arquivo-32]=0;}if(identificador_de_arquivo>=32&&identificador_de_arquivo<40)UDP_externo_par[identificador_de_arquivo-32]=limite_email[identificador_de_arquivo-32]=0;return fecharDatagramaLocal(identificador_de_arquivo);}
int32_t criarFluxoJava(void){return criarFluxoLocal();}
int32_t associarFluxoJava(int32_t identificador_de_arquivo,int32_t endereço_na_Internet,int32_t número_da_porta){
    if(endereço_na_Internet==0||endereço_na_Internet==0x7f000001){int valorDevolvido=associarFluxoLocal(identificador_de_arquivo,endereço_na_Internet,número_da_porta);if(!valorDevolvido)qualquerEndereço[identificador_de_arquivo-32]=endereço_na_Internet==0;return valorDevolvido;}
    if(endereço_na_Internet!=leitura_rede_Status(0,0))return -99;int valorDevolvido=associarFluxoLocal(identificador_de_arquivo,0,número_da_porta);if(valorDevolvido<0)return valorDevolvido;
    int item_CONT_NÚM=colar_SMS(identificador_de_arquivo,1);return item_CONT_NÚM<0?item_CONT_NÚM:NET_BIND(item_CONT_NÚM,endereço_na_Internet,portaDoFluxoLocal(identificador_de_arquivo));
}
int32_t escutarFluxoJava(int32_t identificador_de_arquivo,int32_t lista_de_pendências){
    int item_CONT_NÚM=externo_número(identificador_de_arquivo);if(item_CONT_NÚM<0){int valorDevolvido=escutarFluxoLocal(identificador_de_arquivo,lista_de_pendências);if(valorDevolvido<0||!qualquerEndereço[identificador_de_arquivo-32])return valorDevolvido;
        item_CONT_NÚM=colar_SMS(identificador_de_arquivo,1);if(item_CONT_NÚM<0)return item_CONT_NÚM;valorDevolvido=NET_BIND(item_CONT_NÚM,leitura_rede_Status(0,0),portaDoFluxoLocal(identificador_de_arquivo));if(valorDevolvido<0)return valorDevolvido;escutaDupla[identificador_de_arquivo-32]=1;
    }return lista_de_pendências<1?-22:NET_escutar(item_CONT_NÚM);
}
int32_t ligarFluxoJava(int32_t identificador_de_arquivo,int32_t endereço_na_Internet,int32_t número_da_porta){
    if(endereço_na_Internet==0x7f000001 && externo_número(identificador_de_arquivo)<0)return ligarFluxoLocal(identificador_de_arquivo,endereço_na_Internet,número_da_porta);
    if(portaDoFluxoLocal(identificador_de_arquivo)<0)return -9;int item_CONT_NÚM=colar_SMS(identificador_de_arquivo,1);return item_CONT_NÚM<0?item_CONT_NÚM:NET_Conexão(item_CONT_NÚM,endereço_na_Internet,número_da_porta);
}
int32_t aceitarFluxoJava(int32_t identificador_de_arquivo){
    int item_CONT_NÚM=externo_número(identificador_de_arquivo);if(item_CONT_NÚM<0)return aceitarFluxoLocal(identificador_de_arquivo);
    if(escutaDupla[identificador_de_arquivo-32]){int local=aceitarFluxoLocal(identificador_de_arquivo);if(local!=-11)return local;}
    int par_VALOR=NET_aceitar(item_CONT_NÚM);if(par_VALOR<0)return par_VALOR;
    int meta=criarFluxoLocal();if(meta<0){Close_rede(par_VALOR);return meta;}externo[meta-32]=par_VALOR+1;return meta;
}
int32_t lerDoFluxoJava(int32_t identificador_de_arquivo,int32_t Tamanho){
    int item_CONT_NÚM=externo_número(identificador_de_arquivo);if(item_CONT_NÚM<0)return lerDoFluxoLocal(identificador_de_arquivo,Tamanho);if(Tamanho<0||Tamanho>512)return -22;
    unsigned char dados[512];int valorDevolvido=NET_leitura(item_CONT_NÚM,dados,Tamanho);for(int índiceOrdinal=0;índiceOrdinal<valorDevolvido;índiceOrdinal++)gravarNaRedeJava(índiceOrdinal,dados[índiceOrdinal]);return valorDevolvido;
}
int32_t escreverNoFluxoJava(int32_t identificador_de_arquivo,int32_t Tamanho){
    int item_CONT_NÚM=externo_número(identificador_de_arquivo);if(item_CONT_NÚM<0)return escreverNoFluxoLocal(identificador_de_arquivo,Tamanho);if(Tamanho<0||Tamanho>512)return -22;
    unsigned char dados[512];for(int índiceOrdinal=0;índiceOrdinal<Tamanho;índiceOrdinal++)dados[índiceOrdinal]=lerDaRedeJava(índiceOrdinal);return NET_gravar(item_CONT_NÚM,dados,Tamanho);
}
int32_t portaDoFluxoJava(int32_t identificador_de_arquivo){int item_CONT_NÚM=externo_número(identificador_de_arquivo);return item_CONT_NÚM<0?portaDoFluxoLocal(identificador_de_arquivo):(int32_t)rede_número_da_porta(item_CONT_NÚM);}
int32_t parDoFluxoJava(int32_t identificador_de_arquivo){int item_CONT_NÚM=externo_número(identificador_de_arquivo);return item_CONT_NÚM<0?parDoFluxoLocal(identificador_de_arquivo):(int32_t)par_número_da_porta(item_CONT_NÚM);}
int32_t endereçoDoFluxoJava(int32_t identificador_de_arquivo){return externo_número(identificador_de_arquivo)<0?0x7f000001:escutaDupla[identificador_de_arquivo-32]?0:leitura_rede_Status(0,0);}
int32_t fecharFluxoJava(int32_t identificador_de_arquivo){int item_CONT_NÚM=externo_número(identificador_de_arquivo);if(item_CONT_NÚM>=0){Close_rede(item_CONT_NÚM);externo[identificador_de_arquivo-32]=0;}if(identificador_de_arquivo>=40&&identificador_de_arquivo<56)qualquerEndereço[identificador_de_arquivo-32]=escutaDupla[identificador_de_arquivo-32]=0;return fecharFluxoLocal(identificador_de_arquivo);}

extern __typeof__(fecharRedeJava) jnet_close __attribute__((alias("fecharRedeJava")));
extern __typeof__(criarSocketJava) jnet_socket __attribute__((alias("criarSocketJava")));
extern __typeof__(associarSocketJava) jnet_bind __attribute__((alias("associarSocketJava")));
extern __typeof__(receberNaRedeJava) jnet_recv __attribute__((alias("receberNaRedeJava")));
extern __typeof__(enviarPelaRedeJava) jnet_send __attribute__((alias("enviarPelaRedeJava")));
extern __typeof__(parDaRedeJava) jnet_peer __attribute__((alias("parDaRedeJava")));
extern __typeof__(destinoRemotoJava) jnet_remote __attribute__((alias("destinoRemotoJava")));
extern __typeof__(portaDaRedeJava) jnet_port __attribute__((alias("portaDaRedeJava")));
extern __typeof__(endereçoDaRedeJava) jnet_address __attribute__((alias("endereçoDaRedeJava")));
extern __typeof__(fecharFluxoJava) jstream_close __attribute__((alias("fecharFluxoJava")));
extern __typeof__(escutarFluxoJava) jstream_listen __attribute__((alias("escutarFluxoJava")));
extern __typeof__(criarFluxoJava) jstream_create __attribute__((alias("criarFluxoJava")));
extern __typeof__(associarFluxoJava) jstream_bind __attribute__((alias("associarFluxoJava")));
extern __typeof__(parDoFluxoJava) jstream_peer __attribute__((alias("parDoFluxoJava")));
extern __typeof__(escreverNoFluxoJava) jstream_write __attribute__((alias("escreverNoFluxoJava")));
extern __typeof__(ligarFluxoJava) jstream_connect __attribute__((alias("ligarFluxoJava")));
extern __typeof__(aceitarFluxoJava) jstream_accept __attribute__((alias("aceitarFluxoJava")));
extern __typeof__(lerDoFluxoJava) jstream_read __attribute__((alias("lerDoFluxoJava")));
extern __typeof__(portaDoFluxoJava) jstream_port __attribute__((alias("portaDoFluxoJava")));
extern __typeof__(endereçoDoFluxoJava) jstream_address __attribute__((alias("endereçoDoFluxoJava")));
