package com.google.android.gms.internal.vision;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfq implements zzfs {
    private zzfq() {
    }

    /* synthetic */ zzfq(zzfp zzfpVar) {
        this();
    }

    @Override // com.google.android.gms.internal.vision.zzfs
    public final byte[] zzd(byte[] bArr, int i11, int i12) {
        return Arrays.copyOfRange(bArr, i11, i12 + i11);
    }
}
