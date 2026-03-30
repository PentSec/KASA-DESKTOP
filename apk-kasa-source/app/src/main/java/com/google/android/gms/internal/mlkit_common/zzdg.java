package com.google.android.gms.internal.mlkit_common;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import c4.a;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.internal.mlkit_common.zzaa;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.e;
import com.google.mlkit.common.sdkinternal.l;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzdg {
    private final zzdb zzc;
    private final a zzd;
    private final l zze;
    private static final GmsLogger zzb = new GmsLogger("ModelDownloadLogger", "");
    public static final Component<?> zza = Component.builder(zza.class).add(Dependency.required(zzdb.class)).add(Dependency.required(l.class)).factory(zzdf.zza).build();

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    public static class zza extends e<a, zzdg> {
        private final zzdb zza;
        private final l zzb;

        private zza(zzdb zzdbVar, l lVar) {
            this.zza = zzdbVar;
            this.zzb = lVar;
        }

        @Override // com.google.mlkit.common.sdkinternal.e
        protected /* synthetic */ zzdg create(a aVar) {
            return new zzdg(this.zza, this.zzb, aVar);
        }
    }

    private zzdg(@NonNull zzdb zzdbVar, @NonNull l lVar, @NonNull a aVar) {
        this.zzc = zzdbVar;
        this.zzd = aVar;
        this.zze = lVar;
    }

    private final void zza(zzal zzalVar, String str, boolean z11, boolean z12, ModelType modelType, zzaa.zzak.zzb zzbVar, int i11) {
        a aVar = this.zzd;
        String strA = aVar.a();
        zzaa.zzal.zza zzaVarZza = zzdj.zza(modelType);
        zzaa.zzam.zzb zzbVarZza = zzaa.zzam.zza();
        zzaa.zzal.zzb zzbVarZza2 = zzaa.zzal.zza().zza(aVar.b()).zza(zzaa.zzal.zzc.CLOUD);
        if (strA == null) {
            strA = "";
        }
        zzaa.zzak.zza zzaVarZza2 = zzaa.zzak.zza().zza(zzalVar).zza(zzbVar).zzc(i11).zza((zzaa.zzam) ((zzez) zzbVarZza.zza(zzbVarZza2.zzb(strA).zza(zzaVarZza)).zzh()));
        if (z11) {
            long jB = this.zze.b(this.zzd);
            if (jB == 0) {
                zzb.w("ModelDownloadLogger", "Model downloaded without its beginning time recorded.");
            } else {
                long jC = this.zze.c(this.zzd);
                if (jC == 0) {
                    jC = SystemClock.elapsedRealtime();
                    this.zze.d(this.zzd, jC);
                }
                zzaVarZza2.zza(jC - jB);
            }
        }
        if (z12) {
            long jB2 = this.zze.b(this.zzd);
            if (jB2 == 0) {
                zzb.w("ModelDownloadLogger", "Model downloaded without its beginning time recorded.");
            } else {
                zzaVarZza2.zzb(SystemClock.elapsedRealtime() - jB2);
            }
        }
        this.zzc.zza(zzaa.zzad.zzb().zza(zzaa.zzbg.zzb().zzd(str)).zza(zzaVarZza2), zzap.MODEL_DOWNLOAD);
    }

    public final void zza(int i11, boolean z11, ModelType modelType, int i12) {
        zza(zzdk.zza(i11), "NA", z11, false, modelType, zzdi.zza(i12), 0);
    }

    public final void zza(int i11, ModelType modelType, int i12) {
        zza(zzdk.zza(0), "NA", false, true, modelType, zzdi.zza(6), 0);
    }

    public final void zza(boolean z11, ModelType modelType, int i11) {
        zza(zzal.DOWNLOAD_FAILED, "NA", false, false, modelType, zzaa.zzak.zzb.FAILED, i11);
    }

    static final /* synthetic */ zza zza(ComponentContainer componentContainer) {
        return new zza((zzdb) componentContainer.get(zzdb.class), (l) componentContainer.get(l.class));
    }
}
