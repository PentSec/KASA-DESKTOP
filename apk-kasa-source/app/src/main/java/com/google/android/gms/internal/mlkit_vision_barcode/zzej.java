package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.mlkit.common.sdkinternal.f;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class zzej implements Callable {
    static final Callable zza = new zzej();

    private zzej() {
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return f.a().b("barcode-scanning-internal");
    }
}
