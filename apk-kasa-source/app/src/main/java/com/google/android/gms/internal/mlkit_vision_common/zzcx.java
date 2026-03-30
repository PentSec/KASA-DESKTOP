package com.google.android.gms.internal.mlkit_vision_common;

import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.mlkit_vision_common.zzcq;
import com.google.android.gms.internal.mlkit_vision_common.zzr;
import com.google.mlkit.common.sdkinternal.i;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzcx {
    @WorkerThread
    public static void zza(final int i11, final int i12, long j11, final int i13, final int i14, final int i15) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j11;
        ((zzcq) i.c().a(zzcq.class)).zza(new zzcq.zzb(i11, i12, i15, i13, i14, jElapsedRealtime) { // from class: com.google.android.gms.internal.mlkit_vision_common.zzcw
            private final int zza;
            private final int zzb;
            private final int zzc;
            private final int zzd;
            private final int zze;
            private final long zzf;

            {
                this.zza = i11;
                this.zzb = i12;
                this.zzc = i15;
                this.zzd = i13;
                this.zze = i14;
                this.zzf = jElapsedRealtime;
            }

            @Override // com.google.android.gms.internal.mlkit_vision_common.zzcq.zzb
            public final zzr.zzad.zza zza() {
                int i16 = this.zza;
                int i17 = this.zzb;
                int i18 = this.zzc;
                int i19 = this.zzd;
                return zzr.zzad.zzb().zza(zzr.zzag.zza().zza(i16 != -1 ? i16 != 35 ? i16 != 842094169 ? i16 != 16 ? i16 != 17 ? zzr.zzae.zza.UNKNOWN_FORMAT : zzr.zzae.zza.NV21 : zzr.zzae.zza.NV16 : zzr.zzae.zza.YV12 : zzr.zzae.zza.YUV_420_888 : zzr.zzae.zza.BITMAP).zza(i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? i17 != 5 ? zzr.zzag.zzb.SOURCE_UNKNOWN : zzr.zzag.zzb.ANDROID_MEDIA_IMAGE : zzr.zzag.zzb.FILEPATH : zzr.zzag.zzb.BYTEBUFFER : zzr.zzag.zzb.BYTEARRAY : zzr.zzag.zzb.BITMAP).zza(i18).zzc(i19).zzb(this.zze).zza(this.zzf));
            }
        }, zzag.INPUT_IMAGE_CONSTRUCTION);
    }
}
