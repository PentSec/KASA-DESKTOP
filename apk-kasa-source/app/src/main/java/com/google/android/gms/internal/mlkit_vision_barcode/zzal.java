package com.google.android.gms.internal.mlkit_vision_barcode;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzal {
    static int zza(int i11, int i12, int i13) {
        return (i11 & (~i13)) | (i12 & i13);
    }

    static int zzb(int i11) {
        return (i11 < 32 ? 4 : 2) * (i11 + 1);
    }

    static Object zza(int i11) {
        if (i11 >= 2 && i11 <= 1073741824 && Integer.highestOneBit(i11) == i11) {
            return i11 <= 256 ? new byte[i11] : i11 <= 65536 ? new short[i11] : new int[i11];
        }
        StringBuilder sb2 = new StringBuilder(52);
        sb2.append("must be power of 2 between 2^1 and 2^30: ");
        sb2.append(i11);
        throw new IllegalArgumentException(sb2.toString());
    }

    static int zza(Object obj, int i11) {
        if (obj instanceof byte[]) {
            return ((byte[]) obj)[i11] & 255;
        }
        if (obj instanceof short[]) {
            return ((short[]) obj)[i11] & 65535;
        }
        return ((int[]) obj)[i11];
    }

    static void zza(Object obj, int i11, int i12) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i11] = (byte) i12;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i11] = (short) i12;
        } else {
            ((int[]) obj)[i11] = i12;
        }
    }

    static int zza(@NullableDecl Object obj, @NullableDecl Object obj2, int i11, Object obj3, int[] iArr, Object[] objArr, @NullableDecl Object[] objArr2) {
        int i12;
        int i13;
        int iZza = zzak.zza(obj);
        int i14 = iZza & i11;
        int iZza2 = zza(obj3, i14);
        if (iZza2 == 0) {
            return -1;
        }
        int i15 = ~i11;
        int i16 = iZza & i15;
        int i17 = -1;
        while (true) {
            i12 = iZza2 - 1;
            i13 = iArr[i12];
            if ((i13 & i15) == i16 && zze.zza(obj, objArr[i12]) && (objArr2 == null || zze.zza(obj2, objArr2[i12]))) {
                break;
            }
            int i18 = i13 & i11;
            if (i18 == 0) {
                return -1;
            }
            i17 = i12;
            iZza2 = i18;
        }
        int i19 = i13 & i11;
        if (i17 == -1) {
            zza(obj3, i14, i19);
        } else {
            iArr[i17] = zza(iArr[i17], i19, i11);
        }
        return i12;
    }
}
