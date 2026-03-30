package com.google.android.gms.internal.mlkit_vision_common;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.core.os.ConfigurationCompat;
import androidx.core.os.LocaleListCompat;
import com.google.android.gms.internal.mlkit_vision_common.zzr;
import com.google.android.gms.tasks.Task;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.c;
import com.google.mlkit.common.sdkinternal.f;
import com.google.mlkit.common.sdkinternal.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzcq {
    public static final Component<?> zza = Component.builder(zzcq.class).add(Dependency.required(Context.class)).add(Dependency.required(l.class)).add(Dependency.required(zza.class)).factory(zzcu.zza).build();

    @Nullable
    private static List<String> zzb = null;
    private static boolean zzk = true;
    private static boolean zzl = true;
    private final String zzc;
    private final String zzd;
    private final zza zze;
    private final l zzf;
    private final Task<String> zzh;
    private final Map<zzag, Long> zzi = new HashMap();
    private final Map<zzag, Object> zzj = new HashMap();
    private final Task<String> zzg = MLTaskExecutor.a().b(zzct.zza);

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    public interface zza {
        void zza(zzr.zzad zzadVar);
    }

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    public interface zzb {
        zzr.zzad.zza zza();
    }

    private zzcq(Context context, l lVar, zza zzaVar) {
        this.zzc = context.getPackageName();
        this.zzd = c.a(context);
        this.zzf = lVar;
        this.zze = zzaVar;
        MLTaskExecutor mLTaskExecutorA = MLTaskExecutor.a();
        lVar.getClass();
        this.zzh = mLTaskExecutorA.b(zzcs.zza(lVar));
    }

    @NonNull
    private static synchronized List<String> zzb() {
        List<String> list = zzb;
        if (list != null) {
            return list;
        }
        LocaleListCompat locales = ConfigurationCompat.getLocales(Resources.getSystem().getConfiguration());
        zzb = new ArrayList(locales.size());
        for (int i11 = 0; i11 < locales.size(); i11++) {
            zzb.add(c.b(locales.get(i11)));
        }
        return zzb;
    }

    @WorkerThread
    public final void zza(@NonNull zzb zzbVar, @NonNull final zzag zzagVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z11 = true;
        if (this.zzi.get(zzagVar) != null && jElapsedRealtime - this.zzi.get(zzagVar).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            z11 = false;
        }
        if (z11) {
            this.zzi.put(zzagVar, Long.valueOf(jElapsedRealtime));
            final zzr.zzad.zza zzaVarZza = zzbVar.zza();
            MLTaskExecutor.d().execute(new Runnable(this, zzaVarZza, zzagVar) { // from class: com.google.android.gms.internal.mlkit_vision_common.zzcv
                private final zzcq zza;
                private final zzr.zzad.zza zzb;
                private final zzag zzc;

                {
                    this.zza = this;
                    this.zzb = zzaVarZza;
                    this.zzc = zzagVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza(this.zzb, this.zzc);
                }
            });
        }
    }

    final /* synthetic */ void zza(zzr.zzad.zza zzaVar, zzag zzagVar) {
        String strB;
        String strA;
        String strZza = zzaVar.zza().zza();
        if ("NA".equals(strZza) || "".equals(strZza)) {
            strZza = "NA";
        }
        zzr.zzbg.zza zzaVarZzb = zzr.zzbg.zzb().zza(this.zzc).zzb(this.zzd).zzd(strZza).zza(zzb()).zzb(true);
        if (this.zzg.isSuccessful()) {
            strB = this.zzg.getResult();
        } else {
            strB = f.a().b("vision-common");
        }
        zzr.zzbg.zza zzaVarZzc = zzaVarZzb.zzc(strB);
        if (zzl) {
            if (this.zzh.isSuccessful()) {
                strA = this.zzh.getResult();
            } else {
                strA = this.zzf.a();
            }
            zzaVarZzc.zze(strA);
        }
        zzaVar.zza(zzagVar).zza(zzaVarZzc);
        this.zze.zza((zzr.zzad) ((zzek) zzaVar.zzg()));
    }

    static final /* synthetic */ zzcq zza(ComponentContainer componentContainer) {
        return new zzcq((Context) componentContainer.get(Context.class), (l) componentContainer.get(l.class), (zza) componentContainer.get(zza.class));
    }
}
