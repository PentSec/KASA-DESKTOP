package com.google.android.gms.internal.mlkit_common;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzgt {
    private static final zzgt zza = new zzgt();
    private final ConcurrentMap<Class<?>, zzgy<?>> zzc = new ConcurrentHashMap();
    private final zzgx zzb = new zzfy();

    private zzgt() {
    }

    public static zzgt zza() {
        return zza;
    }

    public final <T> zzgy<T> zza(Class<T> cls) {
        zzfc.zza(cls, "messageType");
        zzgy<T> zzgyVar = (zzgy) this.zzc.get(cls);
        if (zzgyVar != null) {
            return zzgyVar;
        }
        zzgy<T> zzgyVarZza = this.zzb.zza(cls);
        zzfc.zza(cls, "messageType");
        zzfc.zza(zzgyVarZza, "schema");
        zzgy<T> zzgyVar2 = (zzgy) this.zzc.putIfAbsent(cls, zzgyVarZza);
        return zzgyVar2 != null ? zzgyVar2 : zzgyVarZza;
    }

    public final <T> zzgy<T> zza(T t11) {
        return zza((Class) t11.getClass());
    }
}
