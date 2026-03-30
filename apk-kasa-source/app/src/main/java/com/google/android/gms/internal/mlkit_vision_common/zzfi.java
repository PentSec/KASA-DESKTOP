package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.gms.internal.mlkit_vision_common.zzek;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfi implements zzgl {
    private static final zzfs zzb = new zzfl();
    private final zzfs zza;

    public zzfi() {
        this(new zzfk(zzel.zza(), zza()));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzgl
    public final <T> zzgi<T> zza(Class<T> cls) {
        zzgk.zza((Class<?>) cls);
        zzft zzftVarZzb = this.zza.zzb(cls);
        return zzftVarZzb.zzb() ? zzek.class.isAssignableFrom(cls) ? zzfy.zza(zzgk.zzc(), zzec.zza(), zzftVarZzb.zzc()) : zzfy.zza(zzgk.zza(), zzec.zzb(), zzftVarZzb.zzc()) : zzek.class.isAssignableFrom(cls) ? zza(zzftVarZzb) ? zzfz.zza(cls, zzftVarZzb, zzgc.zzb(), zzff.zzb(), zzgk.zzc(), zzec.zza(), zzfq.zzb()) : zzfz.zza(cls, zzftVarZzb, zzgc.zzb(), zzff.zzb(), zzgk.zzc(), null, zzfq.zzb()) : zza(zzftVarZzb) ? zzfz.zza(cls, zzftVarZzb, zzgc.zza(), zzff.zza(), zzgk.zza(), zzec.zzb(), zzfq.zza()) : zzfz.zza(cls, zzftVarZzb, zzgc.zza(), zzff.zza(), zzgk.zzb(), null, zzfq.zza());
    }

    private zzfi(zzfs zzfsVar) {
        this.zza = (zzfs) zzem.zza(zzfsVar, "messageInfoFactory");
    }

    private static boolean zza(zzft zzftVar) {
        return zzftVar.zza() == zzek.zze.zzh;
    }

    private static zzfs zza() {
        try {
            return (zzfs) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return zzb;
        }
    }
}
