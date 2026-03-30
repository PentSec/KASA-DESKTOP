package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzgw extends zzgu {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzgw() {
        super();
    }

    private static <E> List<E> zzb(Object obj, long j11) {
        return (List) zziz.zzf(obj, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzgu
    final void zza(Object obj, long j11) {
        Object objUnmodifiableList;
        List list = (List) zziz.zzf(obj, j11);
        if (list instanceof zzgv) {
            objUnmodifiableList = ((zzgv) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzhx) && (list instanceof zzgl)) {
                zzgl zzglVar = (zzgl) list;
                if (zzglVar.zza()) {
                    zzglVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zziz.zza(obj, j11, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzgu
    final <E> void zza(Object obj, Object obj2, long j11) {
        List list;
        List list2;
        List listZza;
        List listZzb = zzb(obj2, j11);
        int size = listZzb.size();
        List listZzb2 = zzb(obj, j11);
        if (listZzb2.isEmpty()) {
            if (listZzb2 instanceof zzgv) {
                listZza = new zzgs(size);
            } else if ((listZzb2 instanceof zzhx) && (listZzb2 instanceof zzgl)) {
                listZza = ((zzgl) listZzb2).zza(size);
            } else {
                listZza = new ArrayList(size);
            }
            zziz.zza(obj, j11, listZza);
            list2 = listZza;
        } else {
            if (zza.isAssignableFrom(listZzb2.getClass())) {
                ArrayList arrayList = new ArrayList(listZzb2.size() + size);
                arrayList.addAll(listZzb2);
                zziz.zza(obj, j11, arrayList);
                list = arrayList;
            } else if (listZzb2 instanceof zziu) {
                zzgs zzgsVar = new zzgs(listZzb2.size() + size);
                zzgsVar.addAll((zziu) listZzb2);
                zziz.zza(obj, j11, zzgsVar);
                list = zzgsVar;
            } else {
                boolean z11 = listZzb2 instanceof zzhx;
                list2 = listZzb2;
                if (z11) {
                    boolean z12 = listZzb2 instanceof zzgl;
                    list2 = listZzb2;
                    if (z12) {
                        zzgl zzglVar = (zzgl) listZzb2;
                        list2 = listZzb2;
                        if (!zzglVar.zza()) {
                            zzgl<E> zzglVarZza = zzglVar.zza(listZzb2.size() + size);
                            zziz.zza(obj, j11, zzglVarZza);
                            list2 = zzglVarZza;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = listZzb.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(listZzb);
        }
        if (size2 > 0) {
            listZzb = list2;
        }
        zziz.zza(obj, j11, listZzb);
    }
}
