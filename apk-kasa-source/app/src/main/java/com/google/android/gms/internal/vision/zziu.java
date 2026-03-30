package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzgx;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zziu implements zzif {
    private final int flags;
    private final String info;
    private final Object[] zzzk;
    private final zzih zzzn;

    zziu(zzih zzihVar, String str, Object[] objArr) {
        this.zzzn = zzihVar;
        this.info = str;
        this.zzzk = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.flags = cCharAt;
            return;
        }
        int i11 = cCharAt & 8191;
        int i12 = 13;
        int i13 = 1;
        while (true) {
            int i14 = i13 + 1;
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 < 55296) {
                this.flags = i11 | (cCharAt2 << i12);
                return;
            } else {
                i11 |= (cCharAt2 & 8191) << i12;
                i12 += 13;
                i13 = i14;
            }
        }
    }

    @Override // com.google.android.gms.internal.vision.zzif
    public final int zzhj() {
        return (this.flags & 1) == 1 ? zzgx.zzf.zzxi : zzgx.zzf.zzxj;
    }

    @Override // com.google.android.gms.internal.vision.zzif
    public final boolean zzhk() {
        return (this.flags & 2) == 2;
    }

    @Override // com.google.android.gms.internal.vision.zzif
    public final zzih zzhl() {
        return this.zzzn;
    }

    final String zzhq() {
        return this.info;
    }

    final Object[] zzhr() {
        return this.zzzk;
    }
}
