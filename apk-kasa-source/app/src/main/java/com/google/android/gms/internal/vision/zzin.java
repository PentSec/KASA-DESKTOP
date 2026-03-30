package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzin<T> implements zziw<T> {
    private final zzih zzzn;
    private final boolean zzzo;
    private final zzjo<?, ?> zzzx;
    private final zzgk<?> zzzy;

    private zzin(zzjo<?, ?> zzjoVar, zzgk<?> zzgkVar, zzih zzihVar) {
        this.zzzx = zzjoVar;
        this.zzzo = zzgkVar.zze(zzihVar);
        this.zzzy = zzgkVar;
        this.zzzn = zzihVar;
    }

    static <T> zzin<T> zza(zzjo<?, ?> zzjoVar, zzgk<?> zzgkVar, zzih zzihVar) {
        return new zzin<>(zzjoVar, zzgkVar, zzihVar);
    }

    @Override // com.google.android.gms.internal.vision.zziw
    public final boolean equals(T t11, T t12) {
        if (!this.zzzx.zzw(t11).equals(this.zzzx.zzw(t12))) {
            return false;
        }
        if (this.zzzo) {
            return this.zzzy.zzf(t11).equals(this.zzzy.zzf(t12));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.vision.zziw
    public final int hashCode(T t11) {
        int iHashCode = this.zzzx.zzw(t11).hashCode();
        return this.zzzo ? (iHashCode * 53) + this.zzzy.zzf(t11).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.vision.zziw
    public final T newInstance() {
        return (T) this.zzzn.zzgk().zzgc();
    }

    @Override // com.google.android.gms.internal.vision.zziw
    public final void zzd(T t11, T t12) {
        zziy.zza(this.zzzx, t11, t12);
        if (this.zzzo) {
            zziy.zza(this.zzzy, t11, t12);
        }
    }

    @Override // com.google.android.gms.internal.vision.zziw
    public final void zzh(T t11) {
        this.zzzx.zzh(t11);
        this.zzzy.zzh(t11);
    }

    @Override // com.google.android.gms.internal.vision.zziw
    public final int zzs(T t11) {
        zzjo<?, ?> zzjoVar = this.zzzx;
        int iZzy = zzjoVar.zzy(zzjoVar.zzw(t11)) + 0;
        return this.zzzo ? iZzy + this.zzzy.zzf(t11).zzfp() : iZzy;
    }

    @Override // com.google.android.gms.internal.vision.zziw
    public final boolean zzu(T t11) {
        return this.zzzy.zzf(t11).isInitialized();
    }

    @Override // com.google.android.gms.internal.vision.zziw
    public final void zza(T t11, zzkl zzklVar) throws IOException {
        for (T t12 : this.zzzy.zzf(t11)) {
            zzgp zzgpVar = (zzgp) t12.getKey();
            if (zzgpVar.zzfu() != zzki.MESSAGE || zzgpVar.zzfv() || zzgpVar.zzfw()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (t12 instanceof zzhk) {
                zzklVar.zza(zzgpVar.zzah(), (Object) ((zzhk) t12).zzgx().zzdl());
            } else {
                zzklVar.zza(zzgpVar.zzah(), t12.getValue());
            }
        }
        zzjo<?, ?> zzjoVar = this.zzzx;
        zzjoVar.zzc(zzjoVar.zzw(t11), zzklVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00be A[EDGE_INSN: B:57:0x00be->B:33:0x00be BREAK  A[LOOP:1: B:18:0x0067->B:60:0x0067], SYNTHETIC] */
    @Override // com.google.android.gms.internal.vision.zziw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r11, byte[] r12, int r13, int r14, com.google.android.gms.internal.vision.zzfg r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzin.zza(java.lang.Object, byte[], int, int, com.google.android.gms.internal.vision.zzfg):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[LOOP:0: B:45:0x000c->B:53:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.vision.zziw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r11, com.google.android.gms.internal.vision.zzix r12, com.google.android.gms.internal.vision.zzgi r13) throws java.io.IOException {
        /*
            r10 = this;
            com.google.android.gms.internal.vision.zzjo<?, ?> r0 = r10.zzzx
            com.google.android.gms.internal.vision.zzgk<?> r1 = r10.zzzy
            java.lang.Object r2 = r0.zzx(r11)
            com.google.android.gms.internal.vision.zzgn r3 = r1.zzg(r11)
        Lc:
            int r4 = r12.zzdv()     // Catch: java.lang.Throwable -> L8f
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 != r5) goto L19
            r0.zzg(r11, r2)
            return
        L19:
            int r4 = r12.getTag()     // Catch: java.lang.Throwable -> L8f
            r6 = 11
            if (r4 == r6) goto L3e
            r5 = r4 & 7
            r6 = 2
            if (r5 != r6) goto L39
            com.google.android.gms.internal.vision.zzih r5 = r10.zzzn     // Catch: java.lang.Throwable -> L8f
            int r4 = r4 >>> 3
            java.lang.Object r4 = r1.zza(r13, r5, r4)     // Catch: java.lang.Throwable -> L8f
            if (r4 == 0) goto L34
            r1.zza(r12, r4, r13, r3)     // Catch: java.lang.Throwable -> L8f
            goto L83
        L34:
            boolean r4 = r0.zza(r2, r12)     // Catch: java.lang.Throwable -> L8f
            goto L84
        L39:
            boolean r4 = r12.zzdw()     // Catch: java.lang.Throwable -> L8f
            goto L84
        L3e:
            r4 = 0
            r6 = 0
            r7 = r6
            r6 = r4
        L42:
            int r8 = r12.zzdv()     // Catch: java.lang.Throwable -> L8f
            if (r8 == r5) goto L70
            int r8 = r12.getTag()     // Catch: java.lang.Throwable -> L8f
            r9 = 16
            if (r8 != r9) goto L5b
            int r7 = r12.zzef()     // Catch: java.lang.Throwable -> L8f
            com.google.android.gms.internal.vision.zzih r4 = r10.zzzn     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r4 = r1.zza(r13, r4, r7)     // Catch: java.lang.Throwable -> L8f
            goto L42
        L5b:
            r9 = 26
            if (r8 != r9) goto L6a
            if (r4 == 0) goto L65
            r1.zza(r12, r4, r13, r3)     // Catch: java.lang.Throwable -> L8f
            goto L42
        L65:
            com.google.android.gms.internal.vision.zzfm r6 = r12.zzee()     // Catch: java.lang.Throwable -> L8f
            goto L42
        L6a:
            boolean r8 = r12.zzdw()     // Catch: java.lang.Throwable -> L8f
            if (r8 != 0) goto L42
        L70:
            int r5 = r12.getTag()     // Catch: java.lang.Throwable -> L8f
            r8 = 12
            if (r5 != r8) goto L8a
            if (r6 == 0) goto L83
            if (r4 == 0) goto L80
            r1.zza(r6, r4, r13, r3)     // Catch: java.lang.Throwable -> L8f
            goto L83
        L80:
            r0.zza(r2, r7, r6)     // Catch: java.lang.Throwable -> L8f
        L83:
            r4 = 1
        L84:
            if (r4 != 0) goto Lc
            r0.zzg(r11, r2)
            return
        L8a:
            com.google.android.gms.internal.vision.zzhh r12 = com.google.android.gms.internal.vision.zzhh.zzgr()     // Catch: java.lang.Throwable -> L8f
            throw r12     // Catch: java.lang.Throwable -> L8f
        L8f:
            r12 = move-exception
            r0.zzg(r11, r2)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzin.zza(java.lang.Object, com.google.android.gms.internal.vision.zzix, com.google.android.gms.internal.vision.zzgi):void");
    }
}
