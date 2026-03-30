package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzjy {
    zzjy() {
    }

    abstract int zzb(int i11, byte[] bArr, int i12, int i13);

    abstract int zzb(CharSequence charSequence, byte[] bArr, int i11, int i12);

    final boolean zzf(byte[] bArr, int i11, int i12) {
        return zzb(0, bArr, i11, i12) == 0;
    }

    abstract String zzh(byte[] bArr, int i11, int i12) throws zzhh;
}
