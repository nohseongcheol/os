#include "../denominación/nombresEnlazarMáquina.h"
#include "informaciónPantalla.h"
/* Small native peer layer for the explicitly supported Swing subset. */
#include <stdint.h>
#include <stddef.h>
extern uintptr_t píxelPlaca(uintptr_t,uintptr_t,uintptr_t),terminalPlaca(uintptr_t);
extern void glifoTerminal(unsigned,unsigned,unsigned,unsigned,unsigned);
extern void *memset(void *,int,size_t);
typedef struct { int valorCategoría,padre,coordenadaCoordenadaHorizontal,coordenadaCoordenadaVertical,valorAnchuraSolicitado,valorAlturaSolicitado,esMostrado,disposiciónManual,políticaDisposición;unsigned texto[128],longitud; } estadoValorComponenteVisual;
static estadoValorComponenteVisual nodos[4][32];
static int enfocado[4],listaEvento[4][16];static unsigned entradaElementoPrimero[4],númeroElementosEntradaElemento[4],resultadoSinSigno[4],valorLargoSinSigno[4];
static void evento(int objetoPropietario,int valor){if(númeroElementosEntradaElemento[objetoPropietario]<16){listaEvento[objetoPropietario][(entradaElementoPrimero[objetoPropietario]+númeroElementosEntradaElemento[objetoPropietario])%16]=valor;númeroElementosEntradaElemento[objetoPropietario]++;}}
static estadoValorComponenteVisual *valorElemento(int objetoPropietario,int valorIdentificador){return objetoPropietario>=0&&objetoPropietario<4&&valorIdentificador>0&&valorIdentificador<=32&&nodos[objetoPropietario][valorIdentificador-1].valorCategoría?&nodos[objetoPropietario][valorIdentificador-1]:0;}
static void regiónRectangular(int coordenadaCoordenadaHorizontal,int coordenadaCoordenadaVertical,int valorAnchuraSolicitado,int valorAlturaSolicitado,unsigned colorPíxel){rellenarRectánguloPlaca(coordenadaCoordenadaHorizontal,coordenadaCoordenadaVertical,valorAnchuraSolicitado,valorAlturaSolicitado,colorPíxel);}
int visiblePantalla(int objetoPropietario){if(objetoPropietario<0||objetoPropietario>=4)return 0;for(int índiceOrdinal=0;índiceOrdinal<32;índiceOrdinal++)if(nodos[objetoPropietario][índiceOrdinal].valorCategoría==1&&nodos[objetoPropietario][índiceOrdinal].esMostrado)return 1;return 0;}
void inicializarPantalla(int objetoPropietario){memset(nodos[objetoPropietario],0,sizeof(nodos[objetoPropietario]));númeroElementosEntradaElemento[objetoPropietario]=entradaElementoPrimero[objetoPropietario]=enfocado[objetoPropietario]=valorLargoSinSigno[objetoPropietario]=0;}
static void posición(int objetoPropietario,estadoValorComponenteVisual *valorAnchuraSolicitado,int *coordenadaCoordenadaHorizontal,int *coordenadaCoordenadaVertical){*coordenadaCoordenadaHorizontal=valorAnchuraSolicitado->coordenadaCoordenadaHorizontal;*coordenadaCoordenadaVertical=valorAnchuraSolicitado->coordenadaCoordenadaVertical;int posiciónDatos=valorAnchuraSolicitado->padre;for(int númeroElementosElementoLista=0;posiciónDatos&&númeroElementosElementoLista<32;númeroElementosElementoLista++){estadoValorComponenteVisual *ladoSuperior=valorElemento(objetoPropietario,posiciónDatos);if(!ladoSuperior)break;*coordenadaCoordenadaHorizontal+=ladoSuperior->coordenadaCoordenadaHorizontal;*coordenadaCoordenadaVertical+=ladoSuperior->coordenadaCoordenadaVertical+(ladoSuperior->valorCategoría==1?30:0);posiciónDatos=ladoSuperior->padre;}}
static int esPresentado(int objetoPropietario,estadoValorComponenteVisual *valorAnchuraSolicitado){for(int númeroElementosElementoLista=0;númeroElementosElementoLista<32;númeroElementosElementoLista++){if(!valorAnchuraSolicitado->esMostrado)return 0;if(valorAnchuraSolicitado->valorCategoría==1)return 1;valorAnchuraSolicitado=valorElemento(objetoPropietario,valorAnchuraSolicitado->padre);if(!valorAnchuraSolicitado)return 0;}return 0;}
static void texto(int coordenadaCoordenadaHorizontal,int coordenadaCoordenadaVertical,estadoValorComponenteVisual *valorAnchuraSolicitado,int datosMáximo,unsigned colorPíxel,unsigned colorFondo){int posiciónActual=0;for(unsigned índiceOrdinal=0;índiceOrdinal<valorAnchuraSolicitado->longitud;índiceOrdinal++){unsigned codificaciónEstadoCarácter=valorAnchuraSolicitado->texto[índiceOrdinal],valorAnchura=codificaciónEstadoCarácter>=256?16:8;if(posiciónActual+(int)valorAnchura>datosMáximo)break;glifoTerminal(coordenadaCoordenadaHorizontal+posiciónActual,coordenadaCoordenadaVertical,codificaciónEstadoCarácter,colorPíxel,colorFondo);posiciónActual+=valorAnchura;}}
void pantallaRedibujar(int objetoPropietario){
    if(!visiblePantalla(objetoPropietario))return;
    for(int ordenProcesamiento=1;ordenProcesamiento<=5;ordenProcesamiento++)for(int índiceOrdinal=0;índiceOrdinal<32;índiceOrdinal++){
        estadoValorComponenteVisual *valorAnchuraSolicitado=&nodos[objetoPropietario][índiceOrdinal];if(valorAnchuraSolicitado->valorCategoría!=ordenProcesamiento||!esPresentado(objetoPropietario,valorAnchuraSolicitado))continue;int coordenadaCoordenadaHorizontal,coordenadaCoordenadaVertical;posición(objetoPropietario,valorAnchuraSolicitado,&coordenadaCoordenadaHorizontal,&coordenadaCoordenadaVertical);
        if(ordenProcesamiento==1){regiónRectangular(coordenadaCoordenadaHorizontal,coordenadaCoordenadaVertical,valorAnchuraSolicitado->valorAnchuraSolicitado,valorAnchuraSolicitado->valorAlturaSolicitado,0xeee9e0);regiónRectangular(coordenadaCoordenadaHorizontal,coordenadaCoordenadaVertical,valorAnchuraSolicitado->valorAnchuraSolicitado,30,0x905020);texto(coordenadaCoordenadaHorizontal+10,coordenadaCoordenadaVertical+7,valorAnchuraSolicitado,valorAnchuraSolicitado->valorAnchuraSolicitado-50,0xffffff,0x905020);regiónRectangular(coordenadaCoordenadaHorizontal+valorAnchuraSolicitado->valorAnchuraSolicitado-28,coordenadaCoordenadaVertical+4,24,22,0x5555b8);glifoTerminal(coordenadaCoordenadaHorizontal+valorAnchuraSolicitado->valorAnchuraSolicitado-20,coordenadaCoordenadaVertical+7,'X',0xffffff,0x5555b8);}
        if(ordenProcesamiento==2)regiónRectangular(coordenadaCoordenadaHorizontal,coordenadaCoordenadaVertical,valorAnchuraSolicitado->valorAnchuraSolicitado,valorAnchuraSolicitado->valorAlturaSolicitado,0xeee9e0);
        if(ordenProcesamiento>=3){unsigned colorFondo=ordenProcesamiento==4?0xc0ab86:ordenProcesamiento==5?0xffffff:0xeee9e0;if(ordenProcesamiento!=3)regiónRectangular(coordenadaCoordenadaHorizontal,coordenadaCoordenadaVertical,valorAnchuraSolicitado->valorAnchuraSolicitado,valorAnchuraSolicitado->valorAlturaSolicitado,colorFondo);texto(coordenadaCoordenadaHorizontal+4,coordenadaCoordenadaVertical+4,valorAnchuraSolicitado,valorAnchuraSolicitado->valorAnchuraSolicitado-8,0x201a15,colorFondo);if(ordenProcesamiento==5&&enfocado[objetoPropietario]==índiceOrdinal+1)regiónRectangular(coordenadaCoordenadaHorizontal,coordenadaCoordenadaVertical+valorAnchuraSolicitado->valorAlturaSolicitado-2,valorAnchuraSolicitado->valorAnchuraSolicitado,2,0x905020);}
    }
}
int superponerPantalla(int objetoPropietario,int coordenadaCoordenadaHorizontal,int coordenadaCoordenadaVertical){
    if(!visiblePantalla(objetoPropietario))return 0;
    for(int índiceOrdinal=0;índiceOrdinal<32;índiceOrdinal++){
        estadoValorComponenteVisual *ventana=&nodos[objetoPropietario][índiceOrdinal];
        if(ventana->valorCategoría==1&&ventana->esMostrado&&coordenadaCoordenadaHorizontal>=ventana->coordenadaCoordenadaHorizontal&&coordenadaCoordenadaVertical>=ventana->coordenadaCoordenadaVertical&&
           coordenadaCoordenadaHorizontal<ventana->coordenadaCoordenadaHorizontal+ventana->valorAnchuraSolicitado&&coordenadaCoordenadaVertical<ventana->coordenadaCoordenadaVertical+ventana->valorAlturaSolicitado)return 1;
    }return 0;
}
int punteroPantalla(int objetoPropietario,unsigned esPulsado,int coordenadaCoordenadaHorizontal,int coordenadaCoordenadaVertical){
    if(!visiblePantalla(objetoPropietario))return 0;
    if(esPulsado&1)for(int índiceOrdinal=31;índiceOrdinal>=0;índiceOrdinal--){estadoValorComponenteVisual *valorAnchuraSolicitado=&nodos[objetoPropietario][índiceOrdinal];if(!valorAnchuraSolicitado->valorCategoría||!esPresentado(objetoPropietario,valorAnchuraSolicitado))continue;int coordenadaHorizontalVentana,coordenadaVerticalVentana;posición(objetoPropietario,valorAnchuraSolicitado,&coordenadaHorizontalVentana,&coordenadaVerticalVentana);
        if(coordenadaCoordenadaHorizontal<coordenadaHorizontalVentana||coordenadaCoordenadaVertical<coordenadaVerticalVentana||coordenadaCoordenadaHorizontal>=coordenadaHorizontalVentana+valorAnchuraSolicitado->valorAnchuraSolicitado||coordenadaCoordenadaVertical>=coordenadaVerticalVentana+valorAnchuraSolicitado->valorAlturaSolicitado)continue;
        if(valorAnchuraSolicitado->valorCategoría==1&&coordenadaCoordenadaVertical<coordenadaVerticalVentana+30&&coordenadaCoordenadaHorizontal>=coordenadaHorizontalVentana+valorAnchuraSolicitado->valorAnchuraSolicitado-28){if(valorAnchuraSolicitado->políticaDisposición!=0)valorAnchuraSolicitado->esMostrado=0;evento(objetoPropietario,0x10000+índiceOrdinal+1);terminalPlaca(3);return 1;}
        if(valorAnchuraSolicitado->valorCategoría==4){evento(objetoPropietario,índiceOrdinal+1);return 1;}if(valorAnchuraSolicitado->valorCategoría==5){enfocado[objetoPropietario]=índiceOrdinal+1;terminalPlaca(3);return 1;}
        if(valorAnchuraSolicitado->valorCategoría==1)return 1;
    }return 0;
}
void pulsarPantalla(int objetoPropietario,unsigned valorSegundo){
    estadoValorComponenteVisual *valorAnchuraSolicitado=valorElemento(objetoPropietario,enfocado[objetoPropietario]);if(!valorAnchuraSolicitado||valorAnchuraSolicitado->valorCategoría!=5)return;
    if(valorSegundo==13||valorSegundo==10){evento(objetoPropietario,enfocado[objetoPropietario]);return;}
    if(valorSegundo==8||valorSegundo==127){if(valorAnchuraSolicitado->longitud)valorAnchuraSolicitado->longitud--;valorLargoSinSigno[objetoPropietario]=0;}
    else{
        unsigned codificaciónEstadoCarácter=valorSegundo;
        if(valorLargoSinSigno[objetoPropietario]){if((valorSegundo&192)!=128){valorLargoSinSigno[objetoPropietario]=0;return;}resultadoSinSigno[objetoPropietario]=(resultadoSinSigno[objetoPropietario]<<6)|(valorSegundo&63);if(--valorLargoSinSigno[objetoPropietario])return;codificaciónEstadoCarácter=resultadoSinSigno[objetoPropietario];}
        else if(valorSegundo>=0xc2&&valorSegundo<=0xf4){valorLargoSinSigno[objetoPropietario]=valorSegundo<0xe0?1:valorSegundo<0xf0?2:3;resultadoSinSigno[objetoPropietario]=valorSegundo&((1u<<(6-valorLargoSinSigno[objetoPropietario]))-1);return;}
        else if(valorSegundo<32||valorSegundo>=128)return;
        if(codificaciónEstadoCarácter>0x10ffff||(codificaciónEstadoCarácter>=0xd800&&codificaciónEstadoCarácter<=0xdfff))return;if(valorAnchuraSolicitado->longitud<127)valorAnchuraSolicitado->texto[valorAnchuraSolicitado->longitud++]=codificaciónEstadoCarácter;
    }
    terminalPlaca(3);
}
int invocarPantalla(int objetoPropietario,unsigned acción,int valorIdentificador,int valorPrimero,int valorSegundo,int códigoCarácter,int datosDestino){
    if(objetoPropietario<0||objetoPropietario>=4)return -22;estadoValorComponenteVisual *valorAnchuraSolicitado=valorElemento(objetoPropietario,valorIdentificador);
    if(acción==0){if(valorIdentificador<1||valorIdentificador>5)return -22;for(int índiceOrdinal=0;índiceOrdinal<32;índiceOrdinal++)if(nodos[objetoPropietario][índiceOrdinal].valorCategoría==0){valorAnchuraSolicitado=&nodos[objetoPropietario][índiceOrdinal];memset(valorAnchuraSolicitado,0,sizeof(*valorAnchuraSolicitado));valorAnchuraSolicitado->valorCategoría=valorIdentificador;valorAnchuraSolicitado->esMostrado=valorIdentificador!=1;valorAnchuraSolicitado->valorAnchuraSolicitado=valorIdentificador==1?380:220;valorAnchuraSolicitado->valorAlturaSolicitado=valorIdentificador==1?240:28;valorAnchuraSolicitado->políticaDisposición=1;valorAnchuraSolicitado->coordenadaCoordenadaHorizontal=valorIdentificador==1?130:16;valorAnchuraSolicitado->coordenadaCoordenadaVertical=valorIdentificador==1?110:16;return índiceOrdinal+1;}return -28;}
    if(acción==5){if(!númeroElementosEntradaElemento[objetoPropietario])return 0;int valorDevuelto=listaEvento[objetoPropietario][entradaElementoPrimero[objetoPropietario]];entradaElementoPrimero[objetoPropietario]=(entradaElementoPrimero[objetoPropietario]+1)%16;númeroElementosEntradaElemento[objetoPropietario]--;return valorDevuelto;}
    if(acción==6)return visiblePantalla(objetoPropietario);
    if(!valorAnchuraSolicitado)return -9;
    int mostradoEra=esPresentado(objetoPropietario,valorAnchuraSolicitado);
    if(acción==1){int anchuraFondo=anchuraPantallaPlaca(),alturaFondo=alturaPantallaPlaca();if(valorPrimero<0||valorSegundo<0||códigoCarácter<1||datosDestino<1||valorPrimero>anchuraFondo||valorSegundo>alturaFondo||códigoCarácter>anchuraFondo-valorPrimero||datosDestino>alturaFondo-valorSegundo)return -22;valorAnchuraSolicitado->coordenadaCoordenadaHorizontal=valorPrimero;valorAnchuraSolicitado->coordenadaCoordenadaVertical=valorSegundo;valorAnchuraSolicitado->valorAnchuraSolicitado=códigoCarácter;valorAnchuraSolicitado->valorAlturaSolicitado=datosDestino;valorAnchuraSolicitado->disposiciónManual=1;}
    else if(acción==2){estadoValorComponenteVisual *elementoHijo=valorElemento(objetoPropietario,valorPrimero);if(!elementoHijo||elementoHijo==valorAnchuraSolicitado||elementoHijo->valorCategoría==1)return -22;int posiciónDatos=valorIdentificador;for(int valorProfundidad=0;posiciónDatos&&valorProfundidad<32;valorProfundidad++){if(posiciónDatos==valorPrimero)return -22;estadoValorComponenteVisual *ladoSuperior=valorElemento(objetoPropietario,posiciónDatos);posiciónDatos=ladoSuperior?ladoSuperior->padre:0;}elementoHijo->padre=valorIdentificador;if(!elementoHijo->disposiciónManual){int nodosHermanos=0;for(int índiceOrdinal=0;índiceOrdinal<32;índiceOrdinal++)if(&nodos[objetoPropietario][índiceOrdinal]!=elementoHijo&&nodos[objetoPropietario][índiceOrdinal].padre==valorIdentificador)nodosHermanos++;elementoHijo->coordenadaCoordenadaVertical=16+nodosHermanos*36;}}
    else if(acción==3)valorAnchuraSolicitado->esMostrado=valorPrimero!=0;
    else if(acción==4)valorAnchuraSolicitado->esMostrado=0;
    else if(acción==7)valorAnchuraSolicitado->políticaDisposición=valorPrimero;
    else if(acción==8)return valorAnchuraSolicitado->longitud;
    else if(acción==9)return valorPrimero>=0&&(unsigned)valorPrimero<valorAnchuraSolicitado->longitud?valorAnchuraSolicitado->texto[valorPrimero]:-22;
    else return -22;
    if(mostradoEra||esPresentado(objetoPropietario,valorAnchuraSolicitado))terminalPlaca(3);return 0;
}
int textoPantalla(int objetoPropietario,int valorIdentificador,const uint32_t *Datos,unsigned númeroElementosElementoLista){estadoValorComponenteVisual *valorAnchuraSolicitado=valorElemento(objetoPropietario,valorIdentificador);if(!valorAnchuraSolicitado)return -9;if(númeroElementosElementoLista>127)return -22;for(unsigned índiceOrdinal=0;índiceOrdinal<númeroElementosElementoLista;índiceOrdinal++){unsigned codificaciónEstadoCarácter=Datos[índiceOrdinal];if(codificaciónEstadoCarácter>0x10ffff||(codificaciónEstadoCarácter>=0xd800&&codificaciónEstadoCarácter<=0xdfff))return -22;}for(unsigned índiceOrdinal=0;índiceOrdinal<númeroElementosElementoLista;índiceOrdinal++)valorAnchuraSolicitado->texto[índiceOrdinal]=Datos[índiceOrdinal];valorAnchuraSolicitado->longitud=númeroElementosElementoLista;if(esPresentado(objetoPropietario,valorAnchuraSolicitado))terminalPlaca(3);return 0;}

extern __typeof__(inicializarPantalla) gui_reset __attribute__((alias("inicializarPantalla")));
extern __typeof__(invocarPantalla) gui_call __attribute__((alias("invocarPantalla")));
extern __typeof__(pantallaRedibujar) gui_redraw __attribute__((alias("pantallaRedibujar")));
extern __typeof__(pulsarPantalla) gui_key __attribute__((alias("pulsarPantalla")));
extern __typeof__(punteroPantalla) gui_pointer __attribute__((alias("punteroPantalla")));
extern __typeof__(textoPantalla) gui_text __attribute__((alias("textoPantalla")));
extern __typeof__(visiblePantalla) gui_visible __attribute__((alias("visiblePantalla")));
