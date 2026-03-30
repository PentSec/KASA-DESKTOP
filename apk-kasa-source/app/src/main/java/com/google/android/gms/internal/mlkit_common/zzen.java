package com.google.android.gms.internal.mlkit_common;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class zzen {
    private static volatile boolean zza = false;
    private static boolean zzb = true;
    private static volatile zzen zzc;
    private static final zzen zzd = new zzen(true);
    private final Map<Object, Object> zze;

    zzen() {
        this.zze = new HashMap();
    }

    public static zzen zza() {
        zzen zzenVar = zzc;
        if (zzenVar == null) {
            synchronized (zzen.class) {
                zzenVar = zzc;
                if (zzenVar == null) {
                    zzenVar = zzd;
                    zzc = zzenVar;
                }
            }
        }
        return zzenVar;
    }

    private zzen(boolean z11) {
        this.zze = Collections.emptyMap();
    }
}
