package com.google.android.gms.internal.mlkit_common;

import com.google.mlkit.common.sdkinternal.l;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class zzdd implements Callable {
    private final l zza;

    private zzdd(l lVar) {
        this.zza = lVar;
    }

    static Callable zza(l lVar) {
        return new zzdd(lVar);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.zza.a();
    }
}
