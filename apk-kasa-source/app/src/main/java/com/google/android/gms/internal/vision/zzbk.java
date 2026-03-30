package com.google.android.gms.internal.vision;

import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzbk extends zzbj<Boolean> {
    zzbk(zzbp zzbpVar, String str, Boolean bool, boolean z11) {
        super(zzbpVar, str, bool, z11, null);
    }

    @Override // com.google.android.gms.internal.vision.zzbj
    final /* synthetic */ Boolean zza(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (zzaq.zzfc.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (zzaq.zzfd.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        String strZzad = super.zzad();
        String strValueOf = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strZzad).length() + 28 + strValueOf.length());
        sb2.append("Invalid boolean value for ");
        sb2.append(strZzad);
        sb2.append(": ");
        sb2.append(strValueOf);
        Log.e("PhenotypeFlag", sb2.toString());
        return null;
    }
}
