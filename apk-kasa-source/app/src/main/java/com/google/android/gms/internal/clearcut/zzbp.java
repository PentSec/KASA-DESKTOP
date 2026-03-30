package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.zzcg;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzbp implements zzfr {
    private final zzbn zzfo;

    private zzbp(zzbn zzbnVar) {
        zzbn zzbnVar2 = (zzbn) zzci.zza(zzbnVar, "output");
        this.zzfo = zzbnVar2;
        zzbnVar2.zzfz = this;
    }

    public static zzbp zza(zzbn zzbnVar) {
        zzbp zzbpVar = zzbnVar.zzfz;
        return zzbpVar != null ? zzbpVar : new zzbp(zzbnVar);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzaa(int i11) throws IOException {
        this.zzfo.zzb(i11, 3);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzab(int i11) throws IOException {
        this.zzfo.zzb(i11, 4);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final int zzaj() {
        return zzcg.zzg.zzko;
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzb(int i11, long j11) throws IOException {
        this.zzfo.zzb(i11, j11);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzc(int i11, int i12) throws IOException {
        this.zzfo.zzc(i11, i12);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzd(int i11, int i12) throws IOException {
        this.zzfo.zzd(i11, i12);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zze(int i11, int i12) throws IOException {
        this.zzfo.zze(i11, i12);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzf(int i11, int i12) throws IOException {
        this.zzfo.zzf(i11, i12);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzg(int i11, List<Double> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzfo.zza(i11, list.get(i12).doubleValue());
                i12++;
            }
            return;
        }
        this.zzfo.zzb(i11, 2);
        int iZzb = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzb += zzbn.zzb(list.get(i13).doubleValue());
        }
        this.zzfo.zzo(iZzb);
        while (i12 < list.size()) {
            this.zzfo.zza(list.get(i12).doubleValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzh(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzfo.zzc(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zzfo.zzb(i11, 2);
        int iZzx = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzx += zzbn.zzx(list.get(i13).intValue());
        }
        this.zzfo.zzo(iZzx);
        while (i12 < list.size()) {
            this.zzfo.zzn(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzi(int i11, long j11) throws IOException {
        this.zzfo.zza(i11, j11);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzj(int i11, long j11) throws IOException {
        this.zzfo.zzc(i11, j11);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzk(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzfo.zzf(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zzfo.zzb(i11, 2);
        int iZzw = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzw += zzbn.zzw(list.get(i13).intValue());
        }
        this.zzfo.zzo(iZzw);
        while (i12 < list.size()) {
            this.zzfo.zzq(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzl(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzfo.zzc(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zzfo.zzb(i11, 2);
        int iZzi = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzi += zzbn.zzi(list.get(i13).longValue());
        }
        this.zzfo.zzo(iZzi);
        while (i12 < list.size()) {
            this.zzfo.zzd(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzm(int i11, int i12) throws IOException {
        this.zzfo.zzf(i11, i12);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzn(int i11, int i12) throws IOException {
        this.zzfo.zzc(i11, i12);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zza(int i11, double d11) throws IOException {
        this.zzfo.zza(i11, d11);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzb(int i11, Object obj, zzef zzefVar) throws IOException {
        zzbn zzbnVar = this.zzfo;
        zzbnVar.zzb(i11, 3);
        zzefVar.zza((zzdo) obj, zzbnVar.zzfz);
        zzbnVar.zzb(i11, 4);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzc(int i11, long j11) throws IOException {
        this.zzfo.zzc(i11, j11);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzd(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzfo.zza(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zzfo.zzb(i11, 2);
        int iZzf = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzf += zzbn.zzf(list.get(i13).longValue());
        }
        this.zzfo.zzo(iZzf);
        while (i12 < list.size()) {
            this.zzfo.zzb(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zze(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzfo.zzc(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zzfo.zzb(i11, 2);
        int iZzh = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzh += zzbn.zzh(list.get(i13).longValue());
        }
        this.zzfo.zzo(iZzh);
        while (i12 < list.size()) {
            this.zzfo.zzd(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzf(int i11, List<Float> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzfo.zza(i11, list.get(i12).floatValue());
                i12++;
            }
            return;
        }
        this.zzfo.zzb(i11, 2);
        int iZzb = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzb += zzbn.zzb(list.get(i13).floatValue());
        }
        this.zzfo.zzo(iZzb);
        while (i12 < list.size()) {
            this.zzfo.zza(list.get(i12).floatValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzi(int i11, List<Boolean> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzfo.zzb(i11, list.get(i12).booleanValue());
                i12++;
            }
            return;
        }
        this.zzfo.zzb(i11, 2);
        int iZzb = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzb += zzbn.zzb(list.get(i13).booleanValue());
        }
        this.zzfo.zzo(iZzb);
        while (i12 < list.size()) {
            this.zzfo.zza(list.get(i12).booleanValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzj(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzfo.zzd(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zzfo.zzb(i11, 2);
        int iZzt = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzt += zzbn.zzt(list.get(i13).intValue());
        }
        this.zzfo.zzo(iZzt);
        while (i12 < list.size()) {
            this.zzfo.zzo(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzm(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzfo.zze(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zzfo.zzb(i11, 2);
        int iZzu = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzu += zzbn.zzu(list.get(i13).intValue());
        }
        this.zzfo.zzo(iZzu);
        while (i12 < list.size()) {
            this.zzfo.zzp(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzn(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzfo.zzb(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zzfo.zzb(i11, 2);
        int iZzg = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzg += zzbn.zzg(list.get(i13).longValue());
        }
        this.zzfo.zzo(iZzg);
        while (i12 < list.size()) {
            this.zzfo.zzc(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zza(int i11, float f11) throws IOException {
        this.zzfo.zza(i11, f11);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzb(int i11, List<zzbb> list) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.zzfo.zza(i11, list.get(i12));
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzc(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzfo.zza(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zzfo.zzb(i11, 2);
        int iZze = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZze += zzbn.zze(list.get(i13).longValue());
        }
        this.zzfo.zzo(iZze);
        while (i12 < list.size()) {
            this.zzfo.zzb(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zza(int i11, long j11) throws IOException {
        this.zzfo.zza(i11, j11);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzb(int i11, List<?> list, zzef zzefVar) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            zzb(i11, list.get(i12), zzefVar);
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zza(int i11, zzbb zzbbVar) throws IOException {
        this.zzfo.zza(i11, zzbbVar);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzb(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzfo.zzf(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zzfo.zzb(i11, 2);
        int iZzv = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzv += zzbn.zzv(list.get(i13).intValue());
        }
        this.zzfo.zzo(iZzv);
        while (i12 < list.size()) {
            this.zzfo.zzq(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final <K, V> void zza(int i11, zzdh<K, V> zzdhVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.zzfo.zzb(i11, 2);
            this.zzfo.zzo(zzdg.zza(zzdhVar, entry.getKey(), entry.getValue()));
            zzdg.zza(this.zzfo, zzdhVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zzb(int i11, boolean z11) throws IOException {
        this.zzfo.zzb(i11, z11);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zza(int i11, Object obj) throws IOException {
        if (obj instanceof zzbb) {
            this.zzfo.zzb(i11, (zzbb) obj);
        } else {
            this.zzfo.zzb(i11, (zzdo) obj);
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zza(int i11, Object obj, zzef zzefVar) throws IOException {
        this.zzfo.zza(i11, (zzdo) obj, zzefVar);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zza(int i11, String str) throws IOException {
        this.zzfo.zza(i11, str);
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zza(int i11, List<String> list) throws IOException {
        int i12 = 0;
        if (!(list instanceof zzcx)) {
            while (i12 < list.size()) {
                this.zzfo.zza(i11, list.get(i12));
                i12++;
            }
            return;
        }
        zzcx zzcxVar = (zzcx) list;
        while (i12 < list.size()) {
            Object raw = zzcxVar.getRaw(i12);
            if (raw instanceof String) {
                this.zzfo.zza(i11, (String) raw);
            } else {
                this.zzfo.zza(i11, (zzbb) raw);
            }
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zza(int i11, List<?> list, zzef zzefVar) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            zza(i11, list.get(i12), zzefVar);
        }
    }

    @Override // com.google.android.gms.internal.clearcut.zzfr
    public final void zza(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzfo.zzc(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zzfo.zzb(i11, 2);
        int iZzs = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzs += zzbn.zzs(list.get(i13).intValue());
        }
        this.zzfo.zzo(iZzs);
        while (i12 < list.size()) {
            this.zzfo.zzn(list.get(i12).intValue());
            i12++;
        }
    }
}
