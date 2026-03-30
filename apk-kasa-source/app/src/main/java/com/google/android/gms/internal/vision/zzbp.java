package com.google.android.gms.internal.vision;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzbp {
    final String zzgu;
    final Uri zzgv;
    final String zzgw;
    final String zzgx;
    final boolean zzgy;
    final boolean zzgz;
    final boolean zzha;
    final boolean zzhb;
    final zzcq<Context, Boolean> zzhc;

    public zzbp(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }

    public final zzbj<Long> zza(String str, long j11) {
        return zzbj.zza(this, str, j11, true);
    }

    public final zzbp zzf(String str) {
        boolean z11 = this.zzgy;
        if (z11) {
            throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
        }
        return new zzbp(this.zzgu, this.zzgv, str, this.zzgx, z11, this.zzgz, this.zzha, this.zzhb, this.zzhc);
    }

    private zzbp(String str, Uri uri, String str2, String str3, boolean z11, boolean z12, boolean z13, boolean z14, zzcq<Context, Boolean> zzcqVar) {
        this.zzgu = str;
        this.zzgv = uri;
        this.zzgw = str2;
        this.zzgx = str3;
        this.zzgy = z11;
        this.zzgz = z12;
        this.zzha = z13;
        this.zzhb = z14;
        this.zzhc = zzcqVar;
    }

    public final zzbj<Boolean> zza(String str, boolean z11) {
        return zzbj.zza(this, str, z11, true);
    }

    public final <T> zzbj<T> zza(String str, T t11, zzbm<T> zzbmVar) {
        return zzbj.zza(this, str, t11, zzbmVar, true);
    }
}
