package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzkl implements zzen {
    final /* synthetic */ String zza;
    final /* synthetic */ zzks zzb;

    zzkl(zzks zzksVar, String str) {
        this.zzb = zzksVar;
        this.zza = str;
    }

    @Override // com.google.android.gms.measurement.internal.zzen
    public final void zza(String str, int i11, Throwable th2, byte[] bArr, Map<String, List<String>> map) {
        this.zzb.zzJ(i11, th2, bArr, this.zza);
    }
}
