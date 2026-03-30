package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzaq {
    static void zza(Iterator<?> it) {
        zzh.zza(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }
}
