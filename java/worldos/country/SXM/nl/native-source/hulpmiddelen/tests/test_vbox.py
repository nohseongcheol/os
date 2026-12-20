import importlib.util
import json
from pathlib import Path
import tempfile
import unittest
import uuid

Definitie_WAARDE = importlib.util.spec_from_file_location('jkoros_vbox', str(Path(__file__).resolve().parents[1] / 'VirtualBoxBeheerder.py'))
module_WAARDE = importlib.util.module_from_spec(Definitie_WAARDE)
Definitie_WAARDE.loader.exec_module(module_WAARDE)


class VirtualBoxTestdubbel:
    def __init__(self, wortel_WAARDE):
        self.wortel_WAARDE = wortel_WAARDE
        self.opdrachtenlijst = []
        self.Virtual_Machines = {}
        self.fout_WAARDE = None

    def __call__(self, argumenten):
        argumenten = list(map(str, argumenten))
        self.opdrachtenlijst.append(argumenten)
        if self.fout_WAARDE == argumenten[1] or (argumenten[0] == 'make' and self.fout_WAARDE == 'make'):
            self.fout_WAARDE = None
            raise module_WAARDE.uitvoerbewerking_fout('시험용 fout_WAARDE')
        if argumenten[0] == 'make':
            pad = self.wortel_WAARDE / 'os/build/kernel.iso'
            pad.parent.mkdir(parents=True, exist_ok=True)
            pad.write_bytes(b'fake-iso-for-launcher-test')
            return 'build complete\n'
        Actie = argumenten[1]
        if Actie == 'list':
            return '\n'.join('"{}" {{{}}}'.format(WAARDE['name'], INDEX) for INDEX, WAARDE in self.Virtual_Machines.items())
        if Actie == 'createvm':
            INDEX, Naam = argumenten[argumenten.index('--uuid') + 1], argumenten[argumenten.index('--name') + 1]
            self.Virtual_Machines[INDEX] = {'UUID': INDEX, 'name': Naam, 'VMState': 'poweroff',
                'CfgFile': str(self.wortel_WAARDE / '.vbox/machines' / Naam / (Naam + '.vbox')), 'owner': None}
            return ''
        machine = self.Virtual_Machines[argumenten[2]]
        if Actie == 'showvminfo':
            return '\n'.join('{}={}'.format(json.dumps(Naam), json.dumps(WAARDE)) for Naam, WAARDE in machine.items() if Naam != 'owner')
        if Actie == 'getextradata': return 'Value: ' + machine['owner'] if machine['owner'] else 'No value set!'
        if Actie == 'setextradata': machine['owner'] = argumenten[4]
        elif Actie == 'storagectl': machine['storagecontrollername0'] = 'JKOROS IDE'
        elif Actie == 'storageattach': machine['JKOROS IDE-0-0'] = argumenten[argumenten.index('--medium') + 1]
        elif Actie == 'startvm': machine['VMState'] = 'running'
        elif Actie == 'controlvm':
            assert argumenten[3] == 'resume'
            machine['VMState'] = 'running'
        elif Actie != 'modifyvm': raise AssertionError(argumenten)
        return ''


