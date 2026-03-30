package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhj {
    private static final zzhh zza = zzc();
    private static final zzhh zzb = new zzhg();

    static zzhh zza() {
        return zza;
    }

    static zzhh zzb() {
        return zzb;
    }

    private static zzhh zzc() {
        try {
            return (zzhh) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
