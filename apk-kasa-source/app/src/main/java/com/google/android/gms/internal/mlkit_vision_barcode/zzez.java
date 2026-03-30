package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzez extends zzfb {
    private int zza = 0;
    private final int zzb;
    private final /* synthetic */ zzew zzc;

    zzez(zzew zzewVar) {
        this.zzc = zzewVar;
        this.zzb = zzewVar.zza();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza < this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzff
    public final byte zza() {
        int i11 = this.zza;
        if (i11 >= this.zzb) {
            throw new NoSuchElementException();
        }
        this.zza = i11 + 1;
        return this.zzc.zzb(i11);
    }
}
