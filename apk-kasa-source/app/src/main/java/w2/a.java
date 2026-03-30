package w2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.dvbsi.AppInfoTable;
import com.google.android.exoplayer2.util.c0;
import com.google.common.base.c;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import v2.e;

/* JADX INFO: compiled from: AppInfoTableDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {
    @Nullable
    private static Metadata c(c0 sectionData) {
        sectionData.r(12);
        int iD = (sectionData.d() + sectionData.h(12)) - 4;
        sectionData.r(44);
        sectionData.s(sectionData.h(12));
        sectionData.r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strL = null;
            if (sectionData.d() >= iD) {
                break;
            }
            sectionData.r(48);
            int iH = sectionData.h(8);
            sectionData.r(4);
            int iD2 = sectionData.d() + sectionData.h(12);
            String strL2 = null;
            while (sectionData.d() < iD2) {
                int iH2 = sectionData.h(8);
                int iH3 = sectionData.h(8);
                int iD3 = sectionData.d() + iH3;
                if (iH2 == 2) {
                    int iH4 = sectionData.h(16);
                    sectionData.r(8);
                    if (iH4 == 3) {
                        while (sectionData.d() < iD3) {
                            strL = sectionData.l(sectionData.h(8), c.f7129a);
                            int iH5 = sectionData.h(8);
                            for (int i11 = 0; i11 < iH5; i11++) {
                                sectionData.s(sectionData.h(8));
                            }
                        }
                    }
                } else if (iH2 == 21) {
                    strL2 = sectionData.l(iH3, c.f7129a);
                }
                sectionData.p(iD3 * 8);
            }
            sectionData.p(iD2 * 8);
            if (strL != null && strL2 != null) {
                arrayList.add(new AppInfoTable(iH, strL2.length() != 0 ? strL.concat(strL2) : new String(strL)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    @Override // v2.e
    @Nullable
    protected Metadata b(v2.c inputBuffer, ByteBuffer buffer) {
        if (buffer.get() == 116) {
            return c(new c0(buffer.array(), buffer.limit()));
        }
        return null;
    }
}
