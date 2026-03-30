package com.google.android.gms.internal.vision;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzdz {
    private final ConcurrentHashMap<zzec, List<Throwable>> zzmr = new ConcurrentHashMap<>(16, 0.75f, 10);
    private final ReferenceQueue<Throwable> zzms = new ReferenceQueue<>();

    zzdz() {
    }

    public final List<Throwable> zza(Throwable th2, boolean z11) {
        Reference<? extends Throwable> referencePoll = this.zzms.poll();
        while (referencePoll != null) {
            this.zzmr.remove(referencePoll);
            referencePoll = this.zzms.poll();
        }
        List<Throwable> list = this.zzmr.get(new zzec(th2, null));
        if (!z11 || list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> listPutIfAbsent = this.zzmr.putIfAbsent(new zzec(th2, this.zzms), vector);
        return listPutIfAbsent == null ? vector : listPutIfAbsent;
    }
}
