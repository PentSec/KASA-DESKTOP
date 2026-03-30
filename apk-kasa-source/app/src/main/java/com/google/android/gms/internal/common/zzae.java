package com.google.android.gms.internal.common;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzae extends zzz {
    private final zzag zza;

    zzae(zzag zzagVar, int i11) {
        super(zzagVar.size(), i11);
        this.zza = zzagVar;
    }

    @Override // com.google.android.gms.internal.common.zzz
    protected final Object zza(int i11) {
        return this.zza.get(i11);
    }
}
