package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zziq extends RuntimeException {
    private final List<String> zza;

    public zziq(zzhk zzhkVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.zza = null;
    }
}
