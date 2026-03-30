package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.gms.internal.mlkit_vision_common.zzek;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzdz implements zzhu {
    private final zzdw zza;

    private zzdz(zzdw zzdwVar) {
        zzdw zzdwVar2 = (zzdw) zzem.zza(zzdwVar, "output");
        this.zza = zzdwVar2;
        zzdwVar2.zza = this;
    }

    public static zzdz zza(zzdw zzdwVar) {
        zzdz zzdzVar = zzdwVar.zza;
        return zzdzVar != null ? zzdzVar : new zzdz(zzdwVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zzb(int i11, long j11) throws IOException {
        this.zza.zzc(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zzc(int i11, long j11) throws IOException {
        this.zza.zza(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zzd(int i11, long j11) throws IOException {
        this.zza.zzc(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zze(int i11, int i12) throws IOException {
        this.zza.zzc(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zzf(int i11, int i12) throws IOException {
        this.zza.zzd(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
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
            iZzb += zzdw.zzb(list.get(i13).doubleValue());
        }
        this.zza.zzb(iZzb);
        while (i12 < list.size()) {
            this.zza.zza(list.get(i12).doubleValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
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
            iZzk += zzdw.zzk(list.get(i13).intValue());
        }
        this.zza.zzb(iZzk);
        while (i12 < list.size()) {
            this.zza.zza(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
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
            iZzb += zzdw.zzb(list.get(i13).booleanValue());
        }
        this.zza.zzb(iZzb);
        while (i12 < list.size()) {
            this.zza.zza(list.get(i12).booleanValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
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
            iZzg += zzdw.zzg(list.get(i13).intValue());
        }
        this.zza.zzb(iZzg);
        while (i12 < list.size()) {
            this.zza.zzb(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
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
            iZzj += zzdw.zzj(list.get(i13).intValue());
        }
        this.zza.zzb(iZzj);
        while (i12 < list.size()) {
            this.zza.zzd(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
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
            iZzh += zzdw.zzh(list.get(i13).longValue());
        }
        this.zza.zzb(iZzh);
        while (i12 < list.size()) {
            this.zza.zzc(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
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
            iZzh += zzdw.zzh(list.get(i13).intValue());
        }
        this.zza.zzb(iZzh);
        while (i12 < list.size()) {
            this.zza.zzc(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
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
            iZzf += zzdw.zzf(list.get(i13).longValue());
        }
        this.zza.zzb(iZzf);
        while (i12 < list.size()) {
            this.zza.zzb(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zzc(int i11, int i12) throws IOException {
        this.zza.zzb(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zzd(int i11, int i12) throws IOException {
        this.zza.zze(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zze(int i11, long j11) throws IOException {
        this.zza.zzb(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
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
            iZzb += zzdw.zzb(list.get(i13).floatValue());
        }
        this.zza.zzb(iZzb);
        while (i12 < list.size()) {
            this.zza.zza(list.get(i12).floatValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final int zza() {
        return zzek.zze.zzj;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zzb(int i11, int i12) throws IOException {
        this.zza.zzb(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zzc(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZzd = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzd += zzdw.zzd(list.get(i13).longValue());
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

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zzd(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZze = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZze += zzdw.zze(list.get(i13).longValue());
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

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zze(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZzg = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzg += zzdw.zzg(list.get(i13).longValue());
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

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zza(int i11, int i12) throws IOException {
        this.zza.zze(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zzb(int i11, Object obj, zzgi zzgiVar) throws IOException {
        zzdw zzdwVar = this.zza;
        zzdwVar.zza(i11, 3);
        zzgiVar.zza((zzfv) obj, zzdwVar.zza);
        zzdwVar.zza(i11, 4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zza(int i11, long j11) throws IOException {
        this.zza.zza(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zza(int i11, float f11) throws IOException {
        this.zza.zza(i11, f11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zza(int i11, double d11) throws IOException {
        this.zza.zza(i11, d11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zzb(int i11) throws IOException {
        this.zza.zza(i11, 4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zza(int i11, boolean z11) throws IOException {
        this.zza.zza(i11, z11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zzb(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZzi = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzi += zzdw.zzi(list.get(i13).intValue());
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

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zza(int i11, String str) throws IOException {
        this.zza.zza(i11, str);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zza(int i11, zzdj zzdjVar) throws IOException {
        this.zza.zza(i11, zzdjVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zza(int i11, Object obj, zzgi zzgiVar) throws IOException {
        this.zza.zza(i11, (zzfv) obj, zzgiVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zza(int i11) throws IOException {
        this.zza.zza(i11, 3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zza(int i11, Object obj) throws IOException {
        if (obj instanceof zzdj) {
            this.zza.zzb(i11, (zzdj) obj);
        } else {
            this.zza.zza(i11, (zzfv) obj);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zza(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZzf = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzf += zzdw.zzf(list.get(i13).intValue());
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

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zzb(int i11, List<zzdj> list) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.zza.zza(i11, list.get(i12));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zzb(int i11, List<?> list, zzgi zzgiVar) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            zzb(i11, list.get(i12), zzgiVar);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zza(int i11, List<String> list) throws IOException {
        int i12 = 0;
        if (list instanceof zzfc) {
            zzfc zzfcVar = (zzfc) list;
            while (i12 < list.size()) {
                Object objZza = zzfcVar.zza(i12);
                if (objZza instanceof String) {
                    this.zza.zza(i11, (String) objZza);
                } else {
                    this.zza.zza(i11, (zzdj) objZza);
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

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final void zza(int i11, List<?> list, zzgi zzgiVar) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            zza(i11, list.get(i12), zzgiVar);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzhu
    public final <K, V> void zza(int i11, zzfm<K, V> zzfmVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.zza.zza(i11, 2);
            this.zza.zzb(zzef.zza(zzfmVar.zza, 1, entry.getKey()) + zzef.zza(zzfmVar.zzb, 2, entry.getValue()));
            zzdw zzdwVar = this.zza;
            K key = entry.getKey();
            V value = entry.getValue();
            zzef.zza(zzdwVar, zzfmVar.zza, 1, key);
            zzef.zza(zzdwVar, zzfmVar.zzb, 2, value);
        }
    }
}
