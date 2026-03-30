package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzft extends zzfw {
    private final int zzsq;
    private final int zzsr;

    zzft(byte[] bArr, int i11, int i12) {
        super(bArr);
        zzfm.zzc(i11, i11 + i12, bArr.length);
        this.zzsq = i11;
        this.zzsr = i12;
    }

    @Override // com.google.android.gms.internal.vision.zzfw, com.google.android.gms.internal.vision.zzfm
    public final int size() {
        return this.zzsr;
    }

    @Override // com.google.android.gms.internal.vision.zzfw, com.google.android.gms.internal.vision.zzfm
    protected final void zza(byte[] bArr, int i11, int i12, int i13) {
        System.arraycopy(this.zzst, zzev(), bArr, 0, i13);
    }

    @Override // com.google.android.gms.internal.vision.zzfw, com.google.android.gms.internal.vision.zzfm
    public final byte zzao(int i11) {
        int size = size();
        if (((size - (i11 + 1)) | i11) >= 0) {
            return this.zzst[this.zzsq + i11];
        }
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(22);
            sb2.append("Index < 0: ");
            sb2.append(i11);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(40);
        sb3.append("Index > length: ");
        sb3.append(i11);
        sb3.append(", ");
        sb3.append(size);
        throw new ArrayIndexOutOfBoundsException(sb3.toString());
    }

    @Override // com.google.android.gms.internal.vision.zzfw, com.google.android.gms.internal.vision.zzfm
    final byte zzap(int i11) {
        return this.zzst[this.zzsq + i11];
    }

    @Override // com.google.android.gms.internal.vision.zzfw
    protected final int zzev() {
        return this.zzsq;
    }
}
