package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.internal.mlkit_common.zzaa;
import com.google.android.gms.internal.mlkit_common.zzdb;
import com.google.firebase.components.Component;
import com.google.firebase.components.Dependency;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzcz implements zzdb.zza {
    public static final Component<?> zza = Component.builder(zzdb.zza.class).add(Dependency.required(zzcv.class)).add(Dependency.required(zzct.class)).factory(zzcy.zza).build();
    private final zzcv zzb;
    private final zzct zzc;

    public zzcz(zzcv zzcvVar, zzct zzctVar) {
        this.zzb = zzcvVar;
        this.zzc = zzctVar;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzdb.zza
    public final void zza(zzaa.zzad zzadVar) {
        this.zzc.zza((zzaa.zzad) ((zzez) zzaa.zzad.zza(zzadVar).zza(zzaa.zzbg.zza(zzadVar.zza()).zza(true)).zzh()));
    }
}
