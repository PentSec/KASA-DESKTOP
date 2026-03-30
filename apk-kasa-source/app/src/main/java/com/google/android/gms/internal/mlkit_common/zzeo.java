package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.internal.mlkit_common.zzez;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzeo implements zzik {
    private final zzem zza;

    private zzeo(zzem zzemVar) {
        zzem zzemVar2 = (zzem) zzfc.zza(zzemVar, "output");
        this.zza = zzemVar2;
        zzemVar2.zza = this;
    }

    public static zzeo zza(zzem zzemVar) {
        zzeo zzeoVar = zzemVar.zza;
        return zzeoVar != null ? zzeoVar : new zzeo(zzemVar);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzb(int i11, long j11) throws IOException {
        this.zza.zzc(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzc(int i11, long j11) throws IOException {
        this.zza.zza(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzd(int i11, long j11) throws IOException {
        this.zza.zzc(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zze(int i11, int i12) throws IOException {
        this.zza.zzc(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzf(int i11, int i12) throws IOException {
        this.zza.zzd(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzg(int i11, List<Double> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zza(i11, list.get(i12).doubleValue());
                i12++;
            }
            return;
        }
        this.zza.zza(i11, 2);
        int iZzb = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzb += zzem.zzb(list.get(i13).doubleValue());
        }
        this.zza.zzb(iZzb);
        while (i12 < list.size()) {
            this.zza.zza(list.get(i12).doubleValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzh(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzb(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zza.zza(i11, 2);
        int iZzk = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzk += zzem.zzk(list.get(i13).intValue());
        }
        this.zza.zzb(iZzk);
        while (i12 < list.size()) {
            this.zza.zza(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzi(int i11, List<Boolean> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zza(i11, list.get(i12).booleanValue());
                i12++;
            }
            return;
        }
        this.zza.zza(i11, 2);
        int iZzb = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzb += zzem.zzb(list.get(i13).booleanValue());
        }
        this.zza.zzb(iZzb);
        while (i12 < list.size()) {
            this.zza.zza(list.get(i12).booleanValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzj(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzc(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zza.zza(i11, 2);
        int iZzg = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzg += zzem.zzg(list.get(i13).intValue());
        }
        this.zza.zzb(iZzg);
        while (i12 < list.size()) {
            this.zza.zzb(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzk(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zze(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zza.zza(i11, 2);
        int iZzj = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzj += zzem.zzj(list.get(i13).intValue());
        }
        this.zza.zzb(iZzj);
        while (i12 < list.size()) {
            this.zza.zzd(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzl(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzc(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zza.zza(i11, 2);
        int iZzh = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzh += zzem.zzh(list.get(i13).longValue());
        }
        this.zza.zzb(iZzh);
        while (i12 < list.size()) {
            this.zza.zzc(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzm(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzd(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zza.zza(i11, 2);
        int iZzh = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzh += zzem.zzh(list.get(i13).intValue());
        }
        this.zza.zzb(iZzh);
        while (i12 < list.size()) {
            this.zza.zzc(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzn(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zzb(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zza.zza(i11, 2);
        int iZzf = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzf += zzem.zzf(list.get(i13).longValue());
        }
        this.zza.zzb(iZzf);
        while (i12 < list.size()) {
            this.zza.zzb(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzc(int i11, int i12) throws IOException {
        this.zza.zzb(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzd(int i11, int i12) throws IOException {
        this.zza.zze(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zze(int i11, long j11) throws IOException {
        this.zza.zzb(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzf(int i11, List<Float> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zza.zza(i11, list.get(i12).floatValue());
                i12++;
            }
            return;
        }
        this.zza.zza(i11, 2);
        int iZzb = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzb += zzem.zzb(list.get(i13).floatValue());
        }
        this.zza.zzb(iZzb);
        while (i12 < list.size()) {
            this.zza.zza(list.get(i12).floatValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final int zza() {
        return zzez.zzf.zzj;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzb(int i11, int i12) throws IOException {
        this.zza.zzb(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzc(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZzd = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzd += zzem.zzd(list.get(i13).longValue());
            }
            this.zza.zzb(iZzd);
            while (i12 < list.size()) {
                this.zza.zza(list.get(i12).longValue());
                i12++;
            }
            return;
        }
        while (i12 < list.size()) {
            this.zza.zza(i11, list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzd(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZze = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZze += zzem.zze(list.get(i13).longValue());
            }
            this.zza.zzb(iZze);
            while (i12 < list.size()) {
                this.zza.zza(list.get(i12).longValue());
                i12++;
            }
            return;
        }
        while (i12 < list.size()) {
            this.zza.zza(i11, list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zze(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZzg = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzg += zzem.zzg(list.get(i13).longValue());
            }
            this.zza.zzb(iZzg);
            while (i12 < list.size()) {
                this.zza.zzc(list.get(i12).longValue());
                i12++;
            }
            return;
        }
        while (i12 < list.size()) {
            this.zza.zzc(i11, list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zza(int i11, int i12) throws IOException {
        this.zza.zze(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzb(int i11, Object obj, zzgy zzgyVar) throws IOException {
        zzem zzemVar = this.zza;
        zzemVar.zza(i11, 3);
        zzgyVar.zza((zzgh) obj, zzemVar.zza);
        zzemVar.zza(i11, 4);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zza(int i11, long j11) throws IOException {
        this.zza.zza(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zza(int i11, float f11) throws IOException {
        this.zza.zza(i11, f11);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zza(int i11, double d11) throws IOException {
        this.zza.zza(i11, d11);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzb(int i11) throws IOException {
        this.zza.zza(i11, 4);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zza(int i11, boolean z11) throws IOException {
        this.zza.zza(i11, z11);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzb(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZzi = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzi += zzem.zzi(list.get(i13).intValue());
            }
            this.zza.zzb(iZzi);
            while (i12 < list.size()) {
                this.zza.zzd(list.get(i12).intValue());
                i12++;
            }
            return;
        }
        while (i12 < list.size()) {
            this.zza.zze(i11, list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zza(int i11, String str) throws IOException {
        this.zza.zza(i11, str);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zza(int i11, zzdv zzdvVar) throws IOException {
        this.zza.zza(i11, zzdvVar);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zza(int i11, Object obj, zzgy zzgyVar) throws IOException {
        this.zza.zza(i11, (zzgh) obj, zzgyVar);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zza(int i11) throws IOException {
        this.zza.zza(i11, 3);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zza(int i11, Object obj) throws IOException {
        if (obj instanceof zzdv) {
            this.zza.zzb(i11, (zzdv) obj);
        } else {
            this.zza.zza(i11, (zzgh) obj);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zza(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZzf = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzf += zzem.zzf(list.get(i13).intValue());
            }
            this.zza.zzb(iZzf);
            while (i12 < list.size()) {
                this.zza.zza(list.get(i12).intValue());
                i12++;
            }
            return;
        }
        while (i12 < list.size()) {
            this.zza.zzb(i11, list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzb(int i11, List<zzdv> list) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.zza.zza(i11, list.get(i12));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zzb(int i11, List<?> list, zzgy zzgyVar) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            zzb(i11, list.get(i12), zzgyVar);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zza(int i11, List<String> list) throws IOException {
        int i12 = 0;
        if (list instanceof zzfs) {
            zzfs zzfsVar = (zzfs) list;
            while (i12 < list.size()) {
                Object objZza = zzfsVar.zza(i12);
                if (objZza instanceof String) {
                    this.zza.zza(i11, (String) objZza);
                } else {
                    this.zza.zza(i11, (zzdv) objZza);
                }
                i12++;
            }
            return;
        }
        while (i12 < list.size()) {
            this.zza.zza(i11, list.get(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final void zza(int i11, List<?> list, zzgy zzgyVar) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            zza(i11, list.get(i12), zzgyVar);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzik
    public final <K, V> void zza(int i11, zzgc<K, V> zzgcVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.zza.zza(i11, 2);
            this.zza.zzb(zzer.zza(zzgcVar.zza, 1, entry.getKey()) + zzer.zza(zzgcVar.zzb, 2, entry.getValue()));
            zzem zzemVar = this.zza;
            K key = entry.getKey();
            V value = entry.getValue();
            zzer.zza(zzemVar, zzgcVar.zza, 1, key);
            zzer.zza(zzemVar, zzgcVar.zzb, 2, value);
        }
    }
}
