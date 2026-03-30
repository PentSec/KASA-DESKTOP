package com.google.android.gms.internal.vision;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.util.Log;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbj<T> {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context zzg = null;
    private static volatile boolean zzgh = false;
    private static volatile zzcz<zzcs<zzbf>> zzgj;
    private final String name;
    private final zzbp zzgk;
    private final T zzgl;
    private volatile int zzgn;
    private volatile T zzgo;
    private final boolean zzgp;
    private static final Object zzgg = new Object();
    private static final AtomicReference<Collection<zzbj<?>>> zzgi = new AtomicReference<>();
    private static final AtomicInteger zzgm = new AtomicInteger();

    private zzbj(zzbp zzbpVar, String str, T t11, boolean z11) {
        this.zzgn = -1;
        String str2 = zzbpVar.zzgu;
        if (str2 == null && zzbpVar.zzgv == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        if (str2 != null && zzbpVar.zzgv != null) {
            throw new IllegalArgumentException("Must pass one of SharedPreferences file name or ContentProvider URI");
        }
        this.zzgk = zzbpVar;
        this.name = str;
        this.zzgl = t11;
        this.zzgp = z11;
    }

    public static void init(Context context) {
        synchronized (zzgg) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (zzg != context) {
                zzav.zzy();
                zzbo.zzy();
                zzba.zzab();
                zzgj = zzdc.zza(zzbi.zzgf);
                zzg = context;
                zzgm.incrementAndGet();
            }
        }
    }

    public static void maybeInit(Context context) {
        if (zzg != null) {
            return;
        }
        synchronized (zzgg) {
            if (zzg == null) {
                init(context);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzbj<Long> zza(zzbp zzbpVar, String str, long j11, boolean z11) {
        return new zzbl(zzbpVar, str, Long.valueOf(j11), true);
    }

    static void zzac() {
        zzgm.incrementAndGet();
    }

    private final T zzae() {
        zzaz zzazVarZzb;
        Object objZzb;
        boolean z11 = false;
        if (!this.zzgk.zzha) {
            String str = (String) zzba.zze(zzg).zzb("gms:phenotype:phenotype_flag:debug_bypass_phenotype");
            if (str != null && zzaq.zzfc.matcher(str).matches()) {
                z11 = true;
            }
        }
        if (!z11) {
            if (this.zzgk.zzgv == null) {
                zzazVarZzb = zzbo.zzb(zzg, this.zzgk.zzgu);
            } else if (!zzbh.zza(zzg, this.zzgk.zzgv)) {
                zzazVarZzb = null;
            } else if (this.zzgk.zzhb) {
                ContentResolver contentResolver = zzg.getContentResolver();
                String lastPathSegment = this.zzgk.zzgv.getLastPathSegment();
                String packageName = zzg.getPackageName();
                StringBuilder sb2 = new StringBuilder(String.valueOf(lastPathSegment).length() + 1 + String.valueOf(packageName).length());
                sb2.append(lastPathSegment);
                sb2.append("#");
                sb2.append(packageName);
                zzazVarZzb = zzav.zza(contentResolver, zzbg.getContentProviderUri(sb2.toString()));
            } else {
                zzazVarZzb = zzav.zza(zzg.getContentResolver(), this.zzgk.zzgv);
            }
            if (zzazVarZzb != null && (objZzb = zzazVarZzb.zzb(zzad())) != null) {
                return zza(objZzb);
            }
        } else if (Log.isLoggable("PhenotypeFlag", 3)) {
            String strValueOf = String.valueOf(zzad());
            Log.d("PhenotypeFlag", strValueOf.length() != 0 ? "Bypass reading Phenotype values for flag: ".concat(strValueOf) : new String("Bypass reading Phenotype values for flag: "));
        }
        return null;
    }

    private final T zzaf() {
        zzcq<Context, Boolean> zzcqVar;
        zzbp zzbpVar = this.zzgk;
        if (!zzbpVar.zzgy && ((zzcqVar = zzbpVar.zzhc) == null || zzcqVar.apply(zzg).booleanValue())) {
            zzba zzbaVarZze = zzba.zze(zzg);
            zzbp zzbpVar2 = this.zzgk;
            Object objZzb = zzbaVarZze.zzb(zzbpVar2.zzgy ? null : zze(zzbpVar2.zzgw));
            if (objZzb != null) {
                return zza(objZzb);
            }
        }
        return null;
    }

    static final /* synthetic */ zzcs zzag() {
        new zzbe();
        return zzbe.zzf(zzg);
    }

    private final String zze(String str) {
        if (str != null && str.isEmpty()) {
            return this.name;
        }
        String strValueOf = String.valueOf(str);
        String strValueOf2 = String.valueOf(this.name);
        return strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0035 A[Catch: all -> 0x0071, TryCatch #0 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0013, B:11:0x0019, B:24:0x0037, B:26:0x0045, B:28:0x005b, B:29:0x005e, B:30:0x0062, B:14:0x0020, B:23:0x0035, B:17:0x0027, B:20:0x002e, B:31:0x0067, B:32:0x006e, B:33:0x006f), top: B:40:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045 A[Catch: all -> 0x0071, TryCatch #0 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0013, B:11:0x0019, B:24:0x0037, B:26:0x0045, B:28:0x005b, B:29:0x005e, B:30:0x0062, B:14:0x0020, B:23:0x0035, B:17:0x0027, B:20:0x002e, B:31:0x0067, B:32:0x006e, B:33:0x006f), top: B:40:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T get() {
        /*
            r6 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = com.google.android.gms.internal.vision.zzbj.zzgm
            int r0 = r0.get()
            int r1 = r6.zzgn
            if (r1 >= r0) goto L74
            monitor-enter(r6)
            int r1 = r6.zzgn     // Catch: java.lang.Throwable -> L71
            if (r1 >= r0) goto L6f
            android.content.Context r1 = com.google.android.gms.internal.vision.zzbj.zzg     // Catch: java.lang.Throwable -> L71
            if (r1 == 0) goto L67
            com.google.android.gms.internal.vision.zzbp r1 = r6.zzgk     // Catch: java.lang.Throwable -> L71
            boolean r1 = r1.zzgz     // Catch: java.lang.Throwable -> L71
            if (r1 == 0) goto L27
            java.lang.Object r1 = r6.zzaf()     // Catch: java.lang.Throwable -> L71
            if (r1 == 0) goto L20
            goto L37
        L20:
            java.lang.Object r1 = r6.zzae()     // Catch: java.lang.Throwable -> L71
            if (r1 == 0) goto L35
            goto L37
        L27:
            java.lang.Object r1 = r6.zzae()     // Catch: java.lang.Throwable -> L71
            if (r1 == 0) goto L2e
            goto L37
        L2e:
            java.lang.Object r1 = r6.zzaf()     // Catch: java.lang.Throwable -> L71
            if (r1 == 0) goto L35
            goto L37
        L35:
            T r1 = r6.zzgl     // Catch: java.lang.Throwable -> L71
        L37:
            com.google.android.gms.internal.vision.zzcz<com.google.android.gms.internal.vision.zzcs<com.google.android.gms.internal.vision.zzbf>> r2 = com.google.android.gms.internal.vision.zzbj.zzgj     // Catch: java.lang.Throwable -> L71
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L71
            com.google.android.gms.internal.vision.zzcs r2 = (com.google.android.gms.internal.vision.zzcs) r2     // Catch: java.lang.Throwable -> L71
            boolean r3 = r2.isPresent()     // Catch: java.lang.Throwable -> L71
            if (r3 == 0) goto L62
            java.lang.Object r1 = r2.get()     // Catch: java.lang.Throwable -> L71
            com.google.android.gms.internal.vision.zzbf r1 = (com.google.android.gms.internal.vision.zzbf) r1     // Catch: java.lang.Throwable -> L71
            com.google.android.gms.internal.vision.zzbp r2 = r6.zzgk     // Catch: java.lang.Throwable -> L71
            android.net.Uri r3 = r2.zzgv     // Catch: java.lang.Throwable -> L71
            java.lang.String r4 = r2.zzgu     // Catch: java.lang.Throwable -> L71
            java.lang.String r2 = r2.zzgx     // Catch: java.lang.Throwable -> L71
            java.lang.String r5 = r6.name     // Catch: java.lang.Throwable -> L71
            java.lang.String r1 = r1.zza(r3, r4, r2, r5)     // Catch: java.lang.Throwable -> L71
            if (r1 != 0) goto L5e
            T r1 = r6.zzgl     // Catch: java.lang.Throwable -> L71
            goto L62
        L5e:
            java.lang.Object r1 = r6.zza(r1)     // Catch: java.lang.Throwable -> L71
        L62:
            r6.zzgo = r1     // Catch: java.lang.Throwable -> L71
            r6.zzgn = r0     // Catch: java.lang.Throwable -> L71
            goto L6f
        L67:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L71
            java.lang.String r1 = "Must call PhenotypeFlag.init() first"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L71
            throw r0     // Catch: java.lang.Throwable -> L71
        L6f:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L71
            goto L74
        L71:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L71
            throw r0
        L74:
            T r0 = r6.zzgo
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzbj.get():java.lang.Object");
    }

    abstract T zza(Object obj);

    public final String zzad() {
        return zze(this.zzgk.zzgx);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzbj<Boolean> zza(zzbp zzbpVar, String str, boolean z11, boolean z12) {
        return new zzbk(zzbpVar, str, Boolean.valueOf(z11), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> zzbj<T> zza(zzbp zzbpVar, String str, T t11, zzbm<T> zzbmVar, boolean z11) {
        return new zzbn(zzbpVar, str, t11, true, zzbmVar);
    }

    /* synthetic */ zzbj(zzbp zzbpVar, String str, Object obj, boolean z11, zzbl zzblVar) {
        this(zzbpVar, str, obj, z11);
    }
}
