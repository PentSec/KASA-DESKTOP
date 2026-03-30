package com.google.android.gms.internal.vision;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzht extends zzhr {
    private static final Class<?> zzyv = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzht() {
        super();
    }

    private static <E> List<E> zzd(Object obj, long j11) {
        return (List) zzju.zzp(obj, j11);
    }

    @Override // com.google.android.gms.internal.vision.zzhr
    final <L> List<L> zza(Object obj, long j11) {
        return zza(obj, j11, 10);
    }

    @Override // com.google.android.gms.internal.vision.zzhr
    final void zzb(Object obj, long j11) {
        Object objUnmodifiableList;
        List list = (List) zzju.zzp(obj, j11);
        if (list instanceof zzho) {
            objUnmodifiableList = ((zzho) list).zzgz();
        } else {
            if (zzyv.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzit) && (list instanceof zzhe)) {
                zzhe zzheVar = (zzhe) list;
                if (zzheVar.zzdp()) {
                    zzheVar.zzdq();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzju.zza(obj, j11, objUnmodifiableList);
    }

    private static <L> List<L> zza(Object obj, long j11, int i11) {
        Object obj2;
        List<L> listZzd = zzd(obj, j11);
        if (listZzd.isEmpty()) {
            List<L> zzhpVar = listZzd instanceof zzho ? new zzhp(i11) : ((listZzd instanceof zzit) && (listZzd instanceof zzhe)) ? ((zzhe) listZzd).zzah(i11) : new ArrayList<>(i11);
            zzju.zza(obj, j11, zzhpVar);
            return zzhpVar;
        }
        if (zzyv.isAssignableFrom(listZzd.getClass())) {
            ArrayList arrayList = new ArrayList(listZzd.size() + i11);
            arrayList.addAll(listZzd);
            zzju.zza(obj, j11, arrayList);
            obj2 = arrayList;
        } else {
            if (!(listZzd instanceof zzjt)) {
                if (!(listZzd instanceof zzit) || !(listZzd instanceof zzhe)) {
                    return listZzd;
                }
                zzhe zzheVar = (zzhe) listZzd;
                if (zzheVar.zzdp()) {
                    return listZzd;
                }
                zzhe zzheVarZzah = zzheVar.zzah(listZzd.size() + i11);
                zzju.zza(obj, j11, zzheVarZzah);
                return zzheVarZzah;
            }
            zzhp zzhpVar2 = new zzhp(listZzd.size() + i11);
            zzhpVar2.addAll((zzjt) listZzd);
            zzju.zza(obj, j11, zzhpVar2);
            obj2 = zzhpVar2;
        }
        return (List<L>) obj2;
    }

    @Override // com.google.android.gms.internal.vision.zzhr
    final <E> void zza(Object obj, Object obj2, long j11) {
        List listZzd = zzd(obj2, j11);
        List listZza = zza(obj, j11, listZzd.size());
        int size = listZza.size();
        int size2 = listZzd.size();
        if (size > 0 && size2 > 0) {
            listZza.addAll(listZzd);
        }
        if (size > 0) {
            listZzd = listZza;
        }
        zzju.zza(obj, j11, listZzd);
    }
}
