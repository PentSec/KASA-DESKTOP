package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzhx {
    zzhx() {
    }

    abstract int zza(int i11, byte[] bArr, int i12, int i13);

    abstract int zza(CharSequence charSequence, byte[] bArr, int i11, int i12);

    final boolean zza(byte[] bArr, int i11, int i12) {
        return zza(0, bArr, i11, i12) == 0;
    }
}
