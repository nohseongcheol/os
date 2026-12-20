import বুট_ফাইল_সংগ্রহ

def cpio(entries, output):
    return বুট_ফাইল_সংগ্রহ.বুট_সংগ্রহ_লিখুন(entries, output)

def directory_entries(root):
    yield from বুট_ফাইল_সংগ্রহ.ডিরেক্টরির_ভুক্তিগুলি_পড়ুন(root)
