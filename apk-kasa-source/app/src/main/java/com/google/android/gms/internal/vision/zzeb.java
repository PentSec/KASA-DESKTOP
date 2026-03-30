package com.google.android.gms.internal.vision;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzeb extends zzea {
    private final zzdz zzmu = new zzdz();

    zzeb() {
    }

    @Override // com.google.android.gms.internal.vision.zzea
    public final void zza(Throwable th2, Throwable th3) {
        if (th3 == th2) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th3);
        }
        if (th3 == null) {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
        this.zzmu.zza(th2, true).add(th3);
    }

    @Override // com.google.android.gms.internal.vision.zzea
    public final void zza(Throwable th2) {
        th2.printStackTrace();
        List<Throwable> listZza = this.zzmu.zza(th2, false);
        if (listZza == null) {
            return;
        }
        synchronized (listZza) {
            for (Throwable th3 : listZza) {
                System.err.print("Suppressed: ");
                th3.printStackTrace();
            }
        }
    }
}
