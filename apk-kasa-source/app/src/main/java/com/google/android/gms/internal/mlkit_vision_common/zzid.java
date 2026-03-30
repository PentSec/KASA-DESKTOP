package com.google.android.gms.internal.mlkit_vision_common;

import com.j256.ormlite.stmt.query.SimpleComparison;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public enum zzid implements zzep {
    UNKNOWN_EVENT_TYPE(0),
    VALIDATION_TEST(1),
    CONTINUOUS_FEEDBACK(2);

    private static final zzeo<zzid> zzd = new zzeo<zzid>() { // from class: com.google.android.gms.internal.mlkit_vision_common.zzig
    };
    private final int zze;

    zzid(int i11) {
        this.zze = i11;
    }

    public static zzer zzb() {
        return zzif.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return SimpleComparison.LESS_THAN_OPERATION + zzid.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzep
    public final int zza() {
        return this.zze;
    }
}
