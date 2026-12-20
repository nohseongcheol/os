import sys
import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT/'native'))
from country_naming import names_for_country
from residual_names import launcher_names, proposals, translate_launcher


class ResidualNameTests(unittest.TestCase):
    def test_java_launcher_changes_code_and_preserves_string_and_comment(self):
        source = 'void 빈칸() { 빈칸(); } // 빈칸\nString s = "빈칸";'
        name = launcher_names('GRC','el')['빈칸']
        self.assertEqual(translate_launcher(source, 'GRC', 'el'),
                         'void '+name+'() { '+name+'(); } // 빈칸\nString s = "빈칸";')

    def test_launcher_hash_object_has_a_different_role_from_general_calculation(self):
        global_names = names_for_country('PRT','pt')
        actual = translate_launcher('MessageDigest 계산;', 'PRT', 'pt', global_names)
        self.assertEqual(actual, 'MessageDigest calculadorDeResumo;')
        self.assertNotEqual(global_names['계산'], 'calculadorDeResumo')
        self.assertEqual(translate_launcher('int 빈칸;', 'GRC','el', {'빈칸':'alreadyTranslated'}), 'int 빈칸;')

    def test_country_specific_words_for_registered_machines_and_tools(self):
        self.assertEqual(names_for_country('BRA','pt')['등록목록'], 'lerListaDeMáquinasRegistradas')
        self.assertEqual(names_for_country('PRT','pt')['등록목록'], 'lerListaDeMáquinasRegistadas')
        self.assertEqual(names_for_country('ABW','pap')['도구'], 'Hermentnan')
        self.assertFalse(proposals('und'))

    def test_compiler_discovers_translated_test_names_once(self):
        import types
        from source_names import preserve_test_discovery
        source = ('import unittest\nclass Språk(unittest.TestCase):\n'
                  '    def prövaGräns(self):\n        pass\n')
        mapping = {'test_경계시험':'prövaGräns'}
        rendered = preserve_test_discovery('test_compiler.py', source, mapping)
        module = types.ModuleType('local_test')
        exec(rendered, module.__dict__)
        self.assertEqual(unittest.defaultTestLoader.loadTestsFromModule(module).countTestCases(), 1)
        self.assertEqual(preserve_test_discovery('test_compiler.py', rendered, mapping), rendered)

    def test_wide_local_fixture_uses_prefix_from_its_own_declaration(self):
        from source_names import make_renamer, rename_source
        text = "decls = 'int A{} = {};'\nlast = 'A_269 += 300; return ('\n"
        localized = rename_source('compiler/test_compiler.py', text, make_renamer({}))
        self.assertIn("'A269 += 300; return ('", localized)

    def test_packaged_dictionary_sources_match_the_local_spelling(self):
        from residual_names import dictionary_evidence, dictionary_identifier, edition_dictionary_sources
        self.assertEqual(dictionary_identifier('kwk','’na̱m'), 'ʼna̱m')
        mapping = names_for_country('UGA','ach')
        records = dictionary_evidence('ach',mapping)
        self.assertEqual(records['둘'][0], 'aryo')
        self.assertEqual(mapping['둘째'], 'me_aryo')
        self.assertEqual(edition_dictionary_sources('ach',records)[records['둘'][1]]['url'],
                         'https://www.omniglot.com/language/numbers/acholi.htm')

    def test_build_paths_and_saved_stack_pointer_keep_their_roles(self):
        pt = names_for_country('PRT','pt')
        nl = names_for_country('NLD','nl')
        self.assertEqual(pt['쌓임주소'],'ponteiroDaPilha')
        self.assertEqual(nl['쌓임주소'],'stapelwijzer')
        self.assertEqual(names_for_country('TUR','tr')['쌓임주소'], 'yığınİşaretçisi')
        self.assertEqual(nl['외부연결'],'externeVerbindingen')
        self.assertEqual(nl['뉴리브포함경로'],'padNaarNewlibHeaders')

    def test_community_spelling_and_test_subject_survive_identifier_conversion(self):
        from residual_names import dictionary_identifier, test_name_evidence
        self.assertEqual(dictionary_identifier('usp', 'nab’e'), 'nabʼe')
        self.assertEqual(dictionary_identifier('ru', 'второ́й'), 'второй')
        self.assertEqual(dictionary_identifier('be', 'назоўні́к'), 'назоўнік')
        self.assertEqual(dictionary_identifier('bg', 'ѝ'), 'ѝ')
        mapping = names_for_country('USA','mww')
        self.assertEqual(mapping['test_언어'], 'test_lus')
        proof = test_name_evidence('mww', mapping)['test_언어']
        self.assertEqual(proof['attestation'][:2], ['lus','community/mww/언어'])
        self.assertIn('community/mww/언어', proof['sources'])
