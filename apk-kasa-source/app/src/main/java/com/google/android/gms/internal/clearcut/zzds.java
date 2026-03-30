package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.zzcg;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zzds<T> implements zzef<T> {
    private static final Unsafe zzmh = zzfd.zzef();
    private final int[] zzmi;
    private final Object[] zzmj;
    private final int zzmk;
    private final int zzml;
    private final int zzmm;
    private final zzdo zzmn;
    private final boolean zzmo;
    private final boolean zzmp;
    private final boolean zzmq;
    private final boolean zzmr;
    private final int[] zzms;
    private final int[] zzmt;
    private final int[] zzmu;
    private final zzdw zzmv;
    private final zzcy zzmw;
    private final zzex<?, ?> zzmx;
    private final zzbu<?> zzmy;
    private final zzdj zzmz;

    private zzds(int[] iArr, Object[] objArr, int i11, int i12, int i13, zzdo zzdoVar, boolean z11, boolean z12, int[] iArr2, int[] iArr3, int[] iArr4, zzdw zzdwVar, zzcy zzcyVar, zzex<?, ?> zzexVar, zzbu<?> zzbuVar, zzdj zzdjVar) {
        this.zzmi = iArr;
        this.zzmj = objArr;
        this.zzmk = i11;
        this.zzml = i12;
        this.zzmm = i13;
        this.zzmp = zzdoVar instanceof zzcg;
        this.zzmq = z11;
        this.zzmo = zzbuVar != null && zzbuVar.zze(zzdoVar);
        this.zzmr = false;
        this.zzms = iArr2;
        this.zzmt = iArr3;
        this.zzmu = iArr4;
        this.zzmv = zzdwVar;
        this.zzmw = zzcyVar;
        this.zzmx = zzexVar;
        this.zzmy = zzbuVar;
        this.zzmn = zzdoVar;
        this.zzmz = zzdjVar;
    }

    private static int zza(int i11, byte[] bArr, int i12, int i13, Object obj, zzay zzayVar) throws IOException {
        return zzax.zza(i11, bArr, i12, i13, zzn(obj), zzayVar);
    }

    private final zzef zzad(int i11) {
        int i12 = (i11 / 4) << 1;
        zzef zzefVar = (zzef) this.zzmj[i12];
        if (zzefVar != null) {
            return zzefVar;
        }
        zzef<T> zzefVarZze = zzea.zzcm().zze((Class) this.zzmj[i12 + 1]);
        this.zzmj[i12] = zzefVarZze;
        return zzefVarZze;
    }

    private final Object zzae(int i11) {
        return this.zzmj[(i11 / 4) << 1];
    }

    private final zzck<?> zzaf(int i11) {
        return (zzck) this.zzmj[((i11 / 4) << 1) + 1];
    }

    private final int zzag(int i11) {
        return this.zzmi[i11 + 1];
    }

    private final int zzah(int i11) {
        return this.zzmi[i11 + 2];
    }

    private final int zzai(int i11) {
        int i12 = this.zzmk;
        if (i11 >= i12) {
            int i13 = this.zzmm;
            if (i11 < i13) {
                int i14 = (i11 - i12) << 2;
                if (this.zzmi[i14] == i11) {
                    return i14;
                }
                return -1;
            }
            if (i11 <= this.zzml) {
                int i15 = i13 - i12;
                int length = (this.zzmi.length / 4) - 1;
                while (i15 <= length) {
                    int i16 = (length + i15) >>> 1;
                    int i17 = i16 << 2;
                    int i18 = this.zzmi[i17];
                    if (i11 == i18) {
                        return i17;
                    }
                    if (i11 < i18) {
                        length = i16 - 1;
                    } else {
                        i15 = i16 + 1;
                    }
                }
            }
        }
        return -1;
    }

    private final void zzb(T t11, int i11) {
        if (this.zzmq) {
            return;
        }
        int iZzah = zzah(i11);
        long j11 = iZzah & 1048575;
        zzfd.zza((Object) t11, j11, zzfd.zzj(t11, j11) | (1 << (iZzah >>> 20)));
    }

    private static <E> List<E> zzd(Object obj, long j11) {
        return (List) zzfd.zzo(obj, j11);
    }

    private static <T> double zze(T t11, long j11) {
        return ((Double) zzfd.zzo(t11, j11)).doubleValue();
    }

    private static <T> float zzf(T t11, long j11) {
        return ((Float) zzfd.zzo(t11, j11)).floatValue();
    }

    private static <T> int zzg(T t11, long j11) {
        return ((Integer) zzfd.zzo(t11, j11)).intValue();
    }

    private static <T> long zzh(T t11, long j11) {
        return ((Long) zzfd.zzo(t11, j11)).longValue();
    }

    private static <T> boolean zzi(T t11, long j11) {
        return ((Boolean) zzfd.zzo(t11, j11)).booleanValue();
    }

    private static zzey zzn(Object obj) {
        zzcg zzcgVar = (zzcg) obj;
        zzey zzeyVar = zzcgVar.zzjp;
        if (zzeyVar != zzey.zzea()) {
            return zzeyVar;
        }
        zzey zzeyVarZzeb = zzey.zzeb();
        zzcgVar.zzjp = zzeyVarZzeb;
        return zzeyVarZzeb;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01a2  */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(T r10, T r11) {
        /*
            Method dump skipped, instruction units count: 610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.equals(java.lang.Object, java.lang.Object):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e2 A[PHI: r3
  0x00e2: PHI (r3v13 java.lang.Object) = (r3v11 java.lang.Object), (r3v14 java.lang.Object) binds: [B:67:0x00e0, B:62:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode(T r9) {
        /*
            Method dump skipped, instruction units count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.hashCode(java.lang.Object):int");
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final T newInstance() {
        return (T) this.zzmv.newInstance(this.zzmn);
    }

    @Override // com.google.android.gms.internal.clearcut.zzef
    public final void zzc(T t11) {
        int[] iArr = this.zzmt;
        if (iArr != null) {
            for (int i11 : iArr) {
                long jZzag = zzag(i11) & 1048575;
                Object objZzo = zzfd.zzo(t11, jZzag);
                if (objZzo != null) {
                    zzfd.zza(t11, jZzag, this.zzmz.zzj(objZzo));
                }
            }
        }
        int[] iArr2 = this.zzmu;
        if (iArr2 != null) {
            for (int i12 : iArr2) {
                this.zzmw.zza(t11, i12);
            }
        }
        this.zzmx.zzc(t11);
        if (this.zzmo) {
            this.zzmy.zzc(t11);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0414, code lost:
    
        if (zza(r20, r15, r5) != false) goto L396;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0434, code lost:
    
        if (zza(r20, r15, r5) != false) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x043c, code lost:
    
        if (zza(r20, r15, r5) != false) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x045c, code lost:
    
        if (zza(r20, r15, r5) != false) goto L422;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0464, code lost:
    
        if (zza(r20, r15, r5) != false) goto L426;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x047c, code lost:
    
        if (zza(r20, r15, r5) != false) goto L435;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x06c4, code lost:
    
        if ((r12 & r18) != 0) goto L396;
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x06c6, code lost:
    
        r4 = com.google.android.gms.internal.clearcut.zzbn.zzc(r15, (com.google.android.gms.internal.clearcut.zzdo) r2.getObject(r20, r10), zzad(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x06f1, code lost:
    
        if ((r12 & r18) != 0) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x06f3, code lost:
    
        r4 = com.google.android.gms.internal.clearcut.zzbn.zzh(r15, 0L);
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x06fc, code lost:
    
        if ((r12 & r18) != 0) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x06fe, code lost:
    
        r9 = com.google.android.gms.internal.clearcut.zzbn.zzk(r15, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x0721, code lost:
    
        if ((r12 & r18) != 0) goto L422;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x0723, code lost:
    
        r4 = r2.getObject(r20, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x0730, code lost:
    
        if ((r12 & r18) != 0) goto L426;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x0732, code lost:
    
        r4 = com.google.android.gms.internal.clearcut.zzeh.zzc(r15, r2.getObject(r20, r10), zzad(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0757, code lost:
    
        if ((r12 & r18) != 0) goto L435;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x0759, code lost:
    
        r4 = com.google.android.gms.internal.clearcut.zzbn.zzc(r15, true);
     */
    /* JADX WARN: Removed duplicated region for block: B:142:0x020d A[PHI: r5
  0x020d: PHI (r5v71 int) = 
  (r5v34 int)
  (r5v37 int)
  (r5v40 int)
  (r5v43 int)
  (r5v46 int)
  (r5v49 int)
  (r5v52 int)
  (r5v55 int)
  (r5v58 int)
  (r5v61 int)
  (r5v64 int)
  (r5v67 int)
  (r5v70 int)
  (r5v75 int)
 binds: [B:141:0x020b, B:136:0x01fa, B:131:0x01e9, B:126:0x01d8, B:121:0x01c7, B:116:0x01b6, B:111:0x01a5, B:106:0x0193, B:101:0x0181, B:96:0x016f, B:91:0x015d, B:86:0x014b, B:81:0x0139, B:76:0x0127] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x030a A[PHI: r5
  0x030a: PHI (r5v94 java.lang.Object) = (r5v12 java.lang.Object), (r5v92 java.lang.Object), (r5v96 java.lang.Object) binds: [B:193:0x0331, B:45:0x00ab, B:185:0x0306] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0334 A[PHI: r5
  0x0334: PHI (r5v90 java.lang.Object) = (r5v12 java.lang.Object), (r5v92 java.lang.Object) binds: [B:193:0x0331, B:45:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x05fa A[PHI: r4
  0x05fa: PHI (r4v115 int) = 
  (r4v78 int)
  (r4v81 int)
  (r4v84 int)
  (r4v87 int)
  (r4v90 int)
  (r4v93 int)
  (r4v96 int)
  (r4v99 int)
  (r4v102 int)
  (r4v105 int)
  (r4v108 int)
  (r4v111 int)
  (r4v114 int)
  (r4v119 int)
 binds: [B:373:0x05f8, B:368:0x05e7, B:363:0x05d6, B:358:0x05c5, B:353:0x05b4, B:348:0x05a3, B:343:0x0592, B:338:0x0580, B:333:0x056e, B:328:0x055c, B:323:0x054a, B:318:0x0538, B:313:0x0526, B:308:0x0514] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x06ba A[PHI: r6
  0x06ba: PHI (r6v4 int) = 
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v14 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v15 int)
  (r6v1 int)
 binds: [B:245:0x040b, B:437:0x0761, B:434:0x0757, B:428:0x0742, B:425:0x0730, B:421:0x0721, B:417:0x0714, B:413:0x0707, B:409:0x06fc, B:406:0x06f1, B:402:0x06e4, B:398:0x06d7, B:395:0x06c4, B:371:0x05f4, B:366:0x05e3, B:361:0x05d2, B:356:0x05c1, B:351:0x05b0, B:346:0x059f, B:341:0x058e, B:336:0x057c, B:331:0x056a, B:326:0x0558, B:321:0x0546, B:316:0x0534, B:311:0x0522, B:306:0x0510, B:301:0x04dc, B:298:0x04cf, B:295:0x04bf, B:292:0x04af, B:289:0x049f, B:286:0x0491, B:283:0x0484, B:280:0x047c, B:275:0x046c, B:272:0x0464, B:269:0x045c, B:266:0x0450, B:263:0x0444, B:411:0x0703, B:260:0x043c, B:257:0x0434, B:254:0x0428, B:251:0x041c, B:391:0x06b9, B:248:0x0414] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0727 A[PHI: r4
  0x0727: PHI (r4v150 java.lang.Object) = (r4v16 java.lang.Object), (r4v146 java.lang.Object), (r4v153 java.lang.Object) binds: [B:430:0x074a, B:277:0x0474, B:422:0x0723] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x074d A[PHI: r4
  0x074d: PHI (r4v142 java.lang.Object) = (r4v16 java.lang.Object), (r4v146 java.lang.Object) binds: [B:430:0x074a, B:277:0x0474] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzm(T r20) {
        /*
            Method dump skipped, instruction units count: 2306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zzm(java.lang.Object):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [com.google.android.gms.internal.clearcut.zzef] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.google.android.gms.internal.clearcut.zzef] */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzo(T r17) {
        /*
            Method dump skipped, instruction units count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zzo(java.lang.Object):boolean");
    }

    private static int zza(zzef<?> zzefVar, int i11, byte[] bArr, int i12, int i13, zzcn<?> zzcnVar, zzay zzayVar) throws IOException {
        int iZza = zza((zzef) zzefVar, bArr, i12, i13, zzayVar);
        while (true) {
            zzcnVar.add(zzayVar.zzff);
            if (iZza >= i13) {
                break;
            }
            int iZza2 = zzax.zza(bArr, iZza, zzayVar);
            if (i11 != zzayVar.zzfd) {
                break;
            }
            iZza = zza((zzef) zzefVar, bArr, iZza2, i13, zzayVar);
        }
        return iZza;
    }

    private final void zzb(T t11, int i11, int i12) {
        zzfd.zza((Object) t11, zzah(i12) & 1048575, i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzc(T r7, T r8) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zzc(java.lang.Object, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int zza(zzef zzefVar, byte[] bArr, int i11, int i12, int i13, zzay zzayVar) throws IOException {
        zzds zzdsVar = (zzds) zzefVar;
        Object objNewInstance = zzdsVar.newInstance();
        int iZza = zzdsVar.zza(objNewInstance, bArr, i11, i12, i13, zzayVar);
        zzdsVar.zzc(objNewInstance);
        zzayVar.zzff = objNewInstance;
        return iZza;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzb(T r18, com.google.android.gms.internal.clearcut.zzfr r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zzb(java.lang.Object, com.google.android.gms.internal.clearcut.zzfr):void");
    }

    private final boolean zzc(T t11, T t12, int i11) {
        return zza(t11, i11) == zza(t12, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int zza(zzef zzefVar, byte[] bArr, int i11, int i12, zzay zzayVar) throws IOException {
        int iZza = i11 + 1;
        int i13 = bArr[i11];
        if (i13 < 0) {
            iZza = zzax.zza(i13, bArr, iZza, zzayVar);
            i13 = zzayVar.zzfd;
        }
        int i14 = iZza;
        if (i13 < 0 || i13 > i12 - i14) {
            throw zzco.zzbl();
        }
        Object objNewInstance = zzefVar.newInstance();
        int i15 = i13 + i14;
        zzefVar.zza(objNewInstance, bArr, i14, i15, zzayVar);
        zzefVar.zzc(objNewInstance);
        zzayVar.zzff = objNewInstance;
        return i15;
    }

    private final void zzb(T t11, T t12, int i11) {
        int iZzag = zzag(i11);
        int i12 = this.zzmi[i11];
        long j11 = iZzag & 1048575;
        if (zza(t12, i12, i11)) {
            Object objZzo = zzfd.zzo(t11, j11);
            Object objZzo2 = zzfd.zzo(t12, j11);
            if (objZzo != null && objZzo2 != null) {
                zzfd.zza(t11, j11, zzci.zza(objZzo, objZzo2));
                zzb(t11, i12, i11);
            } else if (objZzo2 != null) {
                zzfd.zza(t11, j11, objZzo2);
                zzb(t11, i12, i11);
            }
        }
    }

    private static <UT, UB> int zza(zzex<UT, UB> zzexVar, T t11) {
        return zzexVar.zzm(zzexVar.zzq(t11));
    }

    private final int zza(T t11, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j11, int i18, zzay zzayVar) throws IOException {
        Object objValueOf;
        Object objValueOf2;
        int iZzb;
        long jZza;
        int iZzm;
        Object objValueOf3;
        int i19;
        Unsafe unsafe = zzmh;
        long j12 = this.zzmi[i18 + 2] & 1048575;
        switch (i17) {
            case 51:
                if (i15 != 1) {
                    return i11;
                }
                objValueOf = Double.valueOf(zzax.zze(bArr, i11));
                unsafe.putObject(t11, j11, objValueOf);
                iZzb = i11 + 8;
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 52:
                if (i15 != 5) {
                    return i11;
                }
                objValueOf2 = Float.valueOf(zzax.zzf(bArr, i11));
                unsafe.putObject(t11, j11, objValueOf2);
                iZzb = i11 + 4;
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 53:
            case 54:
                if (i15 != 0) {
                    return i11;
                }
                iZzb = zzax.zzb(bArr, i11, zzayVar);
                jZza = zzayVar.zzfe;
                objValueOf3 = Long.valueOf(jZza);
                unsafe.putObject(t11, j11, objValueOf3);
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 55:
            case 62:
                if (i15 != 0) {
                    return i11;
                }
                iZzb = zzax.zza(bArr, i11, zzayVar);
                iZzm = zzayVar.zzfd;
                objValueOf3 = Integer.valueOf(iZzm);
                unsafe.putObject(t11, j11, objValueOf3);
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 56:
            case 65:
                if (i15 != 1) {
                    return i11;
                }
                objValueOf = Long.valueOf(zzax.zzd(bArr, i11));
                unsafe.putObject(t11, j11, objValueOf);
                iZzb = i11 + 8;
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 57:
            case 64:
                if (i15 != 5) {
                    return i11;
                }
                objValueOf2 = Integer.valueOf(zzax.zzc(bArr, i11));
                unsafe.putObject(t11, j11, objValueOf2);
                iZzb = i11 + 4;
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 58:
                if (i15 != 0) {
                    return i11;
                }
                iZzb = zzax.zzb(bArr, i11, zzayVar);
                objValueOf3 = Boolean.valueOf(zzayVar.zzfe != 0);
                unsafe.putObject(t11, j11, objValueOf3);
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 59:
                if (i15 != 2) {
                    return i11;
                }
                iZzb = zzax.zza(bArr, i11, zzayVar);
                i19 = zzayVar.zzfd;
                if (i19 == 0) {
                    objValueOf3 = "";
                    unsafe.putObject(t11, j11, objValueOf3);
                    unsafe.putInt(t11, j12, i14);
                    return iZzb;
                }
                if ((i16 & 536870912) != 0 && !zzff.zze(bArr, iZzb, iZzb + i19)) {
                    throw zzco.zzbp();
                }
                unsafe.putObject(t11, j11, new String(bArr, iZzb, i19, zzci.UTF_8));
                iZzb += i19;
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 60:
                if (i15 != 2) {
                    return i11;
                }
                iZzb = zza(zzad(i18), bArr, i11, i12, zzayVar);
                Object object = unsafe.getInt(t11, j12) == i14 ? unsafe.getObject(t11, j11) : null;
                objValueOf3 = zzayVar.zzff;
                if (object != null) {
                    objValueOf3 = zzci.zza(object, objValueOf3);
                }
                unsafe.putObject(t11, j11, objValueOf3);
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 61:
                if (i15 != 2) {
                    return i11;
                }
                iZzb = zzax.zza(bArr, i11, zzayVar);
                i19 = zzayVar.zzfd;
                if (i19 == 0) {
                    objValueOf3 = zzbb.zzfi;
                    unsafe.putObject(t11, j11, objValueOf3);
                    unsafe.putInt(t11, j12, i14);
                    return iZzb;
                }
                unsafe.putObject(t11, j11, zzbb.zzb(bArr, iZzb, i19));
                iZzb += i19;
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 63:
                if (i15 != 0) {
                    return i11;
                }
                int iZza = zzax.zza(bArr, i11, zzayVar);
                int i21 = zzayVar.zzfd;
                zzck<?> zzckVarZzaf = zzaf(i18);
                if (zzckVarZzaf != null && zzckVarZzaf.zzb(i21) == null) {
                    zzn(t11).zzb(i13, Long.valueOf(i21));
                    return iZza;
                }
                unsafe.putObject(t11, j11, Integer.valueOf(i21));
                iZzb = iZza;
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 66:
                if (i15 != 0) {
                    return i11;
                }
                iZzb = zzax.zza(bArr, i11, zzayVar);
                iZzm = zzbk.zzm(zzayVar.zzfd);
                objValueOf3 = Integer.valueOf(iZzm);
                unsafe.putObject(t11, j11, objValueOf3);
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 67:
                if (i15 != 0) {
                    return i11;
                }
                iZzb = zzax.zzb(bArr, i11, zzayVar);
                jZza = zzbk.zza(zzayVar.zzfe);
                objValueOf3 = Long.valueOf(jZza);
                unsafe.putObject(t11, j11, objValueOf3);
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 68:
                if (i15 != 3) {
                    return i11;
                }
                iZzb = zza(zzad(i18), bArr, i11, i12, (i13 & (-8)) | 4, zzayVar);
                Object object2 = unsafe.getInt(t11, j12) == i14 ? unsafe.getObject(t11, j11) : null;
                objValueOf3 = zzayVar.zzff;
                if (object2 != null) {
                    objValueOf3 = zzci.zza(object2, objValueOf3);
                }
                unsafe.putObject(t11, j11, objValueOf3);
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            default:
                return i11;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0233, code lost:
    
        if (r29.zzfe != 0) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0235, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0237, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0238, code lost:
    
        r12.addBoolean(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x023b, code lost:
    
        if (r4 >= r19) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x023d, code lost:
    
        r6 = com.google.android.gms.internal.clearcut.zzax.zza(r17, r4, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0243, code lost:
    
        if (r20 != r29.zzfd) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0245, code lost:
    
        r4 = com.google.android.gms.internal.clearcut.zzax.zzb(r17, r6, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x024d, code lost:
    
        if (r29.zzfe == 0) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0147, code lost:
    
        r12.add(com.google.android.gms.internal.clearcut.zzbb.zzb(r17, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0238, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0137, code lost:
    
        if (r4 == 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0139, code lost:
    
        r12.add(com.google.android.gms.internal.clearcut.zzbb.zzfi);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013f, code lost:
    
        r12.add(com.google.android.gms.internal.clearcut.zzbb.zzb(r17, r1, r4));
        r1 = r1 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0147, code lost:
    
        if (r1 >= r19) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0149, code lost:
    
        r4 = com.google.android.gms.internal.clearcut.zzax.zza(r17, r1, r29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014f, code lost:
    
        if (r20 != r29.zzfd) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0151, code lost:
    
        r1 = com.google.android.gms.internal.clearcut.zzax.zza(r17, r4, r29);
        r4 = r29.zzfd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0157, code lost:
    
        if (r4 != 0) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01d4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x01e2 -> B:91:0x01bb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:132:0x024d -> B:125:0x0235). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0157 -> B:64:0x0139). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x01a8 -> B:79:0x0189). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zza(T r16, byte[] r17, int r18, int r19, int r20, int r21, int r22, int r23, long r24, int r26, long r27, com.google.android.gms.internal.clearcut.zzay r29) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 994
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zza(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.clearcut.zzay):int");
    }

    private final <K, V> int zza(T t11, byte[] bArr, int i11, int i12, int i13, int i14, long j11, zzay zzayVar) throws IOException {
        Unsafe unsafe = zzmh;
        Object objZzae = zzae(i13);
        Object object = unsafe.getObject(t11, j11);
        if (this.zzmz.zzi(object)) {
            Object objZzk = this.zzmz.zzk(objZzae);
            this.zzmz.zzb(objZzk, object);
            unsafe.putObject(t11, j11, objZzk);
            object = objZzk;
        }
        zzdh<?, ?> zzdhVarZzl = this.zzmz.zzl(objZzae);
        Map<?, ?> mapZzg = this.zzmz.zzg(object);
        int iZza = zzax.zza(bArr, i11, zzayVar);
        int i15 = zzayVar.zzfd;
        if (i15 < 0 || i15 > i12 - iZza) {
            throw zzco.zzbl();
        }
        int i16 = i15 + iZza;
        K k11 = zzdhVarZzl.zzmc;
        V v11 = zzdhVarZzl.zzdu;
        while (iZza < i16) {
            int iZza2 = iZza + 1;
            int i17 = bArr[iZza];
            if (i17 < 0) {
                iZza2 = zzax.zza(i17, bArr, iZza2, zzayVar);
                i17 = zzayVar.zzfd;
            }
            int i18 = iZza2;
            int i19 = i17 >>> 3;
            int i21 = i17 & 7;
            if (i19 != 1) {
                if (i19 == 2 && i21 == zzdhVarZzl.zzmd.zzel()) {
                    iZza = zza(bArr, i18, i12, zzdhVarZzl.zzmd, zzdhVarZzl.zzdu.getClass(), zzayVar);
                    v11 = zzayVar.zzff;
                } else {
                    iZza = zzax.zza(i17, bArr, i18, i12, zzayVar);
                }
            } else if (i21 == zzdhVarZzl.zzmb.zzel()) {
                iZza = zza(bArr, i18, i12, zzdhVarZzl.zzmb, (Class<?>) null, zzayVar);
                k11 = (K) zzayVar.zzff;
            } else {
                iZza = zzax.zza(i17, bArr, i18, i12, zzayVar);
            }
        }
        if (iZza != i16) {
            throw zzco.zzbo();
        }
        mapZzg.put(k11, v11);
        return i16;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x0069. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0372 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zza(T r27, byte[] r28, int r29, int r30, int r31, com.google.android.gms.internal.clearcut.zzay r32) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1072
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.clearcut.zzay):int");
    }

    private static int zza(byte[] bArr, int i11, int i12, zzfl zzflVar, Class<?> cls, zzay zzayVar) throws IOException {
        int iZzb;
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        int iZzm;
        long jZza;
        switch (zzdt.zzgq[zzflVar.ordinal()]) {
            case 1:
                iZzb = zzax.zzb(bArr, i11, zzayVar);
                objValueOf = Boolean.valueOf(zzayVar.zzfe != 0);
                zzayVar.zzff = objValueOf;
                return iZzb;
            case 2:
                return zzax.zze(bArr, i11, zzayVar);
            case 3:
                objValueOf2 = Double.valueOf(zzax.zze(bArr, i11));
                zzayVar.zzff = objValueOf2;
                return i11 + 8;
            case 4:
            case 5:
                objValueOf3 = Integer.valueOf(zzax.zzc(bArr, i11));
                zzayVar.zzff = objValueOf3;
                return i11 + 4;
            case 6:
            case 7:
                objValueOf2 = Long.valueOf(zzax.zzd(bArr, i11));
                zzayVar.zzff = objValueOf2;
                return i11 + 8;
            case 8:
                objValueOf3 = Float.valueOf(zzax.zzf(bArr, i11));
                zzayVar.zzff = objValueOf3;
                return i11 + 4;
            case 9:
            case 10:
            case 11:
                iZzb = zzax.zza(bArr, i11, zzayVar);
                iZzm = zzayVar.zzfd;
                objValueOf = Integer.valueOf(iZzm);
                zzayVar.zzff = objValueOf;
                return iZzb;
            case 12:
            case 13:
                iZzb = zzax.zzb(bArr, i11, zzayVar);
                jZza = zzayVar.zzfe;
                objValueOf = Long.valueOf(jZza);
                zzayVar.zzff = objValueOf;
                return iZzb;
            case 14:
                return zza((zzef) zzea.zzcm().zze(cls), bArr, i11, i12, zzayVar);
            case 15:
                iZzb = zzax.zza(bArr, i11, zzayVar);
                iZzm = zzbk.zzm(zzayVar.zzfd);
                objValueOf = Integer.valueOf(iZzm);
                zzayVar.zzff = objValueOf;
                return iZzb;
            case 16:
                iZzb = zzax.zzb(bArr, i11, zzayVar);
                jZza = zzbk.zza(zzayVar.zzfe);
                objValueOf = Long.valueOf(jZza);
                zzayVar.zzff = objValueOf;
                return iZzb;
            case 17:
                return zzax.zzd(bArr, i11, zzayVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    static <T> zzds<T> zza(Class<T> cls, zzdm zzdmVar, zzdw zzdwVar, zzcy zzcyVar, zzex<?, ?> zzexVar, zzbu<?> zzbuVar, zzdj zzdjVar) {
        int iZzcu;
        int i11;
        int i12;
        int iZza;
        int iZza2;
        int iZzdg;
        if (zzdmVar instanceof zzec) {
            zzec zzecVar = (zzec) zzdmVar;
            boolean z11 = zzecVar.zzcf() == zzcg.zzg.zzkm;
            if (zzecVar.getFieldCount() == 0) {
                iZzcu = 0;
                i11 = 0;
                i12 = 0;
            } else {
                int iZzcp = zzecVar.zzcp();
                int iZzcq = zzecVar.zzcq();
                iZzcu = zzecVar.zzcu();
                i11 = iZzcp;
                i12 = iZzcq;
            }
            int[] iArr = new int[iZzcu << 2];
            Object[] objArr = new Object[iZzcu << 1];
            int[] iArr2 = zzecVar.zzcr() > 0 ? new int[zzecVar.zzcr()] : null;
            int[] iArr3 = zzecVar.zzcs() > 0 ? new int[zzecVar.zzcs()] : null;
            zzed zzedVarZzco = zzecVar.zzco();
            if (zzedVarZzco.next()) {
                int iZzcx = zzedVarZzco.zzcx();
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                while (true) {
                    if (iZzcx >= zzecVar.zzcv() || i13 >= ((iZzcx - i11) << 2)) {
                        if (zzedVarZzco.zzda()) {
                            iZza = (int) zzfd.zza(zzedVarZzco.zzdb());
                            iZza2 = (int) zzfd.zza(zzedVarZzco.zzdc());
                            iZzdg = 0;
                        } else {
                            iZza = (int) zzfd.zza(zzedVarZzco.zzdd());
                            if (zzedVarZzco.zzde()) {
                                iZza2 = (int) zzfd.zza(zzedVarZzco.zzdf());
                                iZzdg = zzedVarZzco.zzdg();
                            } else {
                                iZza2 = 0;
                                iZzdg = 0;
                            }
                        }
                        iArr[i13] = zzedVarZzco.zzcx();
                        int i16 = i13 + 1;
                        iArr[i16] = (zzedVarZzco.zzdi() ? 536870912 : 0) | (zzedVarZzco.zzdh() ? 268435456 : 0) | (zzedVarZzco.zzcy() << 20) | iZza;
                        iArr[i13 + 2] = iZza2 | (iZzdg << 20);
                        if (zzedVarZzco.zzdl() != null) {
                            int i17 = (i13 / 4) << 1;
                            objArr[i17] = zzedVarZzco.zzdl();
                            if (zzedVarZzco.zzdj() != null) {
                                objArr[i17 + 1] = zzedVarZzco.zzdj();
                            } else if (zzedVarZzco.zzdk() != null) {
                                objArr[i17 + 1] = zzedVarZzco.zzdk();
                            }
                        } else if (zzedVarZzco.zzdj() != null) {
                            objArr[((i13 / 4) << 1) + 1] = zzedVarZzco.zzdj();
                        } else if (zzedVarZzco.zzdk() != null) {
                            objArr[((i13 / 4) << 1) + 1] = zzedVarZzco.zzdk();
                        }
                        int iZzcy = zzedVarZzco.zzcy();
                        if (iZzcy == zzcb.zziw.ordinal()) {
                            iArr2[i14] = i13;
                            i14++;
                        } else if (iZzcy >= 18 && iZzcy <= 49) {
                            iArr3[i15] = iArr[i16] & 1048575;
                            i15++;
                        }
                        if (!zzedVarZzco.next()) {
                            break;
                        }
                        iZzcx = zzedVarZzco.zzcx();
                    } else {
                        for (int i18 = 0; i18 < 4; i18++) {
                            iArr[i13 + i18] = -1;
                        }
                    }
                    i13 += 4;
                }
            }
            return new zzds<>(iArr, objArr, i11, i12, zzecVar.zzcv(), zzecVar.zzch(), z11, false, zzecVar.zzct(), iArr2, iArr3, zzdwVar, zzcyVar, zzexVar, zzbuVar, zzdjVar);
        }
        ((zzes) zzdmVar).zzcf();
        throw new NoSuchMethodError();
    }

    private final <K, V, UT, UB> UB zza(int i11, int i12, Map<K, V> map, zzck<?> zzckVar, UB ub2, zzex<UT, UB> zzexVar) {
        zzdh<?, ?> zzdhVarZzl = this.zzmz.zzl(zzae(i11));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (zzckVar.zzb(((Integer) next.getValue()).intValue()) == null) {
                if (ub2 == null) {
                    ub2 = zzexVar.zzdz();
                }
                zzbg zzbgVarZzk = zzbb.zzk(zzdg.zza(zzdhVarZzl, next.getKey(), next.getValue()));
                try {
                    zzdg.zza(zzbgVarZzk.zzae(), zzdhVarZzl, next.getKey(), next.getValue());
                    zzexVar.zza(ub2, i12, zzbgVarZzk.zzad());
                    it.remove();
                } catch (IOException e11) {
                    throw new RuntimeException(e11);
                }
            }
        }
        return ub2;
    }

    private static void zza(int i11, Object obj, zzfr zzfrVar) throws IOException {
        if (obj instanceof String) {
            zzfrVar.zza(i11, (String) obj);
        } else {
            zzfrVar.zza(i11, (zzbb) obj);
        }
    }

    private static <UT, UB> void zza(zzex<UT, UB> zzexVar, T t11, zzfr zzfrVar) throws IOException {
        zzexVar.zza(zzexVar.zzq(t11), zzfrVar);
    }

    private final <K, V> void zza(zzfr zzfrVar, int i11, Object obj, int i12) throws IOException {
        if (obj != null) {
            zzfrVar.zza(i11, this.zzmz.zzl(zzae(i12)), this.zzmz.zzh(obj));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0842  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x08d0  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r14, com.google.android.gms.internal.clearcut.zzfr r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2736
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zza(java.lang.Object, com.google.android.gms.internal.clearcut.zzfr):void");
    }

    private final void zza(T t11, T t12, int i11) {
        long jZzag = zzag(i11) & 1048575;
        if (zza(t12, i11)) {
            Object objZzo = zzfd.zzo(t11, jZzag);
            Object objZzo2 = zzfd.zzo(t12, jZzag);
            if (objZzo != null && objZzo2 != null) {
                zzfd.zza(t11, jZzag, zzci.zza(objZzo, objZzo2));
                zzb(t11, i11);
            } else if (objZzo2 != null) {
                zzfd.zza(t11, jZzag, objZzo2);
                zzb(t11, i11);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0164, code lost:
    
        if (r0 == r15) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0188, code lost:
    
        if (r0 == r15) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a1, code lost:
    
        if (r0 == r15) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a3, code lost:
    
        r2 = r0;
     */
    @Override // com.google.android.gms.internal.clearcut.zzef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r23, byte[] r24, int r25, int r26, com.google.android.gms.internal.clearcut.zzay r27) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzds.zza(java.lang.Object, byte[], int, int, com.google.android.gms.internal.clearcut.zzay):void");
    }

    private final boolean zza(T t11, int i11) {
        if (!this.zzmq) {
            int iZzah = zzah(i11);
            return (zzfd.zzj(t11, (long) (iZzah & 1048575)) & (1 << (iZzah >>> 20))) != 0;
        }
        int iZzag = zzag(i11);
        long j11 = iZzag & 1048575;
        switch ((iZzag & 267386880) >>> 20) {
            case 0:
                return zzfd.zzn(t11, j11) != 0.0d;
            case 1:
                return zzfd.zzm(t11, j11) != 0.0f;
            case 2:
                return zzfd.zzk(t11, j11) != 0;
            case 3:
                return zzfd.zzk(t11, j11) != 0;
            case 4:
                return zzfd.zzj(t11, j11) != 0;
            case 5:
                return zzfd.zzk(t11, j11) != 0;
            case 6:
                return zzfd.zzj(t11, j11) != 0;
            case 7:
                return zzfd.zzl(t11, j11);
            case 8:
                Object objZzo = zzfd.zzo(t11, j11);
                if (objZzo instanceof String) {
                    return !((String) objZzo).isEmpty();
                }
                if (objZzo instanceof zzbb) {
                    return !zzbb.zzfi.equals(objZzo);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzfd.zzo(t11, j11) != null;
            case 10:
                return !zzbb.zzfi.equals(zzfd.zzo(t11, j11));
            case 11:
                return zzfd.zzj(t11, j11) != 0;
            case 12:
                return zzfd.zzj(t11, j11) != 0;
            case 13:
                return zzfd.zzj(t11, j11) != 0;
            case 14:
                return zzfd.zzk(t11, j11) != 0;
            case 15:
                return zzfd.zzj(t11, j11) != 0;
            case 16:
                return zzfd.zzk(t11, j11) != 0;
            case 17:
                return zzfd.zzo(t11, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(T t11, int i11, int i12) {
        return zzfd.zzj(t11, (long) (zzah(i12) & 1048575)) == i11;
    }

    private final boolean zza(T t11, int i11, int i12, int i13) {
        return this.zzmq ? zza(t11, i11) : (i12 & i13) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i11, zzef zzefVar) {
        return zzefVar.zzo(zzfd.zzo(obj, i11 & 1048575));
    }
}
