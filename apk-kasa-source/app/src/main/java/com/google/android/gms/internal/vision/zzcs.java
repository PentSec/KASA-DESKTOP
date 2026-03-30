package com.google.android.gms.internal.vision;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcs<T> implements Serializable {
    zzcs() {
    }

    public static <T> zzcs<T> zzby() {
        return zzcp.zzls;
    }

    public static <T> zzcs<T> zzc(T t11) {
        return new zzcx(zzcy.checkNotNull(t11));
    }

    public abstract T get();

    public abstract boolean isPresent();
}
