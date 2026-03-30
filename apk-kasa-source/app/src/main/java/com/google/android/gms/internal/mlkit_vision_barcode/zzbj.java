package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzbj extends zzbi {
    public static int zza(int i11, int i12, int i13) {
        if (i12 <= 1073741823) {
            return Math.min(Math.max(i11, i12), 1073741823);
        }
        throw new IllegalArgumentException(zzg.zza("min (%s) must be less than or equal to max (%s)", Integer.valueOf(i12), 1073741823));
    }
}
