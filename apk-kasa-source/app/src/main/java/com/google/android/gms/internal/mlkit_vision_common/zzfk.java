package com.google.android.gms.internal.mlkit_vision_common;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfk implements zzfs {
    private zzfs[] zza;

    zzfk(zzfs... zzfsVarArr) {
        this.zza = zzfsVarArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzfs
    public final boolean zza(Class<?> cls) {
        for (zzfs zzfsVar : this.zza) {
            if (zzfsVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzfs
    public final zzft zzb(Class<?> cls) {
        for (zzfs zzfsVar : this.zza) {
            if (zzfsVar.zza(cls)) {
                return zzfsVar.zzb(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
