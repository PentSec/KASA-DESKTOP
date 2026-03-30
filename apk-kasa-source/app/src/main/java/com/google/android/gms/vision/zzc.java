package com.google.android.gms.vision;

import android.util.SparseIntArray;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public final class zzc {
    private static final Object lock = new Object();
    private static int zzba;
    private final SparseIntArray zzbb = new SparseIntArray();
    private final SparseIntArray zzbc = new SparseIntArray();

    public final int zzb(int i11) {
        synchronized (lock) {
            int i12 = this.zzbb.get(i11, -1);
            if (i12 != -1) {
                return i12;
            }
            int i13 = zzba;
            zzba = i13 + 1;
            this.zzbb.append(i11, i13);
            this.zzbc.append(i13, i11);
            return i13;
        }
    }

    public final int zzc(int i11) {
        int i12;
        synchronized (lock) {
            i12 = this.zzbc.get(i11);
        }
        return i12;
    }
}
