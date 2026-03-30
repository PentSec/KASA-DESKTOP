package com.google.android.gms.internal.vision;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class zzjo<T, B> {
    zzjo() {
    }

    abstract void zza(B b11, int i11, long j11);

    abstract void zza(B b11, int i11, zzfm zzfmVar);

    abstract void zza(B b11, int i11, T t11);

    abstract void zza(T t11, zzkl zzklVar) throws IOException;

    abstract boolean zza(zzix zzixVar);

    final boolean zza(B b11, zzix zzixVar) throws IOException {
        int tag = zzixVar.getTag();
        int i11 = tag >>> 3;
        int i12 = tag & 7;
        if (i12 == 0) {
            zza(b11, i11, zzixVar.zzdy());
            return true;
        }
        if (i12 == 1) {
            zzb(b11, i11, zzixVar.zzea());
            return true;
        }
        if (i12 == 2) {
            zza((Object) b11, i11, zzixVar.zzee());
            return true;
        }
        if (i12 != 3) {
            if (i12 == 4) {
                return false;
            }
            if (i12 != 5) {
                throw zzhh.zzgs();
            }
            zzc(b11, i11, zzixVar.zzeb());
            return true;
        }
        B bZzig = zzig();
        int i13 = 4 | (i11 << 3);
        while (zzixVar.zzdv() != Integer.MAX_VALUE && zza(bZzig, zzixVar)) {
        }
        if (i13 != zzixVar.getTag()) {
            throw zzhh.zzgr();
        }
        zza(b11, i11, zzo(bZzig));
        return true;
    }

    abstract void zzb(B b11, int i11, long j11);

    abstract void zzc(B b11, int i11, int i12);

    abstract void zzc(T t11, zzkl zzklVar) throws IOException;

    abstract void zzf(Object obj, T t11);

    abstract void zzg(Object obj, B b11);

    abstract T zzh(T t11, T t12);

    abstract void zzh(Object obj);

    abstract B zzig();

    abstract T zzo(B b11);

    abstract int zzs(T t11);

    abstract T zzw(Object obj);

    abstract B zzx(Object obj);

    abstract int zzy(T t11);
}
