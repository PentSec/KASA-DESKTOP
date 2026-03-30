package com.tplink.hellotp.features.devicesettings.camera.cvrsettings;

import com.tplink.libtpmediastatistics.SSLClient;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.t;

/* JADX INFO: compiled from: SDCardStorageComparator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/h;", "Ljava/util/Comparator;", "", "Lkotlin/Comparator;", "p0", "p1", "", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class h implements Comparator<String> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(String p02, String p12) {
        int iCompare = -1;
        if (p02 == 0 || p12 == null) {
            return -1;
        }
        List listM0 = StringsKt__StringsKt.m0(p02, new String[]{SSLClient.WHITE_SPACE}, false, 0, 6, null);
        List listM02 = StringsKt__StringsKt.m0(p12, new String[]{SSLClient.WHITE_SPACE}, false, 0, 6, null);
        try {
            if (t.r((String) listM0.get(1), (String) listM02.get(1), true)) {
                iCompare = Double.compare(Double.parseDouble((String) listM0.get(0)), Double.parseDouble((String) listM02.get(0)));
                p02 = p02;
            } else {
                boolean zR = t.r("GB", (String) listM0.get(1), true);
                p02 = zR;
                if (zR) {
                    iCompare = 1;
                    p02 = zR;
                }
            }
            return iCompare;
        } catch (Exception unused) {
            return t.o(p02, p12, true);
        }
    }
}
