package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class zzfo {
    private static volatile boolean zza = false;
    private static boolean zzb = true;
    private static volatile zzfo zzc;
    private static final zzfo zzd = new zzfo(true);
    private final Map<Object, Object> zze;

    zzfo() {
        this.zze = new HashMap();
    }

    public static zzfo zza() {
        zzfo zzfoVar = zzc;
        if (zzfoVar == null) {
            synchronized (zzfo.class) {
                zzfoVar = zzc;
                if (zzfoVar == null) {
                    zzfoVar = zzd;
                    zzc = zzfoVar;
                }
            }
        }
        return zzfoVar;
    }

    private zzfo(boolean z11) {
        this.zze = Collections.emptyMap();
    }
}
