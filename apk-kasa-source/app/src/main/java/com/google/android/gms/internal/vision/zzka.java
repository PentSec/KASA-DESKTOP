package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzka extends IllegalArgumentException {
    zzka(int i11, int i12) {
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("Unpaired surrogate at index ");
        sb2.append(i11);
        sb2.append(" of ");
        sb2.append(i12);
        super(sb2.toString());
    }
}
