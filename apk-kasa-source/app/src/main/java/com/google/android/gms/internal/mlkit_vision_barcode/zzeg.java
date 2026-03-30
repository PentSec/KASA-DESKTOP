package com.google.android.gms.internal.mlkit_vision_barcode;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.core.os.ConfigurationCompat;
import androidx.core.os.LocaleListCompat;
import com.google.android.gms.internal.mlkit_vision_barcode.zzbl;
import com.google.android.gms.tasks.Task;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.c;
import com.google.mlkit.common.sdkinternal.f;
import com.google.mlkit.common.sdkinternal.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzeg {
    public static final Component<?> zza = Component.builder(zzeg.class).add(Dependency.required(Context.class)).add(Dependency.required(l.class)).add(Dependency.required(zzc.class)).factory(zzek.zza).build();

    @Nullable
    private static List<String> zzb = null;
    private static boolean zzk = true;
    private static boolean zzl = true;
    private final String zzc;
    private final String zzd;
    private final zzc zze;
    private final l zzf;
    private final Task<String> zzh;
    private final Map<zzbw, Long> zzi = new HashMap();
    private final Map<zzbw, zzat<Object, Long>> zzj = new HashMap();
    private final Task<String> zzg = MLTaskExecutor.a().b(zzej.zza);

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
    public interface zza {
        zzbl.zzad.zza zza();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
    public interface zzb<K> {
        zzbl.zzad.zza zza(K k11, int i11, zzbl.zzab zzabVar);
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
    public interface zzc {
        void zza(zzbl.zzad zzadVar);
    }

    private zzeg(Context context, l lVar, zzc zzcVar) {
        this.zzc = context.getPackageName();
        this.zzd = c.a(context);
        this.zzf = lVar;
        this.zze = zzcVar;
        MLTaskExecutor mLTaskExecutorA = MLTaskExecutor.a();
        lVar.getClass();
        this.zzh = mLTaskExecutorA.b(zzei.zza(lVar));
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

    public final void zza(@NonNull final zzbl.zzad.zza zzaVar, @NonNull final zzbw zzbwVar) {
        MLTaskExecutor.d().execute(new Runnable(this, zzaVar, zzbwVar) { // from class: com.google.android.gms.internal.mlkit_vision_barcode.zzel
            private final zzeg zza;
            private final zzbl.zzad.zza zzb;
            private final zzbw zzc;

            {
                this.zza = this;
                this.zzb = zzaVar;
                this.zzc = zzbwVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(this.zzb, this.zzc);
            }
        });
    }

    @WorkerThread
    public final void zza(@NonNull zza zzaVar, @NonNull zzbw zzbwVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (zza(zzbwVar, jElapsedRealtime, 30L)) {
            this.zzi.put(zzbwVar, Long.valueOf(jElapsedRealtime));
            zza(zzaVar.zza(), zzbwVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @WorkerThread
    public final <K> void zza(@NonNull K k11, long j11, @NonNull zzbw zzbwVar, @NonNull zzb<K> zzbVar) {
        if (zzk) {
            if (!this.zzj.containsKey(zzbwVar)) {
                this.zzj.put(zzbwVar, zzw.zzf());
            }
            zzat<Object, Long> zzatVar = this.zzj.get(zzbwVar);
            zzatVar.zza(k11, Long.valueOf(j11));
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (zza(zzbwVar, jElapsedRealtime, 30L)) {
                this.zzi.put(zzbwVar, Long.valueOf(jElapsedRealtime));
                for (Object obj : zzatVar.zzh()) {
                    List<Long> listZzb = zzatVar.zzb(obj);
                    Collections.sort(listZzb);
                    zzbl.zzab.zza zzaVarZza = zzbl.zzab.zza();
                    Iterator<Long> it = listZzb.iterator();
                    long jLongValue = 0;
                    while (it.hasNext()) {
                        jLongValue += it.next().longValue();
                    }
                    zza(zzbVar.zza(obj, zzatVar.zzb(obj).size(), (zzbl.zzab) ((zzga) zzaVarZza.zzc(jLongValue / ((long) listZzb.size())).zza(zza(listZzb, 100.0d)).zzf(zza(listZzb, 75.0d)).zze(zza(listZzb, 50.0d)).zzd(zza(listZzb, 25.0d)).zzb(zza(listZzb, 0.0d)).zzg())), zzbwVar);
                }
                this.zzj.remove(zzbwVar);
            }
        }
    }

    final /* synthetic */ void zzb(zzbl.zzad.zza zzaVar, zzbw zzbwVar) {
        String strB;
        String strA;
        String strZza = zzaVar.zza().zza();
        if ("NA".equals(strZza) || "".equals(strZza)) {
            strZza = "NA";
        }
        zzbl.zzbh.zza zzaVarZzb = zzbl.zzbh.zzb().zza(this.zzc).zzb(this.zzd).zzd(strZza).zza(zzb()).zzb(true);
        if (this.zzg.isSuccessful()) {
            strB = this.zzg.getResult();
        } else {
            strB = f.a().b("barcode-scanning-internal");
        }
        zzbl.zzbh.zza zzaVarZzc = zzaVarZzb.zzc(strB);
        if (zzl) {
            if (this.zzh.isSuccessful()) {
                strA = this.zzh.getResult();
            } else {
                strA = this.zzf.a();
            }
            zzaVarZzc.zze(strA);
        }
        zzaVar.zza(zzbwVar).zza(zzaVarZzc);
        this.zze.zza((zzbl.zzad) ((zzga) zzaVar.zzg()));
    }

    @VisibleForTesting
    private static long zza(List<Long> list, double d11) {
        return list.get(Math.max(((int) Math.ceil((d11 / 100.0d) * ((double) list.size()))) - 1, 0)).longValue();
    }

    @WorkerThread
    private final boolean zza(@NonNull zzbw zzbwVar, long j11, long j12) {
        return this.zzi.get(zzbwVar) == null || j11 - this.zzi.get(zzbwVar).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }

    static final /* synthetic */ zzeg zza(ComponentContainer componentContainer) {
        return new zzeg((Context) componentContainer.get(Context.class), (l) componentContainer.get(l.class), (zzc) componentContainer.get(zzc.class));
    }
}
