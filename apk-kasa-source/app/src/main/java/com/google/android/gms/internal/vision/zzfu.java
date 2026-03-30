package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfu {
    private final byte[] buffer;
    private final zzgf zzss;

    private zzfu(int i11) {
        byte[] bArr = new byte[i11];
        this.buffer = bArr;
        this.zzss = zzgf.zze(bArr);
    }

    public final zzfm zzew() {
        this.zzss.zzfi();
        return new zzfw(this.buffer);
    }

    public final zzgf zzex() {
        return this.zzss;
    }

    /* synthetic */ zzfu(int i11, zzfp zzfpVar) {
        this(i11);
    }
}
