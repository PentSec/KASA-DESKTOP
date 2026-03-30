package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.mlkit_vision_barcode.zzga;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhb implements zzia {
    private static final zzhl zzb = new zzha();
    private final zzhl zza;

    public zzhb() {
        this(new zzhd(zzgb.zza(), zza()));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzia
    public final <T> zzib<T> zza(Class<T> cls) {
        zzid.zza((Class<?>) cls);
        zzhi zzhiVarZzb = this.zza.zzb(cls);
        return zzhiVarZzb.zzb() ? zzga.class.isAssignableFrom(cls) ? zzhr.zza(zzid.zzc(), zzft.zza(), zzhiVarZzb.zzc()) : zzhr.zza(zzid.zza(), zzft.zzb(), zzhiVarZzb.zzc()) : zzga.class.isAssignableFrom(cls) ? zza(zzhiVarZzb) ? zzho.zza(cls, zzhiVarZzb, zzhv.zzb(), zzgu.zzb(), zzid.zzc(), zzft.zza(), zzhj.zzb()) : zzho.zza(cls, zzhiVarZzb, zzhv.zzb(), zzgu.zzb(), zzid.zzc(), null, zzhj.zzb()) : zza(zzhiVarZzb) ? zzho.zza(cls, zzhiVarZzb, zzhv.zza(), zzgu.zza(), zzid.zza(), zzft.zzb(), zzhj.zza()) : zzho.zza(cls, zzhiVarZzb, zzhv.zza(), zzgu.zza(), zzid.zzb(), null, zzhj.zza());
    }

    private zzhb(zzhl zzhlVar) {
        this.zza = (zzhl) zzgc.zza(zzhlVar, "messageInfoFactory");
    }

    private static boolean zza(zzhi zzhiVar) {
        return zzhiVar.zza() == zzga.zze.zzh;
    }

    private static zzhl zza() {
        try {
            return (zzhl) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return zzb;
        }
    }
}
