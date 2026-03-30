package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzeh {
    private int zza;
    private int zzb;
    private boolean zzc;

    private zzeh() {
        this.zza = 100;
        this.zzb = Integer.MAX_VALUE;
        this.zzc = false;
    }

    static zzeh zza(byte[] bArr, int i11, int i12, boolean z11) {
        zzej zzejVar = new zzej(bArr, 0, i12, false);
        try {
            zzejVar.zza(i12);
            return zzejVar;
        } catch (zzfh e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public abstract int zza();

    public abstract int zza(int i11) throws zzfh;
}
