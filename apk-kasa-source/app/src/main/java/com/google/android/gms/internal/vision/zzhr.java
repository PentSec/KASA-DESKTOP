package com.google.android.gms.internal.vision;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzhr {
    private static final zzhr zzyt;
    private static final zzhr zzyu;

    static {
        zzhq zzhqVar = null;
        zzyt = new zzht();
        zzyu = new zzhs();
    }

    private zzhr() {
    }

    static zzhr zzha() {
        return zzyt;
    }

    static zzhr zzhb() {
        return zzyu;
    }

    abstract <L> List<L> zza(Object obj, long j11);

    abstract <L> void zza(Object obj, Object obj2, long j11);

    abstract void zzb(Object obj, long j11);
}
