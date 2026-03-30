package com.google.android.gms.internal.vision;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzis {
    private static final zzis zzaac = new zzis();
    private final ConcurrentMap<Class<?>, zziw<?>> zzaae = new ConcurrentHashMap();
    private final zziz zzaad = new zzhu();

    private zzis() {
    }

    public static zzis zzhp() {
        return zzaac;
    }

    public final <T> zziw<T> zzf(Class<T> cls) {
        zzgy.zza(cls, "messageType");
        zziw<T> zziwVar = (zziw) this.zzaae.get(cls);
        if (zziwVar != null) {
            return zziwVar;
        }
        zziw<T> zziwVarZze = this.zzaad.zze(cls);
        zzgy.zza(cls, "messageType");
        zzgy.zza(zziwVarZze, "schema");
        zziw<T> zziwVar2 = (zziw) this.zzaae.putIfAbsent(cls, zziwVarZze);
        return zziwVar2 != null ? zziwVar2 : zziwVarZze;
    }

    public final <T> zziw<T> zzv(T t11) {
        return zzf(t11.getClass());
    }
}
