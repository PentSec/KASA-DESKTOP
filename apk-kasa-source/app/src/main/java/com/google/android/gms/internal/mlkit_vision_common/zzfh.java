package com.google.android.gms.internal.mlkit_vision_common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfh extends zzff {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzfh() {
        super();
    }

    private static <E> List<E> zzb(Object obj, long j11) {
        return (List) zzhg.zzf(obj, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzff
    final void zza(Object obj, long j11) {
        Object objUnmodifiableList;
        List list = (List) zzhg.zzf(obj, j11);
        if (list instanceof zzfc) {
            objUnmodifiableList = ((zzfc) list).a_();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzge) && (list instanceof zzes)) {
                zzes zzesVar = (zzes) list;
                if (zzesVar.zza()) {
                    zzesVar.b_();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzhg.zza(obj, j11, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzff
    final <E> void zza(Object obj, Object obj2, long j11) {
        List list;
        List list2;
        List listZzb;
        List listZzb2 = zzb(obj2, j11);
        int size = listZzb2.size();
        List listZzb3 = zzb(obj, j11);
        if (listZzb3.isEmpty()) {
            if (listZzb3 instanceof zzfc) {
                listZzb = new zzfd(size);
            } else if ((listZzb3 instanceof zzge) && (listZzb3 instanceof zzes)) {
                listZzb = ((zzes) listZzb3).zzb(size);
            } else {
                listZzb = new ArrayList(size);
            }
            zzhg.zza(obj, j11, listZzb);
            list2 = listZzb;
        } else {
            if (zza.isAssignableFrom(listZzb3.getClass())) {
                ArrayList arrayList = new ArrayList(listZzb3.size() + size);
                arrayList.addAll(listZzb3);
                zzhg.zza(obj, j11, arrayList);
                list = arrayList;
            } else if (listZzb3 instanceof zzhf) {
                zzfd zzfdVar = new zzfd(listZzb3.size() + size);
                zzfdVar.addAll((zzhf) listZzb3);
                zzhg.zza(obj, j11, zzfdVar);
                list = zzfdVar;
            } else {
                boolean z11 = listZzb3 instanceof zzge;
                list2 = listZzb3;
                if (z11) {
                    boolean z12 = listZzb3 instanceof zzes;
                    list2 = listZzb3;
                    if (z12) {
                        zzes zzesVar = (zzes) listZzb3;
                        list2 = listZzb3;
                        if (!zzesVar.zza()) {
                            zzes<E> zzesVarZzb = zzesVar.zzb(listZzb3.size() + size);
                            zzhg.zza(obj, j11, zzesVarZzb);
                            list2 = zzesVarZzb;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = listZzb2.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(listZzb2);
        }
        if (size2 > 0) {
            listZzb2 = list2;
        }
        zzhg.zza(obj, j11, listZzb2);
    }
}
