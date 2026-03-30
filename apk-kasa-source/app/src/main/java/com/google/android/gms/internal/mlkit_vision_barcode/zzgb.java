package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.mlkit_vision_barcode.zzga;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzgb implements zzhl {
    private static final zzgb zza = new zzgb();

    private zzgb() {
    }

    public static zzgb zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhl
    public final zzhi zzb(Class<?> cls) {
        if (!zzga.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (zzhi) zzga.zza(cls.asSubclass(zzga.class)).zza(zzga.zze.zzc, (Object) null, (Object) null);
        } catch (Exception e11) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e11);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhl
    public final boolean zza(Class<?> cls) {
        return zzga.class.isAssignableFrom(cls);
    }
}
