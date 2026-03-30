package com.google.android.gms.internal.vision;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzja extends zzjb {
    zzja(int i11) {
        super(i11, null);
    }

    @Override // com.google.android.gms.internal.vision.zzjb
    public final void zzdq() {
        if (!isImmutable()) {
            for (int i11 = 0; i11 < zzhy(); i11++) {
                Map.Entry entryZzbv = zzbv(i11);
                if (((zzgp) entryZzbv.getKey()).zzfv()) {
                    entryZzbv.setValue(Collections.unmodifiableList((List) entryZzbv.getValue()));
                }
            }
            for (Map.Entry entry : zzhz()) {
                if (((zzgp) entry.getKey()).zzfv()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zzdq();
    }
}
