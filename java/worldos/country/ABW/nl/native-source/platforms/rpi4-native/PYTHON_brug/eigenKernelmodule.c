// Python -> SVC -> Java RAM files / loopback and external IPv4 UDP / framebuffer.
#include "py/runtime.h"
#include "py/objstr.h"
#include "py/mperrno.h"
#include "roepAan.h"
#include "NetwerkABI.h"
static intptr_t resultaatGecontroleerd(intptr_t resultaat) { if (resultaat < 0) mp_raise_OSError(-resultaat); return resultaat; }
static const char *pad_argument(mp_obj_t WAARDE) {
    size_t item_AANTAL; const char *pad = mp_obj_str_get_data(WAARDE, &item_AANTAL);
    if (!item_AANTAL || item_AANTAL > 63) mp_raise_OSError(36 /* ENAMETOOLONG */);
    for (size_t rangindex = 0; rangindex < item_AANTAL; rangindex++) if (!pad[rangindex]) mp_raise_OSError(MP_EINVAL);
    return pad;
}
static mp_obj_t leesBestand(mp_obj_t Naam) {
    intptr_t bestandsingang = resultaatGecontroleerd(doeGebruikersaanroep(3, (uintptr_t)pad_argument(Naam), 0, 0, 0, 0, 0));
    // Allocate before opening would need a maximum-sized buffer. Protect fd across allocation failure.
    nlr_buf_t nietLokaleTerugkeer;
    if (nlr_push(&nietLokaleTerugkeer) == 0) {
        size_t Grootte = resultaatGecontroleerd(doeGebruikersaanroep(9, bestandsingang, 0, 0, 0, 0, 0));
        vstr_t gegevens; vstr_init_len(&gegevens, Grootte);
        intptr_t resultaat = doeGebruikersaanroep(2, bestandsingang, (uintptr_t)gegevens.buf, Grootte, 0, 0, 0);
        resultaatGecontroleerd(resultaat); gegevens.len = resultaat;
        mp_obj_t WAARDE = mp_obj_new_bytes_from_vstr(&gegevens);
        nlr_pop(); doeGebruikersaanroep(4, bestandsingang, 0, 0, 0, 0, 0); return WAARDE;
    }
    doeGebruikersaanroep(4, bestandsingang, 0, 0, 0, 0, 0); nlr_jump(nietLokaleTerugkeer.ret_val);
}
static MP_DEFINE_CONST_FUN_OBJ_1(Bestand_Lezer_object, leesBestand);
static mp_obj_t leesStandaardinvoer(mp_obj_t capaciteitslimiet) {
    mp_int_t Grootte=mp_obj_get_int(capaciteitslimiet);
    if(Grootte<0||Grootte>16384) mp_raise_OSError(MP_EINVAL);
    vstr_t gegevens; vstr_init_len(&gegevens,Grootte);
    intptr_t item_AANTAL=doeGebruikersaanroep(2,0,(uintptr_t)gegevens.buf,Grootte,0,0,0);
    if(item_AANTAL<0) { vstr_clear(&gegevens); resultaatGecontroleerd(item_AANTAL); }
    gegevens.len=item_AANTAL; return mp_obj_new_bytes_from_vstr(&gegevens);
}
static MP_DEFINE_CONST_FUN_OBJ_1(STDIN_Lezer_object, leesStandaardinvoer);
static mp_obj_t schrijven_Bestand(mp_obj_t Naam, mp_obj_t Inhoud_WAARDE) {
    const char *pad = pad_argument(Naam);
    mp_buffer_info_t gegevens; mp_get_buffer_raise(Inhoud_WAARDE, &gegevens, MP_BUFFER_READ);
    if (gegevens.len > 16384) mp_raise_OSError(MP_EFBIG);
    intptr_t bestandsingang = resultaatGecontroleerd(doeGebruikersaanroep(3, (uintptr_t)pad, 577, 0, 0, 0, 0));
    intptr_t invoer_AANTAL_8f7753a1 = doeGebruikersaanroep(1, bestandsingang, (uintptr_t)gegevens.buf, gegevens.len, 0, 0, 0);
    doeGebruikersaanroep(4, bestandsingang, 0, 0, 0, 0, 0); return mp_obj_new_int(resultaatGecontroleerd(invoer_AANTAL_8f7753a1));
}
static MP_DEFINE_CONST_FUN_OBJ_2(Bestand_Schrijver_object, schrijven_Bestand);
static mp_obj_t verwijderen_Bestand(mp_obj_t Naam) { resultaatGecontroleerd(doeGebruikersaanroep(11, (uintptr_t)pad_argument(Naam), 0, 0, 0, 0, 0)); return mp_const_none; }
static MP_DEFINE_CONST_FUN_OBJ_1(objectVoorBestandsverwijdering, verwijderen_Bestand);
static mp_obj_t Paint_rechthoek(size_t item_AANTAL, const mp_obj_t *argument_MATRIX) {
    (void)item_AANTAL; unsigned eersteWaarde[5]; for (unsigned rangindex = 0; rangindex < 5; rangindex++) eersteWaarde[rangindex] = mp_obj_get_int(argument_MATRIX[rangindex]);
    resultaatGecontroleerd(scherm_rechthoek(eersteWaarde[0], eersteWaarde[1], eersteWaarde[2], eersteWaarde[3], eersteWaarde[4])); return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_VAR_BETWEEN(rechthoek_object, 5, 5, Paint_rechthoek);
static mp_obj_t leesSchermgrootte(void) {
    mp_obj_t Grootte[2] = {mp_obj_new_int(resultaatGecontroleerd(leesSchermbreedte())), mp_obj_new_int(resultaatGecontroleerd(leesSchermhoogte()))};
    return mp_obj_new_tuple(2, Grootte);
}
static MP_DEFINE_CONST_FUN_OBJ_0(scherm_formaat_wijzigen_object, leesSchermgrootte);
static mp_obj_t wachtOpScherminvoer(void) { return mp_obj_new_int(resultaatGecontroleerd(wachtOpSchermtoets())); }
static MP_DEFINE_CONST_FUN_OBJ_0(scherm_wachten_object, wachtOpScherminvoer);
static mp_obj_t Klok_WAARDE(void) { return mp_obj_new_int_from_uint(doeGebruikersaanroep(7, 0, 0, 0, 0, 0, 0)); }
static MP_DEFINE_CONST_FUN_OBJ_0(Klok_object, Klok_WAARDE);
static mp_obj_t UDP_open(mp_obj_t poortnummer) {
    int gegevens_functie = mp_obj_get_int(poortnummer); if (gegevens_functie < 0 || gegevens_functie > 65535) mp_raise_OSError(MP_EINVAL);
    intptr_t bestandsingang = resultaatGecontroleerd(doeGebruikersaanroep(32, AF_INET, SOCK_DGRAM, 0, 0, 0, 0));
    struct pk_sockaddr_in eersteWaarde = {0}; eersteWaarde.sin_family = AF_INET; eersteWaarde.sin_port = pk_htons(gegevens_functie); eersteWaarde.sin_addr.s_addr = 0;
    intptr_t resultaat = doeGebruikersaanroep(33, bestandsingang, (uintptr_t)&eersteWaarde, sizeof(eersteWaarde), 0, 0, 0);
    if (resultaat < 0) { doeGebruikersaanroep(4, bestandsingang, 0, 0, 0, 0, 0); resultaatGecontroleerd(resultaat); }
    return mp_obj_new_int(bestandsingang);
}
static MP_DEFINE_CONST_FUN_OBJ_1(UDP_open_OBJ, UDP_open);
static mp_obj_t UDP_e_mailen(mp_obj_t bestandsingang, mp_obj_t poortnummer, mp_obj_t Inhoud_WAARDE) {
    int gegevens_functie = mp_obj_get_int(poortnummer); if (gegevens_functie < 1 || gegevens_functie > 65535) mp_raise_OSError(MP_EINVAL);
    mp_buffer_info_t gegevens; mp_get_buffer_raise(Inhoud_WAARDE, &gegevens, MP_BUFFER_READ);
    struct pk_sockaddr_in eersteWaarde = {0}; eersteWaarde.sin_family = AF_INET; eersteWaarde.sin_port = pk_htons(gegevens_functie); eersteWaarde.sin_addr.s_addr = pk_htonl(0x7f000001);
    return mp_obj_new_int(resultaatGecontroleerd(doeGebruikersaanroep(34, mp_obj_get_int(bestandsingang), (uintptr_t)gegevens.buf, gegevens.len, 0, (uintptr_t)&eersteWaarde, sizeof(eersteWaarde))));
}
static MP_DEFINE_CONST_FUN_OBJ_3(UDP_e_mailen_OBJ, UDP_e_mailen);
static uint32_t leesInternetadres(mp_obj_t WAARDE) {
    size_t tijdsduur_WAARDE; const char *tekst=mp_obj_str_get_data(WAARDE,&tijdsduur_WAARDE);
    unsigned actueel_functie=0; uint32_t ADRES=0;
    for(unsigned deelwaarde=0;deelwaarde<4;deelwaarde++) {
        unsigned WAARDE=0,cijfer_AANTAL=0;
        while(actueel_functie<tijdsduur_WAARDE&&tekst[actueel_functie]>='0'&&tekst[actueel_functie]<='9') {
            WAARDE=WAARDE*10+tekst[actueel_functie++]-'0'; if(++cijfer_AANTAL>3||WAARDE>255)mp_raise_OSError(MP_EINVAL);
        }
        if(!cijfer_AANTAL)mp_raise_OSError(MP_EINVAL);
        ADRES=ADRES<<8|WAARDE;
        if(deelwaarde<3&&(actueel_functie>=tijdsduur_WAARDE||tekst[actueel_functie++]!='.'))mp_raise_OSError(MP_EINVAL);
    }
    if(actueel_functie!=tijdsduur_WAARDE)mp_raise_OSError(MP_EINVAL);
    return ADRES;
}
static mp_obj_t verzendUDPDatagram(size_t invoer_AANTAL_8f7753a1, const mp_obj_t *argument_MATRIX) {
    (void)invoer_AANTAL_8f7753a1; uint32_t ADRES=leesInternetadres(argument_MATRIX[1]);
    int poortnummer=mp_obj_get_int(argument_MATRIX[2]);if(poortnummer<1||poortnummer>65535)mp_raise_OSError(MP_EINVAL);
    mp_buffer_info_t gegevens;mp_get_buffer_raise(argument_MATRIX[3],&gegevens,MP_BUFFER_READ);
    struct pk_sockaddr_in doel={0};doel.sin_family=AF_INET;doel.sin_port=pk_htons(poortnummer);doel.sin_addr.s_addr=pk_htonl(ADRES);
    return mp_obj_new_int(resultaatGecontroleerd(doeGebruikersaanroep(34,mp_obj_get_int(argument_MATRIX[0]),(uintptr_t)gegevens.buf,gegevens.len,0,(uintptr_t)&doel,sizeof(doel))));
}
static MP_DEFINE_CONST_FUN_OBJ_VAR_BETWEEN(verzendUDPObject,4,4,verzendUDPDatagram);
static mp_obj_t ontvangUDP(mp_obj_t bestandsingang) {
    unsigned char gegevens[512]; struct pk_sockaddr_in peer_WAARDE; pk_socklen_t tijdsduur_gegevens = sizeof(peer_WAARDE);
    intptr_t Grootte = resultaatGecontroleerd(doeGebruikersaanroep(35, mp_obj_get_int(bestandsingang), (uintptr_t)gegevens, 512, 0, (uintptr_t)&peer_WAARDE, (uintptr_t)&tijdsduur_gegevens));
    mp_obj_t waardenreeks[2] = {mp_obj_new_bytes(gegevens, Grootte), MP_OBJ_NEW_SMALL_INT(pk_htons(peer_WAARDE.sin_port))};
    return mp_obj_new_tuple(2, waardenreeks);
}
static MP_DEFINE_CONST_FUN_OBJ_1(ontvangUDPObject, ontvangUDP);
static mp_obj_t UDP_Sluiten(mp_obj_t bestandsingang) { resultaatGecontroleerd(doeGebruikersaanroep(4, mp_obj_get_int(bestandsingang), 0, 0, 0, 0, 0)); return mp_const_none; }
static MP_DEFINE_CONST_FUN_OBJ_1(UDP_Sluiten_OBJ, UDP_Sluiten);
static mp_obj_t open_Stream(void) {
    return mp_obj_new_int(resultaatGecontroleerd(doeGebruikersaanroep(32,mesh_Gezin,Stream_net,Stream_transportprotocol,0,0,0)));
}
static MP_DEFINE_CONST_FUN_OBJ_0(objectVoorStroomopening,open_Stream);
static mp_obj_t VERBINDEN_Stream(mp_obj_t eindpunt,mp_obj_t ADRES_sms,mp_obj_t INDEX) {
    int poortnummer=mp_obj_get_int(INDEX); if(poortnummer<1||poortnummer>65535)mp_raise_OSError(MP_EINVAL);
    struct mesh_socket_ADRES ADRES={0}; ADRES.ADRES_Gezin=mesh_Gezin;
    ADRES.poortnummer=geheelGetalInNetwerkvolgorde(poortnummer); ADRES.internetadres.ADRES_WAARDE=net_geheel_getal(leesInternetadres(ADRES_sms));
    resultaatGecontroleerd(doeGebruikersaanroep(37,mp_obj_get_int(eindpunt),(uintptr_t)&ADRES,sizeof(ADRES),0,0,0));
    return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_3(Stream_connector_object,VERBINDEN_Stream);
static mp_obj_t leesStroom(mp_obj_t eindpunt,mp_obj_t capaciteitslimiet) {
    int tijdsduur_WAARDE=mp_obj_get_int(capaciteitslimiet); if(tijdsduur_WAARDE<1||tijdsduur_WAARDE>512)mp_raise_OSError(MP_EINVAL);
    unsigned char gegevens[512];
    intptr_t item_AANTAL=resultaatGecontroleerd(doeGebruikersaanroep(2,mp_obj_get_int(eindpunt),(uintptr_t)gegevens,tijdsduur_WAARDE,0,0,0));
    return mp_obj_new_bytes(gegevens,item_AANTAL);
}
static MP_DEFINE_CONST_FUN_OBJ_2(Stream_Lezer_object,leesStroom);
static mp_obj_t schrijven_Stream(mp_obj_t eindpunt,mp_obj_t Inhoud_WAARDE) {
    mp_buffer_info_t gegevens; mp_get_buffer_raise(Inhoud_WAARDE,&gegevens,MP_BUFFER_READ);
    return mp_obj_new_int(resultaatGecontroleerd(doeGebruikersaanroep(1,mp_obj_get_int(eindpunt),(uintptr_t)gegevens.buf,gegevens.len,0,0,0)));
}
static MP_DEFINE_CONST_FUN_OBJ_2(Stream_Schrijver_object,schrijven_Stream);
static mp_obj_t wachtTijdelijk(mp_obj_t TIJD_WAARDE) {
    resultaatGecontroleerd(doeGebruikersaanroep(17,mp_obj_get_int(TIJD_WAARDE),0,0,0,0,0)); return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_1(wachten_object,wachtTijdelijk);
static mp_obj_t invoer_soort(mp_obj_t Naam) {
    return mp_obj_new_int(resultaatGecontroleerd(doeGebruikersaanroep(18,(uintptr_t)pad_argument(Naam),0,0,0,0,0)));
}
static MP_DEFINE_CONST_FUN_OBJ_1(invoer_soort_object,invoer_soort);
static mp_obj_t maken_map(mp_obj_t Naam) {
    resultaatGecontroleerd(doeGebruikersaanroep(18,(uintptr_t)pad_argument(Naam),1,0,0,0,0)); return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_1(map_maker_object,maken_map);
static mp_obj_t verwijderen_map(mp_obj_t Naam) {
    resultaatGecontroleerd(doeGebruikersaanroep(18,(uintptr_t)pad_argument(Naam),2,0,0,0,0)); return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_1(objectVoorMapverwijdering,verwijderen_map);
static const mp_rom_map_elem_t modulenamen[] = {
    { MP_ROM_QSTR(MP_QSTR___name__), MP_ROM_QSTR(MP_QSTR_jkoros) },
    { MP_ROM_QSTR(MP_QSTR_tcp_open), MP_ROM_PTR(&objectVoorStroomopening) },
    { MP_ROM_QSTR(MP_QSTR_tcp_connect), MP_ROM_PTR(&Stream_connector_object) },
    { MP_ROM_QSTR(MP_QSTR_tcp_read), MP_ROM_PTR(&Stream_Lezer_object) },
    { MP_ROM_QSTR(MP_QSTR_tcp_write), MP_ROM_PTR(&Stream_Schrijver_object) },
    { MP_ROM_QSTR(MP_QSTR_sleep_ms), MP_ROM_PTR(&wachten_object) },
    { MP_ROM_QSTR(MP_QSTR_path_kind), MP_ROM_PTR(&invoer_soort_object) },
    { MP_ROM_QSTR(MP_QSTR_mkdir), MP_ROM_PTR(&map_maker_object) },
    { MP_ROM_QSTR(MP_QSTR_rmdir), MP_ROM_PTR(&objectVoorMapverwijdering) },
    { MP_ROM_QSTR(MP_QSTR_stdin), MP_ROM_PTR(&STDIN_Lezer_object) },
    { MP_ROM_QSTR(MP_QSTR_read), MP_ROM_PTR(&Bestand_Lezer_object) },
    { MP_ROM_QSTR(MP_QSTR_write), MP_ROM_PTR(&Bestand_Schrijver_object) },
    { MP_ROM_QSTR(MP_QSTR_remove), MP_ROM_PTR(&objectVoorBestandsverwijdering) },
    { MP_ROM_QSTR(MP_QSTR_rect), MP_ROM_PTR(&rechthoek_object) },
    { MP_ROM_QSTR(MP_QSTR_screen_size), MP_ROM_PTR(&scherm_formaat_wijzigen_object) },
    { MP_ROM_QSTR(MP_QSTR_wait_key), MP_ROM_PTR(&scherm_wachten_object) },
    { MP_ROM_QSTR(MP_QSTR_ticks_ms), MP_ROM_PTR(&Klok_object) },
    { MP_ROM_QSTR(MP_QSTR_udp_open), MP_ROM_PTR(&UDP_open_OBJ) },
    { MP_ROM_QSTR(MP_QSTR_udp_send), MP_ROM_PTR(&UDP_e_mailen_OBJ) },
    { MP_ROM_QSTR(MP_QSTR_udp_sendto), MP_ROM_PTR(&verzendUDPObject) },
    { MP_ROM_QSTR(MP_QSTR_udp_recv), MP_ROM_PTR(&ontvangUDPObject) },
    { MP_ROM_QSTR(MP_QSTR_udp_close), MP_ROM_PTR(&UDP_Sluiten_OBJ) },
};
static MP_DEFINE_CONST_DICT(globaleModulenamen, modulenamen);
const mp_obj_module_t jkoros_module = { .base = {&mp_type_module}, .globals = (mp_obj_dict_t *)&globaleModulenamen };
MP_REGISTER_MODULE(MP_QSTR_jkoros, jkoros_module);
