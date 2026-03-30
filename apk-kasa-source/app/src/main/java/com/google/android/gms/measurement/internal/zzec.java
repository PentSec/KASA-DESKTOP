package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zznx;
import com.google.android.gms.internal.measurement.zzom;
import com.google.android.gms.internal.measurement.zzpt;
import java.security.MessageDigest;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzec extends zzf {
    private String zza;
    private String zzb;
    private int zzc;
    private String zzd;
    private String zze;
    private long zzf;
    private final long zzg;
    private List<String> zzh;
    private int zzi;
    private String zzj;
    private String zzk;
    private String zzl;

    zzec(zzfv zzfvVar, long j11) {
        super(zzfvVar);
        this.zzg = j11;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:0|2|(1:4)(23:106|6|(1:10)(2:11|(1:13))|102|14|(4:16|(1:18)(1:20)|104|21)|26|(1:31)(1:30)|32|SW:33|43|(1:45)|46|100|47|(1:49)(1:50)|51|52|(6:54|(1:56)(1:57)|58|(1:60)|61|(1:65))(2:66|(3:68|(1:70)(1:71)|72))|(3:74|(1:76)(1:77)|78)|82|(2:85|(1:87)(4:88|(3:91|(1:109)(1:110)|89)|108|94))(1:94)|(2:96|97)(2:98|99))|5|26|(2:28|31)(0)|32|SW:33|43|(0)|46|100|47|(0)(0)|51|52|(0)(0)|(0)|82|(0)(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0231, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0232, code lost:
    
        r13.zzs.zzay().zzd().zzc("Fetching Google App Id failed with exception. appId", com.google.android.gms.measurement.internal.zzel.zzn(r0), r4);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a6 A[Catch: IllegalStateException -> 0x0231, TRY_ENTER, TryCatch #0 {IllegalStateException -> 0x0231, blocks: (B:47:0x0176, B:51:0x0191, B:54:0x01a6, B:58:0x01c4, B:61:0x01d1, B:63:0x01d9, B:74:0x0212, B:76:0x0228, B:78:0x022d, B:77:0x022b, B:65:0x01df, B:57:0x01c0, B:66:0x01e6, B:68:0x01ec, B:72:0x020a, B:71:0x0206), top: B:100:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e6 A[Catch: IllegalStateException -> 0x0231, TryCatch #0 {IllegalStateException -> 0x0231, blocks: (B:47:0x0176, B:51:0x0191, B:54:0x01a6, B:58:0x01c4, B:61:0x01d1, B:63:0x01d9, B:74:0x0212, B:76:0x0228, B:78:0x022d, B:77:0x022b, B:65:0x01df, B:57:0x01c0, B:66:0x01e6, B:68:0x01ec, B:72:0x020a, B:71:0x0206), top: B:100:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0212 A[Catch: IllegalStateException -> 0x0231, TryCatch #0 {IllegalStateException -> 0x0231, blocks: (B:47:0x0176, B:51:0x0191, B:54:0x01a6, B:58:0x01c4, B:61:0x01d1, B:63:0x01d9, B:74:0x0212, B:76:0x0228, B:78:0x022d, B:77:0x022b, B:65:0x01df, B:57:0x01c0, B:66:0x01e6, B:68:0x01ec, B:72:0x020a, B:71:0x0206), top: B:100:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a1  */
    @Override // com.google.android.gms.measurement.internal.zzf
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void zzd() {
        /*
            Method dump skipped, instruction units count: 696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzec.zzd():void");
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zzf() {
        return true;
    }

    @WorkerThread
    final int zzh() {
        zza();
        return this.zzi;
    }

    @WorkerThread
    final int zzi() {
        zza();
        return this.zzc;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v34, types: [com.google.android.gms.measurement.internal.zzgo, com.google.android.gms.measurement.internal.zzkz] */
    /* JADX WARN: Type inference failed for: r9v35, types: [com.google.android.gms.measurement.internal.zzgo] */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46 */
    @WorkerThread
    final zzp zzj(String str) {
        String str2;
        Class<?> clsLoadClass;
        Object objInvoke;
        String str3;
        long jMin;
        long j11;
        zzg();
        String strZzl = zzl();
        String strZzn = zzn();
        zza();
        String str4 = this.zzb;
        zza();
        long j12 = this.zzc;
        zza();
        Preconditions.checkNotNull(this.zzd);
        String str5 = this.zzd;
        this.zzs.zzf().zzh();
        zza();
        zzg();
        long j13 = this.zzf;
        long j14 = j13;
        if (j13 == 0) {
            ?? Zzv = this.zzs.zzv();
            Context contextZzau = this.zzs.zzau();
            String packageName = this.zzs.zzau().getPackageName();
            Zzv.zzg();
            Preconditions.checkNotNull(contextZzau);
            Preconditions.checkNotEmpty(packageName);
            PackageManager packageManager = contextZzau.getPackageManager();
            MessageDigest messageDigestZzE = zzkz.zzE();
            long j15 = -1;
            j15 = -1;
            if (messageDigestZzE == null) {
                Zzv.zzs.zzay().zzd().zza("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                        if (Zzv.zzaf(contextZzau, packageName)) {
                            j15 = 0;
                            Zzv = Zzv;
                        } else {
                            Signature[] signatureArr = Wrappers.packageManager(contextZzau).getPackageInfo(Zzv.zzs.zzau().getPackageName(), 64).signatures;
                            if (signatureArr == null || signatureArr.length <= 0) {
                                Zzv.zzs.zzay().zzk().zza("Could not get signatures");
                                Zzv = Zzv;
                            } else {
                                long jZzp = zzkz.zzp(messageDigestZzE.digest(signatureArr[0].toByteArray()));
                                j15 = jZzp;
                                Zzv = jZzp;
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e11) {
                        Zzv.zzs.zzay().zzd().zzb("Package name not found", e11);
                        j11 = 0;
                    }
                }
                j11 = 0;
                this.zzf = j11;
                j14 = j11;
            }
            j11 = j15;
            this.zzf = j11;
            j14 = j11;
        }
        long j16 = j14;
        boolean zZzJ = this.zzs.zzJ();
        boolean z11 = !this.zzs.zzm().zzk;
        zzg();
        if (this.zzs.zzJ()) {
            zzpt.zzc();
            if (this.zzs.zzf().zzs(null, zzdy.zzae)) {
                this.zzs.zzay().zzj().zza("Disabled IID for tests.");
            } else {
                try {
                    clsLoadClass = this.zzs.zzau().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                } catch (ClassNotFoundException unused) {
                }
                if (clsLoadClass != null) {
                    try {
                        objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, this.zzs.zzau());
                    } catch (Exception unused2) {
                        this.zzs.zzay().zzm().zza("Failed to obtain Firebase Analytics instance");
                    }
                    if (objInvoke == null) {
                        str2 = null;
                    } else {
                        try {
                            str2 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(objInvoke, new Object[0]);
                        } catch (Exception unused3) {
                            this.zzs.zzay().zzl().zza("Failed to retrieve Firebase Instance Id");
                            str2 = null;
                        }
                    }
                }
            }
            str2 = null;
        } else {
            str2 = null;
        }
        zzfv zzfvVar = this.zzs;
        long jZza = zzfvVar.zzm().zzc.zza();
        if (jZza == 0) {
            str3 = strZzl;
            jMin = zzfvVar.zzc;
        } else {
            str3 = strZzl;
            jMin = Math.min(zzfvVar.zzc, jZza);
        }
        zza();
        int i11 = this.zzi;
        boolean zZzr = this.zzs.zzf().zzr();
        zzfa zzfaVarZzm = this.zzs.zzm();
        zzfaVarZzm.zzg();
        boolean z12 = zzfaVarZzm.zza().getBoolean("deferred_analytics_collection", false);
        zza();
        String str6 = this.zzk;
        Boolean boolValueOf = this.zzs.zzf().zzk("google_analytics_default_allow_ad_personalization_signals") == null ? null : Boolean.valueOf(!r2.booleanValue());
        long j17 = this.zzg;
        List<String> list = this.zzh;
        zzom.zzc();
        return new zzp(str3, strZzn, str4, j12, str5, 46000L, j16, str, zZzJ, z11, str2, 0L, jMin, i11, zZzr, z12, str6, boolValueOf, j17, list, this.zzs.zzf().zzs(null, zzdy.zzac) ? zzm() : null, this.zzs.zzm().zzc().zzi());
    }

    @WorkerThread
    final String zzk() {
        zza();
        return this.zzk;
    }

    @WorkerThread
    final String zzl() {
        zza();
        Preconditions.checkNotNull(this.zza);
        return this.zza;
    }

    @WorkerThread
    final String zzm() {
        zza();
        Preconditions.checkNotNull(this.zzl);
        return this.zzl;
    }

    @WorkerThread
    final String zzn() {
        zznx.zzc();
        if (this.zzs.zzf().zzs(null, zzdy.zzas)) {
            zzg();
        }
        zza();
        Preconditions.checkNotNull(this.zzj);
        return this.zzj;
    }

    @WorkerThread
    final List<String> zzo() {
        return this.zzh;
    }
}
