package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.mlkit.common.sdkinternal.l;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class zzei implements Callable {
    private final l zza;

    private zzei(l lVar) {
        this.zza = lVar;
    }

    static Callable zza(l lVar) {
        return new zzei(lVar);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.zza.a();
    }
}
