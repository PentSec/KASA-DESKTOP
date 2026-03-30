package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.zzgx;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzgh implements zzkl {
    private final zzgf zzss;

    private zzgh(zzgf zzgfVar) {
        zzgf zzgfVar2 = (zzgf) zzgy.zza(zzgfVar, "output");
        this.zzss = zzgfVar2;
        zzgfVar2.zzth = this;
    }

    public static zzgh zza(zzgf zzgfVar) {
        zzgh zzghVar = zzgfVar.zzth;
        return zzghVar != null ? zzghVar : new zzgh(zzgfVar);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzb(int i11, long j11) throws IOException {
        this.zzss.zzb(i11, j11);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzbk(int i11) throws IOException {
        this.zzss.writeTag(i11, 3);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzbl(int i11) throws IOException {
        this.zzss.writeTag(i11, 4);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzc(int i11, long j11) throws IOException {
        this.zzss.zzc(i11, j11);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzd(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzss.zza(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zzss.writeTag(i11, 2);
        int iZzw = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzw += zzgf.zzw(list.get(i13).longValue());
        }
        this.zzss.zzay(iZzw);
        while (i12 < list.size()) {
            this.zzss.zzs(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zze(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzss.zzc(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zzss.writeTag(i11, 2);
        int iZzy = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzy += zzgf.zzy(list.get(i13).longValue());
        }
        this.zzss.zzay(iZzy);
        while (i12 < list.size()) {
            this.zzss.zzu(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzf(int i11, List<Float> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzss.zza(i11, list.get(i12).floatValue());
                i12++;
            }
            return;
        }
        this.zzss.writeTag(i11, 2);
        int iZzt = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzt += zzgf.zzt(list.get(i13).floatValue());
        }
        this.zzss.zzay(iZzt);
        while (i12 < list.size()) {
            this.zzss.zzs(list.get(i12).floatValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final int zzfk() {
        return zzgx.zzf.zzxl;
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzg(int i11, List<Double> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzss.zza(i11, list.get(i12).doubleValue());
                i12++;
            }
            return;
        }
        this.zzss.writeTag(i11, 2);
        int iZzb = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzb += zzgf.zzb(list.get(i13).doubleValue());
        }
        this.zzss.zzay(iZzb);
        while (i12 < list.size()) {
            this.zzss.zza(list.get(i12).doubleValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzh(int i11, int i12) throws IOException {
        this.zzss.zzh(i11, i12);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzi(int i11, long j11) throws IOException {
        this.zzss.zza(i11, j11);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzj(int i11, long j11) throws IOException {
        this.zzss.zzc(i11, j11);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzk(int i11, int i12) throws IOException {
        this.zzss.zzk(i11, i12);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzl(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzss.zzc(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zzss.writeTag(i11, 2);
        int iZzz = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzz += zzgf.zzz(list.get(i13).longValue());
        }
        this.zzss.zzay(iZzz);
        while (i12 < list.size()) {
            this.zzss.zzu(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzm(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzss.zzj(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zzss.writeTag(i11, 2);
        int iZzbe = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzbe += zzgf.zzbe(list.get(i13).intValue());
        }
        this.zzss.zzay(iZzbe);
        while (i12 < list.size()) {
            this.zzss.zzaz(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzn(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzss.zzb(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zzss.writeTag(i11, 2);
        int iZzx = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzx += zzgf.zzx(list.get(i13).longValue());
        }
        this.zzss.zzay(iZzx);
        while (i12 < list.size()) {
            this.zzss.zzt(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzr(int i11, int i12) throws IOException {
        this.zzss.zzk(i11, i12);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzs(int i11, int i12) throws IOException {
        this.zzss.zzh(i11, i12);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzb(int i11, Object obj, zziw zziwVar) throws IOException {
        zzgf zzgfVar = this.zzss;
        zzgfVar.writeTag(i11, 3);
        zziwVar.zza((zzih) obj, zzgfVar.zzth);
        zzgfVar.writeTag(i11, 4);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzc(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzss.zza(i11, list.get(i12).longValue());
                i12++;
            }
            return;
        }
        this.zzss.writeTag(i11, 2);
        int iZzv = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzv += zzgf.zzv(list.get(i13).longValue());
        }
        this.zzss.zzay(iZzv);
        while (i12 < list.size()) {
            this.zzss.zzs(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzh(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzss.zzh(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zzss.writeTag(i11, 2);
        int iZzbh = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzbh += zzgf.zzbh(list.get(i13).intValue());
        }
        this.zzss.zzay(iZzbh);
        while (i12 < list.size()) {
            this.zzss.zzax(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzk(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (!z11) {
            while (i12 < list.size()) {
                this.zzss.zzk(i11, list.get(i12).intValue());
                i12++;
            }
            return;
        }
        this.zzss.writeTag(i11, 2);
        int iZzbg = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            iZzbg += zzgf.zzbg(list.get(i13).intValue());
        }
        this.zzss.zzay(iZzbg);
        while (i12 < list.size()) {
            this.zzss.zzba(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zza(int i11, float f11) throws IOException {
        this.zzss.zza(i11, f11);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzi(int i11, int i12) throws IOException {
        this.zzss.zzi(i11, i12);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzj(int i11, int i12) throws IOException {
        this.zzss.zzj(i11, i12);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zza(int i11, double d11) throws IOException {
        this.zzss.zza(i11, d11);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzi(int i11, List<Boolean> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zzss.writeTag(i11, 2);
            int iZzl = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzl += zzgf.zzl(list.get(i13).booleanValue());
            }
            this.zzss.zzay(iZzl);
            while (i12 < list.size()) {
                this.zzss.zzk(list.get(i12).booleanValue());
                i12++;
            }
            return;
        }
        while (i12 < list.size()) {
            this.zzss.zza(i11, list.get(i12).booleanValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzj(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zzss.writeTag(i11, 2);
            int iZzbd = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzbd += zzgf.zzbd(list.get(i13).intValue());
            }
            this.zzss.zzay(iZzbd);
            while (i12 < list.size()) {
                this.zzss.zzay(list.get(i12).intValue());
                i12++;
            }
            return;
        }
        while (i12 < list.size()) {
            this.zzss.zzi(i11, list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zza(int i11, long j11) throws IOException {
        this.zzss.zza(i11, j11);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zza(int i11, boolean z11) throws IOException {
        this.zzss.zza(i11, z11);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzb(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zzss.writeTag(i11, 2);
            int iZzbf = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzbf += zzgf.zzbf(list.get(i13).intValue());
            }
            this.zzss.zzay(iZzbf);
            while (i12 < list.size()) {
                this.zzss.zzba(list.get(i12).intValue());
                i12++;
            }
            return;
        }
        while (i12 < list.size()) {
            this.zzss.zzk(i11, list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zza(int i11, String str) throws IOException {
        this.zzss.zza(i11, str);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zza(int i11, zzfm zzfmVar) throws IOException {
        this.zzss.zza(i11, zzfmVar);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zza(int i11, Object obj, zziw zziwVar) throws IOException {
        this.zzss.zza(i11, (zzih) obj, zziwVar);
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zza(int i11, Object obj) throws IOException {
        if (obj instanceof zzfm) {
            this.zzss.zzb(i11, (zzfm) obj);
        } else {
            this.zzss.zza(i11, (zzih) obj);
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zza(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zzss.writeTag(i11, 2);
            int iZzbc = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzbc += zzgf.zzbc(list.get(i13).intValue());
            }
            this.zzss.zzay(iZzbc);
            while (i12 < list.size()) {
                this.zzss.zzax(list.get(i12).intValue());
                i12++;
            }
            return;
        }
        while (i12 < list.size()) {
            this.zzss.zzh(i11, list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzb(int i11, List<zzfm> list) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.zzss.zza(i11, list.get(i12));
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zzb(int i11, List<?> list, zziw zziwVar) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            zzb(i11, list.get(i12), zziwVar);
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zza(int i11, List<String> list) throws IOException {
        int i12 = 0;
        if (list instanceof zzho) {
            zzho zzhoVar = (zzho) list;
            while (i12 < list.size()) {
                Object raw = zzhoVar.getRaw(i12);
                if (raw instanceof String) {
                    this.zzss.zza(i11, (String) raw);
                } else {
                    this.zzss.zza(i11, (zzfm) raw);
                }
                i12++;
            }
            return;
        }
        while (i12 < list.size()) {
            this.zzss.zza(i11, list.get(i12));
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final void zza(int i11, List<?> list, zziw zziwVar) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            zza(i11, list.get(i12), zziwVar);
        }
    }

    @Override // com.google.android.gms.internal.vision.zzkl
    public final <K, V> void zza(int i11, zzhy<K, V> zzhyVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.zzss.writeTag(i11, 2);
            this.zzss.zzay(zzhz.zza(zzhyVar, entry.getKey(), entry.getValue()));
            zzhz.zza(this.zzss, zzhyVar, entry.getKey(), entry.getValue());
        }
    }
}