class test_uitvoeren(unittest.TestCase):
    def setUp(self):
        self.tijdelijkeWaarde = tempfile.TemporaryDirectory(prefix='jkoros-vbox-test-')
        self.addCleanup(self.tijdelijkeWaarde.cleanup)
        self.wortel_WAARDE = Path(self.tijdelijkeWaarde.name)
        (self.wortel_WAARDE / '.vbox').mkdir()
        self.kaderwaarde = VirtualBoxTestdubbel(self.wortel_WAARDE)
        self.Uitvoeren_opdracht = module_WAARDE.app_app_lade(self.wortel_WAARDE, 'jkoros operating system', opdracht=self.kaderwaarde)

    def maken_invoer(self):
        resultaat = self.Uitvoeren_opdracht.Uitvoeren_opdracht()
        self.kaderwaarde.opdrachtenlijst.clear()
        return self.kaderwaarde.Virtual_Machines[resultaat['uuid']]

    def isOngewijzigd(self):
        self.assertTrue(all(opdracht[0] == 'VBoxManage' and opdracht[1] in ('list', 'showvminfo', 'getextradata') for opdracht in self.kaderwaarde.opdrachtenlijst))

    def test_eerste_aanmaak_en_opstarten_van_optisch_medium(self):
        resultaat = self.Uitvoeren_opdracht.Uitvoeren_opdracht()
        self.assertEqual(resultaat['state'], 'running')
        self.assertTrue(Path(resultaat['iso']).is_file())
        self.assertTrue(any('--nic1' in opdracht and 'none' in opdracht for opdracht in self.kaderwaarde.opdrachtenlijst))
        self.assertFalse(any('hdd' in opdracht or 'discardstate' in opdracht or 'createmedium' in opdracht for opdracht in self.kaderwaarde.opdrachtenlijst))

    def test_behoudt_draaiende_vm(self):
        self.maken_invoer()
        self.assertEqual(self.Uitvoeren_opdracht.Uitvoeren_opdracht()['state'], 'running')
        self.isOngewijzigd()

    def test_hervat_opgeslagen_toestand_en_behoudt_logboek(self):
        machine = self.maken_invoer()
        machine['VMState'] = 'saved'
        LOG_WAARDE = self.Uitvoeren_opdracht.pad(self.Uitvoeren_opdracht.Lezen()['serial_log'])
        LOG_WAARDE.write_text('saved log')
        self.Uitvoeren_opdracht.Uitvoeren_opdracht()
        self.assertFalse(any(opdracht[0] == 'make' or opdracht[1] == 'modifyvm' for opdracht in self.kaderwaarde.opdrachtenlijst))
        self.assertEqual([pad.read_text() for pad in LOG_WAARDE.parent.glob('before-resume-*.log')], ['saved log'])

    def test_Onderbreken_EN_cv(self):
        self.maken_invoer()['VMState'] = 'paused'
        self.Uitvoeren_opdracht.Uitvoeren_opdracht()
        self.assertTrue(any(opdracht[1] == 'controlvm' and opdracht[3] == 'resume' for opdracht in self.kaderwaarde.opdrachtenlijst))
        self.assertFalse(any(opdracht[0] == 'make' for opdracht in self.kaderwaarde.opdrachtenlijst))

    def test_Overige_VM_naam_conflict(self):
        self.kaderwaarde.Virtual_Machines[str(uuid.uuid4())] = {'name': 'jkoros operating system'}
        with self.assertRaises(module_WAARDE.uitvoerbewerking_fout): self.Uitvoeren_opdracht.Uitvoeren_opdracht()
        self.isOngewijzigd()

    def test_weigert_eigendomsmerk(self):
        self.maken_invoer()['owner'] = 'someone-else'
        with self.assertRaises(module_WAARDE.uitvoerbewerking_fout): self.Uitvoeren_opdracht.Uitvoeren_opdracht()
        self.isOngewijzigd()

    def test_weigert_ander_instellingenpad(self):
        self.maken_invoer()['CfgFile'] = '/tmp/someone-else.vbox'
        with self.assertRaises(module_WAARDE.uitvoerbewerking_fout): self.Uitvoeren_opdracht.Uitvoeren_opdracht()
        self.isOngewijzigd()

    def test_behoudt_extra_gebruikersschijf(self):
        machine = self.maken_invoer()
        machine['VMState'] = 'poweroff'
        machine['JKOROS IDE-0-1'] = '/external/user.vdi'
        with self.assertRaises(module_WAARDE.uitvoerbewerking_fout): self.Uitvoeren_opdracht.Uitvoeren_opdracht()
        self.isOngewijzigd()

    def test_weigert_tijdens_overgang(self):
        self.maken_invoer()['VMState'] = 'saving'
        with self.assertRaises(module_WAARDE.uitvoerbewerking_fout): self.Uitvoeren_opdracht.Uitvoeren_opdracht()
        self.isOngewijzigd()

    def test_weigert_uitschrijving(self):
        self.maken_invoer()
        self.kaderwaarde.Virtual_Machines.clear()
        with self.assertRaises(module_WAARDE.uitvoerbewerking_fout): self.Uitvoeren_opdracht.Uitvoeren_opdracht()
        self.isOngewijzigd()

    def test_behoudt_vm_bij_bouwfout(self):
        machine = self.maken_invoer()
        machine['VMState'] = 'poweroff'
        Vorige_item = dict(machine)
        self.kaderwaarde.fout_WAARDE = 'make'
        with self.assertRaises(module_WAARDE.uitvoerbewerking_fout): self.Uitvoeren_opdracht.Uitvoeren_opdracht()
        self.assertEqual(machine, Vorige_item)

    def test_herstelt_onderbroken_eigendomsmarkering(self):
        self.kaderwaarde.fout_WAARDE = 'setextradata'
        with self.assertRaises(module_WAARDE.uitvoerbewerking_fout): self.Uitvoeren_opdracht.Uitvoeren_opdracht()
        self.kaderwaarde.opdrachtenlijst.clear()
        self.assertEqual(self.Uitvoeren_opdracht.Uitvoeren_opdracht()['state'], 'running')
        self.assertFalse(any(opdracht[1] == 'createvm' for opdracht in self.kaderwaarde.opdrachtenlijst))

    def test_weigert_gewijzigde_bewaarde_iso(self):
        machine = self.maken_invoer()
        machine['VMState'] = 'poweroff'
        Path(machine['JKOROS IDE-0-0']).write_bytes(b'changed')
        with self.assertRaises(module_WAARDE.uitvoerbewerking_fout): self.Uitvoeren_opdracht.Uitvoeren_opdracht()

    def test_maakt_geen_toestand_aan(self):
        self.assertEqual(self.Uitvoeren_opdracht.weergeven_Status()['state'], 'not-created')
        self.assertFalse(self.kaderwaarde.opdrachtenlijst)

    def test_weigert_pad_buiten_de_map(self):
        for pad in ('../outside', '/tmp/outside'):
            with self.assertRaises(module_WAARDE.uitvoerbewerking_fout): self.Uitvoeren_opdracht.pad(pad)
        (self.wortel_WAARDE / '.vbox/media').symlink_to('/tmp')
        with self.assertRaises(module_WAARDE.uitvoerbewerking_fout): self.Uitvoeren_opdracht.pad('media/kernel.iso')

    def test_samengestelde_eigenschappen_virtualbox52(self):
        resultaat = module_WAARDE.kenmerkwaarde('VMState="running"\nVideoMode="720,400,0"@0,0 1\n"IDE-0-0"="/a b.iso"')
        self.assertEqual(resultaat['VMState'], 'running')
        self.assertEqual(resultaat['IDE-0-0'], '/a b.iso')


if __name__ == '__main__': unittest.main()
