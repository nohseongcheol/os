import आरंभ_फाइल_संग्रह

def cpio(entries, output):
    return आरंभ_फाइल_संग्रह.आरंभ_संग्रह_लिहा(entries, output)

def directory_entries(root):
    yield from आरंभ_फाइल_संग्रह.निर्देशिकेतील_नोंदी_वाचा(root)
