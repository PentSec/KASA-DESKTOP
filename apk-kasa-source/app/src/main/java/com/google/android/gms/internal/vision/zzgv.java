package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzgx;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzgv implements zzie {
    private static final zzgv zzwn = new zzgv();

    private zzgv() {
    }

    public static zzgv zzfx() {
        return zzwn;
    }

    @Override // com.google.android.gms.internal.vision.zzie
    public final boolean zza(Class<?> cls) {
        return zzgx.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.vision.zzie
    public final zzif zzb(Class<?> cls) {
        if (!zzgx.class.isAssignableFrom(cls)) {
            String name = cls.getName();
            throw new IllegalArgumentException(name.length() != 0 ? "Unsupported message type: ".concat(name) : new String("Unsupported message type: "));
        }
        try {
            return (zzif) zzgx.zzd(cls.asSubclass(zzgx.class)).zza(zzgx.zzf.zzxc, (Object) null, (Object) null);
        } catch (Exception e11) {
            String name2 = cls.getName();
            throw new RuntimeException(name2.length() != 0 ? "Unable to get message info for ".concat(name2) : new String("Unable to get message info for "), e11);
        }
    }
}
