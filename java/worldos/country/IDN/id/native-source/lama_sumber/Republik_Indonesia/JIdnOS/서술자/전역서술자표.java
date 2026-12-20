// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Republik_Indonesia.JIdnOS.서술자;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** x86 전역 서술자표와 작업 Status_VALUE seksi_VALUE 설정값을 보관한다. */
public final class 전역서술자표 {
    public static final class fragmen {
        private final int wallpaper_VALUE;
        private final int 한계;
        private final int akses_VALUE;

        fragmen(int wallpaper_VALUE, int 한계, int akses_VALUE) {
            this.wallpaper_VALUE = wallpaper_VALUE;
            this.한계 = 한계;
            this.akses_VALUE = akses_VALUE;
        }

        public int wallpaper_VALUE() { return wallpaper_VALUE; }
        public int 한계() { return 한계; }
        public int akses_VALUE() { return akses_VALUE; }
    }

    private final List<fragmen> 조각들 = new ArrayList<fragmen>();

    public int tambah_entri(int wallpaper_VALUE, int 한계, int akses_VALUE) {
        조각들.add(new fragmen(wallpaper_VALUE, 한계, akses_VALUE));
        return (조각들.size() - 1) * 8;
    }

    public List<fragmen> 조각들() {
        return Collections.unmodifiableList(조각들);
    }

    public void set_nilai_default() {
        조각들.clear();
        tambah_entri(0, 0, 0);
        tambah_entri(0, 0xfffff, 0x9a);
        tambah_entri(0, 0xfffff, 0x92);
        tambah_entri(0, 0xfffff, 0xfa);
        tambah_entri(0, 0xfffff, 0xf2);
    }
}

