package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzil<T> implements zziw<T> {
    private static final int[] zzzh = new int[0];
    private static final Unsafe zzzi = zzju.zzim();
    private final int[] zzzj;
    private final Object[] zzzk;
    private final int zzzl;
    private final int zzzm;
    private final zzih zzzn;
    private final boolean zzzo;
    private final boolean zzzp;
    private final boolean zzzq;
    private final boolean zzzr;
    private final int[] zzzs;
    private final int zzzt;
    private final int zzzu;
    private final zzip zzzv;
    private final zzhr zzzw;
    private final zzjo<?, ?> zzzx;
    private final zzgk<?> zzzy;
    private final zzia zzzz;

    private zzil(int[] iArr, Object[] objArr, int i11, int i12, zzih zzihVar, boolean z11, boolean z12, int[] iArr2, int i13, int i14, zzip zzipVar, zzhr zzhrVar, zzjo<?, ?> zzjoVar, zzgk<?> zzgkVar, zzia zziaVar) {
        this.zzzj = iArr;
        this.zzzk = objArr;
        this.zzzl = i11;
        this.zzzm = i12;
        this.zzzp = zzihVar instanceof zzgx;
        this.zzzq = z11;
        this.zzzo = zzgkVar != null && zzgkVar.zze(zzihVar);
        this.zzzr = false;
        this.zzzs = iArr2;
        this.zzzt = i13;
        this.zzzu = i14;
        this.zzzv = zzipVar;
        this.zzzw = zzhrVar;
        this.zzzx = zzjoVar;
        this.zzzy = zzgkVar;
        this.zzzn = zzihVar;
        this.zzzz = zziaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0388  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static <T> com.google.android.gms.internal.vision.zzil<T> zza(java.lang.Class<T> r33, com.google.android.gms.internal.vision.zzif r34, com.google.android.gms.internal.vision.zzip r35, com.google.android.gms.internal.vision.zzhr r36, com.google.android.gms.internal.vision.zzjo<?, ?> r37, com.google.android.gms.internal.vision.zzgk<?> r38, com.google.android.gms.internal.vision.zzia r39) {
        /*
            Method dump skipped, instruction units count: 1045
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzil.zza(java.lang.Class, com.google.android.gms.internal.vision.zzif, com.google.android.gms.internal.vision.zzip, com.google.android.gms.internal.vision.zzhr, com.google.android.gms.internal.vision.zzjo, com.google.android.gms.internal.vision.zzgk, com.google.android.gms.internal.vision.zzia):com.google.android.gms.internal.vision.zzil");
    }

    private final void zzb(T t11, T t12, int i11) {
        int iZzbq = zzbq(i11);
        int i12 = this.zzzj[i11];
        long j11 = iZzbq & 1048575;
        if (zza(t12, i12, i11)) {
            Object objZzp = zzju.zzp(t11, j11);
            Object objZzp2 = zzju.zzp(t12, j11);
            if (objZzp != null && objZzp2 != null) {
                zzju.zza(t11, j11, zzgy.zzb(objZzp, objZzp2));
                zzb(t11, i12, i11);
            } else if (objZzp2 != null) {
                zzju.zza(t11, j11, objZzp2);
                zzb(t11, i12, i11);
            }
        }
    }

    private final zziw zzbn(int i11) {
        int i12 = (i11 / 3) << 1;
        zziw zziwVar = (zziw) this.zzzk[i12];
        if (zziwVar != null) {
            return zziwVar;
        }
        zziw<T> zziwVarZzf = zzis.zzhp().zzf((Class) this.zzzk[i12 + 1]);
        this.zzzk[i12] = zziwVarZzf;
        return zziwVarZzf;
    }

    private final Object zzbo(int i11) {
        return this.zzzk[(i11 / 3) << 1];
    }

    private final zzhd zzbp(int i11) {
        return (zzhd) this.zzzk[((i11 / 3) << 1) + 1];
    }

    private final int zzbq(int i11) {
        return this.zzzj[i11 + 1];
    }

    private final int zzbr(int i11) {
        return this.zzzj[i11 + 2];
    }

    private static boolean zzbs(int i11) {
        return (i11 & 536870912) != 0;
    }

    private final int zzbt(int i11) {
        if (i11 < this.zzzl || i11 > this.zzzm) {
            return -1;
        }
        return zzu(i11, 0);
    }

    private final boolean zzc(T t11, T t12, int i11) {
        return zza(t11, i11) == zza(t12, i11);
    }

    private static List<?> zze(Object obj, long j11) {
        return (List) zzju.zzp(obj, j11);
    }

    private static <T> double zzf(T t11, long j11) {
        return ((Double) zzju.zzp(t11, j11)).doubleValue();
    }

    private static <T> float zzg(T t11, long j11) {
        return ((Float) zzju.zzp(t11, j11)).floatValue();
    }

    private static <T> long zzi(T t11, long j11) {
        return ((Long) zzju.zzp(t11, j11)).longValue();
    }

    private static <T> boolean zzj(T t11, long j11) {
        return ((Boolean) zzju.zzp(t11, j11)).booleanValue();
    }

    private static zzjr zzt(Object obj) {
        zzgx zzgxVar = (zzgx) obj;
        zzjr zzjrVar = zzgxVar.zzws;
        if (zzjrVar != zzjr.zzih()) {
            return zzjrVar;
        }
        zzjr zzjrVarZzii = zzjr.zzii();
        zzgxVar.zzws = zzjrVarZzii;
        return zzjrVarZzii;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01c1  */
    @Override // com.google.android.gms.internal.vision.zziw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(T r10, T r11) {
        /*
            Method dump skipped, instruction units count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzil.equals(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // com.google.android.gms.internal.vision.zziw
    public final int hashCode(T t11) {
        int i11;
        int iZzab;
        int length = this.zzzj.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iZzbq = zzbq(i13);
            int i14 = this.zzzj[i13];
            long j11 = 1048575 & iZzbq;
            int iHashCode = 37;
            switch ((iZzbq & 267386880) >>> 20) {
                case 0:
                    i11 = i12 * 53;
                    iZzab = zzgy.zzab(Double.doubleToLongBits(zzju.zzo(t11, j11)));
                    i12 = i11 + iZzab;
                    break;
                case 1:
                    i11 = i12 * 53;
                    iZzab = Float.floatToIntBits(zzju.zzn(t11, j11));
                    i12 = i11 + iZzab;
                    break;
                case 2:
                    i11 = i12 * 53;
                    iZzab = zzgy.zzab(zzju.zzl(t11, j11));
                    i12 = i11 + iZzab;
                    break;
                case 3:
                    i11 = i12 * 53;
                    iZzab = zzgy.zzab(zzju.zzl(t11, j11));
                    i12 = i11 + iZzab;
                    break;
                case 4:
                    i11 = i12 * 53;
                    iZzab = zzju.zzk(t11, j11);
                    i12 = i11 + iZzab;
                    break;
                case 5:
                    i11 = i12 * 53;
                    iZzab = zzgy.zzab(zzju.zzl(t11, j11));
                    i12 = i11 + iZzab;
                    break;
                case 6:
                    i11 = i12 * 53;
                    iZzab = zzju.zzk(t11, j11);
                    i12 = i11 + iZzab;
                    break;
                case 7:
                    i11 = i12 * 53;
                    iZzab = zzgy.zzm(zzju.zzm(t11, j11));
                    i12 = i11 + iZzab;
                    break;
                case 8:
                    i11 = i12 * 53;
                    iZzab = ((String) zzju.zzp(t11, j11)).hashCode();
                    i12 = i11 + iZzab;
                    break;
                case 9:
                    Object objZzp = zzju.zzp(t11, j11);
                    if (objZzp != null) {
                        iHashCode = objZzp.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i11 = i12 * 53;
                    iZzab = zzju.zzp(t11, j11).hashCode();
                    i12 = i11 + iZzab;
                    break;
                case 11:
                    i11 = i12 * 53;
                    iZzab = zzju.zzk(t11, j11);
                    i12 = i11 + iZzab;
                    break;
                case 12:
                    i11 = i12 * 53;
                    iZzab = zzju.zzk(t11, j11);
                    i12 = i11 + iZzab;
                    break;
                case 13:
                    i11 = i12 * 53;
                    iZzab = zzju.zzk(t11, j11);
                    i12 = i11 + iZzab;
                    break;
                case 14:
                    i11 = i12 * 53;
                    iZzab = zzgy.zzab(zzju.zzl(t11, j11));
                    i12 = i11 + iZzab;
                    break;
                case 15:
                    i11 = i12 * 53;
                    iZzab = zzju.zzk(t11, j11);
                    i12 = i11 + iZzab;
                    break;
                case 16:
                    i11 = i12 * 53;
                    iZzab = zzgy.zzab(zzju.zzl(t11, j11));
                    i12 = i11 + iZzab;
                    break;
                case 17:
                    Object objZzp2 = zzju.zzp(t11, j11);
                    if (objZzp2 != null) {
                        iHashCode = objZzp2.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i11 = i12 * 53;
                    iZzab = zzju.zzp(t11, j11).hashCode();
                    i12 = i11 + iZzab;
                    break;
                case 50:
                    i11 = i12 * 53;
                    iZzab = zzju.zzp(t11, j11).hashCode();
                    i12 = i11 + iZzab;
                    break;
                case 51:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzgy.zzab(Double.doubleToLongBits(zzf(t11, j11)));
                        i12 = i11 + iZzab;
                    }
                    break;
                case 52:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = Float.floatToIntBits(zzg(t11, j11));
                        i12 = i11 + iZzab;
                    }
                    break;
                case 53:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzgy.zzab(zzi(t11, j11));
                        i12 = i11 + iZzab;
                    }
                    break;
                case 54:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzgy.zzab(zzi(t11, j11));
                        i12 = i11 + iZzab;
                    }
                    break;
                case 55:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzh(t11, j11);
                        i12 = i11 + iZzab;
                    }
                    break;
                case 56:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzgy.zzab(zzi(t11, j11));
                        i12 = i11 + iZzab;
                    }
                    break;
                case 57:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzh(t11, j11);
                        i12 = i11 + iZzab;
                    }
                    break;
                case 58:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzgy.zzm(zzj(t11, j11));
                        i12 = i11 + iZzab;
                    }
                    break;
                case 59:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = ((String) zzju.zzp(t11, j11)).hashCode();
                        i12 = i11 + iZzab;
                    }
                    break;
                case 60:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzju.zzp(t11, j11).hashCode();
                        i12 = i11 + iZzab;
                    }
                    break;
                case 61:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzju.zzp(t11, j11).hashCode();
                        i12 = i11 + iZzab;
                    }
                    break;
                case 62:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzh(t11, j11);
                        i12 = i11 + iZzab;
                    }
                    break;
                case 63:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzh(t11, j11);
                        i12 = i11 + iZzab;
                    }
                    break;
                case 64:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzh(t11, j11);
                        i12 = i11 + iZzab;
                    }
                    break;
                case 65:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzgy.zzab(zzi(t11, j11));
                        i12 = i11 + iZzab;
                    }
                    break;
                case 66:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzh(t11, j11);
                        i12 = i11 + iZzab;
                    }
                    break;
                case 67:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzgy.zzab(zzi(t11, j11));
                        i12 = i11 + iZzab;
                    }
                    break;
                case 68:
                    if (zza(t11, i14, i13)) {
                        i11 = i12 * 53;
                        iZzab = zzju.zzp(t11, j11).hashCode();
                        i12 = i11 + iZzab;
                    }
                    break;
            }
        }
        int iHashCode2 = (i12 * 53) + this.zzzx.zzw(t11).hashCode();
        return this.zzzo ? (iHashCode2 * 53) + this.zzzy.zzf(t11).hashCode() : iHashCode2;
    }

    @Override // com.google.android.gms.internal.vision.zziw
    public final T newInstance() {
        return (T) this.zzzv.newInstance(this.zzzn);
    }

    @Override // com.google.android.gms.internal.vision.zziw
    public final void zzd(T t11, T t12) {
        t12.getClass();
        for (int i11 = 0; i11 < this.zzzj.length; i11 += 3) {
            int iZzbq = zzbq(i11);
            long j11 = 1048575 & iZzbq;
            int i12 = this.zzzj[i11];
            switch ((iZzbq & 267386880) >>> 20) {
                case 0:
                    if (zza(t12, i11)) {
                        zzju.zza(t11, j11, zzju.zzo(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 1:
                    if (zza(t12, i11)) {
                        zzju.zza((Object) t11, j11, zzju.zzn(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 2:
                    if (zza(t12, i11)) {
                        zzju.zza((Object) t11, j11, zzju.zzl(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 3:
                    if (zza(t12, i11)) {
                        zzju.zza((Object) t11, j11, zzju.zzl(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 4:
                    if (zza(t12, i11)) {
                        zzju.zzb(t11, j11, zzju.zzk(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 5:
                    if (zza(t12, i11)) {
                        zzju.zza((Object) t11, j11, zzju.zzl(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 6:
                    if (zza(t12, i11)) {
                        zzju.zzb(t11, j11, zzju.zzk(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 7:
                    if (zza(t12, i11)) {
                        zzju.zza(t11, j11, zzju.zzm(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 8:
                    if (zza(t12, i11)) {
                        zzju.zza(t11, j11, zzju.zzp(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 9:
                    zza(t11, t12, i11);
                    break;
                case 10:
                    if (zza(t12, i11)) {
                        zzju.zza(t11, j11, zzju.zzp(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 11:
                    if (zza(t12, i11)) {
                        zzju.zzb(t11, j11, zzju.zzk(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 12:
                    if (zza(t12, i11)) {
                        zzju.zzb(t11, j11, zzju.zzk(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 13:
                    if (zza(t12, i11)) {
                        zzju.zzb(t11, j11, zzju.zzk(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 14:
                    if (zza(t12, i11)) {
                        zzju.zza((Object) t11, j11, zzju.zzl(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 15:
                    if (zza(t12, i11)) {
                        zzju.zzb(t11, j11, zzju.zzk(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 16:
                    if (zza(t12, i11)) {
                        zzju.zza((Object) t11, j11, zzju.zzl(t12, j11));
                        zzb(t11, i11);
                    }
                    break;
                case 17:
                    zza(t11, t12, i11);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzzw.zza(t11, t12, j11);
                    break;
                case 50:
                    zziy.zza(this.zzzz, t11, t12, j11);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zza(t12, i12, i11)) {
                        zzju.zza(t11, j11, zzju.zzp(t12, j11));
                        zzb(t11, i12, i11);
                    }
                    break;
                case 60:
                    zzb(t11, t12, i11);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zza(t12, i12, i11)) {
                        zzju.zza(t11, j11, zzju.zzp(t12, j11));
                        zzb(t11, i12, i11);
                    }
                    break;
                case 68:
                    zzb(t11, t12, i11);
                    break;
            }
        }
        zziy.zza(this.zzzx, t11, t12);
        if (this.zzzo) {
            zziy.zza(this.zzzy, t11, t12);
        }
    }

    @Override // com.google.android.gms.internal.vision.zziw
    public final void zzh(T t11) {
        int i11;
        int i12 = this.zzzt;
        while (true) {
            i11 = this.zzzu;
            if (i12 >= i11) {
                break;
            }
            long jZzbq = zzbq(this.zzzs[i12]) & 1048575;
            Object objZzp = zzju.zzp(t11, jZzbq);
            if (objZzp != null) {
                zzju.zza(t11, jZzbq, this.zzzz.zzo(objZzp));
            }
            i12++;
        }
        int length = this.zzzs.length;
        while (i11 < length) {
            this.zzzw.zzb(t11, this.zzzs[i11]);
            i11++;
        }
        this.zzzx.zzh(t11);
        if (this.zzzo) {
            this.zzzy.zzh(t11);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:421:0x090b A[PHI: r5
  0x090b: PHI (r5v4 int) = 
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v14 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v1 int)
  (r5v15 int)
  (r5v1 int)
 binds: [B:256:0x0545, B:461:0x09b9, B:458:0x09af, B:452:0x0993, B:449:0x0981, B:446:0x0972, B:443:0x0965, B:440:0x0958, B:436:0x094d, B:433:0x0942, B:430:0x0935, B:427:0x0928, B:424:0x0915, B:396:0x081e, B:390:0x0801, B:384:0x07e4, B:378:0x07c7, B:372:0x07a9, B:366:0x078b, B:360:0x076d, B:354:0x074f, B:348:0x0731, B:342:0x0713, B:336:0x06f5, B:330:0x06d7, B:324:0x06b9, B:318:0x069b, B:313:0x0667, B:310:0x065a, B:307:0x064a, B:304:0x063a, B:301:0x062a, B:298:0x061c, B:295:0x060f, B:292:0x0603, B:286:0x05e5, B:283:0x05d1, B:280:0x05bf, B:277:0x05af, B:274:0x059f, B:438:0x0954, B:271:0x0592, B:268:0x0584, B:265:0x0574, B:262:0x0564, B:420:0x090a, B:259:0x054e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.vision.zziw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzs(T r20) {
        /*
            Method dump skipped, instruction units count: 2974
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzil.zzs(java.lang.Object):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dd  */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.vision.zziw] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.vision.zziw] */
    @Override // com.google.android.gms.internal.vision.zziw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzu(T r19) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzil.zzu(java.lang.Object):boolean");
    }

    private final int zzt(int i11, int i12) {
        if (i11 < this.zzzl || i11 > this.zzzm) {
            return -1;
        }
        return zzu(i11, i12);
    }

    private static <T> int zzh(T t11, long j11) {
        return ((Integer) zzju.zzp(t11, j11)).intValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzb(T r18, com.google.android.gms.internal.vision.zzkl r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzil.zzb(java.lang.Object, com.google.android.gms.internal.vision.zzkl):void");
    }

    private final int zzu(int i11, int i12) {
        int length = (this.zzzj.length / 3) - 1;
        while (i12 <= length) {
            int i13 = (length + i12) >>> 1;
            int i14 = i13 * 3;
            int i15 = this.zzzj[i14];
            if (i11 == i15) {
                return i14;
            }
            if (i11 < i15) {
                length = i13 - 1;
            } else {
                i12 = i13 + 1;
            }
        }
        return -1;
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(string).length());
            sb2.append("Field ");
            sb2.append(str);
            sb2.append(" for ");
            sb2.append(name);
            sb2.append(" not found. Known fields are ");
            sb2.append(string);
            throw new RuntimeException(sb2.toString());
        }
    }

    private final void zza(T t11, T t12, int i11) {
        long jZzbq = zzbq(i11) & 1048575;
        if (zza(t12, i11)) {
            Object objZzp = zzju.zzp(t11, jZzbq);
            Object objZzp2 = zzju.zzp(t12, jZzbq);
            if (objZzp != null && objZzp2 != null) {
                zzju.zza(t11, jZzbq, zzgy.zzb(objZzp, objZzp2));
                zzb(t11, i11);
            } else if (objZzp2 != null) {
                zzju.zza(t11, jZzbq, objZzp2);
                zzb(t11, i11);
            }
        }
    }

    private static <UT, UB> int zza(zzjo<UT, UB> zzjoVar, T t11) {
        return zzjoVar.zzs(zzjoVar.zzw(t11));
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    @Override // com.google.android.gms.internal.vision.zziw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r14, com.google.android.gms.internal.vision.zzkl r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2916
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzil.zza(java.lang.Object, com.google.android.gms.internal.vision.zzkl):void");
    }

    private final void zzb(T t11, int i11) {
        int iZzbr = zzbr(i11);
        long j11 = 1048575 & iZzbr;
        if (j11 == 1048575) {
            return;
        }
        zzju.zzb(t11, j11, (1 << (iZzbr >>> 20)) | zzju.zzk(t11, j11));
    }

    private final void zzb(T t11, int i11, int i12) {
        zzju.zzb(t11, zzbr(i12) & 1048575, i11);
    }

    private final <K, V> void zza(zzkl zzklVar, int i11, Object obj, int i12) throws IOException {
        if (obj != null) {
            zzklVar.zza(i11, this.zzzz.zzq(zzbo(i12)), this.zzzz.zzm(obj));
        }
    }

    private static <UT, UB> void zza(zzjo<UT, UB> zzjoVar, T t11, zzkl zzklVar) throws IOException {
        zzjoVar.zza(zzjoVar.zzw(t11), zzklVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05ce A[LOOP:5: B:163:0x05ca->B:165:0x05ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x05db  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.gms.internal.vision.zziw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r13, com.google.android.gms.internal.vision.zzix r14, com.google.android.gms.internal.vision.zzgi r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzil.zza(java.lang.Object, com.google.android.gms.internal.vision.zzix, com.google.android.gms.internal.vision.zzgi):void");
    }

    private static int zza(byte[] bArr, int i11, int i12, zzkf zzkfVar, Class<?> cls, zzfg zzfgVar) throws IOException {
        switch (zzik.zzsg[zzkfVar.ordinal()]) {
            case 1:
                int iZzb = zzfe.zzb(bArr, i11, zzfgVar);
                zzfgVar.zzsf = Boolean.valueOf(zzfgVar.zzse != 0);
                return iZzb;
            case 2:
                return zzfe.zze(bArr, i11, zzfgVar);
            case 3:
                zzfgVar.zzsf = Double.valueOf(zzfe.zzc(bArr, i11));
                return i11 + 8;
            case 4:
            case 5:
                zzfgVar.zzsf = Integer.valueOf(zzfe.zza(bArr, i11));
                return i11 + 4;
            case 6:
            case 7:
                zzfgVar.zzsf = Long.valueOf(zzfe.zzb(bArr, i11));
                return i11 + 8;
            case 8:
                zzfgVar.zzsf = Float.valueOf(zzfe.zzd(bArr, i11));
                return i11 + 4;
            case 9:
            case 10:
            case 11:
                int iZza = zzfe.zza(bArr, i11, zzfgVar);
                zzfgVar.zzsf = Integer.valueOf(zzfgVar.zzsd);
                return iZza;
            case 12:
            case 13:
                int iZzb2 = zzfe.zzb(bArr, i11, zzfgVar);
                zzfgVar.zzsf = Long.valueOf(zzfgVar.zzse);
                return iZzb2;
            case 14:
                return zzfe.zza(zzis.zzhp().zzf(cls), bArr, i11, i12, zzfgVar);
            case 15:
                int iZza2 = zzfe.zza(bArr, i11, zzfgVar);
                zzfgVar.zzsf = Integer.valueOf(zzfy.zzav(zzfgVar.zzsd));
                return iZza2;
            case 16:
                int iZzb3 = zzfe.zzb(bArr, i11, zzfgVar);
                zzfgVar.zzsf = Long.valueOf(zzfy.zzr(zzfgVar.zzse));
                return iZzb3;
            case 17:
                return zzfe.zzd(bArr, i11, zzfgVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int zza(T t11, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, long j11, int i17, long j12, zzfg zzfgVar) throws IOException {
        int iZza;
        int iZza2 = i11;
        Unsafe unsafe = zzzi;
        zzhe zzheVarZzah = (zzhe) unsafe.getObject(t11, j12);
        if (!zzheVarZzah.zzdp()) {
            int size = zzheVarZzah.size();
            zzheVarZzah = zzheVarZzah.zzah(size == 0 ? 10 : size << 1);
            unsafe.putObject(t11, j12, zzheVarZzah);
        }
        switch (i17) {
            case 18:
            case 35:
                if (i15 == 2) {
                    return zzfe.zzf(bArr, iZza2, zzheVarZzah, zzfgVar);
                }
                if (i15 == 1) {
                    zzgg zzggVar = (zzgg) zzheVarZzah;
                    zzggVar.zzc(zzfe.zzc(bArr, i11));
                    while (true) {
                        int i18 = iZza2 + 8;
                        if (i18 >= i12) {
                            return i18;
                        }
                        iZza2 = zzfe.zza(bArr, i18, zzfgVar);
                        if (i13 != zzfgVar.zzsd) {
                            return i18;
                        }
                        zzggVar.zzc(zzfe.zzc(bArr, iZza2));
                    }
                }
                break;
            case 19:
            case 36:
                if (i15 == 2) {
                    return zzfe.zze(bArr, iZza2, zzheVarZzah, zzfgVar);
                }
                if (i15 == 5) {
                    zzgt zzgtVar = (zzgt) zzheVarZzah;
                    zzgtVar.zzu(zzfe.zzd(bArr, i11));
                    while (true) {
                        int i19 = iZza2 + 4;
                        if (i19 >= i12) {
                            return i19;
                        }
                        iZza2 = zzfe.zza(bArr, i19, zzfgVar);
                        if (i13 != zzfgVar.zzsd) {
                            return i19;
                        }
                        zzgtVar.zzu(zzfe.zzd(bArr, iZza2));
                    }
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i15 == 2) {
                    return zzfe.zzb(bArr, iZza2, zzheVarZzah, zzfgVar);
                }
                if (i15 == 0) {
                    zzhv zzhvVar = (zzhv) zzheVarZzah;
                    int iZzb = zzfe.zzb(bArr, iZza2, zzfgVar);
                    zzhvVar.zzac(zzfgVar.zzse);
                    while (iZzb < i12) {
                        int iZza3 = zzfe.zza(bArr, iZzb, zzfgVar);
                        if (i13 != zzfgVar.zzsd) {
                            return iZzb;
                        }
                        iZzb = zzfe.zzb(bArr, iZza3, zzfgVar);
                        zzhvVar.zzac(zzfgVar.zzse);
                    }
                    return iZzb;
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i15 == 2) {
                    return zzfe.zza(bArr, iZza2, (zzhe<?>) zzheVarZzah, zzfgVar);
                }
                if (i15 == 0) {
                    return zzfe.zza(i13, bArr, i11, i12, (zzhe<?>) zzheVarZzah, zzfgVar);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i15 == 2) {
                    return zzfe.zzd(bArr, iZza2, zzheVarZzah, zzfgVar);
                }
                if (i15 == 1) {
                    zzhv zzhvVar2 = (zzhv) zzheVarZzah;
                    zzhvVar2.zzac(zzfe.zzb(bArr, i11));
                    while (true) {
                        int i21 = iZza2 + 8;
                        if (i21 >= i12) {
                            return i21;
                        }
                        iZza2 = zzfe.zza(bArr, i21, zzfgVar);
                        if (i13 != zzfgVar.zzsd) {
                            return i21;
                        }
                        zzhvVar2.zzac(zzfe.zzb(bArr, iZza2));
                    }
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i15 == 2) {
                    return zzfe.zzc(bArr, iZza2, zzheVarZzah, zzfgVar);
                }
                if (i15 == 5) {
                    zzgz zzgzVar = (zzgz) zzheVarZzah;
                    zzgzVar.zzbm(zzfe.zza(bArr, i11));
                    while (true) {
                        int i22 = iZza2 + 4;
                        if (i22 >= i12) {
                            return i22;
                        }
                        iZza2 = zzfe.zza(bArr, i22, zzfgVar);
                        if (i13 != zzfgVar.zzsd) {
                            return i22;
                        }
                        zzgzVar.zzbm(zzfe.zza(bArr, iZza2));
                    }
                }
                break;
            case 25:
            case 42:
                if (i15 == 2) {
                    return zzfe.zzg(bArr, iZza2, zzheVarZzah, zzfgVar);
                }
                if (i15 == 0) {
                    zzfk zzfkVar = (zzfk) zzheVarZzah;
                    int iZzb2 = zzfe.zzb(bArr, iZza2, zzfgVar);
                    zzfkVar.addBoolean(zzfgVar.zzse != 0);
                    while (iZzb2 < i12) {
                        int iZza4 = zzfe.zza(bArr, iZzb2, zzfgVar);
                        if (i13 != zzfgVar.zzsd) {
                            return iZzb2;
                        }
                        iZzb2 = zzfe.zzb(bArr, iZza4, zzfgVar);
                        zzfkVar.addBoolean(zzfgVar.zzse != 0);
                    }
                    return iZzb2;
                }
                break;
            case 26:
                if (i15 == 2) {
                    if ((j11 & 536870912) == 0) {
                        int iZza5 = zzfe.zza(bArr, iZza2, zzfgVar);
                        int i23 = zzfgVar.zzsd;
                        if (i23 < 0) {
                            throw zzhh.zzgo();
                        }
                        if (i23 == 0) {
                            zzheVarZzah.add("");
                        } else {
                            zzheVarZzah.add(new String(bArr, iZza5, i23, zzgy.UTF_8));
                            iZza5 += i23;
                        }
                        while (iZza5 < i12) {
                            int iZza6 = zzfe.zza(bArr, iZza5, zzfgVar);
                            if (i13 != zzfgVar.zzsd) {
                                return iZza5;
                            }
                            iZza5 = zzfe.zza(bArr, iZza6, zzfgVar);
                            int i24 = zzfgVar.zzsd;
                            if (i24 < 0) {
                                throw zzhh.zzgo();
                            }
                            if (i24 == 0) {
                                zzheVarZzah.add("");
                            } else {
                                zzheVarZzah.add(new String(bArr, iZza5, i24, zzgy.UTF_8));
                                iZza5 += i24;
                            }
                        }
                        return iZza5;
                    }
                    int iZza7 = zzfe.zza(bArr, iZza2, zzfgVar);
                    int i25 = zzfgVar.zzsd;
                    if (i25 < 0) {
                        throw zzhh.zzgo();
                    }
                    if (i25 == 0) {
                        zzheVarZzah.add("");
                    } else {
                        int i26 = iZza7 + i25;
                        if (zzjx.zzf(bArr, iZza7, i26)) {
                            zzheVarZzah.add(new String(bArr, iZza7, i25, zzgy.UTF_8));
                            iZza7 = i26;
                        } else {
                            throw zzhh.zzgu();
                        }
                    }
                    while (iZza7 < i12) {
                        int iZza8 = zzfe.zza(bArr, iZza7, zzfgVar);
                        if (i13 != zzfgVar.zzsd) {
                            return iZza7;
                        }
                        iZza7 = zzfe.zza(bArr, iZza8, zzfgVar);
                        int i27 = zzfgVar.zzsd;
                        if (i27 < 0) {
                            throw zzhh.zzgo();
                        }
                        if (i27 == 0) {
                            zzheVarZzah.add("");
                        } else {
                            int i28 = iZza7 + i27;
                            if (zzjx.zzf(bArr, iZza7, i28)) {
                                zzheVarZzah.add(new String(bArr, iZza7, i27, zzgy.UTF_8));
                                iZza7 = i28;
                            } else {
                                throw zzhh.zzgu();
                            }
                        }
                    }
                    return iZza7;
                }
                break;
            case 27:
                if (i15 == 2) {
                    return zzfe.zza(zzbn(i16), i13, bArr, i11, i12, zzheVarZzah, zzfgVar);
                }
                break;
            case 28:
                if (i15 == 2) {
                    int iZza9 = zzfe.zza(bArr, iZza2, zzfgVar);
                    int i29 = zzfgVar.zzsd;
                    if (i29 >= 0) {
                        if (i29 > bArr.length - iZza9) {
                            throw zzhh.zzgn();
                        }
                        if (i29 == 0) {
                            zzheVarZzah.add(zzfm.zzsm);
                        } else {
                            zzheVarZzah.add(zzfm.zza(bArr, iZza9, i29));
                            iZza9 += i29;
                        }
                        while (iZza9 < i12) {
                            int iZza10 = zzfe.zza(bArr, iZza9, zzfgVar);
                            if (i13 != zzfgVar.zzsd) {
                                return iZza9;
                            }
                            iZza9 = zzfe.zza(bArr, iZza10, zzfgVar);
                            int i31 = zzfgVar.zzsd;
                            if (i31 >= 0) {
                                if (i31 > bArr.length - iZza9) {
                                    throw zzhh.zzgn();
                                }
                                if (i31 == 0) {
                                    zzheVarZzah.add(zzfm.zzsm);
                                } else {
                                    zzheVarZzah.add(zzfm.zza(bArr, iZza9, i31));
                                    iZza9 += i31;
                                }
                            } else {
                                throw zzhh.zzgo();
                            }
                        }
                        return iZza9;
                    }
                    throw zzhh.zzgo();
                }
                break;
            case 30:
            case 44:
                if (i15 == 2) {
                    iZza = zzfe.zza(bArr, iZza2, (zzhe<?>) zzheVarZzah, zzfgVar);
                } else if (i15 == 0) {
                    iZza = zzfe.zza(i13, bArr, i11, i12, (zzhe<?>) zzheVarZzah, zzfgVar);
                }
                zzgx zzgxVar = (zzgx) t11;
                zzjr zzjrVar = zzgxVar.zzws;
                if (zzjrVar == zzjr.zzih()) {
                    zzjrVar = null;
                }
                zzjr zzjrVar2 = (zzjr) zziy.zza(i14, (List<Integer>) zzheVarZzah, zzbp(i16), zzjrVar, (zzjo<UT, zzjr>) this.zzzx);
                if (zzjrVar2 != null) {
                    zzgxVar.zzws = zzjrVar2;
                }
                return iZza;
            case 33:
            case 47:
                if (i15 == 2) {
                    return zzfe.zzh(bArr, iZza2, zzheVarZzah, zzfgVar);
                }
                if (i15 == 0) {
                    zzgz zzgzVar2 = (zzgz) zzheVarZzah;
                    int iZza11 = zzfe.zza(bArr, iZza2, zzfgVar);
                    zzgzVar2.zzbm(zzfy.zzav(zzfgVar.zzsd));
                    while (iZza11 < i12) {
                        int iZza12 = zzfe.zza(bArr, iZza11, zzfgVar);
                        if (i13 != zzfgVar.zzsd) {
                            return iZza11;
                        }
                        iZza11 = zzfe.zza(bArr, iZza12, zzfgVar);
                        zzgzVar2.zzbm(zzfy.zzav(zzfgVar.zzsd));
                    }
                    return iZza11;
                }
                break;
            case 34:
            case 48:
                if (i15 == 2) {
                    return zzfe.zzi(bArr, iZza2, zzheVarZzah, zzfgVar);
                }
                if (i15 == 0) {
                    zzhv zzhvVar3 = (zzhv) zzheVarZzah;
                    int iZzb3 = zzfe.zzb(bArr, iZza2, zzfgVar);
                    zzhvVar3.zzac(zzfy.zzr(zzfgVar.zzse));
                    while (iZzb3 < i12) {
                        int iZza13 = zzfe.zza(bArr, iZzb3, zzfgVar);
                        if (i13 != zzfgVar.zzsd) {
                            return iZzb3;
                        }
                        iZzb3 = zzfe.zzb(bArr, iZza13, zzfgVar);
                        zzhvVar3.zzac(zzfy.zzr(zzfgVar.zzse));
                    }
                    return iZzb3;
                }
                break;
            case 49:
                if (i15 == 3) {
                    zziw zziwVarZzbn = zzbn(i16);
                    int i32 = (i13 & (-8)) | 4;
                    iZza2 = zzfe.zza(zziwVarZzbn, bArr, i11, i12, i32, zzfgVar);
                    zzheVarZzah.add(zzfgVar.zzsf);
                    while (iZza2 < i12) {
                        int iZza14 = zzfe.zza(bArr, iZza2, zzfgVar);
                        if (i13 == zzfgVar.zzsd) {
                            iZza2 = zzfe.zza(zziwVarZzbn, bArr, iZza14, i12, i32, zzfgVar);
                            zzheVarZzah.add(zzfgVar.zzsf);
                        }
                    }
                }
                break;
        }
        return iZza2;
    }

    private final <K, V> int zza(T t11, byte[] bArr, int i11, int i12, int i13, long j11, zzfg zzfgVar) throws IOException {
        Unsafe unsafe = zzzi;
        Object objZzbo = zzbo(i13);
        Object object = unsafe.getObject(t11, j11);
        if (this.zzzz.zzn(object)) {
            Object objZzp = this.zzzz.zzp(objZzbo);
            this.zzzz.zzc(objZzp, object);
            unsafe.putObject(t11, j11, objZzp);
            object = objZzp;
        }
        zzhy<?, ?> zzhyVarZzq = this.zzzz.zzq(objZzbo);
        Map<?, ?> mapZzl = this.zzzz.zzl(object);
        int iZza = zzfe.zza(bArr, i11, zzfgVar);
        int i14 = zzfgVar.zzsd;
        if (i14 >= 0 && i14 <= i12 - iZza) {
            int i15 = i14 + iZza;
            K k11 = zzhyVarZzq.zzzc;
            V v11 = zzhyVarZzq.zzgl;
            while (iZza < i15) {
                int iZza2 = iZza + 1;
                int i16 = bArr[iZza];
                if (i16 < 0) {
                    iZza2 = zzfe.zza(i16, bArr, iZza2, zzfgVar);
                    i16 = zzfgVar.zzsd;
                }
                int i17 = iZza2;
                int i18 = i16 >>> 3;
                int i19 = i16 & 7;
                if (i18 != 1) {
                    if (i18 == 2 && i19 == zzhyVarZzq.zzzd.zzir()) {
                        iZza = zza(bArr, i17, i12, zzhyVarZzq.zzzd, zzhyVarZzq.zzgl.getClass(), zzfgVar);
                        v11 = zzfgVar.zzsf;
                    } else {
                        iZza = zzfe.zza(i16, bArr, i17, i12, zzfgVar);
                    }
                } else if (i19 == zzhyVarZzq.zzzb.zzir()) {
                    iZza = zza(bArr, i17, i12, zzhyVarZzq.zzzb, (Class<?>) null, zzfgVar);
                    k11 = (K) zzfgVar.zzsf;
                } else {
                    iZza = zzfe.zza(i16, bArr, i17, i12, zzfgVar);
                }
            }
            if (iZza == i15) {
                mapZzl.put(k11, v11);
                return i15;
            }
            throw zzhh.zzgt();
        }
        throw zzhh.zzgn();
    }

    private final int zza(T t11, byte[] bArr, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j11, int i18, zzfg zzfgVar) throws IOException {
        int iZzb;
        Unsafe unsafe = zzzi;
        long j12 = this.zzzj[i18 + 2] & 1048575;
        switch (i17) {
            case 51:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(t11, j11, Double.valueOf(zzfe.zzc(bArr, i11)));
                iZzb = i11 + 8;
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 52:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(t11, j11, Float.valueOf(zzfe.zzd(bArr, i11)));
                iZzb = i11 + 4;
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 53:
            case 54:
                if (i15 != 0) {
                    return i11;
                }
                iZzb = zzfe.zzb(bArr, i11, zzfgVar);
                unsafe.putObject(t11, j11, Long.valueOf(zzfgVar.zzse));
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 55:
            case 62:
                if (i15 != 0) {
                    return i11;
                }
                iZzb = zzfe.zza(bArr, i11, zzfgVar);
                unsafe.putObject(t11, j11, Integer.valueOf(zzfgVar.zzsd));
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 56:
            case 65:
                if (i15 != 1) {
                    return i11;
                }
                unsafe.putObject(t11, j11, Long.valueOf(zzfe.zzb(bArr, i11)));
                iZzb = i11 + 8;
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 57:
            case 64:
                if (i15 != 5) {
                    return i11;
                }
                unsafe.putObject(t11, j11, Integer.valueOf(zzfe.zza(bArr, i11)));
                iZzb = i11 + 4;
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 58:
                if (i15 != 0) {
                    return i11;
                }
                iZzb = zzfe.zzb(bArr, i11, zzfgVar);
                unsafe.putObject(t11, j11, Boolean.valueOf(zzfgVar.zzse != 0));
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 59:
                if (i15 != 2) {
                    return i11;
                }
                int iZza = zzfe.zza(bArr, i11, zzfgVar);
                int i19 = zzfgVar.zzsd;
                if (i19 == 0) {
                    unsafe.putObject(t11, j11, "");
                } else {
                    if ((i16 & 536870912) != 0 && !zzjx.zzf(bArr, iZza, iZza + i19)) {
                        throw zzhh.zzgu();
                    }
                    unsafe.putObject(t11, j11, new String(bArr, iZza, i19, zzgy.UTF_8));
                    iZza += i19;
                }
                unsafe.putInt(t11, j12, i14);
                return iZza;
            case 60:
                if (i15 != 2) {
                    return i11;
                }
                int iZza2 = zzfe.zza(zzbn(i18), bArr, i11, i12, zzfgVar);
                Object object = unsafe.getInt(t11, j12) == i14 ? unsafe.getObject(t11, j11) : null;
                if (object == null) {
                    unsafe.putObject(t11, j11, zzfgVar.zzsf);
                } else {
                    unsafe.putObject(t11, j11, zzgy.zzb(object, zzfgVar.zzsf));
                }
                unsafe.putInt(t11, j12, i14);
                return iZza2;
            case 61:
                if (i15 != 2) {
                    return i11;
                }
                iZzb = zzfe.zze(bArr, i11, zzfgVar);
                unsafe.putObject(t11, j11, zzfgVar.zzsf);
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 63:
                if (i15 != 0) {
                    return i11;
                }
                int iZza3 = zzfe.zza(bArr, i11, zzfgVar);
                int i21 = zzfgVar.zzsd;
                zzhd zzhdVarZzbp = zzbp(i18);
                if (zzhdVarZzbp != null && !zzhdVarZzbp.zzg(i21)) {
                    zzt(t11).zzb(i13, Long.valueOf(i21));
                    return iZza3;
                }
                unsafe.putObject(t11, j11, Integer.valueOf(i21));
                iZzb = iZza3;
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 66:
                if (i15 != 0) {
                    return i11;
                }
                iZzb = zzfe.zza(bArr, i11, zzfgVar);
                unsafe.putObject(t11, j11, Integer.valueOf(zzfy.zzav(zzfgVar.zzsd)));
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 67:
                if (i15 != 0) {
                    return i11;
                }
                iZzb = zzfe.zzb(bArr, i11, zzfgVar);
                unsafe.putObject(t11, j11, Long.valueOf(zzfy.zzr(zzfgVar.zzse)));
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            case 68:
                if (i15 != 3) {
                    return i11;
                }
                iZzb = zzfe.zza(zzbn(i18), bArr, i11, i12, (i13 & (-8)) | 4, zzfgVar);
                Object object2 = unsafe.getInt(t11, j12) == i14 ? unsafe.getObject(t11, j11) : null;
                if (object2 == null) {
                    unsafe.putObject(t11, j11, zzfgVar.zzsf);
                } else {
                    unsafe.putObject(t11, j11, zzgy.zzb(object2, zzfgVar.zzsf));
                }
                unsafe.putInt(t11, j12, i14);
                return iZzb;
            default:
                return i11;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:228:0x06e9, code lost:
    
        if (r1 == r2) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x06eb, code lost:
    
        r31.putInt(r13, r1, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x06f1, code lost:
    
        r1 = r8.zzzt;
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x06f7, code lost:
    
        if (r1 >= r8.zzzu) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x06f9, code lost:
    
        r2 = (com.google.android.gms.internal.vision.zzjr) r8.zza(r13, r8.zzzs[r1], r2, (com.google.android.gms.internal.vision.zzjo<UT, com.google.android.gms.internal.vision.zzjr>) r8.zzzx);
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0708, code lost:
    
        if (r2 == null) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x070a, code lost:
    
        r8.zzzx.zzg(r13, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x070f, code lost:
    
        if (r9 != 0) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x0711, code lost:
    
        if (r0 != r6) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0718, code lost:
    
        throw com.google.android.gms.internal.vision.zzhh.zzgt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0719, code lost:
    
        if (r0 > r6) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x071b, code lost:
    
        if (r3 != r9) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x071d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0722, code lost:
    
        throw com.google.android.gms.internal.vision.zzhh.zzgt();
     */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0679  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final int zza(T r33, byte[] r34, int r35, int r36, int r37, com.google.android.gms.internal.vision.zzfg r38) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1940
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzil.zza(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.vision.zzfg):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x02d1, code lost:
    
        if (r0 == r5) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02d5, code lost:
    
        r15 = r30;
        r14 = r31;
        r12 = r32;
        r13 = r34;
        r11 = r35;
        r2 = r18;
        r10 = r20;
        r1 = r25;
        r6 = r27;
        r7 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x031a, code lost:
    
        if (r0 == r15) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x033d, code lost:
    
        if (r0 == r15) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x033f, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x0094. Please report as an issue. */
    @Override // com.google.android.gms.internal.vision.zziw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(T r31, byte[] r32, int r33, int r34, com.google.android.gms.internal.vision.zzfg r35) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 956
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.vision.zzil.zza(java.lang.Object, byte[], int, int, com.google.android.gms.internal.vision.zzfg):void");
    }

    private final <UT, UB> UB zza(Object obj, int i11, UB ub2, zzjo<UT, UB> zzjoVar) {
        zzhd zzhdVarZzbp;
        int i12 = this.zzzj[i11];
        Object objZzp = zzju.zzp(obj, zzbq(i11) & 1048575);
        return (objZzp == null || (zzhdVarZzbp = zzbp(i11)) == null) ? ub2 : (UB) zza(i11, i12, this.zzzz.zzl(objZzp), zzhdVarZzbp, ub2, zzjoVar);
    }

    private final <K, V, UT, UB> UB zza(int i11, int i12, Map<K, V> map, zzhd zzhdVar, UB ub2, zzjo<UT, UB> zzjoVar) {
        zzhy<?, ?> zzhyVarZzq = this.zzzz.zzq(zzbo(i11));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzhdVar.zzg(((Integer) next.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = zzjoVar.zzig();
                }
                zzfu zzfuVarZzaq = zzfm.zzaq(zzhz.zza(zzhyVarZzq, next.getKey(), next.getValue()));
                try {
                    zzhz.zza(zzfuVarZzaq.zzex(), zzhyVarZzq, next.getKey(), next.getValue());
                    zzjoVar.zza(ub2, i12, zzfuVarZzaq.zzew());
                    it.remove();
                } catch (IOException e11) {
                    throw new RuntimeException(e11);
                }
            }
        }
        return ub2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i11, zziw zziwVar) {
        return zziwVar.zzu(zzju.zzp(obj, i11 & 1048575));
    }

    private static void zza(int i11, Object obj, zzkl zzklVar) throws IOException {
        if (obj instanceof String) {
            zzklVar.zza(i11, (String) obj);
        } else {
            zzklVar.zza(i11, (zzfm) obj);
        }
    }

    private final void zza(Object obj, int i11, zzix zzixVar) throws IOException {
        if (zzbs(i11)) {
            zzju.zza(obj, i11 & 1048575, zzixVar.zzed());
        } else if (this.zzzp) {
            zzju.zza(obj, i11 & 1048575, zzixVar.readString());
        } else {
            zzju.zza(obj, i11 & 1048575, zzixVar.zzee());
        }
    }

    private final boolean zza(T t11, int i11, int i12, int i13, int i14) {
        if (i12 == 1048575) {
            return zza(t11, i11);
        }
        return (i13 & i14) != 0;
    }

    private final boolean zza(T t11, int i11) {
        int iZzbr = zzbr(i11);
        long j11 = iZzbr & 1048575;
        if (j11 != 1048575) {
            return (zzju.zzk(t11, j11) & (1 << (iZzbr >>> 20))) != 0;
        }
        int iZzbq = zzbq(i11);
        long j12 = iZzbq & 1048575;
        switch ((iZzbq & 267386880) >>> 20) {
            case 0:
                return zzju.zzo(t11, j12) != 0.0d;
            case 1:
                return zzju.zzn(t11, j12) != 0.0f;
            case 2:
                return zzju.zzl(t11, j12) != 0;
            case 3:
                return zzju.zzl(t11, j12) != 0;
            case 4:
                return zzju.zzk(t11, j12) != 0;
            case 5:
                return zzju.zzl(t11, j12) != 0;
            case 6:
                return zzju.zzk(t11, j12) != 0;
            case 7:
                return zzju.zzm(t11, j12);
            case 8:
                Object objZzp = zzju.zzp(t11, j12);
                if (objZzp instanceof String) {
                    return !((String) objZzp).isEmpty();
                }
                if (objZzp instanceof zzfm) {
                    return !zzfm.zzsm.equals(objZzp);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzju.zzp(t11, j12) != null;
            case 10:
                return !zzfm.zzsm.equals(zzju.zzp(t11, j12));
            case 11:
                return zzju.zzk(t11, j12) != 0;
            case 12:
                return zzju.zzk(t11, j12) != 0;
            case 13:
                return zzju.zzk(t11, j12) != 0;
            case 14:
                return zzju.zzl(t11, j12) != 0;
            case 15:
                return zzju.zzk(t11, j12) != 0;
            case 16:
                return zzju.zzl(t11, j12) != 0;
            case 17:
                return zzju.zzp(t11, j12) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zza(T t11, int i11, int i12) {
        return zzju.zzk(t11, (long) (zzbr(i12) & 1048575)) == i11;
    }
}
