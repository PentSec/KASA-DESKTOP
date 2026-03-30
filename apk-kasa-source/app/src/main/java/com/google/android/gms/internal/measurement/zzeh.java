package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@20.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzeh extends zzjx<zzeh, zzeg> implements zzld {
    private static final zzeh zza;
    private int zze;
    private int zzf;
    private zzke<zzes> zzg = zzjx.zzbA();
    private zzke<zzej> zzh = zzjx.zzbA();
    private boolean zzi;
    private boolean zzj;

    static {
        zzeh zzehVar = new zzeh();
        zza = zzehVar;
        zzjx.zzbG(zzeh.class, zzehVar);
    }

    private zzeh() {
    }

    static /* synthetic */ void zzi(zzeh zzehVar, int i11, zzes zzesVar) {
        zzesVar.getClass();
        zzke<zzes> zzkeVar = zzehVar.zzg;
        if (!zzkeVar.zzc()) {
            zzehVar.zzg = zzjx.zzbB(zzkeVar);
        }
        zzehVar.zzg.set(i11, zzesVar);
    }

    static /* synthetic */ void zzj(zzeh zzehVar, int i11, zzej zzejVar) {
        zzejVar.getClass();
        zzke<zzej> zzkeVar = zzehVar.zzh;
        if (!zzkeVar.zzc()) {
            zzehVar.zzh = zzjx.zzbB(zzkeVar);
        }
        zzehVar.zzh.set(i11, zzejVar);
    }

    public final int zza() {
        return this.zzf;
    }

    public final int zzb() {
        return this.zzh.size();
    }

    public final int zzc() {
        return this.zzg.size();
    }

    public final zzej zze(int i11) {
        return this.zzh.get(i11);
    }

    public final zzes zzf(int i11) {
        return this.zzg.get(i11);
    }

    public final List<zzej> zzg() {
        return this.zzh;
    }

    public final List<zzes> zzh() {
        return this.zzg;
    }

    public final boolean zzk() {
        return (this.zze & 1) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzjx
    protected final Object zzl(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return zzjx.zzbF(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", zzes.class, "zzh", zzej.class, "zzi", "zzj"});
        }
        if (i12 == 3) {
            return new zzeh();
        }
        zzef zzefVar = null;
        if (i12 == 4) {
            return new zzeg(zzefVar);
        }
        if (i12 != 5) {
            return null;
        }
        return zza;
    }
}
