package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.mlkit_vision_barcode.zzga;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfq extends zzfr<zzga.zzf> {
    zzfq() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfr
    final boolean zza(zzhk zzhkVar) {
        return zzhkVar instanceof zzga.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfr
    final zzfs<zzga.zzf> zzb(Object obj) {
        zzga.zzc zzcVar = (zzga.zzc) obj;
        if (zzcVar.zzc.zzc()) {
            zzcVar.zzc = (zzfs) zzcVar.zzc.clone();
        }
        return zzcVar.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfr
    final void zzc(Object obj) {
        zza(obj).zzb();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfr
    final zzfs<zzga.zzf> zza(Object obj) {
        return ((zzga.zzc) obj).zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfr
    final int zza(Map.Entry<?, ?> entry) {
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfr
    final void zza(zzjn zzjnVar, Map.Entry<?, ?> entry) throws IOException {
        throw new NoSuchMethodError();
    }
}
