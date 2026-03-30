package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.ConfigurationCompat;
import androidx.core.os.LocaleListCompat;
import com.google.android.gms.internal.mlkit_common.zzaa;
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

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzdb {
    public static final Component<?> zza = Component.builder(zzdb.class).add(Dependency.required(Context.class)).add(Dependency.required(l.class)).add(Dependency.required(zza.class)).factory(zzde.zza).build();

    @Nullable
    private static List<String> zzb = null;
    private static boolean zzk = true;
    private static boolean zzl = true;
    private final String zzc;
    private final String zzd;
    private final zza zze;
    private final l zzf;
    private final Task<String> zzh;
    private final Map<zzap, Long> zzi = new HashMap();
    private final Map<zzap, Object> zzj = new HashMap();
    private final Task<String> zzg = MLTaskExecutor.a().b(zzda.zza);

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    public interface zza {
        void zza(zzaa.zzad zzadVar);
    }

    private zzdb(Context context, l lVar, zza zzaVar) {
        this.zzc = context.getPackageName();
        this.zzd = c.a(context);
        this.zzf = lVar;
        this.zze = zzaVar;
        MLTaskExecutor mLTaskExecutorA = MLTaskExecutor.a();
        lVar.getClass();
        this.zzh = mLTaskExecutorA.b(zzdd.zza(lVar));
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

    public final void zza(@NonNull final zzaa.zzad.zza zzaVar, @NonNull final zzap zzapVar) {
        MLTaskExecutor.d().execute(new Runnable(this, zzaVar, zzapVar) { // from class: com.google.android.gms.internal.mlkit_common.zzdc
            private final zzdb zza;
            private final zzaa.zzad.zza zzb;
            private final zzap zzc;

            {
                this.zza = this;
                this.zzb = zzaVar;
                this.zzc = zzapVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(this.zzb, this.zzc);
            }
        });
    }

    static final /* synthetic */ zzdb zza(ComponentContainer componentContainer) {
        return new zzdb((Context) componentContainer.get(Context.class), (l) componentContainer.get(l.class), (zza) componentContainer.get(zza.class));
    }

    final /* synthetic */ void zzb(zzaa.zzad.zza zzaVar, zzap zzapVar) {
        String strB;
        String strA;
        String strZza = zzaVar.zza().zza();
        if ("NA".equals(strZza) || "".equals(strZza)) {
            strZza = "NA";
        }
        zzaa.zzbg.zza zzaVarZzb = zzaa.zzbg.zzb().zza(this.zzc).zzb(this.zzd).zzd(strZza).zza(zzb()).zzb(true);
        if (this.zzg.isSuccessful()) {
            strB = this.zzg.getResult();
        } else {
            strB = f.a().b("common");
        }
        zzaa.zzbg.zza zzaVarZzc = zzaVarZzb.zzc(strB);
        if (zzl) {
            if (this.zzh.isSuccessful()) {
                strA = this.zzh.getResult();
            } else {
                strA = this.zzf.a();
            }
            zzaVarZzc.zze(strA);
        }
        zzaVar.zza(zzapVar).zza(zzaVarZzc);
        this.zze.zza((zzaa.zzad) ((zzez) zzaVar.zzh()));
    }
}
