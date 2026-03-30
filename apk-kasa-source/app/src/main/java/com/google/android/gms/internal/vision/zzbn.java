package com.google.android.gms.internal.vision;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzbn extends zzbj {
    private final /* synthetic */ zzbm zzgq;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbn(zzbp zzbpVar, String str, Object obj, boolean z11, zzbm zzbmVar) {
        super(zzbpVar, str, obj, z11, null);
        this.zzgq = zzbmVar;
    }

    @Override // com.google.android.gms.internal.vision.zzbj
    final Object zza(Object obj) {
        if (obj instanceof String) {
            try {
                return this.zzgq.zzb(Base64.decode((String) obj, 3));
            } catch (IOException | IllegalArgumentException unused) {
            }
        }
        String strZzad = super.zzad();
        String strValueOf = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strZzad).length() + 27 + strValueOf.length());
        sb2.append("Invalid byte[] value for ");
        sb2.append(strZzad);
        sb2.append(": ");
        sb2.append(strValueOf);
        Log.e("PhenotypeFlag", sb2.toString());
        return null;
    }
}
