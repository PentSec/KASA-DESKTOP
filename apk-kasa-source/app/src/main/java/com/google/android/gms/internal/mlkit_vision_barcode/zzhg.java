package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzhg implements zzhh {
    zzhg() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhh
    public final zzhf<?, ?> zza(Object obj) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhh
    public final Map<?, ?> zzb(Object obj) {
        return (zzhe) obj;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhh
    public final Object zzc(Object obj) {
        ((zzhe) obj).zzb();
        return obj;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhh
    public final Object zza(Object obj, Object obj2) {
        zzhe zzheVarZza = (zzhe) obj;
        zzhe zzheVar = (zzhe) obj2;
        if (!zzheVar.isEmpty()) {
            if (!zzheVarZza.zzc()) {
                zzheVarZza = zzheVarZza.zza();
            }
            zzheVarZza.zza(zzheVar);
        }
        return zzheVarZza;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhh
    public final int zza(int i11, Object obj, Object obj2) {
        zzhe zzheVar = (zzhe) obj;
        if (zzheVar.isEmpty()) {
            return 0;
        }
        Iterator it = zzheVar.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw new NoSuchMethodError();
    }
}
