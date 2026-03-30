package com.google.android.gms.internal.vision;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzed extends zzea {
    zzed() {
    }

    @Override // com.google.android.gms.internal.vision.zzea
    public final void zza(Throwable th2, Throwable th3) {
        th2.addSuppressed(th3);
    }

    @Override // com.google.android.gms.internal.vision.zzea
    public final void zza(Throwable th2) {
        th2.printStackTrace();
    }
}
