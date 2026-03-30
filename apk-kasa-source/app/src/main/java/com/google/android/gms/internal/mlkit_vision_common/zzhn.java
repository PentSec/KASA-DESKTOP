package com.google.android.gms.internal.mlkit_vision_common;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhn extends IllegalArgumentException {
    zzhn(int i11, int i12) {
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("Unpaired surrogate at index ");
        sb2.append(i11);
        sb2.append(" of ");
        sb2.append(i12);
        super(sb2.toString());
    }
}
