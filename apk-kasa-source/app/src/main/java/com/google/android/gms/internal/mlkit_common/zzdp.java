package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.internal.mlkit_common.zzdp;
import com.google.android.gms.internal.mlkit_common.zzdq;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzdp<MessageType extends zzdq<MessageType, BuilderType>, BuilderType extends zzdp<MessageType, BuilderType>> implements zzgk {
    protected abstract BuilderType zza(MessageType messagetype);

    @Override // com.google.android.gms.internal.mlkit_common.zzgk
    public final /* synthetic */ zzgk zza(zzgh zzghVar) {
        if (zzi().getClass().isInstance(zzghVar)) {
            return zza((zzdq) zzghVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // 
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();
}
