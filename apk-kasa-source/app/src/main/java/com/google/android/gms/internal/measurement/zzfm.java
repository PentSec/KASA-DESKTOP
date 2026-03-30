package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzfm extends zzjx<zzfm, zzfl> implements zzld {
    private static final zzfm zza;
    private int zze;
    private int zzf;
    private long zzg;

    static {
        zzfm zzfmVar = new zzfm();
        zza = zzfmVar;
        zzjx.zzbG(zzfm.class, zzfmVar);
    }

    private zzfm() {
    }

    public static zzfl zzc() {
        return zza.zzbu();
    }

    static /* synthetic */ void zze(zzfm zzfmVar, int i11) {
        zzfmVar.zze |= 1;
        zzfmVar.zzf = i11;
    }

    static /* synthetic */ void zzf(zzfm zzfmVar, long j11) {
        zzfmVar.zze |= 2;
        zzfmVar.zzg = j11;
    }

    public final int zza() {
        return this.zzf;
    }

    public final long zzb() {
        return this.zzg;
    }

    public final boolean zzg() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzh() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzjx
    protected final Object zzl(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return zzjx.zzbF(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i12 == 3) {
            return new zzfm();
        }
        zzff zzffVar = null;
        if (i12 == 4) {
            return new zzfl(zzffVar);
        }
        if (i12 != 5) {
            return null;
        }
        return zza;
    }
}
