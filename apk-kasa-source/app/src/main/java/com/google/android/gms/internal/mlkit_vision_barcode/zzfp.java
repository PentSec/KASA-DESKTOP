package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.mlkit_vision_barcode.zzga;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzfp implements zzjn {
    private final zzfn zza;

    private zzfp(zzfn zzfnVar) {
        zzfn zzfnVar2 = (zzfn) zzgc.zza(zzfnVar, "output");
        this.zza = zzfnVar2;
        zzfnVar2.zza = this;
    }

    public static zzfp zza(zzfn zzfnVar) {
        zzfp zzfpVar = zzfnVar.zza;
        return zzfpVar != null ? zzfpVar : new zzfp(zzfnVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zzb(int i11, long j11) throws IOException {
        this.zza.zzc(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zzc(int i11, long j11) throws IOException {
        this.zza.zza(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zzd(int i11, long j11) throws IOException {
        this.zza.zzc(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zze(int i11, int i12) throws IOException {
        this.zza.zzc(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zzf(int i11, int i12) throws IOException {
        this.zza.zzd(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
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
            iZzb += zzfn.zzb(list.get(i13).doubleValue());
        }
        this.zza.zzb(iZzb);
        while (i12 < list.size()) {
            this.zza.zza(list.get(i12).doubleValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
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
            iZzk += zzfn.zzk(list.get(i13).intValue());
        }
        this.zza.zzb(iZzk);
        while (i12 < list.size()) {
            this.zza.zza(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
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
            iZzb += zzfn.zzb(list.get(i13).booleanValue());
        }
        this.zza.zzb(iZzb);
        while (i12 < list.size()) {
            this.zza.zza(list.get(i12).booleanValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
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
            iZzg += zzfn.zzg(list.get(i13).intValue());
        }
        this.zza.zzb(iZzg);
        while (i12 < list.size()) {
            this.zza.zzb(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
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
            iZzj += zzfn.zzj(list.get(i13).intValue());
        }
        this.zza.zzb(iZzj);
        while (i12 < list.size()) {
            this.zza.zzd(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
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
            iZzh += zzfn.zzh(list.get(i13).longValue());
        }
        this.zza.zzb(iZzh);
        while (i12 < list.size()) {
            this.zza.zzc(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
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
            iZzh += zzfn.zzh(list.get(i13).intValue());
        }
        this.zza.zzb(iZzh);
        while (i12 < list.size()) {
            this.zza.zzc(list.get(i12).intValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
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
            iZzf += zzfn.zzf(list.get(i13).longValue());
        }
        this.zza.zzb(iZzf);
        while (i12 < list.size()) {
            this.zza.zzb(list.get(i12).longValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zzc(int i11, int i12) throws IOException {
        this.zza.zzb(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zzd(int i11, int i12) throws IOException {
        this.zza.zze(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zze(int i11, long j11) throws IOException {
        this.zza.zzb(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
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
            iZzb += zzfn.zzb(list.get(i13).floatValue());
        }
        this.zza.zzb(iZzb);
        while (i12 < list.size()) {
            this.zza.zza(list.get(i12).floatValue());
            i12++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final int zza() {
        return zzga.zze.zzj;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zzb(int i11, int i12) throws IOException {
        this.zza.zzb(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zzc(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZzd = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzd += zzfn.zzd(list.get(i13).longValue());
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

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zzd(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZze = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZze += zzfn.zze(list.get(i13).longValue());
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

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zze(int i11, List<Long> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZzg = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzg += zzfn.zzg(list.get(i13).longValue());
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

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zza(int i11, int i12) throws IOException {
        this.zza.zze(i11, i12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zzb(int i11, Object obj, zzib zzibVar) throws IOException {
        zzfn zzfnVar = this.zza;
        zzfnVar.zza(i11, 3);
        zzibVar.zza((zzhk) obj, zzfnVar.zza);
        zzfnVar.zza(i11, 4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zza(int i11, long j11) throws IOException {
        this.zza.zza(i11, j11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zza(int i11, float f11) throws IOException {
        this.zza.zza(i11, f11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zza(int i11, double d11) throws IOException {
        this.zza.zza(i11, d11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zzb(int i11) throws IOException {
        this.zza.zza(i11, 4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zza(int i11, boolean z11) throws IOException {
        this.zza.zza(i11, z11);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zzb(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZzi = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzi += zzfn.zzi(list.get(i13).intValue());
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

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zza(int i11, String str) throws IOException {
        this.zza.zza(i11, str);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zza(int i11, zzew zzewVar) throws IOException {
        this.zza.zza(i11, zzewVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zza(int i11, Object obj, zzib zzibVar) throws IOException {
        this.zza.zza(i11, (zzhk) obj, zzibVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zza(int i11) throws IOException {
        this.zza.zza(i11, 3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zza(int i11, Object obj) throws IOException {
        if (obj instanceof zzew) {
            this.zza.zzb(i11, (zzew) obj);
        } else {
            this.zza.zza(i11, (zzhk) obj);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zza(int i11, List<Integer> list, boolean z11) throws IOException {
        int i12 = 0;
        if (z11) {
            this.zza.zza(i11, 2);
            int iZzf = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                iZzf += zzfn.zzf(list.get(i13).intValue());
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

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zzb(int i11, List<zzew> list) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.zza.zza(i11, list.get(i12));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zzb(int i11, List<?> list, zzib zzibVar) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            zzb(i11, list.get(i12), zzibVar);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zza(int i11, List<String> list) throws IOException {
        int i12 = 0;
        if (list instanceof zzgv) {
            zzgv zzgvVar = (zzgv) list;
            while (i12 < list.size()) {
                Object objZzb = zzgvVar.zzb(i12);
                if (objZzb instanceof String) {
                    this.zza.zza(i11, (String) objZzb);
                } else {
                    this.zza.zza(i11, (zzew) objZzb);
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

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final void zza(int i11, List<?> list, zzib zzibVar) throws IOException {
        for (int i12 = 0; i12 < list.size(); i12++) {
            zza(i11, list.get(i12), zzibVar);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzjn
    public final <K, V> void zza(int i11, zzhf<K, V> zzhfVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.zza.zza(i11, 2);
            this.zza.zzb(zzfs.zza(zzhfVar.zza, 1, entry.getKey()) + zzfs.zza(zzhfVar.zzb, 2, entry.getValue()));
            zzfn zzfnVar = this.zza;
            K key = entry.getKey();
            V value = entry.getValue();
            zzfs.zza(zzfnVar, zzhfVar.zza, 1, key);
            zzfs.zza(zzfnVar, zzhfVar.zzb, 2, value);
        }
    }
}
