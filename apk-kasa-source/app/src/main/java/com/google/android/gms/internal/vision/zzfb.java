package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzey;
import com.google.android.gms.internal.vision.zzfb;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfb<MessageType extends zzey<MessageType, BuilderType>, BuilderType extends zzfb<MessageType, BuilderType>> implements zzig {
    protected abstract BuilderType zza(MessageType messagetype);

    public abstract BuilderType zza(zzfy zzfyVar, zzgi zzgiVar) throws IOException;

    public BuilderType zza(byte[] bArr, int i11, int i12, zzgi zzgiVar) throws zzhh {
        try {
            zzfy zzfyVarZza = zzfy.zza(bArr, 0, i12, false);
            zza(zzfyVarZza, zzgiVar);
            zzfyVarZza.zzar(0);
            return this;
        } catch (zzhh e11) {
            throw e11;
        } catch (IOException e12) {
            String name = getClass().getName();
            StringBuilder sb2 = new StringBuilder(name.length() + 60 + "byte array".length());
            sb2.append("Reading ");
            sb2.append(name);
            sb2.append(" from a ");
            sb2.append("byte array");
            sb2.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb2.toString(), e12);
        }
    }

    @Override // 
    /* JADX INFO: renamed from: zzdo, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();

    @Override // com.google.android.gms.internal.vision.zzig
    public final /* synthetic */ zzig zza(zzih zzihVar) {
        if (zzge().getClass().isInstance(zzihVar)) {
            return zza((zzey) zzihVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
