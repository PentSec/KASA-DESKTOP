package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class MurmurHash3 {
    private MurmurHash3() {
    }

    @KeepForSdk
    public static int murmurhash3_x86_32(@NonNull byte[] bArr, int i11, int i12, int i13) {
        int i14 = (i12 & (-4)) + i11;
        while (i11 < i14) {
            int i15 = ((bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16) | (bArr[i11 + 3] << 24)) * (-862048943);
            int i16 = i13 ^ (((i15 << 15) | (i15 >>> 17)) * 461845907);
            i13 = (((i16 >>> 19) | (i16 << 13)) * 5) - 430675100;
            i11 += 4;
        }
        int i17 = i12 & 3;
        if (i17 == 1) {
            int i18 = ((bArr[i14] & 255) | i) * (-862048943);
            i13 ^= ((i18 >>> 17) | (i18 << 15)) * 461845907;
        } else {
            if (i17 != 2) {
                i = i17 == 3 ? (bArr[i14 + 2] & 255) << 16 : 0;
            }
            i |= (bArr[i14 + 1] & 255) << 8;
            int i182 = ((bArr[i14] & 255) | i) * (-862048943);
            i13 ^= ((i182 >>> 17) | (i182 << 15)) * 461845907;
        }
        int i19 = i13 ^ i12;
        int i21 = (i19 ^ (i19 >>> 16)) * (-2048144789);
        int i22 = (i21 ^ (i21 >>> 13)) * (-1028477387);
        return i22 ^ (i22 >>> 16);
    }
}
