package com.google.android.gms.internal.mlkit_common;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhz extends IllegalArgumentException {
    zzhz(int i11, int i12) {
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("Unpaired surrogate at index ");
        sb2.append(i11);
        sb2.append(" of ");
        sb2.append(i12);
        super(sb2.toString());
    }
}
