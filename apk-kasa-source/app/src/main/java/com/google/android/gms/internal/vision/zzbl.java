package com.google.android.gms.internal.vision;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzbl extends zzbj<Long> {
    zzbl(zzbp zzbpVar, String str, Long l11, boolean z11) {
        super(zzbpVar, str, l11, z11, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.vision.zzbj
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final Long zza(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            try {
                return Long.valueOf(Long.parseLong((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        String strZzad = super.zzad();
        String strValueOf = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strZzad).length() + 25 + strValueOf.length());
        sb2.append("Invalid long value for ");
        sb2.append(strZzad);
        sb2.append(": ");
        sb2.append(strValueOf);
        Log.e("PhenotypeFlag", sb2.toString());
        return null;
    }
}
