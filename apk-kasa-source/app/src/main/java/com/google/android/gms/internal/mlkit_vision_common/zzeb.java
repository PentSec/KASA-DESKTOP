package com.google.android.gms.internal.mlkit_vision_common;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class zzeb {
    private static volatile boolean zza = false;
    private static boolean zzb = true;
    private static volatile zzeb zzc;
    private static final zzeb zzd = new zzeb(true);
    private final Map<Object, Object> zze;

    zzeb() {
        this.zze = new HashMap();
    }

    public static zzeb zza() {
        zzeb zzebVar = zzc;
        if (zzebVar == null) {
            synchronized (zzeb.class) {
                zzebVar = zzc;
                if (zzebVar == null) {
                    zzebVar = zzd;
                    zzc = zzebVar;
                }
            }
        }
        return zzebVar;
    }

    private zzeb(boolean z11) {
        this.zze = Collections.emptyMap();
    }
}
