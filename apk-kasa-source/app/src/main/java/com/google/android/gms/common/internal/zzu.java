package com.google.android.gms.common.internal;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzu {

    @Nullable
    private final String zza;
    private final String zzb;
    private final int zzc;
    private final boolean zzd;

    public zzu(String str, @Nullable String str2, boolean z11, int i11, boolean z12) {
        this.zzb = str;
        this.zza = str2;
        this.zzc = i11;
        this.zzd = z12;
    }

    final int zza() {
        return this.zzc;
    }

    final String zzb() {
        return this.zzb;
    }

    @Nullable
    final String zzc() {
        return this.zza;
    }

    final boolean zzd() {
        return this.zzd;
    }
}
