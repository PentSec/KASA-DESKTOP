package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzgx;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhu implements zziz {
    private static final zzie zzyx = new zzhx();
    private final zzie zzyw;

    public zzhu() {
        this(new zzhw(zzgv.zzfx(), zzhc()));
    }

    private static boolean zza(zzif zzifVar) {
        return zzifVar.zzhj() == zzgx.zzf.zzxi;
    }

    private static zzie zzhc() {
        try {
            return (zzie) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return zzyx;
        }
    }

    @Override // com.google.android.gms.internal.vision.zziz
    public final <T> zziw<T> zze(Class<T> cls) {
        zziy.zzg(cls);
        zzif zzifVarZzb = this.zzyw.zzb(cls);
        return zzifVarZzb.zzhk() ? zzgx.class.isAssignableFrom(cls) ? zzin.zza(zziy.zzhv(), zzgo.zzfr(), zzifVarZzb.zzhl()) : zzin.zza(zziy.zzht(), zzgo.zzfs(), zzifVarZzb.zzhl()) : zzgx.class.isAssignableFrom(cls) ? zza(zzifVarZzb) ? zzil.zza(cls, zzifVarZzb, zzir.zzhn(), zzhr.zzhb(), zziy.zzhv(), zzgo.zzfr(), zzic.zzhh()) : zzil.zza(cls, zzifVarZzb, zzir.zzhn(), zzhr.zzhb(), zziy.zzhv(), (zzgk<?>) null, zzic.zzhh()) : zza(zzifVarZzb) ? zzil.zza(cls, zzifVarZzb, zzir.zzhm(), zzhr.zzha(), zziy.zzht(), zzgo.zzfs(), zzic.zzhg()) : zzil.zza(cls, zzifVarZzb, zzir.zzhm(), zzhr.zzha(), zziy.zzhu(), (zzgk<?>) null, zzic.zzhg());
    }

    private zzhu(zzie zzieVar) {
        this.zzyw = (zzie) zzgy.zza(zzieVar, "messageInfoFactory");
    }
}
