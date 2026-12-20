import ארכיון_קובצי_אתחול

def cpio(entries, output):
    return ארכיון_קובצי_אתחול.כתיבת_ארכיון_אתחול(entries, output)

def directory_entries(root):
    yield from ארכיון_קובצי_אתחול.מניית_רשומות_תיקייה(root)
