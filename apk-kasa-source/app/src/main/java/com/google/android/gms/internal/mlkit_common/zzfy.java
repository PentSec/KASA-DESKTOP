package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.internal.mlkit_common.zzez;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfy implements zzgx {
    private static final zzgi zzb = new zzfx();
    private final zzgi zza;

    public zzfy() {
        this(new zzga(zzex.zza(), zza()));
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzgx
    public final <T> zzgy<T> zza(Class<T> cls) {
        zzha.zza((Class<?>) cls);
        zzgf zzgfVarZzb = this.zza.zzb(cls);
        return zzgfVarZzb.zzb() ? zzez.class.isAssignableFrom(cls) ? zzgo.zza(zzha.zzc(), zzes.zza(), zzgfVarZzb.zzc()) : zzgo.zza(zzha.zza(), zzes.zzb(), zzgfVarZzb.zzc()) : zzez.class.isAssignableFrom(cls) ? zza(zzgfVarZzb) ? zzgl.zza(cls, zzgfVarZzb, zzgs.zzb(), zzfr.zzb(), zzha.zzc(), zzes.zza(), zzgg.zzb()) : zzgl.zza(cls, zzgfVarZzb, zzgs.zzb(), zzfr.zzb(), zzha.zzc(), null, zzgg.zzb()) : zza(zzgfVarZzb) ? zzgl.zza(cls, zzgfVarZzb, zzgs.zza(), zzfr.zza(), zzha.zza(), zzes.zzb(), zzgg.zza()) : zzgl.zza(cls, zzgfVarZzb, zzgs.zza(), zzfr.zza(), zzha.zzb(), null, zzgg.zza());
    }

    private zzfy(zzgi zzgiVar) {
        this.zza = (zzgi) zzfc.zza(zzgiVar, "messageInfoFactory");
    }

    private static boolean zza(zzgf zzgfVar) {
        return zzgfVar.zza() == zzez.zzf.zzh;
    }

    private static zzgi zza() {
        try {
            return (zzgi) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return zzb;
        }
    }
}
