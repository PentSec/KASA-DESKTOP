package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhw {
    private static final zzhw zza = new zzhw();
    private final ConcurrentMap<Class<?>, zzib<?>> zzc = new ConcurrentHashMap();
    private final zzia zzb = new zzhb();

    private zzhw() {
    }

    public static zzhw zza() {
        return zza;
    }

    public final <T> zzib<T> zza(Class<T> cls) {
        zzgc.zza(cls, "messageType");
        zzib<T> zzibVar = (zzib) this.zzc.get(cls);
        if (zzibVar != null) {
            return zzibVar;
        }
        zzib<T> zzibVarZza = this.zzb.zza(cls);
        zzgc.zza(cls, "messageType");
        zzgc.zza(zzibVarZza, "schema");
        zzib<T> zzibVar2 = (zzib) this.zzc.putIfAbsent(cls, zzibVarZza);
        return zzibVar2 != null ? zzibVar2 : zzibVarZza;
    }

    public final <T> zzib<T> zza(T t11) {
        return zza((Class) t11.getClass());
    }
}
