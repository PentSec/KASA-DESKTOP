package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhv {
    private static final zzht zza = zzc();
    private static final zzht zzb = new zzhs();

    static zzht zza() {
        return zza;
    }

    static zzht zzb() {
        return zzb;
    }

    private static zzht zzc() {
        try {
            return (zzht) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
