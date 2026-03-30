package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.mlkit_vision_barcode.zzeq;
import com.google.android.gms.internal.mlkit_vision_barcode.zzer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzeq<MessageType extends zzer<MessageType, BuilderType>, BuilderType extends zzeq<MessageType, BuilderType>> implements zzhn {
    protected abstract BuilderType zza(MessageType messagetype);

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhn
    public final /* synthetic */ zzhn zza(zzhk zzhkVar) {
        if (zzo().getClass().isInstance(zzhkVar)) {
            return zza((zzer) zzhkVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // 
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();
}
