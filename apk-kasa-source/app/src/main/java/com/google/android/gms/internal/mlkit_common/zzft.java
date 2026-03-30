package com.google.android.gms.internal.mlkit_common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzft extends zzfr {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzft() {
        super();
    }

    private static <E> List<E> zzb(Object obj, long j11) {
        return (List) zzhw.zzf(obj, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzfr
    final void zza(Object obj, long j11) {
        Object objUnmodifiableList;
        List list = (List) zzhw.zzf(obj, j11);
        if (list instanceof zzfs) {
            objUnmodifiableList = ((zzfs) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzgu) && (list instanceof zzfi)) {
                zzfi zzfiVar = (zzfi) list;
                if (zzfiVar.zza()) {
                    zzfiVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzhw.zza(obj, j11, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzfr
    final <E> void zza(Object obj, Object obj2, long j11) {
        List list;
        List list2;
        List listZzb;
        List listZzb2 = zzb(obj2, j11);
        int size = listZzb2.size();
        List listZzb3 = zzb(obj, j11);
        if (listZzb3.isEmpty()) {
            if (listZzb3 instanceof zzfs) {
                listZzb = new zzfp(size);
            } else if ((listZzb3 instanceof zzgu) && (listZzb3 instanceof zzfi)) {
                listZzb = ((zzfi) listZzb3).zzb(size);
            } else {
                listZzb = new ArrayList(size);
            }
            zzhw.zza(obj, j11, listZzb);
            list2 = listZzb;
        } else {
            if (zza.isAssignableFrom(listZzb3.getClass())) {
                ArrayList arrayList = new ArrayList(listZzb3.size() + size);
                arrayList.addAll(listZzb3);
                zzhw.zza(obj, j11, arrayList);
                list = arrayList;
            } else if (listZzb3 instanceof zzhr) {
                zzfp zzfpVar = new zzfp(listZzb3.size() + size);
                zzfpVar.addAll((zzhr) listZzb3);
                zzhw.zza(obj, j11, zzfpVar);
                list = zzfpVar;
            } else {
                boolean z11 = listZzb3 instanceof zzgu;
                list2 = listZzb3;
                if (z11) {
                    boolean z12 = listZzb3 instanceof zzfi;
                    list2 = listZzb3;
                    if (z12) {
                        zzfi zzfiVar = (zzfi) listZzb3;
                        list2 = listZzb3;
                        if (!zzfiVar.zza()) {
                            zzfi<E> zzfiVarZzb = zzfiVar.zzb(listZzb3.size() + size);
                            zzhw.zza(obj, j11, zzfiVarZzb);
                            list2 = zzfiVarZzb;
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
        zzhw.zza(obj, j11, listZzb2);
    }
}
