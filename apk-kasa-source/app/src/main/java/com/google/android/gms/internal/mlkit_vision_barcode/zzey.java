package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzey implements Comparator<zzew> {
    zzey() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzew zzewVar, zzew zzewVar2) {
        zzew zzewVar3 = zzewVar;
        zzew zzewVar4 = zzewVar2;
        zzff zzffVar = (zzff) zzewVar3.iterator();
        zzff zzffVar2 = (zzff) zzewVar4.iterator();
        while (zzffVar.hasNext() && zzffVar2.hasNext()) {
            int iCompare = Integer.compare(zzew.zzb(zzffVar.zza()), zzew.zzb(zzffVar2.zza()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zzewVar3.zza(), zzewVar4.zza());
    }
}
